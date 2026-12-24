package org.telegram.ui.Opexgram;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes.dex */
public final class ro9 {
    public static final ro9 b;
    public static final ro9 c;
    public static final ro9[] d;
    public static final /* synthetic */ ro9[] e;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    ro9 EF0;

    static {
        np9 np9Var = np9.DOUBLE;
        ro9 ro9Var = new ro9("DOUBLE", 0, 0, 1, np9Var);
        np9 np9Var2 = np9.FLOAT;
        ro9 ro9Var2 = new ro9("FLOAT", 1, 1, 1, np9Var2);
        np9 np9Var3 = np9.LONG;
        ro9 ro9Var3 = new ro9("INT64", 2, 2, 1, np9Var3);
        ro9 ro9Var4 = new ro9("UINT64", 3, 3, 1, np9Var3);
        np9 np9Var4 = np9.INT;
        ro9 ro9Var5 = new ro9("INT32", 4, 4, 1, np9Var4);
        ro9 ro9Var6 = new ro9("FIXED64", 5, 5, 1, np9Var3);
        ro9 ro9Var7 = new ro9("FIXED32", 6, 6, 1, np9Var4);
        np9 np9Var5 = np9.BOOLEAN;
        ro9 ro9Var8 = new ro9("BOOL", 7, 7, 1, np9Var5);
        np9 np9Var6 = np9.STRING;
        ro9 ro9Var9 = new ro9("STRING", 8, 8, 1, np9Var6);
        np9 np9Var7 = np9.MESSAGE;
        ro9 ro9Var10 = new ro9("MESSAGE", 9, 9, 1, np9Var7);
        np9 np9Var8 = np9.BYTE_STRING;
        ro9 ro9Var11 = new ro9("BYTES", 10, 10, 1, np9Var8);
        ro9 ro9Var12 = new ro9("UINT32", 11, 11, 1, np9Var4);
        np9 np9Var9 = np9.ENUM;
        ro9 ro9Var13 = new ro9("ENUM", 12, 12, 1, np9Var9);
        ro9 ro9Var14 = new ro9("SFIXED32", 13, 13, 1, np9Var4);
        ro9 ro9Var15 = new ro9("SFIXED64", 14, 14, 1, np9Var3);
        ro9 ro9Var16 = new ro9("SINT32", 15, 15, 1, np9Var4);
        ro9 ro9Var17 = new ro9("SINT64", 16, 16, 1, np9Var3);
        ro9 ro9Var18 = new ro9("GROUP", 17, 17, 1, np9Var7);
        ro9 ro9Var19 = new ro9("DOUBLE_LIST", 18, 18, 2, np9Var);
        ro9 ro9Var20 = new ro9("FLOAT_LIST", 19, 19, 2, np9Var2);
        ro9 ro9Var21 = new ro9("INT64_LIST", 20, 20, 2, np9Var3);
        ro9 ro9Var22 = new ro9("UINT64_LIST", 21, 21, 2, np9Var3);
        ro9 ro9Var23 = new ro9("INT32_LIST", 22, 22, 2, np9Var4);
        ro9 ro9Var24 = new ro9("FIXED64_LIST", 23, 23, 2, np9Var3);
        ro9 ro9Var25 = new ro9("FIXED32_LIST", 24, 24, 2, np9Var4);
        ro9 ro9Var26 = new ro9("BOOL_LIST", 25, 25, 2, np9Var5);
        ro9 ro9Var27 = new ro9("STRING_LIST", 26, 26, 2, np9Var6);
        ro9 ro9Var28 = new ro9("MESSAGE_LIST", 27, 27, 2, np9Var7);
        ro9 ro9Var29 = new ro9("BYTES_LIST", 28, 28, 2, np9Var8);
        ro9 ro9Var30 = new ro9("UINT32_LIST", 29, 29, 2, np9Var4);
        ro9 ro9Var31 = new ro9("ENUM_LIST", 30, 30, 2, np9Var9);
        ro9 ro9Var32 = new ro9("SFIXED32_LIST", 31, 31, 2, np9Var4);
        ro9 ro9Var33 = new ro9("SFIXED64_LIST", 32, 32, 2, np9Var3);
        ro9 ro9Var34 = new ro9("SINT32_LIST", 33, 33, 2, np9Var4);
        ro9 ro9Var35 = new ro9("SINT64_LIST", 34, 34, 2, np9Var3);
        ro9 ro9Var36 = new ro9("DOUBLE_LIST_PACKED", 35, 35, 3, np9Var);
        b = ro9Var36;
        ro9 ro9Var37 = new ro9("FLOAT_LIST_PACKED", 36, 36, 3, np9Var2);
        ro9 ro9Var38 = new ro9("INT64_LIST_PACKED", 37, 37, 3, np9Var3);
        ro9 ro9Var39 = new ro9("UINT64_LIST_PACKED", 38, 38, 3, np9Var3);
        ro9 ro9Var40 = new ro9("INT32_LIST_PACKED", 39, 39, 3, np9Var4);
        ro9 ro9Var41 = new ro9("FIXED64_LIST_PACKED", 40, 40, 3, np9Var3);
        ro9 ro9Var42 = new ro9("FIXED32_LIST_PACKED", 41, 41, 3, np9Var4);
        ro9 ro9Var43 = new ro9("BOOL_LIST_PACKED", 42, 42, 3, np9Var5);
        ro9 ro9Var44 = new ro9("UINT32_LIST_PACKED", 43, 43, 3, np9Var4);
        ro9 ro9Var45 = new ro9("ENUM_LIST_PACKED", 44, 44, 3, np9Var9);
        ro9 ro9Var46 = new ro9("SFIXED32_LIST_PACKED", 45, 45, 3, np9Var4);
        ro9 ro9Var47 = new ro9("SFIXED64_LIST_PACKED", 46, 46, 3, np9Var3);
        ro9 ro9Var48 = new ro9("SINT32_LIST_PACKED", 47, 47, 3, np9Var4);
        ro9 ro9Var49 = new ro9("SINT64_LIST_PACKED", 48, 48, 3, np9Var3);
        c = ro9Var49;
        e = new ro9[]{ro9Var, ro9Var2, ro9Var3, ro9Var4, ro9Var5, ro9Var6, ro9Var7, ro9Var8, ro9Var9, ro9Var10, ro9Var11, ro9Var12, ro9Var13, ro9Var14, ro9Var15, ro9Var16, ro9Var17, ro9Var18, ro9Var19, ro9Var20, ro9Var21, ro9Var22, ro9Var23, ro9Var24, ro9Var25, ro9Var26, ro9Var27, ro9Var28, ro9Var29, ro9Var30, ro9Var31, ro9Var32, ro9Var33, ro9Var34, ro9Var35, ro9Var36, ro9Var37, ro9Var38, ro9Var39, ro9Var40, ro9Var41, ro9Var42, ro9Var43, ro9Var44, ro9Var45, ro9Var46, ro9Var47, ro9Var48, ro9Var49, new ro9("GROUP_LIST", 49, 49, 2, np9Var7), new ro9("MAP", 50, 50, 4, np9.VOID)};
        ro9[] values = values();
        d = new ro9[values.length];
        for (ro9 ro9Var50 : values) {
            d[ro9Var50.a] = ro9Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ro9(String str, int i, int i2, int i3, np9 np9Var) {
        this.a = i2;
        int i4 = i3 - 1;
        if (i4 == 1) {
            Class cls = np9Var.a;
        } else if (i4 == 3) {
            Class cls2 = np9Var.a;
        }
        if (i3 == 1) {
            np9 np9Var2 = np9.VOID;
            np9Var.ordinal();
        }
    }

    public static ro9[] values() {
        return (ro9[]) e.clone();
    }
}
