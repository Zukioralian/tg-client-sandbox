package org.telegram.ui.Opexgram;
import java.lang.ref.WeakReference;

public final class nx extends tp {
    public final WeakReference a;

    public nx(px pxVar) {
        this.a = new WeakReference(pxVar);
    }

    @Override // tp
    public final void a(int i, CharSequence charSequence) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || ((px) weakReference.get()).m || !((px) weakReference.get()).l) {
            return;
        }
        px pxVar = (px) weakReference.get();
        sw swVar = new sw(i, charSequence);
        ay3 ay3Var = pxVar.q;
        if (ay3Var == null) {
            ay3Var = new ay3();
            pxVar.q = ay3Var;
        }
        px.f(ay3Var, swVar);
    }

    @Override // tp
    public final void b(ix ixVar) {
        WeakReference weakReference = this.a;
        if (weakReference.get() == null || !((px) weakReference.get()).l) {
            return;
        }
        int i = -1;
        if (ixVar.b == -1) {
            jx jxVar = ixVar.a;
            int c = ((px) weakReference.get()).c();
            if ((c & 32767) != 0 && !rv7.b(c)) {
                i = 2;
            }
            ixVar = new ix(jxVar, i);
        }
        px pxVar = (px) weakReference.get();
        ay3 ay3Var = pxVar.p;
        if (ay3Var == null) {
            ay3Var = new ay3();
            pxVar.p = ay3Var;
        }
        px.f(ay3Var, ixVar);
    }
}
