package org.telegram.ui.Opexgram;

public final class zp6 implements ap6 {
    public final /* synthetic */ Class a;
    public final /* synthetic */ Class b;
    public final /* synthetic */ zo6 c;

    public zp6(Class cls, Class cls2, zo6 zo6Var) {
        this.a = cls;
        this.b = cls2;
        this.c = zo6Var;
    }

    @Override // ap6
    public final zo6 create(fd2 fd2Var, kq6 kq6Var) {
        Class cls = kq6Var.a;
        if (cls == this.a || cls == this.b) {
            return this.c;
        }
        return null;
    }

    public final String toString() {
        return "Factory[type=" + this.b.getName() + "+" + this.a.getName() + ",adapter=" + this.c + "]";
    }
}
