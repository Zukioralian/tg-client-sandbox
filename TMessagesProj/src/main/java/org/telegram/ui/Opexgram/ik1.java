package org.telegram.ui.Opexgram;

public final class ik1 extends v0 {
    public final /* synthetic */ byte a;
    public final zx b;

    public ik1(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new se6();
                break;
            default:
                this.b = new hk1();
                break;
        }
    }

    @Override // v0
    public final void a(CharSequence charSequence) {
        byte b = this.a;
    }

    @Override // v0
    public final boolean b(zx zxVar) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.b(zxVar);
        }
    }

    @Override // v0
    public final zx e() {
        byte b = this.a;
        zx zxVar = this.b;
        switch (b) {
            case 0:
                return (hk1) zxVar;
            default:
                return (se6) zxVar;
        }
    }

    @Override // v0
    public final boolean f() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.f();
        }
    }

    @Override // v0
    public final cv0 h(jk1 jk1Var) {
        switch (this.a) {
            case 0:
                return cv0.a(jk1Var.b);
            default:
                return null;
        }
    }

    private final void i(CharSequence charSequence) {
    }
}
