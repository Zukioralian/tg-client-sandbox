package org.telegram.ui.Opexgram;

public final class w79 implements l44 {
    public static final w79 a = new w79();
    public static final zt1 b = new zt1("isForegroundConfidenceMaskEnabled", yz4.o(s47.k(ur7.class, new op7(1))));
    public static final zt1 c = new zt1("isForegroundBitmapEnabled", yz4.o(s47.k(ur7.class, new op7(2))));
    public static final zt1 d = new zt1("isMultipleSubjectsEnabled", yz4.o(s47.k(ur7.class, new op7(3))));
    public static final zt1 e = new zt1("isSubjectConfidenceMaskEnabled", yz4.o(s47.k(ur7.class, new op7(4))));
    public static final zt1 f = new zt1("isSubjectBitmapEnabled", yz4.o(s47.k(ur7.class, new op7(5))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        km9 km9Var = (km9) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, km9Var.a);
        m44Var.a(c, km9Var.b);
        m44Var.a(d, km9Var.c);
        m44Var.a(e, km9Var.d);
        m44Var.a(f, km9Var.e);
    }
}
