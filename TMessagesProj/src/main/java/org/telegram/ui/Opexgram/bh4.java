package org.telegram.ui.Opexgram;
import android.graphics.Typeface;
import android.os.Build;
import java.util.HashMap;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;

public abstract class bh4 {
    public static final String[] a;
    public static final int[] b;
    public static volatile ng4 c;
    public static volatile og4 d;
    public static volatile Typeface e;
    public static boolean f;
    public static final HashMap g;
    public static final HashMap h;

    static {
        a = new String[]{"sans-serif", "sans-serif-thin", "sans-serif-light", "sans-serif-medium", "sans-serif-black", "roboto", "arial", "helvetica", "tahoma", "verdana"};
        b = new int[]{400, 100, 300, 500, 900, 400, 400, 400, 400, 400};
        g = new HashMap();
        h = new HashMap();
    }

    public static synchronized void a(String str) {
        synchronized (bh4.class) {
            h.remove(str);
        }
    }

    public static Typeface b(String str) {
        Typeface typeface;
        if (c == null || Build.VERSION.SDK_INT < 26) {
            return AndroidUtilities.getTypeface(str);
        }
        HashMap hashMap = g;
        synchronized (hashMap) {
            typeface = (Typeface) hashMap.get(str);
            if (typeface == null) {
                gd.f();
                Typeface.Builder builder = new Typeface.Builder(ApplicationLoader.applicationContext.getAssets(), str);
                if (str.contains("medium")) {
                    builder.setWeight(700);
                }
                if (str.contains("italic")) {
                    builder.setItalic(true);
                }
                typeface = builder.build();
                if (typeface != null) {
                    hashMap.put(str, typeface);
                }
            }
        }
        return typeface;
    }

    public static synchronized Typeface c(String str, boolean z) {
        synchronized (bh4.class) {
            if ("system".equals(str)) {
                if (z) {
                    return b("fonts/rmedium.ttf");
                }
                Typeface typeface = e;
                if (typeface == null) {
                    typeface = Typeface.DEFAULT;
                }
                return typeface;
            }
            if (!(Build.VERSION.SDK_INT >= 26) || str == null) {
                return null;
            }
            og4 og4Var = d;
            ng4 ng4Var = str.equals(og4Var == null ? "system" : og4Var.a) ? c : (ng4) h.get(str);
            if (ng4Var == null) {
                og4 b2 = og4.b(str);
                if (b2 == null) {
                    return null;
                }
                try {
                    ng4Var = b2.d(false);
                    h.put(str, ng4Var);
                } catch (Throwable th) {
                    FileLog.e("OpexgramFonts: preview of " + str + " failed", th);
                    return null;
                }
            }
            return ng4Var.a(z ? 500 : 400, false);
        }
    }
}
