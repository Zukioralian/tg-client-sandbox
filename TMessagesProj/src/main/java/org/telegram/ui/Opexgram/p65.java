package org.telegram.ui.Opexgram;

public final class p65 {
    public final Class a;
    public final Class b;

    public p65(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static p65 a(Class cls) {
        return new p65(o65.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p65.class != obj.getClass()) {
            return false;
        }
        p65 p65Var = (p65) obj;
        if (this.b.equals(p65Var.b)) {
            return this.a.equals(p65Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == o65.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
