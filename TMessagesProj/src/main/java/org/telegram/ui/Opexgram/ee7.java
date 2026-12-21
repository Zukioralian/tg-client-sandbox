package org.telegram.ui.Opexgram;
import android.os.Bundle;

public abstract class ee7 {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ uu c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ uu f;

    public ee7(uu uuVar, int i, Bundle bundle) {
        this.f = uuVar;
        Boolean bool = Boolean.TRUE;
        this.c = uuVar;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(sz0 sz0Var);

    public final void c() {
        d();
        uu uuVar = this.c;
        synchronized (uuVar.q) {
            uuVar.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
