package org.telegram.ui.Opexgram;
import org.telegram.messenger.SharedConfig;

public final class ep4 {
    public final long a;
    public final boolean b = fp4.d("enabled");
    public final int c = fp4.a[fp4.a("speed")];
    public final int d = fp4.a("curve");
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final int k;
    public final int l;
    public final boolean m;
    public final int n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final int r;
    public final int s;
    public final boolean t;
    public final boolean u;
    public final int v;

    public ep4(long j) {
        this.a = j;
        this.e = fp4.d("blur") && SharedConfig.getDevicePerformanceClass() != 0;
        this.f = fp4.d("slide");
        this.g = fp4.d("scale");
        this.h = fp4.d("rotate");
        this.i = fp4.d("ghosts");
        this.j = fp4.d("particles");
        this.k = fp4.a("style");
        this.l = fp4.b[fp4.a("amount")];
        this.m = fp4.d("caret");
        this.n = fp4.c[fp4.a("caret_pace")];
        this.o = fp4.d("blink");
        this.p = fp4.d("liquid");
        this.q = fp4.d("selection");
        this.r = fp4.a("caret_shape");
        this.s = fp4.a("caret_tint");
        this.t = fp4.d("trail");
        this.u = fp4.d("haptic");
        this.v = fp4.a("scope");
    }
}
