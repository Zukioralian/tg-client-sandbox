package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

public final class m67 extends v5 implements xl3 {
    public final Context c;
    public final zl3 d;
    public ni3 e;
    public WeakReference f;
    public final /* synthetic */ n67 h;

    public m67(n67 n67Var, Context context, ni3 ni3Var) {
        this.h = n67Var;
        this.c = context;
        this.e = ni3Var;
        zl3 zl3Var = new zl3(context);
        zl3Var.l = true;
        this.d = zl3Var;
        zl3Var.e = this;
    }

    @Override // xl3
    public final boolean a(zl3 zl3Var, MenuItem menuItem) {
        ni3 ni3Var = this.e;
        if (ni3Var != null) {
            return ((ir5) ni3Var.b).y(this, menuItem);
        }
        return false;
    }

    @Override // v5
    public final void b() {
        n67 n67Var = this.h;
        if (n67Var.i != this) {
            return;
        }
        if (n67Var.p) {
            n67Var.j = this;
            n67Var.k = this.e;
        } else {
            this.e.x(this);
        }
        this.e = null;
        n67Var.a(false);
        ActionBarContextView actionBarContextView = n67Var.f;
        if (actionBarContextView.r == null) {
            actionBarContextView.e();
        }
        n67Var.c.setHideOnContentScrollEnabled(n67Var.t);
        n67Var.i = null;
    }

    @Override // v5
    public final View c() {
        WeakReference weakReference = this.f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // v5
    public final zl3 d() {
        return this.d;
    }

    @Override // v5
    public final lb6 e() {
        return new lb6(this.c);
    }

    @Override // v5
    public final CharSequence f() {
        return this.h.f.getSubtitle();
    }

    @Override // v5
    public final CharSequence g() {
        return this.h.f.getTitle();
    }

    @Override // v5
    public final void h() {
        if (this.h.i != this) {
            return;
        }
        zl3 zl3Var = this.d;
        zl3Var.w();
        try {
            this.e.y(this, zl3Var);
        } finally {
            zl3Var.v();
        }
    }

    @Override // xl3
    public final void i(zl3 zl3Var) {
        if (this.e != null) {
            h();
            r5 r5Var = this.h.f.d;
            if (r5Var != null) {
                r5Var.l();
            }
        }
    }

    @Override // v5
    public final boolean j() {
        return this.h.f.E;
    }

    @Override // v5
    public final void k(View view) {
        this.h.f.setCustomView(view);
        this.f = new WeakReference(view);
    }

    @Override // v5
    public final void l(int i) {
        m(this.h.a.getResources().getString(i));
    }

    @Override // v5
    public final void m(CharSequence charSequence) {
        this.h.f.setSubtitle(charSequence);
    }

    @Override // v5
    public final void n(int i) {
        o(this.h.a.getResources().getString(i));
    }

    @Override // v5
    public final void o(CharSequence charSequence) {
        this.h.f.setTitle(charSequence);
    }

    @Override // v5
    public final void p(boolean z) {
        this.b = z;
        this.h.f.setTitleOptional(z);
    }
}
