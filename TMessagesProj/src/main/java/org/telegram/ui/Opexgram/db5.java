package org.telegram.ui.Opexgram;

public final class db5 {
    public pb5 a;
    public pb5 b;
    public kx2 c;
    public nt1[] d;
    public boolean e;
    public short f;

    public final pr1 a() {
        boolean z = false;
        vy8.a("Must set register function", this.a != null);
        vy8.a("Must set unregister function", this.b != null);
        vy8.a("Must set holder", this.c != null);
        ix2 ix2Var = this.c.b;
        vy8.i(ix2Var, "Key must not be null");
        return new pr1((Object) new ub7(this, this.c, this.d, this.e, this.f), (Object) new by5(this, ix2Var, z, (byte) 9), (byte) 25);
    }
}
