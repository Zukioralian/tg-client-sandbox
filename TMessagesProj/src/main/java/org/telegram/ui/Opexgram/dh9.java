package org.telegram.ui.Opexgram;

public final class dh9 {
    public Object a;
    public ho9 b;
    public gq9 c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        ho9 ho9Var = this.b;
        if (ho9Var != null) {
            qm9 qm9Var = ho9Var.b;
            qm9Var.getClass();
            if (obj == null) {
                obj = ue9.h;
            }
            if (ue9.f.d(qm9Var, null, obj)) {
                ue9.d(qm9Var);
                this.a = null;
                this.b = null;
                this.c = null;
            }
        }
    }

    public final void finalize() {
        gq9 gq9Var;
        ho9 ho9Var = this.b;
        if (ho9Var != null) {
            qm9 qm9Var = ho9Var.b;
            if (!qm9Var.isDone()) {
                if (ue9.f.d(qm9Var, null, new tf8(new f1("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.a)), (byte) 4)))) {
                    ue9.d(qm9Var);
                }
            }
        }
        if (this.d || (gq9Var = this.c) == null) {
            return;
        }
        gq9Var.i(null);
    }
}
