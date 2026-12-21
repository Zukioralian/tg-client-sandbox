package org.telegram.ui.Opexgram;

public final class u53 implements sn3 {
    public sn3[] a;

    @Override // sn3
    public final i85 a(Class cls) {
        for (sn3 sn3Var : this.a) {
            if (sn3Var.b(cls)) {
                return sn3Var.a(cls);
            }
        }
        c37.b("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // sn3
    public final boolean b(Class cls) {
        for (sn3 sn3Var : this.a) {
            if (sn3Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
