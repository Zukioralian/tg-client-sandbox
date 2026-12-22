package org.telegram.ui.Opexgram;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.os.Build;
import android.text.TextUtils;
import org.telegram.messenger.ApplicationLoader;

public abstract class tl4 {
    public static String a = null;
    public static String b = null;
    public static long c = -1;

    public static synchronized void a() {
        synchronized (tl4.class) {
            a = null;
            b = null;
            c = -1L;
        }
    }

    public static synchronized void b(CharSequence charSequence, String str) {
        synchronized (tl4.class) {
            if (charSequence != null) {
                try {
                } catch (Throwable unused) {
                    a();
                }
                if (!TextUtils.isEmpty(str)) {
                    a = charSequence.toString();
                    b = str;
                    c = c();
                    return;
                }
            }
            a();
        }
    }

    public static long c() {
        try {
            ClipboardManager clipboardManager = (ClipboardManager) ApplicationLoader.applicationContext.getSystemService("clipboard");
            ClipDescription primaryClipDescription = clipboardManager == null ? null : clipboardManager.getPrimaryClipDescription();
            if (primaryClipDescription == null || !primaryClipDescription.hasMimeType("text/html")) {
                return -1L;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                return primaryClipDescription.getTimestamp();
            }
            return 0L;
        } catch (Throwable unused) {
            return -1L;
        }
    }
}
