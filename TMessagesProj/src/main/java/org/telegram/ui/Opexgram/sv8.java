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

public final class sv8 {
    public static final sv8 b;
    public static final sv8 c;
    public static final sv8[] d;
    public static final /* synthetic */ sv8[] e;
    public final byte a;

    /* JADX INFO: Fake field, exist only in values array */
    sv8 EF0;

    static {
        kz8 kz8Var = kz8.DOUBLE;
        sv8 sv8Var = new sv8("DOUBLE", 0, 0, 1, kz8Var);
        kz8 kz8Var2 = kz8.FLOAT;
        sv8 sv8Var2 = new sv8("FLOAT", 1, 1, 1, kz8Var2);
        kz8 kz8Var3 = kz8.LONG;
        sv8 sv8Var3 = new sv8("INT64", 2, 2, 1, kz8Var3);
        sv8 sv8Var4 = new sv8("UINT64", 3, 3, 1, kz8Var3);
        kz8 kz8Var4 = kz8.INT;
        sv8 sv8Var5 = new sv8("INT32", 4, 4, 1, kz8Var4);
        sv8 sv8Var6 = new sv8("FIXED64", 5, 5, 1, kz8Var3);
        sv8 sv8Var7 = new sv8("FIXED32", 6, 6, 1, kz8Var4);
        kz8 kz8Var5 = kz8.BOOLEAN;
        sv8 sv8Var8 = new sv8("BOOL", 7, 7, 1, kz8Var5);
        kz8 kz8Var6 = kz8.STRING;
        sv8 sv8Var9 = new sv8("STRING", 8, 8, 1, kz8Var6);
        kz8 kz8Var7 = kz8.MESSAGE;
        sv8 sv8Var10 = new sv8("MESSAGE", 9, 9, 1, kz8Var7);
        kz8 kz8Var8 = kz8.BYTE_STRING;
        sv8 sv8Var11 = new sv8("BYTES", 10, 10, 1, kz8Var8);
        sv8 sv8Var12 = new sv8("UINT32", 11, 11, 1, kz8Var4);
        kz8 kz8Var9 = kz8.ENUM;
        sv8 sv8Var13 = new sv8("ENUM", 12, 12, 1, kz8Var9);
        sv8 sv8Var14 = new sv8("SFIXED32", 13, 13, 1, kz8Var4);
        sv8 sv8Var15 = new sv8("SFIXED64", 14, 14, 1, kz8Var3);
        sv8 sv8Var16 = new sv8("SINT32", 15, 15, 1, kz8Var4);
        sv8 sv8Var17 = new sv8("SINT64", 16, 16, 1, kz8Var3);
        sv8 sv8Var18 = new sv8("GROUP", 17, 17, 1, kz8Var7);
        sv8 sv8Var19 = new sv8("DOUBLE_LIST", 18, 18, 2, kz8Var);
        sv8 sv8Var20 = new sv8("FLOAT_LIST", 19, 19, 2, kz8Var2);
        sv8 sv8Var21 = new sv8("INT64_LIST", 20, 20, 2, kz8Var3);
        sv8 sv8Var22 = new sv8("UINT64_LIST", 21, 21, 2, kz8Var3);
        sv8 sv8Var23 = new sv8("INT32_LIST", 22, 22, 2, kz8Var4);
        sv8 sv8Var24 = new sv8("FIXED64_LIST", 23, 23, 2, kz8Var3);
        sv8 sv8Var25 = new sv8("FIXED32_LIST", 24, 24, 2, kz8Var4);
        sv8 sv8Var26 = new sv8("BOOL_LIST", 25, 25, 2, kz8Var5);
        sv8 sv8Var27 = new sv8("STRING_LIST", 26, 26, 2, kz8Var6);
        sv8 sv8Var28 = new sv8("MESSAGE_LIST", 27, 27, 2, kz8Var7);
        sv8 sv8Var29 = new sv8("BYTES_LIST", 28, 28, 2, kz8Var8);
        sv8 sv8Var30 = new sv8("UINT32_LIST", 29, 29, 2, kz8Var4);
        sv8 sv8Var31 = new sv8("ENUM_LIST", 30, 30, 2, kz8Var9);
        sv8 sv8Var32 = new sv8("SFIXED32_LIST", 31, 31, 2, kz8Var4);
        sv8 sv8Var33 = new sv8("SFIXED64_LIST", 32, 32, 2, kz8Var3);
        sv8 sv8Var34 = new sv8("SINT32_LIST", 33, 33, 2, kz8Var4);
        sv8 sv8Var35 = new sv8("SINT64_LIST", 34, 34, 2, kz8Var3);
        sv8 sv8Var36 = new sv8("DOUBLE_LIST_PACKED", 35, 35, 3, kz8Var);
        b = sv8Var36;
        sv8 sv8Var37 = new sv8("FLOAT_LIST_PACKED", 36, 36, 3, kz8Var2);
        sv8 sv8Var38 = new sv8("INT64_LIST_PACKED", 37, 37, 3, kz8Var3);
        sv8 sv8Var39 = new sv8("UINT64_LIST_PACKED", 38, 38, 3, kz8Var3);
        sv8 sv8Var40 = new sv8("INT32_LIST_PACKED", 39, 39, 3, kz8Var4);
        sv8 sv8Var41 = new sv8("FIXED64_LIST_PACKED", 40, 40, 3, kz8Var3);
        sv8 sv8Var42 = new sv8("FIXED32_LIST_PACKED", 41, 41, 3, kz8Var4);
        sv8 sv8Var43 = new sv8("BOOL_LIST_PACKED", 42, 42, 3, kz8Var5);
        sv8 sv8Var44 = new sv8("UINT32_LIST_PACKED", 43, 43, 3, kz8Var4);
        sv8 sv8Var45 = new sv8("ENUM_LIST_PACKED", 44, 44, 3, kz8Var9);
        sv8 sv8Var46 = new sv8("SFIXED32_LIST_PACKED", 45, 45, 3, kz8Var4);
        sv8 sv8Var47 = new sv8("SFIXED64_LIST_PACKED", 46, 46, 3, kz8Var3);
        sv8 sv8Var48 = new sv8("SINT32_LIST_PACKED", 47, 47, 3, kz8Var4);
        sv8 sv8Var49 = new sv8("SINT64_LIST_PACKED", 48, 48, 3, kz8Var3);
        c = sv8Var49;
        e = new sv8[]{sv8Var, sv8Var2, sv8Var3, sv8Var4, sv8Var5, sv8Var6, sv8Var7, sv8Var8, sv8Var9, sv8Var10, sv8Var11, sv8Var12, sv8Var13, sv8Var14, sv8Var15, sv8Var16, sv8Var17, sv8Var18, sv8Var19, sv8Var20, sv8Var21, sv8Var22, sv8Var23, sv8Var24, sv8Var25, sv8Var26, sv8Var27, sv8Var28, sv8Var29, sv8Var30, sv8Var31, sv8Var32, sv8Var33, sv8Var34, sv8Var35, sv8Var36, sv8Var37, sv8Var38, sv8Var39, sv8Var40, sv8Var41, sv8Var42, sv8Var43, sv8Var44, sv8Var45, sv8Var46, sv8Var47, sv8Var48, sv8Var49, new sv8("GROUP_LIST", 49, 49, 2, kz8Var7), new sv8("MAP", 50, 50, 4, kz8.VOID)};
        sv8[] values = values();
        d = new sv8[values.length];
        for (sv8 sv8Var50 : values) {
            d[sv8Var50.a] = sv8Var50;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sv8(String str, int i, int i2, int i3, kz8 kz8Var) {
        this.a = (byte) i2;
        int i4 = cw8.a[yz4.E(i3)];
        if (i4 == 1) {
            Class cls = kz8Var.a;
        } else if (i4 == 2) {
            Class cls2 = kz8Var.a;
        }
        if (i3 == 1) {
            int i5 = cw8.b[kz8Var.ordinal()];
        }
    }

    public static sv8[] values() {
        return (sv8[]) e.clone();
    }
}
