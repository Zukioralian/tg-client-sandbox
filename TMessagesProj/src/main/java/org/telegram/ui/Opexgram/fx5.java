package org.telegram.ui.Opexgram;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class fx5 implements fo {
    public float b;
    public float c;
    public ao d;
    public ao e;
    public ao f;
    public ao g;
    public boolean h;
    public ex5 i;
    public ByteBuffer j;
    public ByteBuffer k;
    public long l;
    public long m;
    public boolean n;

    @Override // fo
    public final ByteBuffer a() {
        ex5 ex5Var = this.i;
        if (ex5Var != null) {
            cx5 cx5Var = ex5Var.i;
            int i = ex5Var.b;
            wy8.p(ex5Var.k >= 0);
            int o = cx5Var.o() * ex5Var.k * i;
            if (o > 0) {
                if (this.j.capacity() < o) {
                    this.j = ByteBuffer.allocateDirect(o).order(ByteOrder.nativeOrder());
                } else {
                    this.j.clear();
                }
                ByteBuffer byteBuffer = this.j;
                wy8.p(ex5Var.k >= 0);
                int min = Math.min(byteBuffer.remaining() / (cx5Var.o() * i), ex5Var.k);
                cx5Var.b(min, byteBuffer);
                ex5Var.k -= min;
                System.arraycopy(cx5Var.i(), min * i, cx5Var.i(), 0, ex5Var.k * i);
                this.j.flip();
                this.m += o;
                this.k = this.j;
            }
        }
        ByteBuffer byteBuffer2 = this.k;
        this.k = fo.a;
        return byteBuffer2;
    }

    @Override // fo
    public final void b(co coVar) {
        if (isActive()) {
            ao aoVar = this.d;
            this.f = aoVar;
            ao aoVar2 = this.e;
            this.g = aoVar2;
            if (this.h) {
                this.i = new ex5(aoVar.a, aoVar.b, this.b, this.c, aoVar2.a, aoVar.c == 4);
            } else {
                ex5 ex5Var = this.i;
                if (ex5Var != null) {
                    ex5Var.j = 0;
                    ex5Var.k = 0;
                    ex5Var.l = 0;
                    ex5Var.m = 0;
                    ex5Var.n = 0;
                    ex5Var.o = 0;
                    ex5Var.p = 0;
                    ex5Var.q = 0.0d;
                    ex5Var.i.flush();
                }
            }
        }
        this.k = fo.a;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }

    @Override // fo
    public final void c(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            ex5 ex5Var = this.i;
            ex5Var.getClass();
            this.l += byteBuffer.remaining();
            int remaining = byteBuffer.remaining();
            int i = ex5Var.b;
            cx5 cx5Var = ex5Var.i;
            int o = remaining / (cx5Var.o() * i);
            cx5Var.p(o);
            cx5Var.a(remaining, byteBuffer);
            ex5Var.j += o;
            ex5Var.b();
        }
    }

    @Override // fo
    public final ao d(ao aoVar) throws eo {
        int i = aoVar.c;
        if (i != 2 && i != 4) {
            throw new eo(aoVar);
        }
        int i2 = aoVar.a;
        this.d = aoVar;
        ao aoVar2 = new ao(i2, aoVar.b, i);
        this.e = aoVar2;
        this.h = true;
        return aoVar2;
    }

    @Override // fo
    public final void e() {
        ex5 ex5Var = this.i;
        if (ex5Var != null) {
            int i = ex5Var.j;
            float f = ex5Var.c;
            float f2 = ex5Var.d;
            double d = f / f2;
            int i2 = ex5Var.k + ((int) (((((((i - ex5Var.o) / d) + ex5Var.o) + ex5Var.q) + ex5Var.l) / (ex5Var.e * f2)) + 0.5d));
            ex5Var.q = 0.0d;
            cx5 cx5Var = ex5Var.i;
            int i3 = ex5Var.h << 1;
            cx5Var.p(i + i3);
            cx5Var.d(i * ex5Var.b, i3);
            ex5Var.j += i3;
            ex5Var.b();
            if (ex5Var.k > i2) {
                ex5Var.k = Math.max(i2, 0);
            }
            ex5Var.j = 0;
            ex5Var.o = 0;
            ex5Var.l = 0;
        }
        this.n = true;
    }

    @Override // fo
    public final long f(long j) {
        if (this.m < 1024) {
            return (long) (j / this.b);
        }
        long j2 = this.l;
        ex5 ex5Var = this.i;
        ex5Var.getClass();
        long o = j2 - ((long) (ex5Var.i.o() * (ex5Var.j * ex5Var.b)));
        int i = this.g.a;
        int i2 = this.f.a;
        long j3 = this.m;
        return i == i2 ? et6.b0(j, j3, o, RoundingMode.DOWN) : et6.b0(j, j3 * i2, o * i, RoundingMode.DOWN);
    }

    @Override // fo
    public final boolean isActive() {
        if (this.e.a != -1) {
            return Math.abs(this.b - 1.0f) >= 1.0E-4f || Math.abs(this.c - 1.0f) >= 1.0E-4f || this.e.a != this.d.a;
        }
        return false;
    }

    @Override // fo
    public final boolean isEnded() {
        if (this.n) {
            ex5 ex5Var = this.i;
            if (ex5Var != null) {
                wy8.p(ex5Var.k >= 0);
                if (ex5Var.i.o() * ex5Var.k * ex5Var.b == 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // fo
    public final void reset() {
        this.b = 1.0f;
        this.c = 1.0f;
        ao aoVar = ao.e;
        this.d = aoVar;
        this.e = aoVar;
        this.f = aoVar;
        this.g = aoVar;
        ByteBuffer byteBuffer = fo.a;
        this.j = byteBuffer;
        this.k = byteBuffer;
        this.h = false;
        this.i = null;
        this.l = 0L;
        this.m = 0L;
        this.n = false;
    }
}
