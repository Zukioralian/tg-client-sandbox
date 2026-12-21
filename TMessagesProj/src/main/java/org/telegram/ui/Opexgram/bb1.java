package org.telegram.ui.Opexgram;
import android.content.Context;

public final class bb1 {
    public boolean a;
    public boolean b;
    public boolean c;
    public Object d;
    public Object e = im.f;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public bb1(Context context) {
        this.d = context;
    }

    public final eb1 a() {
        Context context = (Context) this.d;
        wy8.p(!this.c);
        this.c = true;
        if (((di) this.f) == null) {
            this.f = new di(new fo[0]);
        }
        np npVar = (np) this.h;
        ya1 ya1Var = (ya1) this.i;
        if (npVar == null) {
            if (ya1Var == null) {
                this.i = new ya1(context);
            }
            if (((wv3) this.g) == null) {
                this.g = wv3.b;
            }
            ir5 ir5Var = new ir5(context);
            im imVar = context != null ? null : (im) this.e;
            Context context2 = (Context) ir5Var.b;
            if (context2 == null) {
                ir5Var.e = imVar;
            }
            ya1 ya1Var2 = (ya1) this.i;
            ir5Var.c = ya1Var2;
            ir5Var.d = (wv3) this.g;
            if (ya1Var2 == null) {
                ir5Var.c = new ya1(context2);
            }
            this.h = new np(ir5Var);
        } else {
            wy8.p(ya1Var == null);
            wy8.p(((wv3) this.g) == null);
        }
        return new eb1(this);
    }
}
