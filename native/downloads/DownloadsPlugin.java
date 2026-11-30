package com.ciro.flyfinanzas;

import android.Manifest;
import android.app.Activity;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.provider.DocumentsContract;
import androidx.activity.result.ActivityResult;
import com.getcapacitor.annotation.ActivityCallback;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;

import com.getcapacitor.JSObject;
import com.getcapacitor.PermissionState;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.getcapacitor.annotation.Permission;
import com.getcapacitor.annotation.PermissionCallback;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

@CapacitorPlugin(
    name = "Downloads",
    permissions = {
        @Permission(alias = "storage", strings = { Manifest.permission.WRITE_EXTERNAL_STORAGE })
    }
)
public class DownloadsPlugin extends Plugin {
    @PluginMethod
    public void savePdf(PluginCall call) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.Q && getPermissionState("storage") != PermissionState.GRANTED) {
            requestPermissionForAlias("storage", call, "storagePermissionCallback");
            return;
        }
        writePdf(call);
    }

    @PermissionCallback
    private void storagePermissionCallback(PluginCall call) {
        if (getPermissionState("storage") == PermissionState.GRANTED) {
            writePdf(call);
        } else {
            call.reject("Android no autorizó el acceso a Descargas.");
        }
    }

    private void writePdf(PluginCall call) {
        String requestedName = call.getString("name", "Metricas-mensuales.pdf");
        String name = requestedName.replaceAll("[^A-Za-z0-9._-]", "-");
        String encoded = call.getString("data");
        if (encoded == null || encoded.isEmpty()) {
            call.reject("El PDF está vacío.");
            return;
        }

        final byte[] data;
        try {
            data = Base64.decode(encoded, Base64.DEFAULT);
        } catch (IllegalArgumentException error) {
            call.reject("El contenido del PDF no es válido.", error);
            return;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            writeWithMediaStore(call, name, data);
        } else {
            writeLegacy(call, name, data);
        }
    }

    private void writeWithMediaStore(PluginCall call, String name, byte[] data) {
        ContentResolver resolver = getContext().getContentResolver();
        ContentValues values = new ContentValues();
        values.put(MediaStore.Downloads.DISPLAY_NAME, name);
        values.put(MediaStore.Downloads.MIME_TYPE, "application/pdf");
        values.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
        values.put(MediaStore.Downloads.IS_PENDING, 1);
        Uri uri = null;
        try {
            uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values);
            if (uri == null) throw new IllegalStateException("Android no creó el archivo.");
            try (OutputStream stream = resolver.openOutputStream(uri, "w")) {
                if (stream == null) throw new IllegalStateException("Android no abrió el archivo.");
                stream.write(data);
            }
            values.clear();
            values.put(MediaStore.Downloads.IS_PENDING, 0);
            resolver.update(uri, values, null, null);
            resolveSaved(call, name, uri);
        } catch (Exception error) {
            if (uri != null) resolver.delete(uri, null, null);
            call.reject("No se pudo guardar el PDF en Descargas.", error);
        }
    }

    private void writeLegacy(PluginCall call, String name, byte[] data) {
        try {
            File downloads = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            if (!downloads.exists() && !downloads.mkdirs()) throw new IllegalStateException("No se pudo crear Descargas.");
            File file = new File(downloads, name);
            try (FileOutputStream stream = new FileOutputStream(file, false)) {
                stream.write(data);
            }
            MediaScannerConnection.scanFile(getContext(), new String[] { file.getAbsolutePath() }, new String[] { "application/pdf" }, (path, uri) -> {
                if (uri == null) {
                    call.reject("El PDF se guardó, pero Android no pudo registrarlo.");
                } else {
                    resolveSaved(call, name, uri);
                }
            });
        } catch (Exception error) {
            call.reject("No se pudo guardar el PDF en Descargas.", error);
        }
    }

    private void resolveSaved(PluginCall call, String name, Uri uri) {
        JSObject result = new JSObject();
        result.put("name", name);
        result.put("uri", uri.toString());
        call.resolve(result);
    }

    /* ===== Copia en una carpeta elegida (Drive u otra) ===== */
    private static final String PREFS = "flyfinanzas_backup";
    private static final String PREF_TREE = "tree_uri";
    private static final String SUBFOLDER = "Mi Contabilidad";

    private SharedPreferences prefs() {
        return getContext().getSharedPreferences(PREFS, android.content.Context.MODE_PRIVATE);
    }

    @PluginMethod
    public void pickBackupFolder(PluginCall call) {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION
            | Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION | Intent.FLAG_GRANT_PREFIX_URI_PERMISSION);
        startActivityForResult(call, intent, "pickBackupFolderResult");
    }

    @ActivityCallback
    private void pickBackupFolderResult(PluginCall call, ActivityResult result) {
        if (call == null) return;
        if (result.getResultCode() != Activity.RESULT_OK || result.getData() == null || result.getData().getData() == null) {
            call.reject("No elegiste ninguna carpeta.");
            return;
        }
        Uri tree = result.getData().getData();
        try {
            getContext().getContentResolver().takePersistableUriPermission(tree,
                Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
        } catch (Exception ignored) { }
        prefs().edit().putString(PREF_TREE, tree.toString()).apply();
        JSObject out = new JSObject();
        out.put("uri", tree.toString());
        call.resolve(out);
    }

    @PluginMethod
    public void getBackupFolder(PluginCall call) {
        String tree = prefs().getString(PREF_TREE, null);
        JSObject out = new JSObject();
        out.put("uri", tree == null ? "" : tree);
        call.resolve(out);
    }

    @PluginMethod
    public void clearBackupFolder(PluginCall call) {
        prefs().edit().remove(PREF_TREE).apply();
        call.resolve();
    }

    private Uri findChild(ContentResolver resolver, Uri tree, String parentId, String name) {
        Uri children = DocumentsContract.buildChildDocumentsUriUsingTree(tree, parentId);
        try (Cursor c = resolver.query(children, new String[] {
            DocumentsContract.Document.COLUMN_DOCUMENT_ID, DocumentsContract.Document.COLUMN_DISPLAY_NAME }, null, null, null)) {
            if (c == null) return null;
            while (c.moveToNext()) {
                if (name.equals(c.getString(1))) return DocumentsContract.buildDocumentUriUsingTree(tree, c.getString(0));
            }
        } catch (Exception ignored) { }
        return null;
    }

    @PluginMethod
    public void saveToBackupFolder(PluginCall call) {
        String saved = prefs().getString(PREF_TREE, null);
        String name = call.getString("name", "backup.json");
        String data = call.getString("data");
        if (saved == null) { call.reject("Todavía no elegiste una carpeta."); return; }
        if (data == null) { call.reject("No hay datos para guardar."); return; }
        try {
            ContentResolver resolver = getContext().getContentResolver();
            Uri tree = Uri.parse(saved);
            String rootId = DocumentsContract.getTreeDocumentId(tree);
            Uri rootUri = DocumentsContract.buildDocumentUriUsingTree(tree, rootId);
            Uri folder = findChild(resolver, tree, rootId, SUBFOLDER);
            if (folder == null) folder = DocumentsContract.createDocument(resolver, rootUri, DocumentsContract.Document.MIME_TYPE_DIR, SUBFOLDER);
            if (folder == null) throw new IllegalStateException("No se pudo crear la carpeta.");
            String folderId = DocumentsContract.getDocumentId(folder);
            Uri file = findChild(resolver, tree, folderId, name);
            if (file == null) file = DocumentsContract.createDocument(resolver, folder, "application/json", name);
            if (file == null) throw new IllegalStateException("No se pudo crear el archivo.");
            try (OutputStream stream = resolver.openOutputStream(file, "wt")) {
                if (stream == null) throw new IllegalStateException("No se pudo abrir el archivo.");
                stream.write(data.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            }
            call.resolve();
        } catch (Exception error) {
            call.reject("No se pudo guardar en la carpeta elegida.", error);
        }
    }

    /* Abre el selector de archivos ya posicionado en la carpeta de copias y devuelve el texto del archivo elegido */
    @PluginMethod
    public void pickBackupFile(PluginCall call) {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("*/*");
        try {
            intent.putExtra(DocumentsContract.EXTRA_INITIAL_URI,
                DocumentsContract.buildDocumentUri("com.android.externalstorage.documents", "primary:Documents/MiContabilidad"));
        } catch (Exception ignored) { }
        startActivityForResult(call, intent, "pickBackupFileResult");
    }

    @ActivityCallback
    private void pickBackupFileResult(PluginCall call, ActivityResult result) {
        if (call == null) return;
        if (result.getResultCode() != Activity.RESULT_OK || result.getData() == null || result.getData().getData() == null) {
            call.reject("No elegiste ninguna copia.");
            return;
        }
        Uri uri = result.getData().getData();
        try (java.io.InputStream in = getContext().getContentResolver().openInputStream(uri);
             java.io.ByteArrayOutputStream buf = new java.io.ByteArrayOutputStream()) {
            if (in == null) throw new IllegalStateException("No se pudo abrir la copia.");
            byte[] chunk = new byte[8192];
            int n;
            while ((n = in.read(chunk)) > 0) buf.write(chunk, 0, n);
            JSObject out = new JSObject();
            out.put("data", new String(buf.toByteArray(), java.nio.charset.StandardCharsets.UTF_8));
            call.resolve(out);
        } catch (Exception error) {
            call.reject("No pude leer esa copia.", error);
        }
    }

    /* Selector de CARPETA posicionado en Documentos/MiContabilidad; devuelve los .json que contiene */
    @PluginMethod
    public void pickBackupTree(PluginCall call) {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);
        try {
            intent.putExtra(DocumentsContract.EXTRA_INITIAL_URI,
                DocumentsContract.buildTreeDocumentUri("com.android.externalstorage.documents", "primary:Documents/MiContabilidad"));
        } catch (Exception ignored) { }
        startActivityForResult(call, intent, "pickBackupTreeResult");
    }

    @ActivityCallback
    private void pickBackupTreeResult(PluginCall call, ActivityResult result) {
        if (call == null) return;
        if (result.getResultCode() != Activity.RESULT_OK || result.getData() == null || result.getData().getData() == null) {
            call.reject("No elegiste ninguna carpeta.");
            return;
        }
        Uri tree = result.getData().getData();
        try {
            org.json.JSONArray arr = new org.json.JSONArray();
            Uri children = DocumentsContract.buildChildDocumentsUriUsingTree(tree, DocumentsContract.getTreeDocumentId(tree));
            try (Cursor c = getContext().getContentResolver().query(children, new String[] {
                DocumentsContract.Document.COLUMN_DOCUMENT_ID, DocumentsContract.Document.COLUMN_DISPLAY_NAME,
                DocumentsContract.Document.COLUMN_LAST_MODIFIED }, null, null, null)) {
                while (c != null && c.moveToNext()) {
                    String name = c.getString(1);
                    if (name == null || !name.toLowerCase().endsWith(".json")) continue;
                    org.json.JSONObject o = new org.json.JSONObject();
                    o.put("name", name);
                    o.put("mtime", c.getLong(2));
                    o.put("uri", DocumentsContract.buildDocumentUriUsingTree(tree, c.getString(0)).toString());
                    arr.put(o);
                }
            }
            JSObject out = new JSObject();
            out.put("files", arr.toString());
            call.resolve(out);
        } catch (Exception error) {
            call.reject("No pude leer la carpeta.", error);
        }
    }

    @PluginMethod
    public void readBackupUri(PluginCall call) {
        try (java.io.InputStream in = getContext().getContentResolver().openInputStream(Uri.parse(call.getString("uri")));
             java.io.ByteArrayOutputStream buf = new java.io.ByteArrayOutputStream()) {
            if (in == null) throw new IllegalStateException("No se pudo abrir la copia.");
            byte[] chunk = new byte[8192];
            int n;
            while ((n = in.read(chunk)) > 0) buf.write(chunk, 0, n);
            JSObject out = new JSObject();
            out.put("data", new String(buf.toByteArray(), java.nio.charset.StandardCharsets.UTF_8));
            call.resolve(out);
        } catch (Exception error) {
            call.reject("No pude leer esa copia.", error);
        }
    }

    @PluginMethod
    public void getMicPermission(PluginCall call) {
        boolean ok = androidx.core.content.ContextCompat.checkSelfPermission(getContext(), Manifest.permission.RECORD_AUDIO)
            == android.content.pm.PackageManager.PERMISSION_GRANTED;
        JSObject out = new JSObject();
        out.put("granted", ok);
        call.resolve(out);
    }

    @PluginMethod
    public void openBackupFolder(PluginCall call) {
        try {
            Uri dir = DocumentsContract.buildDocumentUri("com.android.externalstorage.documents", "primary:Documents/MiContabilidad");
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(dir, "vnd.android.document/directory");
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            getActivity().startActivity(intent);
            call.resolve();
        } catch (Exception error) {
            try {
                Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
                intent.putExtra(DocumentsContract.EXTRA_INITIAL_URI,
                    DocumentsContract.buildDocumentUri("com.android.externalstorage.documents", "primary:Documents/MiContabilidad"));
                getActivity().startActivity(intent);
                call.resolve();
            } catch (Exception second) {
                call.reject("No pude abrir la carpeta de copias.", second);
            }
        }
    }

    @PluginMethod
    public void setWidgetData(PluginCall call) {
        SharedPreferences.Editor e = getContext().getSharedPreferences(SummaryWidgetProvider.PREFS, android.content.Context.MODE_PRIVATE).edit();
        for (String k : new String[] { "month", "ing", "gas", "bal", "deu" }) {
            String v = call.getString(k);
            if (v != null) e.putString(k, v);
        }
        e.apply();
        SummaryWidgetProvider.updateAll(getContext());
        call.resolve();
    }

    @PluginMethod
    public void setWidgetTheme(PluginCall call) {
        String theme = call.getString("theme", "light");
        getContext().getSharedPreferences(QuickVoiceWidgetProvider.PREFS, android.content.Context.MODE_PRIVATE)
            .edit().putString(QuickVoiceWidgetProvider.PREF_THEME, theme).apply();
        QuickVoiceWidgetProvider.updateAllWidgets(getContext());
        call.resolve();
    }

    @PluginMethod
    public void openPdf(PluginCall call) {
        String value = call.getString("uri");
        if (value == null || value.isEmpty()) {
            call.reject("No se recibió la ubicación del PDF.");
            return;
        }
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(Uri.parse(value), "application/pdf");
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_ACTIVITY_NEW_TASK);
            getActivity().startActivity(Intent.createChooser(intent, "Abrir PDF"));
            call.resolve();
        } catch (Exception error) {
            call.reject("No hay una aplicación disponible para abrir el PDF.", error);
        }
    }
}
