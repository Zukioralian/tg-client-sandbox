package org.telegram.ui.Opexgram;

public final class j45 implements tk3 {
    public final q81 a;
    public final gs4 b;
    public final di c;
    public final kf9 d;
    public final int e;

    public j45(q81 q81Var, cc1 cc1Var) {
        gs4 gs4Var = new gs4(cc1Var, (byte) 17);
        di diVar = new di((byte) 16);
        kf9 kf9Var = new kf9((byte) 16);
        this.a = q81Var;
        this.b = gs4Var;
        this.c = diVar;
        this.d = kf9Var;
        this.e = 1048576;
    }

    @Override // tk3
    public final tk3 a() {
        return this;
    }

    @Override // tk3
    public final tk3 b() {
        return this;
    }

    @Override // tk3
    public final tk3 c(do9 do9Var) {
        return this;
    }

    @Override // tk3
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final k45 d(zd3 zd3Var) {
        zd3Var.b.getClass();
        return new k45(zd3Var, this.a, this.b, this.c.x(zd3Var), this.d, this.e, null);
    }
}
