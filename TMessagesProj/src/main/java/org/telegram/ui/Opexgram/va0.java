package org.telegram.ui.Opexgram;
import java.io.Serializable;

public final class va0 {
    public int a;
    public long b;
    public Object c;

    public va0() {
    }

    public /* synthetic */ va0(int i, Serializable serializable, long j) {
        this.a = i;
        this.c = serializable;
        this.b = j;
    }

    public final synchronized long a(int i) {
        if (i != 429 && (i < 500 || i >= 600)) {
            return 86400000L;
        }
        return (long) Math.min(Math.pow(2.0d, this.a) + ((long) (Math.random() * 1000.0d)), 1800000.0d);
    }

    public final synchronized boolean b() {
        boolean z = true;
        if (this.a != 0) {
            ((ft6) this.c).a.getClass();
            z = System.currentTimeMillis() > this.b;
        }
        return z;
    }

    public final synchronized void c() {
        this.a = 0;
    }

    public final synchronized void d(int i) {
        if ((i >= 200 && i < 300) || i == 401 || i == 404) {
            c();
            return;
        }
        this.a++;
        long a = a(i);
        ((ft6) this.c).a.getClass();
        this.b = System.currentTimeMillis() + a;
    }
}
