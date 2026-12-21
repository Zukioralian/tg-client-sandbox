package org.telegram.ui.Opexgram;

public final class q49 implements l44 {
    public static final q49 a = new q49();
    public static final zt1 b = new zt1("inferenceCommonLogEvent", yz4.o(s47.k(ur7.class, new op7(1))));
    public static final zt1 c = new zt1("imageInfo", yz4.o(s47.k(ur7.class, new op7(2))));
    public static final zt1 d = new zt1("subjectSegmenterOptions", yz4.o(s47.k(ur7.class, new op7(3))));
    public static final zt1 e = new zt1("subjectInfos", yz4.o(s47.k(ur7.class, new op7(4))));
    public static final zt1 f = new zt1("qualityScores", yz4.o(s47.k(ur7.class, new op7(5))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        fl9 fl9Var = (fl9) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, fl9Var.a);
        m44Var.a(c, fl9Var.b);
        m44Var.a(d, fl9Var.c);
        m44Var.a(e, fl9Var.d);
        m44Var.a(f, fl9Var.e);
    }
}
