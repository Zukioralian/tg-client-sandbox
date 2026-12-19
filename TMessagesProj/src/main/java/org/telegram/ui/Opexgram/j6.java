package org.telegram.ui.Opexgram;

public final class j6 extends h6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ f6 c;
    public final /* synthetic */ m6 d;

    public /* synthetic */ j6(m6 m6Var, String str, f6 f6Var, byte b) {
        this.a = b;
        this.d = m6Var;
        this.b = str;
        this.c = f6Var;
    }

    @Override // h6
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.b;
        m6 m6Var = this.d;
        f6 f6Var = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) m6Var.c.get(str);
                if (num == null) {
                    h12.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", f6Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                m6Var.e.add(str);
                try {
                    m6Var.b(num.intValue(), f6Var, obj);
                    return;
                } catch (Exception e) {
                    m6Var.e.remove(str);
                    throw e;
                }
            default:
                Integer num2 = (Integer) m6Var.c.get(str);
                if (num2 == null) {
                    h12.k("Attempting to launch an unregistered ActivityResultLauncher with contract ", f6Var, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                m6Var.e.add(str);
                try {
                    m6Var.b(num2.intValue(), f6Var, obj);
                    return;
                } catch (Exception e2) {
                    m6Var.e.remove(str);
                    throw e2;
                }
        }
    }
}
