package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class gp1 {
    public static final gp1 a;
    public static final gp1 b;
    public static final gp1 c;
    public static final gp1 d;
    public static final gp1 e;
    public static final gp1 f;
    public static final gp1 h;
    public static final gp1 l;
    public static final gp1 n;
    public static final gp1 p;
    public static final gp1 r;
    public static final gp1 s;
    public static final gp1 t;
    public static final gp1 v;
    public static final /* synthetic */ gp1[] w;

    static {
        gp1 gp1Var = new gp1("ERROR_CORRECTION", 0);
        a = gp1Var;
        gp1 gp1Var2 = new gp1("CHARACTER_SET", 1);
        b = gp1Var2;
        gp1 gp1Var3 = new gp1("DATA_MATRIX_SHAPE", 2);
        gp1 gp1Var4 = new gp1("DATA_MATRIX_COMPACT", 3);
        gp1 gp1Var5 = new gp1("MIN_SIZE", 4);
        gp1 gp1Var6 = new gp1("MAX_SIZE", 5);
        gp1 gp1Var7 = new gp1("MARGIN", 6);
        c = gp1Var7;
        gp1 gp1Var8 = new gp1("PDF417_COMPACT", 7);
        d = gp1Var8;
        gp1 gp1Var9 = new gp1("PDF417_COMPACTION", 8);
        e = gp1Var9;
        gp1 gp1Var10 = new gp1("PDF417_DIMENSIONS", 9);
        f = gp1Var10;
        gp1 gp1Var11 = new gp1("PDF417_AUTO_ECI", 10);
        h = gp1Var11;
        gp1 gp1Var12 = new gp1("AZTEC_LAYERS", 11);
        l = gp1Var12;
        gp1 gp1Var13 = new gp1("QR_VERSION", 12);
        n = gp1Var13;
        gp1 gp1Var14 = new gp1("QR_MASK_PATTERN", 13);
        p = gp1Var14;
        gp1 gp1Var15 = new gp1("QR_COMPACT", 14);
        r = gp1Var15;
        gp1 gp1Var16 = new gp1("GS1_FORMAT", 15);
        s = gp1Var16;
        gp1 gp1Var17 = new gp1("FORCE_CODE_SET", 16);
        t = gp1Var17;
        gp1 gp1Var18 = new gp1("FORCE_C40", 17);
        gp1 gp1Var19 = new gp1("CODE128_COMPACT", 18);
        v = gp1Var19;
        w = new gp1[]{gp1Var, gp1Var2, gp1Var3, gp1Var4, gp1Var5, gp1Var6, gp1Var7, gp1Var8, gp1Var9, gp1Var10, gp1Var11, gp1Var12, gp1Var13, gp1Var14, gp1Var15, gp1Var16, gp1Var17, gp1Var18, gp1Var19};
    }

    public static gp1 valueOf(String str) {
        return (gp1) Enum.valueOf(gp1.class, str);
    }

    public static gp1[] values() {
        return (gp1[]) w.clone();
    }
}
