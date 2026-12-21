package org.telegram.ui.Opexgram;

public final class e88 implements l44 {
    public static final e88 a = new e88();
    public static final zt1 b = new zt1("inferenceCommonLogEvent", yz4.o(s47.j(yh7.class, new qg7(1))));
    public static final zt1 c = new zt1("options", yz4.o(s47.j(yh7.class, new qg7(2))));
    public static final zt1 d = new zt1("identifyLanguageResult", yz4.o(s47.j(yh7.class, new qg7(3))));
    public static final zt1 e = new zt1("identifyPossibleLanguagesResult", yz4.o(s47.j(yh7.class, new qg7(4))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        by8 by8Var = (by8) obj;
        m44 m44Var = (m44) obj2;
        m44Var.a(b, by8Var.a);
        m44Var.a(c, by8Var.b);
        m44Var.a(d, by8Var.c);
        m44Var.a(e, null);
    }
}
