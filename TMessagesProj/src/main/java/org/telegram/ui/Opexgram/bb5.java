package org.telegram.ui.Opexgram;
import android.os.Bundle;

public final class bb5 extends ug3 implements xa5 {
    public final String a;
    public final String b;
    public boolean c;
    public int d = -1;
    public int e;
    public wa5 f;
    public int g;
    public final /* synthetic */ cb5 h;

    public bb5(cb5 cb5Var, String str, String str2) {
        this.h = cb5Var;
        this.a = str;
        this.b = str2;
    }

    @Override // xa5
    public final int a() {
        return this.g;
    }

    @Override // xa5
    public final void b(wa5 wa5Var) {
        this.f = wa5Var;
        int i = wa5Var.e;
        wa5Var.e = i + 1;
        Bundle bundle = new Bundle();
        bundle.putString("routeId", this.a);
        bundle.putString("routeGroupId", this.b);
        int i2 = wa5Var.d;
        wa5Var.d = i2 + 1;
        wa5Var.b(3, i2, i, null, bundle);
        this.g = i;
        if (this.c) {
            wa5Var.a(i);
            int i3 = this.d;
            if (i3 >= 0) {
                wa5Var.c(this.g, i3);
                this.d = -1;
            }
            int i4 = this.e;
            if (i4 != 0) {
                wa5Var.d(this.g, i4);
                this.e = 0;
            }
        }
    }

    @Override // xa5
    public final void c() {
        wa5 wa5Var = this.f;
        if (wa5Var != null) {
            int i = this.g;
            int i2 = wa5Var.d;
            wa5Var.d = i2 + 1;
            wa5Var.b(4, i2, i, null, null);
            this.f = null;
            this.g = 0;
        }
    }

    @Override // ug3
    public final void d() {
        cb5 cb5Var = this.h;
        cb5Var.r.remove(this);
        c();
        cb5Var.r();
    }

    @Override // ug3
    public final void e() {
        this.c = true;
        wa5 wa5Var = this.f;
        if (wa5Var != null) {
            wa5Var.a(this.g);
        }
    }

    @Override // ug3
    public final void f(int i) {
        wa5 wa5Var = this.f;
        if (wa5Var != null) {
            wa5Var.c(this.g, i);
        } else {
            this.d = i;
            this.e = 0;
        }
    }

    @Override // ug3
    public final void g() {
        h(0);
    }

    @Override // ug3
    public final void h(int i) {
        this.c = false;
        wa5 wa5Var = this.f;
        if (wa5Var != null) {
            int i2 = this.g;
            Bundle k = of4.k(i, "unselectReason");
            int i3 = wa5Var.d;
            wa5Var.d = i3 + 1;
            wa5Var.b(6, i3, i2, null, k);
        }
    }

    @Override // ug3
    public final void i(int i) {
        wa5 wa5Var = this.f;
        if (wa5Var != null) {
            wa5Var.d(this.g, i);
        } else {
            this.e += i;
        }
    }
}
