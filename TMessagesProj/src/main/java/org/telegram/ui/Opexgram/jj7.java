package org.telegram.ui.Opexgram;
import android.os.Looper;
import java.util.Locale;

public final class jj7 {
    public static final Object i = new Object();
    public final y03 a;
    public final int b;
    public final String c;
    public ui7 g;
    public cn2 h;
    public long e = -1;
    public long f = 0;
    public final ya5 d = new ya5(Looper.getMainLooper(), (byte) 3);

    public jj7(long j, String str) {
        this.b = (int) j;
        this.c = str;
        this.a = new y03("RequestTracker", str);
    }

    public final void a(long j, ui7 ui7Var) {
        ui7 ui7Var2;
        long j2;
        long j3;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj = i;
        synchronized (obj) {
            ui7Var2 = this.g;
            j2 = this.e;
            j3 = this.f;
            this.e = j;
            this.g = ui7Var;
            this.f = currentTimeMillis;
        }
        if (ui7Var2 != null) {
            ui7Var2.l(this.c, j2, j3, currentTimeMillis);
        }
        synchronized (obj) {
            cn2 cn2Var = this.h;
            if (cn2Var != null) {
                this.d.removeCallbacks(cn2Var);
            }
            cn2 cn2Var2 = new cn2((Object) this, (byte) 27);
            this.h = cn2Var2;
            this.d.postDelayed(cn2Var2, this.b);
        }
    }

    public final void b(long j, int i2, wf8 wf8Var) {
        synchronized (i) {
            if (c(j)) {
                Locale locale = Locale.ROOT;
                e(i2, wf8Var, "request " + j + " completed");
            }
        }
    }

    public final boolean c(long j) {
        boolean z;
        synchronized (i) {
            long j2 = this.e;
            z = false;
            if (j2 != -1 && j2 == j) {
                z = true;
            }
        }
        return z;
    }

    public final boolean d() {
        boolean z;
        synchronized (i) {
            z = this.e != -1;
        }
        return z;
    }

    public final void e(int i2, wf8 wf8Var, String str) {
        this.a.b(str, new Object[0]);
        Object obj = i;
        synchronized (obj) {
            if (this.g != null) {
                long currentTimeMillis = System.currentTimeMillis();
                ui7 ui7Var = this.g;
                vy8.h(ui7Var);
                ui7Var.i(this.c, this.e, i2, wf8Var, this.f, currentTimeMillis);
            }
            this.e = -1L;
            this.g = null;
            synchronized (obj) {
                try {
                    cn2 cn2Var = this.h;
                    if (cn2Var != null) {
                        this.d.removeCallbacks(cn2Var);
                        this.h = null;
                    }
                } finally {
                }
            }
        }
    }

    public final boolean f(int i2) {
        synchronized (i) {
            if (!d()) {
                return false;
            }
            Locale locale = Locale.ROOT;
            e(i2, null, "clearing request " + this.e);
            return true;
        }
    }
}
