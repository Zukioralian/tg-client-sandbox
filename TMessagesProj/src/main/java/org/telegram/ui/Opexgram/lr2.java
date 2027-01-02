package org.telegram.ui.Opexgram;

import android.os.SystemClock;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

public final class lr2 implements jr2 {
    public final m79 a;
    public final t79 b;
    public final Executor c;
    public final AtomicReference d;
    public final CancellationTokenSource e = new CancellationTokenSource();
    public final qq8 f;

    public lr2(xf8 xf8Var, m79 m79Var, Executor executor) {
        this.a = m79Var;
        this.c = executor;
        this.d = new AtomicReference(xf8Var);
        xf8Var.getClass();
        this.f = qq8.TYPE_THICK;
        this.b = new t79(ov3.c().b(), (byte) 0);
    }

    public static final hq8 e() {
        yp8 yp8Var = new yp8();
        yp8Var.a = Float.valueOf(-1.0f);
        return new hq8(yp8Var);
    }

    @Override // org.telegram.ui.Opexgram.wp4
    public final nt1[] a() {
        return this.f == qq8.TYPE_THICK ? xp4.a : new nt1[]{xp4.b};
    }

    public final Task c(final String str) {
        vy8.i(str, "Text can not be null");
        final xf8 xf8Var = (xf8) this.d.get();
        vy8.j("LanguageIdentification has been closed", xf8Var != null);
        final boolean z = !xf8Var.c.get();
        return xf8Var.a(this.c, new Callable() { // from class: c38
            @Override // java.util.concurrent.Callable
            public final Object call() {
                lr2 lr2Var = lr2.this;
                xf8 xf8Var2 = xf8Var;
                String str2 = str;
                boolean z2 = z;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    String e = xf8Var2.e(str2.substring(0, Math.min(str2.length(), 200)));
                    k95 k95Var = new k95((byte) 21, false);
                    k01 k01Var = new k01();
                    k01Var.a = e;
                    k95Var.b = new yv8(k01Var);
                    lr2Var.d(elapsedRealtime, z2, new bx8(k95Var), wq8.NO_ERROR);
                    return e;
                } catch (RuntimeException e2) {
                    lr2Var.d(elapsedRealtime, z2, null, wq8.UNKNOWN_ERROR);
                    throw e2;
                }
            }
        }, this.e.getToken());
    }

    @Override // org.telegram.ui.Opexgram.jr2, java.io.Closeable, java.lang.AutoCloseable
    @r54(gu2.ON_DESTROY)
    public void close() {
        xf8 xf8Var = (xf8) this.d.getAndSet(null);
        if (xf8Var == null) {
            return;
        }
        this.e.cancel();
        xf8Var.d(this.c);
        ir5 ir5Var = new ir5((byte) 27, false);
        ir5Var.d = this.f;
        nv8 nv8Var = new nv8();
        nv8Var.b = e();
        ir5Var.e = new by8(nv8Var);
        zk zkVar = new zk(ir5Var, 1);
        m79 m79Var = this.a;
        Task task = m79Var.e;
        s47.a(1, new ka0(m79Var, zkVar, er8.ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE, task.isSuccessful() ? (String) task.getResult() : du2.c.a(m79Var.g), (byte) 3));
    }

    public final void d(long j, boolean z, bx8 bx8Var, wq8 wq8Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        m79 m79Var = this.a;
        er8 er8Var = er8.ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT;
        m79Var.getClass();
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        HashMap hashMap = m79Var.i;
        boolean z2 = false;
        if (hashMap.get(er8Var) == null || elapsedRealtime2 - ((Long) hashMap.get(er8Var)).longValue() > 30000) {
            hashMap.put(er8Var, Long.valueOf(elapsedRealtime2));
            nv8 nv8Var = new nv8();
            nv8Var.b = e();
            pw3 pw3Var = new pw3((byte) 29);
            pw3Var.b = Long.valueOf(Long.MAX_VALUE & elapsedRealtime);
            pw3Var.d = Boolean.valueOf(z);
            pw3Var.c = wq8Var;
            nv8Var.a = new dp8(pw3Var);
            if (bx8Var != null) {
                nv8Var.c = bx8Var;
            }
            ir5 ir5Var = new ir5((byte) 27, z2);
            ir5Var.d = this.f;
            ir5Var.e = new by8(nv8Var);
            zk zkVar = new zk(ir5Var, 0);
            Task task = m79Var.e;
            s47.a(1, new ka0(m79Var, zkVar, er8Var, task.isSuccessful() ? (String) task.getResult() : du2.c.a(m79Var.g), (byte) 3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        t79 t79Var = this.b;
        int i = this.f == qq8.TYPE_THICK ? 24603 : 24602;
        short s = wq8Var.a;
        long j2 = currentTimeMillis - elapsedRealtime;
        synchronized (t79Var) {
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (t79Var.b.get() == -1 || elapsedRealtime3 - t79Var.b.get() > 1800000) {
                t79Var.a.h(new xd6(0, Arrays.asList(new bv3(i, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ws0((Object) t79Var, elapsedRealtime3, (byte) 7));
            }
        }
    }
}
