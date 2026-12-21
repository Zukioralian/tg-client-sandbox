package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.Arrays;
import java.util.Map;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.Utilities;

public abstract class jh4 {
    public static final LongSparseArray[] a;
    public static final SharedPreferences[] b;
    public static final SharedPreferences.Editor[] c;
    public static boolean d;
    public static final tf4 e;

    static {
        a = new LongSparseArray[5];
        b = new SharedPreferences[5];
        c = new SharedPreferences.Editor[5];
        e = new tf4((byte) 6);
    }

    public static ih4 a(String str) {
        String[] split = str.split("\n", -1);
        int i = 0;
        String a2 = split.length > 0 ? split[0] : "";
        String a3 = split.length > 1 ? split[1] : "";
        try {
            if (split.length > 3) {
                i = Integer.parseInt(split[3]);
            } else if (split.length > 2) {
                i = Integer.parseInt(split[2]);
            }
        } catch (NumberFormatException unused) {
        }
        return new ih4(i, a2, a3);
    }

    public static SharedPreferences.Editor b(int i) {
        SharedPreferences.Editor[] editorArr = c;
        if (editorArr[i] == null) {
            editorArr[i] = d(i).edit();
        }
        if (!d) {
            d = true;
            Utilities.globalQueue.postRunnable(e, 5000L);
        }
        return editorArr[i];
    }

    public static LongSparseArray c(int i) {
        LongSparseArray[] longSparseArrayArr = a;
        LongSparseArray longSparseArray = longSparseArrayArr[i];
        if (longSparseArray != null) {
            return longSparseArray;
        }
        LongSparseArray longSparseArray2 = new LongSparseArray();
        for (Map.Entry<String, ?> entry : d(i).getAll().entrySet()) {
            if (entry.getValue() instanceof String) {
                try {
                    longSparseArray2.put(Long.parseLong(entry.getKey()), a((String) entry.getValue()));
                } catch (NumberFormatException unused) {
                }
            }
        }
        longSparseArrayArr[i] = longSparseArray2;
        return longSparseArray2;
    }

    public static SharedPreferences d(int i) {
        SharedPreferences[] sharedPreferencesArr = b;
        if (sharedPreferencesArr[i] == null) {
            sharedPreferencesArr[i] = of4.j(new StringBuilder("opexgram_global_names"), i, ApplicationLoader.applicationContext, 0);
        }
        return sharedPreferencesArr[i];
    }

    public static void e(long j, int i, String str, String str2) {
        if (i < 0 || i >= 5 || j == 0) {
            return;
        }
        String f = f(str);
        String f2 = f(str2);
        if (f.length() == 0 && f2.length() == 0) {
            return;
        }
        synchronized (jh4.class) {
            LongSparseArray c2 = c(i);
            ih4 ih4Var = (ih4) c2.get(j);
            if (ih4Var != null && TextUtils.equals(ih4Var.a, f) && TextUtils.equals(ih4Var.b, f2)) {
                return;
            }
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            c2.put(j, new ih4(currentTimeMillis, f, f2));
            b(i).putString(Long.toString(j), f + "\n" + f2 + "\n" + currentTimeMillis);
            if (c2.size() > 3000) {
                g(i, c2);
            }
        }
    }

    public static String f(String str) {
        return str == null ? "" : str.trim();
    }

    public static void g(int i, LongSparseArray longSparseArray) {
        int size = longSparseArray.size();
        int i2 = size - 2000;
        if (i2 > 0) {
            int[] iArr = new int[size];
            for (int i3 = 0; i3 < size; i3++) {
                ih4 ih4Var = (ih4) longSparseArray.valueAt(i3);
                iArr[i3] = ih4Var == null ? 0 : ih4Var.c;
            }
            Arrays.sort(iArr);
            int i4 = iArr[i2];
            SharedPreferences.Editor b2 = b(i);
            for (int size2 = longSparseArray.size() - 1; size2 >= 0; size2--) {
                ih4 ih4Var2 = (ih4) longSparseArray.valueAt(size2);
                if ((ih4Var2 == null ? 0 : ih4Var2.c) < i4) {
                    b2.remove(Long.toString(longSparseArray.keyAt(size2)));
                    longSparseArray.removeAt(size2);
                    i2--;
                }
            }
            for (int size3 = longSparseArray.size() - 1; size3 >= 0 && i2 > 0; size3--) {
                ih4 ih4Var3 = (ih4) longSparseArray.valueAt(size3);
                if ((ih4Var3 == null ? 0 : ih4Var3.c) == i4) {
                    b2.remove(Long.toString(longSparseArray.keyAt(size3)));
                    longSparseArray.removeAt(size3);
                    i2--;
                }
            }
        }
    }
}
