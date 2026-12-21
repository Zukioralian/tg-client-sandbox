package org.telegram.ui.Opexgram;

public final class t38 implements l44 {
    public static final t38 a = new t38();
    public static final zt1 b = new zt1("identifyLanguageConfidenceThreshold", yz4.o(s47.j(yh7.class, new qg7(1))));
    public static final zt1 c = new zt1("identifyAllLanguagesConfidenceThreshold", yz4.o(s47.j(yh7.class, new qg7(2))));
    public static final zt1 d = new zt1("confidenceThreshold", yz4.o(s47.j(yh7.class, new qg7(3))));

    @Override // jp1
    public final void a(Object obj, Object obj2) {
        m44 m44Var = (m44) obj2;
        m44Var.a(b, null);
        m44Var.a(c, null);
        m44Var.a(d, ((hq8) obj).a);
    }
}
