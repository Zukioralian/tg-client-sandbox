package org.telegram.ui.Opexgram;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */

public class w77 {
    public static final s77 c;
    public static final t77 d;
    public static final u77 e;
    public static final /* synthetic */ w77[] f;
    public final x77 a;
    public final byte b;

    /* JADX INFO: Fake field, exist only in values array */
    w77 EF0;

    /* JADX INFO: Fake field, exist only in values array */
    w77 EF1;

    /* JADX INFO: Fake field, exist only in values array */
    w77 EF2;

    static {
        w77 w77Var = new w77("DOUBLE", 0, x77.d, 1);
        w77 w77Var2 = new w77("FLOAT", 1, x77.c, 5);
        x77 x77Var = x77.b;
        w77 w77Var3 = new w77("INT64", 2, x77Var, 0);
        w77 w77Var4 = new w77("UINT64", 3, x77Var, 0);
        x77 x77Var2 = x77.a;
        w77 w77Var5 = new w77("INT32", 4, x77Var2, 0);
        w77 w77Var6 = new w77("FIXED64", 5, x77Var, 1);
        w77 w77Var7 = new w77("FIXED32", 6, x77Var2, 5);
        w77 w77Var8 = new w77("BOOL", 7, x77.e, 0);
        s77 s77Var = new s77("STRING", 8, x77.f, 2);
        c = s77Var;
        x77 x77Var3 = x77.n;
        t77 t77Var = new t77("GROUP", 9, x77Var3, 3);
        d = t77Var;
        u77 u77Var = new u77("MESSAGE", 10, x77Var3, 2);
        e = u77Var;
        f = new w77[]{w77Var, w77Var2, w77Var3, w77Var4, w77Var5, w77Var6, w77Var7, w77Var8, s77Var, t77Var, u77Var, new v77("BYTES", 11, x77.h, 2), new w77("UINT32", 12, x77Var2, 0), new w77("ENUM", 13, x77.l, 0), new w77("SFIXED32", 14, x77Var2, 5), new w77("SFIXED64", 15, x77Var, 1), new w77("SINT32", 16, x77Var2, 0), new w77("SINT64", 17, x77Var, 0)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public w77(String str, int i, x77 x77Var, int i2) {
        this.a = x77Var;
        this.b = i2;
    }

    public static w77 valueOf(String str) {
        return (w77) Enum.valueOf(w77.class, str);
    }

    public static w77[] values() {
        return (w77[]) f.clone();
    }
}
