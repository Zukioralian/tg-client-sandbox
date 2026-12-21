package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

public final class jk6 implements tm3 {
    public zl3 a;
    public em3 b;
    public final /* synthetic */ Toolbar c;

    public jk6(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // tm3
    public final boolean b(fa6 fa6Var) {
        return false;
    }

    @Override // tm3
    public final boolean d() {
        return false;
    }

    @Override // tm3
    public final boolean f(em3 em3Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.n;
        if (callback instanceof lv0) {
            ((lv0) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.n);
        toolbar.removeView(toolbar.l);
        toolbar.n = null;
        ArrayList arrayList = toolbar.Q;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        em3Var.C = false;
        em3Var.n.p(false);
        toolbar.t();
        return true;
    }

    @Override // tm3
    public final boolean h(em3 em3Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.l.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.l);
            }
            toolbar.addView(toolbar.l);
        }
        View actionView = em3Var.getActionView();
        toolbar.n = actionView;
        this.b = em3Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.n);
            }
            kk6 h = Toolbar.h();
            h.a = (toolbar.v & 112) | 8388611;
            h.b = (byte) 2;
            toolbar.n.setLayoutParams(h);
            toolbar.addView(toolbar.n);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((kk6) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.Q.add(childAt);
            }
        }
        toolbar.requestLayout();
        em3Var.C = true;
        em3Var.n.p(false);
        KeyEvent.Callback callback = toolbar.n;
        if (callback instanceof lv0) {
            ((lv0) callback).onActionViewExpanded();
        }
        toolbar.t();
        return true;
    }

    @Override // tm3
    public final void i() {
        if (this.b != null) {
            zl3 zl3Var = this.a;
            if (zl3Var != null) {
                int size = zl3Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.a.getItem(i) == this.b) {
                        return;
                    }
                }
            }
            f(this.b);
        }
    }

    @Override // tm3
    public final void j(Context context, zl3 zl3Var) {
        em3 em3Var;
        zl3 zl3Var2 = this.a;
        if (zl3Var2 != null && (em3Var = this.b) != null) {
            zl3Var2.d(em3Var);
        }
        this.a = zl3Var;
    }

    @Override // tm3
    public final void c(zl3 zl3Var, boolean z) {
    }
}
