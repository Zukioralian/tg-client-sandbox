package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class f45 implements qy2 {
    public final Uri b;
    public final y56 c;
    public final di d;
    public final i45 e;
    public final az0 f;
    public volatile boolean l;
    public long p;
    public fm6 s;
    public boolean t;
    public final /* synthetic */ i45 v;
    public final zy4 h = new zy4();
    public boolean n = true;
    public final long a = my2.h.getAndIncrement();
    public y81 r = a(0, null);

    public f45(i45 i45Var, Uri uri, s81 s81Var, di diVar, i45 i45Var2, az0 az0Var) {
        this.v = i45Var;
        this.b = uri;
        this.c = new y56(s81Var);
        this.d = diVar;
        this.e = i45Var2;
        this.f = az0Var;
    }

    public final y81 a(long j, String str) {
        Map map = i45.g0;
        if (str != null && !str.startsWith("W/")) {
            gg ggVar = new gg(4);
            ggVar.v(map.entrySet());
            ggVar.u("If-Range", str);
            map = ggVar.d();
        }
        Map map2 = Collections.EMPTY_MAP;
        String str2 = this.v.n;
        Uri uri = this.b;
        wy8.l(uri, "The uri must be set.");
        return new y81(uri, 1, null, map, j, -1L, str2, 6);
    }

    @Override // qy2
    public final void j() {
        this.l = true;
    }

    @Override // qy2
    public final void load() {
        try {
        j81 j81Var;
        xs1 xs1Var;
        int i;
        int i2 = 0;
        String str = null;
        while (i2 == 0 && !this.l) {
            try {
                long j = this.h.a;
                y81 a = a(j, str);
                this.r = a;
                long open = this.c.open(a);
                if (this.l) {
                    return;
                }
                List list = (List) this.c.a.getResponseHeaders().get("ETag");
                str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                if (open != -1) {
                    open += j;
                    i45 i45Var = this.v;
                    i45Var.z.post(new c45(i45Var, (byte) 0));
                }
                long j2 = open;
                this.v.F = hi2.d(this.c.a.getResponseHeaders());
                y56 y56Var = this.c;
                hi2 hi2Var = this.v.F;
                if (hi2Var == null || (i = hi2Var.f) == -1) {
                    j81Var = y56Var;
                } else {
                    j81Var = new fi2(y56Var, i, this);
                    fm6 A = this.v.A(new h45(0, true));
                    this.s = A;
                    A.format(i45.h0);
                }
                this.d.J(j81Var, this.b, this.c.a.getResponseHeaders(), j, j2, this.e);
                if (this.v.F != null && (xs1Var = (xs1) this.d.c) != null) {
                    xs1 underlyingImplementation = xs1Var.getUnderlyingImplementation();
                    if (underlyingImplementation instanceof ww3) {
                        ((ww3) underlyingImplementation).t = true;
                    }
                }
                if (this.n) {
                    di diVar = this.d;
                    long j3 = this.p;
                    xs1 xs1Var2 = (xs1) diVar.c;
                    xs1Var2.getClass();
                    xs1Var2.seek(j, j3);
                    this.n = false;
                }
                while (i2 == 0 && !this.l) {
                    try {
                        az0 az0Var = this.f;
                        synchronized (az0Var) {
                            while (!az0Var.b) {
                                az0Var.a.getClass();
                                az0Var.wait();
                            }
                        }
                        di diVar2 = this.d;
                        zy4 zy4Var = this.h;
                        xs1 xs1Var3 = (xs1) diVar2.c;
                        xs1Var3.getClass();
                        bc1 bc1Var = (bc1) diVar2.d;
                        bc1Var.getClass();
                        i2 = xs1Var3.read(bc1Var, zy4Var);
                        long B = this.d.B();
                        if (B > this.v.p + j) {
                            this.f.d();
                            i45 i45Var2 = this.v;
                            i45Var2.z.post(i45Var2.y);
                            j = B;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i2 == 1) {
                    i2 = 0;
                } else if (this.d.B() != -1) {
                    this.h.a = this.d.B();
                }
                q38.a(this.c);
            } finally {
                if (i2 != 1 && this.d.B() != -1) {
                    this.h.a = this.d.B();
                }
                q38.a(this.c);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
