package org.telegram.ui.Opexgram;
import java.util.HashSet;
import java.util.Iterator;

public final class ur9 {
    public final /* synthetic */ sa0 a;

    public ur9(sa0 sa0Var) {
        this.a = sa0Var;
    }

    public final void a() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ur9) it.next()).a();
        }
    }

    public final void b(int i) {
        sa0 sa0Var = this.a;
        sa0.g(sa0Var, i);
        sa0Var.d(i);
        Iterator it = new HashSet(sa0Var.d).iterator();
        while (it.hasNext()) {
            ((ur9) it.next()).b(i);
        }
    }

    public final void c() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ur9) it.next()).c();
        }
    }

    public final void d() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ur9) it.next()).d();
        }
    }

    public final void e() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ur9) it.next()).e();
        }
    }

    public final void f() {
        Iterator it = new HashSet(this.a.d).iterator();
        while (it.hasNext()) {
            ((ur9) it.next()).f();
        }
    }
}
