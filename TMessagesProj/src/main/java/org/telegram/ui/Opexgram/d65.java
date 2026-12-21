package org.telegram.ui.Opexgram;
import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class d65 {
    public static final d65 a;
    public static final /* synthetic */ d65[] b;

    static {
        d65 d65Var = new d65("DEFAULT", 0);
        a = d65Var;
        d65 d65Var2 = new d65("UNMETERED_ONLY", 1);
        d65 d65Var3 = new d65("UNMETERED_OR_DAILY", 2);
        d65 d65Var4 = new d65("FAST_IF_RADIO_AWAKE", 3);
        d65 d65Var5 = new d65("NEVER", 4);
        d65 d65Var6 = new d65("UNRECOGNIZED", 5);
        b = new d65[]{d65Var, d65Var2, d65Var3, d65Var4, d65Var5, d65Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, d65Var);
        sparseArray.put(1, d65Var2);
        sparseArray.put(2, d65Var3);
        sparseArray.put(3, d65Var4);
        sparseArray.put(4, d65Var5);
        sparseArray.put(-1, d65Var6);
    }

    public static d65 valueOf(String str) {
        return (d65) Enum.valueOf(d65.class, str);
    }

    public static d65[] values() {
        return (d65[]) b.clone();
    }
}
