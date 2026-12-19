package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.LinkedHashMap;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.R;

public abstract class bg4 {
    public static final int[] a;
    public static final LinkedHashMap b;
    public static SharedPreferences c;
    public static String d;
    public static String e;
    public static boolean f;

    static {
        a = new int[0];
        b = new LinkedHashMap();
        b(R.string.OpexgramDoubleTapReaction, R.drawable.msg_reactions2, "reaction", new int[0]);
        b(R.string.Reply, R.drawable.menu_reply, "reply", 8);
        b(R.string.Edit, R.drawable.msg_edit, "edit", 12);
        b(R.string.Copy, R.drawable.msg_copy, "copy", 3, 16);
        b(R.string.Forward, R.drawable.msg_forward, "forward", 2);
        b(R.string.Delete, R.drawable.msg_delete, "delete", 1);
        b(R.string.PinMessage, R.drawable.msg_pin, "pin", 13, 14);
        b(R.string.TranslateMessage, R.drawable.msg_translate, "translate", 29);
        b(R.string.Save, R.drawable.msg_download, "save", 4, 7, 10);
        b(R.string.Select, R.drawable.msg_select, "select", new int[0]);
        b(R.string.None, R.drawable.msg_cancel, "none", new int[0]);
        d = "reaction";
        e = "reaction";
    }

    public static synchronized String a(boolean z) {
        String str;
        synchronized (bg4.class) {
            c();
            str = z ? d : e;
        }
        return str;
    }

    public static void b(int i, int i2, String str, int... iArr) {
        b.put(str, new ag4(i, i2, str, iArr));
    }

    public static synchronized void c() {
        synchronized (bg4.class) {
            if (f) {
                return;
            }
            f = true;
            try {
                d = f(d().getString("out", "reaction"), true);
                e = f(d().getString("in", "reaction"), false);
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized SharedPreferences d() {
        SharedPreferences sharedPreferences;
        synchronized (bg4.class) {
            sharedPreferences = c;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_double_tap", 0);
                c = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static synchronized void e() {
        synchronized (bg4.class) {
            c();
            if ("reaction".equals(d) && "reaction".equals(e)) {
                return;
            }
            d = "reaction";
            e = "reaction";
            g();
        }
    }

    public static String f(String str, boolean z) {
        if (TextUtils.isEmpty(str) || !b.containsKey(str)) {
            str = "reaction";
        }
        return (z || !"edit".equals(str)) ? str : "reaction";
    }

    public static synchronized void g() {
        synchronized (bg4.class) {
            try {
                d().edit().putString("out", d).putString("in", e).apply();
            } catch (Throwable unused) {
            }
        }
    }
}
