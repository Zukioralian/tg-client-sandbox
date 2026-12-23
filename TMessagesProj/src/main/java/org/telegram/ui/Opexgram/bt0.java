package org.telegram.ui.Opexgram;

public abstract class bt0 implements qy2 {
    public final long a = my2.h.getAndIncrement();
    public final y81 b;
    public final byte c;
    public final t02 d;
    public final int e;
    public final Object f;
    public final long h;
    public final long l;
    public final y56 n;

    /* JADX WARN: Multi-variable type inference failed */
    public bt0(s81 s81Var, y81 y81Var, int i, t02 t02Var, int i2, Object obj, long j, long j2, String str) {
        this.n = new y56(s81Var);
        this.b = y81Var;
        this.c = (byte) i;
        this.d = t02Var;
        this.e = i2;
        this.f = obj;
        this.h = j;
        this.l = j2;
    }
}
