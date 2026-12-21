package org.telegram.ui.Opexgram;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

public final class nx5 {
    public int a;
    public int b;
    public final m12 c;
    public final ArrayList d;
    public final HashSet e;
    public boolean f;
    public boolean g;
    public final t22 h;

    public nx5(int i, int i2, t22 t22Var, e90 e90Var) {
        m12 m12Var = t22Var.c;
        this.d = new ArrayList();
        this.e = new HashSet();
        this.f = false;
        this.g = false;
        this.a = i;
        this.b = i2;
        this.c = m12Var;
        e90Var.b(new w72((Object) this, (byte) 29));
        this.h = t22Var;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        this.f = true;
        HashSet hashSet = this.e;
        if (hashSet.isEmpty()) {
            b();
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((e90) obj).a();
        }
    }

    public final void b() {
        if (!this.g) {
            if (l22.G(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.g = true;
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
        }
        this.h.j();
    }

    public final void c(int i, int i2) {
        int E = yz4.E(i2);
        m12 m12Var = this.c;
        if (E == 0) {
            if (this.a != 1) {
                if (l22.G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + m12Var + " mFinalState = " + rq5.G(this.a) + " -> " + rq5.G(i) + ". ");
                }
                this.a = i;
                return;
            }
            return;
        }
        if (E == 1) {
            if (this.a == 1) {
                if (l22.G(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + m12Var + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + rq5.F(this.b) + " to ADDING.");
                }
                this.a = 2;
                this.b = 2;
                return;
            }
            return;
        }
        if (E == 2) {
            if (l22.G(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + m12Var + " mFinalState = " + rq5.G(this.a) + " -> REMOVED. mLifecycleImpact  = " + rq5.F(this.b) + " to REMOVING.");
            }
            this.a = 1;
            this.b = 3;
        }
    }

    public final void d() {
        int i = this.b;
        t22 t22Var = this.h;
        if (i != 2) {
            if (i == 3) {
                m12 m12Var = t22Var.c;
                View requireView = m12Var.requireView();
                if (l22.G(2)) {
                    Log.v("FragmentManager", "Clearing focus " + requireView.findFocus() + " on view " + requireView + " for Fragment " + m12Var);
                }
                requireView.clearFocus();
                return;
            }
            return;
        }
        m12 m12Var2 = t22Var.c;
        View findFocus = m12Var2.mView.findFocus();
        if (findFocus != null) {
            m12Var2.setFocusedView(findFocus);
            if (l22.G(2)) {
                Log.v("FragmentManager", "requestFocus: Saved focused view " + findFocus + " for Fragment " + m12Var2);
            }
        }
        View requireView2 = this.c.requireView();
        if (requireView2.getParent() == null) {
            t22Var.a();
            requireView2.setAlpha(0.0f);
        }
        if (requireView2.getAlpha() == 0.0f && requireView2.getVisibility() == 0) {
            requireView2.setVisibility(4);
        }
        requireView2.setAlpha(m12Var2.getPostOnViewCreatedAlpha());
    }

    public final String toString() {
        return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + rq5.G(this.a) + "} {mLifecycleImpact = " + rq5.F(this.b) + "} {mFragment = " + this.c + "}";
    }
}
