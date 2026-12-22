package org.telegram.ui.Opexgram;
import java.util.List;

public final class zm3 implements is1 {
    public final is1 a;
    public final bm6 b;

    public zm3(is1 is1Var, bm6 bm6Var) {
        this.a = is1Var;
        this.b = bm6Var;
    }

    @Override // is1
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // is1
    public final void b(long j, long j2, long j3, List list, k83[] k83VarArr) {
        this.a.b(j, j2, j3, list, k83VarArr);
    }

    @Override // is1
    public final bm6 c() {
        return this.b;
    }

    @Override // is1
    public final int d() {
        return this.a.d();
    }

    @Override // is1
    public final void disable() {
        this.a.disable();
    }

    @Override // is1
    public final int e(t02 t02Var) {
        return this.a.t(this.b.a(t02Var));
    }

    @Override // is1
    public final void enable() {
        this.a.enable();
    }

    public final boolean equals(Object obj) {
        if (u(obj) && (obj instanceof zm3)) {
            return this.b.equals(((zm3) obj).b);
        }
        return false;
    }

    @Override // is1
    public final void f() {
        this.a.f();
    }

    @Override // is1
    public final boolean g(long j, bt0 bt0Var, List list) {
        return this.a.g(j, bt0Var, list);
    }

    @Override // is1
    public final void h(boolean z) {
        this.a.h(z);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // is1
    public final t02 i(int i) {
        return this.b.d[this.a.j(i)];
    }

    @Override // is1
    public final int j(int i) {
        return this.a.j(i);
    }

    @Override // is1
    public final int k(long j, List list) {
        return this.a.k(j, list);
    }

    @Override // is1
    public final int l() {
        return this.a.l();
    }

    @Override // is1
    public final int length() {
        return this.a.length();
    }

    @Override // is1
    public final t02 m() {
        return this.b.d[this.a.l()];
    }

    @Override // is1
    public final int n() {
        return this.a.n();
    }

    @Override // is1
    public final boolean o(int i, long j) {
        return this.a.o(i, j);
    }

    @Override // is1
    public final void p(float f) {
        this.a.p(f);
    }

    @Override // is1
    public final Object q() {
        return this.a.q();
    }

    @Override // is1
    public final void r() {
        this.a.r();
    }

    @Override // is1
    public final void s() {
        this.a.s();
    }

    @Override // is1
    public final int t(int i) {
        return this.a.t(i);
    }

    public final boolean u(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zm3) {
            return this.a.equals(((zm3) obj).a);
        }
        return false;
    }
}
