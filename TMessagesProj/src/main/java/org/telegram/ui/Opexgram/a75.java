package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import java.io.File;
import java.io.FileOutputStream;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.SendMessagesHelper;

public abstract class a75 {
    public static final int[] a;

    static {
        a = new int[]{92, 84, 74, 64, 54};
    }

    public static boolean a(Bitmap bitmap, Bitmap.CompressFormat compressFormat, int i, File file) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                if (!bitmap.compress(compressFormat, i, fileOutputStream)) {
                    fileOutputStream.close();
                    return false;
                }
                fileOutputStream.close();
                long length = file.length();
                return length > 0 && length <= 524288;
            } finally {
            }
        } catch (Throwable th) {
            FileLog.e(th);
            return false;
        }
    }

    public static File b() {
        File directory = FileLoader.getDirectory(4);
        if (directory == null) {
            directory = ApplicationLoader.applicationContext.getCacheDir();
        }
        File file = new File(directory, "quote");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    public static void c(File file, long j) {
        File[] listFiles = file == null ? null : file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                try {
                    if (file2.lastModified() < j) {
                        file2.delete();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void d(z65 z65Var, File file, String str) {
        SendMessagesHelper.prepareSendingDocument(AccountInstance.getInstance(z65Var.a), file.getAbsolutePath(), file.getAbsolutePath(), null, null, str, z65Var.b, null, z65Var.c, null, null, null, true, 0, null, z65Var.d, false);
    }

    public static File e(Bitmap bitmap) {
        File b = b();
        if (b != null && bitmap != null && !bitmap.isRecycled()) {
            File file = new File(b, "quote_" + System.currentTimeMillis() + ".png");
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    if (bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                        fileOutputStream.close();
                        return file;
                    }
                    fileOutputStream.close();
                    return null;
                } finally {
                }
            } catch (Throwable th) {
                FileLog.e(th);
            }
        }
        return null;
    }

    public static File f(Bitmap bitmap) {
        Bitmap.CompressFormat compressFormat;
        File b = b();
        if (b == null || bitmap.isRecycled()) {
            return null;
        }
        float max = 512.0f / Math.max(bitmap.getWidth(), bitmap.getHeight());
        int max2 = Math.max(1, Math.min(t90.AUDIO_CONTENT_BUFFER_SIZE, Math.round(bitmap.getWidth() * max)));
        int max3 = Math.max(1, Math.min(t90.AUDIO_CONTENT_BUFFER_SIZE, Math.round(bitmap.getHeight() * max)));
        Bitmap createBitmap = Bitmap.createBitmap(max2, max3, Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), new Rect(0, 0, max2, max3), new Paint(7));
        File file = new File(b, "quote_" + System.currentTimeMillis() + ".webp");
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                if (!a(createBitmap, eu4.a(), 100, file)) {
                    compressFormat = eu4.i();
                }
                return file;
            }
            compressFormat = Bitmap.CompressFormat.WEBP;
            for (int i : a) {
                if (a(createBitmap, compressFormat, i, file)) {
                    return file;
                }
            }
            return null;
        } finally {
            createBitmap.recycle();
        }
    }
}
