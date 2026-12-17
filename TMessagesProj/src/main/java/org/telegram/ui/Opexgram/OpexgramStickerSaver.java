package org.telegram.ui.Opexgram;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLoader;
import org.telegram.tgnet.TLRPC;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;

/** Saves sticker/document files to Downloads/Opexgram (port of ro4.java). */
public final class OpexgramStickerSaver {

    public static File getCachedFile(int account, TLRPC.Document document) {
        try {
            File file = FileLoader.getInstance(account).getPathToAttach(document, true);
            if (file != null && file.exists() && file.length() > 0) {
                return file;
            }
        } catch (Throwable ignore) {
        }
        return null;
    }

    public static boolean isValid(TLRPC.Document document) {
        return document != null && document.id != 0;
    }

    public static boolean saveToDownloads(File source, String fileName, String mimeType) {
        if (source == null || !source.exists()) {
            return false;
        }
        try {
            Context context = ApplicationLoader.applicationContext;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ContentValues values = new ContentValues();
                values.put(MediaStore.Downloads.DISPLAY_NAME, fileName);
                values.put(MediaStore.Downloads.MIME_TYPE, mimeType != null ? mimeType : "application/octet-stream");
                values.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/Opexgram");
                ContentResolver resolver = context.getContentResolver();
                Uri uri = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values);
                if (uri == null) {
                    return false;
                }
                try (OutputStream out = resolver.openOutputStream(uri)) {
                    if (out == null) {
                        return false;
                    }
                    copy(source, out);
                    return true;
                }
            } else {
                File dir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Opexgram");
                if (!dir.exists() && !dir.mkdirs()) {
                    return false;
                }
                File dest = new File(dir, fileName);
                try (OutputStream out = new FileOutputStream(dest)) {
                    copy(source, out);
                    return true;
                }
            }
        } catch (Throwable ignore) {
            return false;
        }
    }

    private static void copy(File src, OutputStream out) throws Exception {
        try (FileInputStream in = new FileInputStream(src)) {
            byte[] buf = new byte[16384];
            int read;
            while ((read = in.read(buf)) > 0) {
                out.write(buf, 0, read);
            }
        }
    }
}
