package org.telegram.ui.Opexgram;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

public final class ab5 extends tg3 implements xa5 {
    public final String f;
    public String g;
    public String h;
    public boolean i;
    public int k;
    public wa5 l;
    public final /* synthetic */ cb5 n;
    public int j = -1;
    public int m = -1;

    public ab5(cb5 cb5Var, String str) {
        this.n = cb5Var;
        this.f = str;
    }

    @Override // xa5
    public final int a() {
        return this.m;
    }

    @Override // xa5
    public final void b(wa5 wa5Var) {
        za5 za5Var = new za5(this);
        this.l = wa5Var;
        int i = wa5Var.e;
        wa5Var.e = i + 1;
        int i2 = wa5Var.d;
        wa5Var.d = i2 + 1;
        Bundle bundle = new Bundle();
        bundle.putString("memberRouteId", this.f);
        wa5Var.b(11, i2, i, null, bundle);
        wa5Var.l.put(i2, za5Var);
        this.m = i;
        if (this.i) {
            wa5Var.a(i);
            int i3 = this.j;
            if (i3 >= 0) {
                wa5Var.c(this.m, i3);
                this.j = -1;
            }
            int i4 = this.k;
            if (i4 != 0) {
                wa5Var.d(this.m, i4);
                this.k = 0;
            }
        }
    }

    @Override // xa5
    public final void c() {
        wa5 wa5Var = this.l;
        if (wa5Var != null) {
            int i = this.m;
            int i2 = wa5Var.d;
            wa5Var.d = i2 + 1;
            wa5Var.b(4, i2, i, null, null);
            this.l = null;
            this.m = 0;
        }
    }

    @Override // ug3
    public final void d() {
        cb5 cb5Var = this.n;
        cb5Var.r.remove(this);
        c();
        cb5Var.r();
    }

    @Override // ug3
    public final void e() {
        this.i = true;
        wa5 wa5Var = this.l;
        if (wa5Var != null) {
            wa5Var.a(this.m);
        }
    }

    @Override // ug3
    public final void f(int i) {
        wa5 wa5Var = this.l;
        if (wa5Var != null) {
            wa5Var.c(this.m, i);
        } else {
            this.j = i;
            this.k = 0;
        }
    }

    @Override // ug3
    public final void g() {
        h(0);
    }

    @Override // ug3
    public final void h(int i) {
        this.i = false;
        wa5 wa5Var = this.l;
        if (wa5Var != null) {
            int i2 = this.m;
            Bundle k = of4.k(i, "unselectReason");
            int i3 = wa5Var.d;
            wa5Var.d = i3 + 1;
            wa5Var.b(6, i3, i2, null, k);
        }
    }

    @Override // ug3
    public final void i(int i) {
        wa5 wa5Var = this.l;
        if (wa5Var != null) {
            wa5Var.d(this.m, i);
        } else {
            this.k += i;
        }
    }

    @Override // tg3
    public final String j() {
        return this.g;
    }

    @Override // tg3
    public final String k() {
        return this.h;
    }

    @Override // tg3
    public final void m(String str) {
        wa5 wa5Var = this.l;
        if (wa5Var != null) {
            int i = this.m;
            wa5Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = wa5Var.d;
            wa5Var.d = i2 + 1;
            wa5Var.b(12, i2, i, null, bundle);
        }
    }

    @Override // tg3
    public final void n(String str) {
        wa5 wa5Var = this.l;
        if (wa5Var != null) {
            int i = this.m;
            wa5Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("memberRouteId", str);
            int i2 = wa5Var.d;
            wa5Var.d = i2 + 1;
            wa5Var.b(13, i2, i, null, bundle);
        }
    }

    @Override // tg3
    public final void o(List list) {
        wa5 wa5Var = this.l;
        if (wa5Var != null) {
            int i = this.m;
            wa5Var.getClass();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("memberRouteIds", new ArrayList<>(list));
            int i2 = wa5Var.d;
            wa5Var.d = i2 + 1;
            wa5Var.b(14, i2, i, null, bundle);
        }
    }
}
