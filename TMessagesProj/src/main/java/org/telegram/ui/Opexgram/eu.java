package org.telegram.ui.Opexgram;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */

public final class eu {
    public static final eu a;
    public static final eu b;
    public static final eu c;
    public static final eu d;
    public static final /* synthetic */ eu[] e;

    static {
        eu euVar = new eu("AZTEC", 0);
        a = euVar;
        eu euVar2 = new eu("CODABAR", 1);
        eu euVar3 = new eu("CODE_39", 2);
        eu euVar4 = new eu("CODE_93", 3);
        eu euVar5 = new eu("CODE_128", 4);
        b = euVar5;
        eu euVar6 = new eu("DATA_MATRIX", 5);
        eu euVar7 = new eu("EAN_8", 6);
        eu euVar8 = new eu("EAN_13", 7);
        eu euVar9 = new eu("ITF", 8);
        eu euVar10 = new eu("MAXICODE", 9);
        eu euVar11 = new eu("PDF_417", 10);
        c = euVar11;
        eu euVar12 = new eu("QR_CODE", 11);
        d = euVar12;
        e = new eu[]{euVar, euVar2, euVar3, euVar4, euVar5, euVar6, euVar7, euVar8, euVar9, euVar10, euVar11, euVar12, new eu("RSS_14", 12), new eu("RSS_EXPANDED", 13), new eu("UPC_A", 14), new eu("UPC_E", 15), new eu("UPC_EAN_EXTENSION", 16)};
    }

    public static eu valueOf(String str) {
        return (eu) Enum.valueOf(eu.class, str);
    }

    public static eu[] values() {
        return (eu[]) e.clone();
    }
}
