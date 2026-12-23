package org.telegram.ui.Opexgram;

public class gg implements qw {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public gg(int i, String str, byte[] bArr) {
        this.a = (byte) 7;
        this.b = i;
        this.c = bArr;
        this.d = str;
    }
    public gg(int i, qg6 qg6Var) {
        this.a = (byte) 10;
        this.b = i;
        this.c = qg6Var;
        this.d = new sr4();
    }


    @Override
    public pw a(ys1 ys1Var, long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void n() {
        throw new UnsupportedOperationException();
    }

    public final void g(int i, t02 t02Var, int i2, Object obj, long j) {
        de3 de3Var = new de3(1, i, t02Var, i2, obj, et6.i0(j), -9223372036854775807L);
        f(new os2(this, de3Var, (byte) 25));
    }

    public final void l(my2 my2Var, int i, int i2, t02 t02Var, int i3, Object obj, long j, long j2) {
        de3 de3Var = new de3(i, i2, t02Var, i3, obj, et6.i0(j), et6.i0(j2));
        f(new xk3(this, my2Var, de3Var, (byte) 1));
    }

    public final void o(my2 my2Var, int i, int i2, t02 t02Var, int i3, Object obj, long j, long j2) {
        de3 de3Var = new de3(i, i2, t02Var, i3, obj, et6.i0(j), et6.i0(j2));
        f(new xk3(this, my2Var, de3Var, (byte) 0));
    }

    public final void p(my2 my2Var, int i, int i2, t02 t02Var, int i3, Object obj, long j, long j2, java.io.IOException exception, boolean z) {
        de3 de3Var = new de3(i, i2, t02Var, i3, obj, et6.i0(j), et6.i0(j2));
        f(new qa(this, my2Var, de3Var, exception, z));
    }

    public final void s(my2 my2Var, int i, int i2, t02 t02Var, int i3, Object obj, long j, long j2, int i4) {
        de3 de3Var = new de3(i, i2, t02Var, i3, obj, et6.i0(j), et6.i0(j2));
        f(new ez(this, my2Var, de3Var, i4, (byte) 3));
    }
}
