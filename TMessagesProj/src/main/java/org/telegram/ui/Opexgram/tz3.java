package org.telegram.ui.Opexgram;
import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class tz3 {
    public static final SparseArray a;
    public static final /* synthetic */ tz3[] b;

    /* JADX INFO: Fake field, exist only in values array */
    tz3 EF0;

    static {
        tz3 tz3Var = new tz3("MOBILE", 0);
        tz3 tz3Var2 = new tz3("WIFI", 1);
        tz3 tz3Var3 = new tz3("MOBILE_MMS", 2);
        tz3 tz3Var4 = new tz3("MOBILE_SUPL", 3);
        tz3 tz3Var5 = new tz3("MOBILE_DUN", 4);
        tz3 tz3Var6 = new tz3("MOBILE_HIPRI", 5);
        tz3 tz3Var7 = new tz3("WIMAX", 6);
        tz3 tz3Var8 = new tz3("BLUETOOTH", 7);
        tz3 tz3Var9 = new tz3("DUMMY", 8);
        tz3 tz3Var10 = new tz3("ETHERNET", 9);
        tz3 tz3Var11 = new tz3("MOBILE_FOTA", 10);
        tz3 tz3Var12 = new tz3("MOBILE_IMS", 11);
        tz3 tz3Var13 = new tz3("MOBILE_CBS", 12);
        tz3 tz3Var14 = new tz3("WIFI_P2P", 13);
        tz3 tz3Var15 = new tz3("MOBILE_IA", 14);
        tz3 tz3Var16 = new tz3("MOBILE_EMERGENCY", 15);
        tz3 tz3Var17 = new tz3("PROXY", 16);
        tz3 tz3Var18 = new tz3("VPN", 17);
        tz3 tz3Var19 = new tz3("NONE", 18);
        b = new tz3[]{tz3Var, tz3Var2, tz3Var3, tz3Var4, tz3Var5, tz3Var6, tz3Var7, tz3Var8, tz3Var9, tz3Var10, tz3Var11, tz3Var12, tz3Var13, tz3Var14, tz3Var15, tz3Var16, tz3Var17, tz3Var18, tz3Var19};
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, tz3Var);
        sparseArray.put(1, tz3Var2);
        sparseArray.put(2, tz3Var3);
        sparseArray.put(3, tz3Var4);
        sparseArray.put(4, tz3Var5);
        sparseArray.put(5, tz3Var6);
        sparseArray.put(6, tz3Var7);
        sparseArray.put(7, tz3Var8);
        sparseArray.put(8, tz3Var9);
        sparseArray.put(9, tz3Var10);
        sparseArray.put(10, tz3Var11);
        sparseArray.put(11, tz3Var12);
        sparseArray.put(12, tz3Var13);
        sparseArray.put(13, tz3Var14);
        sparseArray.put(14, tz3Var15);
        sparseArray.put(15, tz3Var16);
        sparseArray.put(16, tz3Var17);
        sparseArray.put(17, tz3Var18);
        sparseArray.put(-1, tz3Var19);
    }

    public static tz3 valueOf(String str) {
        return (tz3) Enum.valueOf(tz3.class, str);
    }

    public static tz3[] values() {
        return (tz3[]) b.clone();
    }
}
