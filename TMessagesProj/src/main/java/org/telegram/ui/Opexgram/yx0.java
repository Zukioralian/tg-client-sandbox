package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.HashSet;

public final class yx0 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public boolean d;
    public boolean e;
    public jy0 f;
    public final HashSet g;

    public yx0(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = false;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(p65.a(cls));
        for (Class cls2 : clsArr) {
            xy8.a(cls2, "Null interface");
            this.b.add(p65.a(cls2));
        }
    }

    public final void a(nf1 nf1Var) {
        if (this.b.contains(nf1Var.a)) {
            bq2.j("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(nf1Var);
        }
    }

    public final zx0 b() {
        if (!(this.f != null)) {
            le6.f("Missing required property: factory.");
            return null;
        }
        return new zx0(this.a, new HashSet(this.b), new HashSet(this.c), this.d ? 1 : 0, this.e ? 1 : 0, this.f, this.g);
    }

    public yx0(p65 p65Var, p65... p65VarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = false;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(p65Var);
        for (p65 p65Var2 : p65VarArr) {
            xy8.a(p65Var2, "Null interface");
        }
        Collections.addAll(this.b, p65VarArr);
    }
}
