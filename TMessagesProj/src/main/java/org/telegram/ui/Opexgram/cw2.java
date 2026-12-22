package org.telegram.ui.Opexgram;
import java.util.Iterator;

public final class cw2 implements Iterator {
    public ew2 a;
    public ew2 b = null;
    public int c;
    public final /* synthetic */ fw2 d;
    public final /* synthetic */ byte e;

    public cw2(fw2 fw2Var, byte b) {
        this.e = b;
        this.d = fw2Var;
        this.a = fw2Var.f.d;
        this.c = fw2Var.e;
    }

    public final ew2 a() {
        ew2 ew2Var = this.a;
        fw2 fw2Var = this.d;
        if (ew2Var == fw2Var.f) {
            bq2.h();
            return null;
        }
        if (fw2Var.e != this.c) {
            za.c();
            return null;
        }
        this.a = ew2Var.d;
        this.b = ew2Var;
        return ew2Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a != this.d.f;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.e) {
            case 0:
                return a();
            default:
                return a().f;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        ew2 ew2Var = this.b;
        if (ew2Var == null) {
            le6.d();
            return;
        }
        fw2 fw2Var = this.d;
        fw2Var.c(ew2Var, true);
        this.b = null;
        this.c = fw2Var.e;
    }
}
