package org.telegram.ui.Opexgram;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class ws0 implements t71, qy3, ys1, zs1, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public ws0(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.c = Collections.synchronizedList(new ArrayList());
                break;
            default:
                this.b = 0L;
                break;
        }
    }

    @Override // t71
    public final boolean D() {
        return true;
    }

    @Override // t71
    public final long E() {
        return 0L;
    }

    @Override // t71
    public final long H(long j) {
        return ((ct0) this.c).a;
    }

    @Override // t71
    public final long I(long j, long j2) {
        return ((ct0) this.c).a;
    }

    @Override // ys1
    public final void a(int i, int i2, byte[] bArr) {
        try {
        ((ys1) this.c).a(i, i2, bArr);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // t71
    public final long b(long j) {
        return ((ct0) this.c).e[(int) j] - this.b;
    }

    @Override // ys1
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        try {
        return ((ys1) this.c).c(bArr, 0, i2, z);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // ys1
    public final int d(int i, int i2, byte[] bArr) {
        try {
        return ((ys1) this.c).d(i, i2, bArr);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // ys1
    public final boolean e(int i, boolean z) {
        try {
        return ((ys1) this.c).e(i, true);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // zs1
    public final void endTracks() {
        ((zs1) this.c).endTracks();
    }

    @Override // ys1
    public final boolean f(byte[] bArr, int i, int i2, boolean z) {
        try {
        return ((ys1) this.c).f(bArr, i, i2, z);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // ys1
    public final long g() {
        return ((ys1) this.c).g() - this.b;
    }

    @Override // ys1
    public final long getLength() {
        return ((ys1) this.c).getLength() - this.b;
    }

    @Override // ys1
    public final long getPosition() {
        return ((ys1) this.c).getPosition() - this.b;
    }

    @Override // ys1
    public final void h(int i) {
        try {
        ((ys1) this.c).h(i);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // t71
    public final long i(long j, long j2) {
        return ((ct0) this.c).d[(int) j];
    }

    @Override // ys1
    public final void j() {
        ((ys1) this.c).j();
    }

    @Override // ys1
    public final void k(int i) {
        try {
        ((ys1) this.c).k(i);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // ys1
    public final boolean l(int i, boolean z) {
        try {
        return ((ys1) this.c).l(i, true);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void m(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        ws0 ws0Var = (ws0) this.c;
        if (ws0Var != null) {
            ws0Var.m(i - 64);
        }
    }

    @Override // t71
    public final long n(long j, long j2) {
        return 0L;
    }

    @Override // t71
    public final long o(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 6:
                int statusCode = exc instanceof we ? ((we) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((sb5) ((pw3) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((jj7) it.next()).b(j, statusCode, null);
                }
                break;
            case 7:
                ((t79) this.c).b.set(this.b);
                break;
            case 8:
                ((t79) this.c).b.set(this.b);
                break;
            default:
                ((t79) this.c).b.set(this.b);
                break;
        }
    }

    @Override // t71
    public final c85 p(long j) {
        ct0 ct0Var = (ct0) this.c;
        int i = (int) j;
        return new c85(null, ct0Var.c[i], ct0Var.b[i]);
    }

    public final int q(int i) {
        ws0 ws0Var = (ws0) this.c;
        if (ws0Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + ws0Var.q(i - 64);
    }

    public final void r() {
        if (((ws0) this.c) == null) {
            this.c = new ws0((byte) 0);
        }
    }

    @Override // j81
    public final int read(byte[] bArr, int i, int i2) {
        try {
        return ((ys1) this.c).read(bArr, i, i2);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // ys1
    public final void readFully(byte[] bArr, int i, int i2) {
        try {
        ((ys1) this.c).readFully(bArr, i, i2);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void s(ry3 ry3Var) {
        this.b++;
        Thread thread = new Thread(ry3Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(ry3Var);
        thread.start();
    }

    @Override // zs1
    public final void seekMap(lm5 lm5Var) {
        ((zs1) this.c).seekMap(new e56(this, lm5Var, lm5Var));
    }

    @Override // ys1
    public final int skip(int i) {
        try {
        return ((ys1) this.c).skip(i);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final boolean t(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        r();
        return ((ws0) this.c).t(i - 64);
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((ws0) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((ws0) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override // zs1
    public final fm6 track(int i, int i2) {
        return ((zs1) this.c).track(i, i2);
    }

    public final void u(int i, boolean z) {
        if (i >= 64) {
            r();
            ((ws0) this.c).u(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            y(i);
        } else {
            m(i);
        }
        if (z2 || ((ws0) this.c) != null) {
            r();
            ((ws0) this.c).u(0, z2);
        }
    }

    public final boolean v(int i) {
        if (i >= 64) {
            r();
            return ((ws0) this.c).v(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        ws0 ws0Var = (ws0) this.c;
        if (ws0Var != null) {
            if (ws0Var.t(0)) {
                y(63);
            }
            ((ws0) this.c).v(0);
        }
        return z;
    }

    public final void w() {
        this.b = 0L;
        ws0 ws0Var = (ws0) this.c;
        if (ws0Var != null) {
            ws0Var.w();
        }
    }

    @Override // t71
    public final long x(long j, long j2) {
        ct0 ct0Var = (ct0) this.c;
        return et6.f(ct0Var.e, j + this.b, true);
    }

    public final void y(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            r();
            ((ws0) this.c).y(i - 64);
        }
    }

    public /* synthetic */ ws0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public ws0(ys1 ys1Var, long j) {
        this.a = (byte) 4;
        this.c = ys1Var;
        wy8.g(ys1Var.getPosition() >= j);
        this.b = j;
    }

    public /* synthetic */ ws0(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
