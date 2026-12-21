package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class pe5 {
    public static final pe5 a;
    public static final pe5 b;
    public static final pe5 c;
    public static final pe5 d;
    public static final pe5 e;
    public static final pe5 f;
    public static final /* synthetic */ pe5[] h;

    /* JADX INFO: Fake field, exist only in values array */
    pe5 EF0;

    static {
        pe5 pe5Var = new pe5("OTHER", 0);
        pe5 pe5Var2 = new pe5("ORIENTATION", 1);
        pe5 pe5Var3 = new pe5("BYTE_SEGMENTS", 2);
        a = pe5Var3;
        pe5 pe5Var4 = new pe5("ERROR_CORRECTION_LEVEL", 3);
        b = pe5Var4;
        pe5 pe5Var5 = new pe5("ERRORS_CORRECTED", 4);
        c = pe5Var5;
        pe5 pe5Var6 = new pe5("ERASURES_CORRECTED", 5);
        pe5 pe5Var7 = new pe5("ISSUE_NUMBER", 6);
        pe5 pe5Var8 = new pe5("SUGGESTED_PRICE", 7);
        pe5 pe5Var9 = new pe5("POSSIBLE_COUNTRY", 8);
        pe5 pe5Var10 = new pe5("UPC_EAN_EXTENSION", 9);
        pe5 pe5Var11 = new pe5("PDF417_EXTRA_METADATA", 10);
        pe5 pe5Var12 = new pe5("STRUCTURED_APPEND_SEQUENCE", 11);
        d = pe5Var12;
        pe5 pe5Var13 = new pe5("STRUCTURED_APPEND_PARITY", 12);
        e = pe5Var13;
        pe5 pe5Var14 = new pe5("SYMBOLOGY_IDENTIFIER", 13);
        f = pe5Var14;
        h = new pe5[]{pe5Var, pe5Var2, pe5Var3, pe5Var4, pe5Var5, pe5Var6, pe5Var7, pe5Var8, pe5Var9, pe5Var10, pe5Var11, pe5Var12, pe5Var13, pe5Var14};
    }

    public static pe5 valueOf(String str) {
        return (pe5) Enum.valueOf(pe5.class, str);
    }

    public static pe5[] values() {
        return (pe5[]) h.clone();
    }
}
