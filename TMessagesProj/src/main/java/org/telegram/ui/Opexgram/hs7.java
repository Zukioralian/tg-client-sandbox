package org.telegram.ui.Opexgram;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public abstract class hs7 implements Cloneable {
    public final js7 a;
    public js7 b;
    public boolean c = false;

    public hs7(js7 js7Var) {
        this.a = js7Var;
        this.b = (js7) js7Var.a(4);
    }

    public final void a(js7 js7Var) {
        b();
        js7 js7Var2 = this.b;
        m38 m38Var = m38.c;
        m38Var.getClass();
        m38Var.a(js7Var2.getClass()).d(js7Var2, js7Var);
    }

    public final void b() {
        if (this.c) {
            js7 js7Var = (js7) this.b.a(4);
            js7 js7Var2 = this.b;
            m38 m38Var = m38.c;
            m38Var.getClass();
            m38Var.a(js7Var.getClass()).d(js7Var, js7Var2);
            this.b = js7Var;
            this.c = false;
        }
    }

    public final js7 c() {
        boolean z = this.c;
        js7 js7Var = this.b;
        if (z) {
            return js7Var;
        }
        m38 m38Var = m38.c;
        m38Var.getClass();
        m38Var.a(js7Var.getClass()).b(js7Var);
        this.c = true;
        return this.b;
    }

    public final /* synthetic */ Object clone() {
        hs7 hs7Var = (hs7) this.a.a(5);
        hs7Var.a(c());
        return hs7Var;
    }
}
