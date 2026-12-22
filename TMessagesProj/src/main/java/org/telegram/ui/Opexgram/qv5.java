package org.telegram.ui.Opexgram;
import androidx.media3.decoder.SimpleDecoderOutputBuffer;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

public abstract class qv5 implements ga1 {
    public final pv5 a;
    public final la1[] e;
    public final na1[] f;
    public int g;
    public int h;
    public la1 i;
    public ja1 j;
    public boolean k;
    public boolean l;
    public int m;
    public Executor o;
    public ov5 p;
    public ov5 q;
    public final Object b = new Object();
    public long n = -9223372036854775807L;
    public final ArrayDeque c = new ArrayDeque();
    public final ArrayDeque d = new ArrayDeque();

    public qv5(la1[] la1VarArr, na1[] na1VarArr) {
        this.e = la1VarArr;
        this.g = la1VarArr.length;
        for (int i = 0; i < this.g; i++) {
            this.e[i] = f();
        }
        this.f = na1VarArr;
        this.h = na1VarArr.length;
        for (int i2 = 0; i2 < this.h; i2++) {
            this.f[i2] = g();
        }
        pv5 pv5Var = new pv5(this);
        this.a = pv5Var;
        pv5Var.start();
    }

    @Override // ga1
    public final void a(long j) {
        synchronized (this.b) {
            wy8.p(this.g == this.e.length || this.k);
            this.n = j;
        }
    }

    @Override // ga1
    public final Object d() {
        la1 la1Var;
        synchronized (this.b) {
            ja1 ja1Var = this.j;
            if (ja1Var != null) {
                throw ja1Var;
            }
            wy8.p(this.i == null);
            int i = this.g;
            if (i == 0) {
                la1Var = null;
            } else {
                la1[] la1VarArr = this.e;
                int i2 = i - 1;
                this.g = i2;
                la1Var = la1VarArr[i2];
            }
            this.i = la1Var;
        }
        return la1Var;
    }

    public la1 f() {
        return new la1(1, 0);
    }

    @Override // ga1
    public final void flush() {
        synchronized (this.b) {
            this.k = true;
            this.m = 0;
            la1 la1Var = this.i;
            if (la1Var != null) {
                n(la1Var, false);
                this.i = null;
            }
            while (!this.c.isEmpty()) {
                n((la1) this.c.removeFirst(), false);
            }
            while (!this.d.isEmpty()) {
                ((na1) this.d.removeFirst()).release();
            }
        }
    }

    public na1 g() {
        return new SimpleDecoderOutputBuffer(new rr1(this, (byte) 6));
    }

    public ja1 h(Throwable th) {
        return new si2("Unexpected decode error", th);
    }

    public abstract ja1 i(la1 la1Var, na1 na1Var, boolean z);

    public final boolean j() {
        ja1 h;
        synchronized (this.b) {
            while (!this.l) {
                if (!this.c.isEmpty() && this.h > 0) {
                    break;
                }
                this.b.wait();
            }
            if (this.l) {
                return false;
            }
            la1 la1Var = (la1) this.c.removeFirst();
            na1[] na1VarArr = this.f;
            int i = this.h - 1;
            this.h = i;
            na1 na1Var = na1VarArr[i];
            boolean z = this.k;
            this.k = false;
            if (la1Var.isEndOfStream()) {
                na1Var.addFlag(4);
            } else {
                na1Var.timeUs = la1Var.e;
                if (la1Var.isFirstSample()) {
                    na1Var.addFlag(134217728);
                }
                if (!l(la1Var.e)) {
                    na1Var.shouldBeSkipped = true;
                }
                try {
                    h = i(la1Var, na1Var, z);
                } catch (OutOfMemoryError e) {
                    h = h(e);
                } catch (RuntimeException e2) {
                    h = h(e2);
                }
                if (h != null) {
                    synchronized (this.b) {
                        this.j = h;
                    }
                    return false;
                }
            }
            synchronized (this.b) {
                if (this.k) {
                    na1Var.release();
                } else {
                    boolean z2 = na1Var.shouldBeSkipped;
                    int i2 = this.m;
                    if (z2) {
                        this.m = i2 + 1;
                        na1Var.release();
                    } else {
                        na1Var.skippedOutputBufferCount = i2;
                        this.m = 0;
                        this.d.addLast(na1Var);
                        ov5 ov5Var = this.p;
                        Executor executor = this.o;
                        if (ov5Var != null && executor != null) {
                            executor.execute(ov5Var);
                        }
                    }
                }
                n(la1Var, true);
            }
            return true;
        }
    }

    @Override // ga1
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final na1 c() {
        synchronized (this.b) {
            ja1 ja1Var = this.j;
            if (ja1Var != null) {
                throw ja1Var;
            }
            if (this.d.isEmpty()) {
                return null;
            }
            return (na1) this.d.removeFirst();
        }
    }

    public final boolean l(long j) {
        boolean z;
        synchronized (this.b) {
            long j2 = this.n;
            z = j2 == -9223372036854775807L || j >= j2;
        }
        return z;
    }

    @Override // ga1
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(la1 la1Var) {
        synchronized (this.b) {
            ja1 ja1Var = this.j;
            if (ja1Var != null) {
                throw ja1Var;
            }
            wy8.g(la1Var == this.i);
            this.c.addLast(la1Var);
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
            this.i = null;
        }
    }

    public final void n(la1 la1Var, boolean z) {
        la1Var.clear();
        int i = this.g;
        this.g = i + 1;
        this.e[i] = la1Var;
        ov5 ov5Var = this.q;
        Executor executor = this.o;
        if (!z || ov5Var == null || executor == null) {
            return;
        }
        executor.execute(ov5Var);
    }

    public final void o(na1 na1Var) {
        synchronized (this.b) {
            na1Var.clear();
            na1[] na1VarArr = this.f;
            int i = this.h;
            this.h = i + 1;
            na1VarArr[i] = na1Var;
            if (!this.c.isEmpty() && this.h > 0) {
                this.b.notify();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [ov5] */
    /* JADX WARN: Type inference failed for: r4v2, types: [ov5] */
    public final void p(final fa1 fa1Var, Executor executor) {
        synchronized (this.b) {
            this.o = executor;
            final byte b = 0;
            this.p = new Runnable() { // from class: ov5
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    fa1 fa1Var2 = fa1Var;
                    switch (b2) {
                        case 0:
                            fa1Var2.a();
                            break;
                        default:
                            fa1Var2.b();
                            break;
                    }
                }
            };
            final byte b2 = 1;
            this.q = new Runnable() { // from class: ov5
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    fa1 fa1Var2 = fa1Var;
                    switch (b22) {
                        case 0:
                            fa1Var2.a();
                            break;
                        default:
                            fa1Var2.b();
                            break;
                    }
                }
            };
        }
    }

    public final void q(int i) {
        int i2 = this.g;
        la1[] la1VarArr = this.e;
        wy8.p(i2 == la1VarArr.length);
        for (la1 la1Var : la1VarArr) {
            la1Var.b(i);
        }
    }

    @Override // ga1
    public void release() {
        synchronized (this.b) {
            this.l = true;
            this.b.notify();
        }
        try {
            this.a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
