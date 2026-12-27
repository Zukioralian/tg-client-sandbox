package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.R;

public abstract class yo4 {
    public static final LinkedHashMap a;
    public static SharedPreferences b;
    public static final ArrayList c;
    public static final HashSet d;
    public static boolean e;
    public static boolean f;
    public static int g;
    public static boolean h;

    static {
        a = new LinkedHashMap();
        e("reply", R.string.Reply, R.drawable.menu_reply, R.drawable.filled_button_reply, 1.0f, 8);
        e("forward", R.string.Forward, R.drawable.msg_forward, R.drawable.filled_button_share, 1.0f, 2);
        e("copy", R.string.Copy, R.drawable.msg_copy, R.drawable.msg_copy_filled, 0.85f, 3, 16);
        e("save", R.string.Save, R.drawable.msg_download, R.drawable.opexgram_swipe_save, 1.0f, 4, 7, 10);
        e("retry", R.string.Retry, R.drawable.msg_retry, R.drawable.opexgram_swipe_retry, 1.0f, 0);
        e("edit", R.string.Edit, R.drawable.msg_edit, R.drawable.filled_profile_edit_24, 1.0f, 12);
        e("translate", R.string.TranslateMessage, R.drawable.msg_translate, R.drawable.menu_feature_translate, 0.75f, 29);
        e("delete", R.string.Delete, R.drawable.msg_delete, R.drawable.msg_delete_filled, 0.85f, 1);
        c = new ArrayList();
        d = new HashSet();
        e = true;
        g = 100;
    }

    public static synchronized boolean a() {
        boolean z;
        synchronized (yo4.class) {
            c();
            z = f;
        }
        return z;
    }

    public static synchronized boolean b() {
        boolean z;
        synchronized (yo4.class) {
            c();
            z = e;
        }
        return z;
    }

    public static synchronized void c() {
        synchronized (yo4.class) {
            if (h) {
                return;
            }
            h = true;
            String a2 = "";
            String a3 = "";
            int i = 0;
            try {
                e = g().getBoolean("enabled", true);
                f = g().getBoolean("compact", false);
                g = Math.max(50, Math.min(250, g().getInt("threshold", 100)));
                a2 = g().getString("order", "");
                a3 = g().getString("hidden", "");
            } catch (Throwable unused) {
            }
            ArrayList k = k(a2);
            int size = k.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = k.get(i2);
                i2++;
                String str = (String) obj;
                if (a.containsKey(str)) {
                    ArrayList arrayList = c;
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
            for (Object key : a.keySet()) {
                String str2 = (String) key;
                ArrayList arrayList2 = c;
                if (!arrayList2.contains(str2)) {
                    arrayList2.add(str2);
                }
            }
            ArrayList k2 = k(a3);
            int size2 = k2.size();
            while (i < size2) {
                Object obj2 = k2.get(i);
                i++;
                String str3 = (String) obj2;
                if (a.containsKey(str3)) {
                    d.add(str3);
                }
            }
        }
    }

    public static synchronized ArrayList d() {
        ArrayList arrayList;
        synchronized (yo4.class) {
            c();
            ArrayList arrayList2 = c;
            arrayList = new ArrayList(arrayList2.size());
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                xo4 xo4Var = (xo4) a.get((String) obj);
                if (xo4Var != null) {
                    arrayList.add(xo4Var);
                }
            }
        }
        return arrayList;
    }

    public static void e(String str, int i, int i2, int i3, float f2, int... iArr) {
        a.put(str, new xo4(str, i, i2, i3, f2, iArr));
    }

    public static synchronized boolean f(String str) {
        boolean z;
        synchronized (yo4.class) {
            c();
            z = !d.contains(str);
        }
        return z;
    }

    public static synchronized SharedPreferences g() {
        SharedPreferences sharedPreferences;
        synchronized (yo4.class) {
            sharedPreferences = b;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_swipe_actions", 0);
                b = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static synchronized void h() {
        synchronized (yo4.class) {
            c();
            e = true;
            f = false;
            g = 100;
            d.clear();
            ArrayList arrayList = c;
            arrayList.clear();
            arrayList.addAll(a.keySet());
            i();
        }
    }

    public static synchronized void i() {
        synchronized (yo4.class) {
            try {
                g().edit().putBoolean("enabled", e).putBoolean("compact", f).putInt("threshold", g).putString("order", TextUtils.join(",", c)).putString("hidden", TextUtils.join(",", d)).apply();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x001f, code lost:

        if (r1.add(r2) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void j(String str, boolean z) {
        synchronized (yo4.class) {
            c();
            if (a.containsKey(str)) {
                HashSet hashSet = d;
                if (z) {
                    if (hashSet.remove(str)) {
                        i();
                    }
                    return;
                }
            }
        }
    }

    public static ArrayList k(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String trim = str2.trim();
                if (!trim.isEmpty()) {
                    arrayList.add(trim);
                }
            }
        }
        return arrayList;
    }

    public static synchronized int l() {
        int i;
        synchronized (yo4.class) {
            c();
            i = g;
        }
        return i;
    }

    public static synchronized void m() {
        synchronized (yo4.class) {
            c();
            f = !f;
            i();
        }
    }

    public static synchronized int n() {
        int size;
        synchronized (yo4.class) {
            c();
            size = a.size() - d.size();
        }
        return size;
    }

    public static synchronized ArrayList o() {
        ArrayList d2;
        synchronized (yo4.class) {
            d2 = d();
            for (int size = d2.size() - 1; size >= 0; size--) {
                if (d.contains(((xo4) d2.get(size)).a)) {
                    d2.remove(size);
                }
            }
        }
        return d2;
    }
}
