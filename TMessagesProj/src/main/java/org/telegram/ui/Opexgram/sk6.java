package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.concurrent.Executor;

public final class sk6 implements z45 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    @Override // z45
    public final Object get() {
        Context context = (Context) ((nl2) this.a).a;
        uu3 uu3Var = (uu3) ((z45) this.b).get();
        ni5 ni5Var = (ni5) ((z45) this.c).get();
        di diVar = (di) ((pw3) this.d).get();
        Executor executor = (Executor) ((z45) this.e).get();
        ni5 ni5Var2 = (ni5) ((z45) this.f).get();
        wv3 wv3Var = new wv3((byte) 24);
        dc9 dc9Var = new dc9((byte) 23);
        ni5 ni5Var3 = (ni5) ((z45) this.h).get();
        bp0 bp0Var = new bp0();
        bp0Var.a = context;
        bp0Var.b = uu3Var;
        bp0Var.c = ni5Var;
        bp0Var.d = diVar;
        bp0Var.e = executor;
        bp0Var.f = ni5Var2;
        bp0Var.g = wv3Var;
        bp0Var.h = dc9Var;
        bp0Var.i = ni5Var3;
        return bp0Var;
    }
}
