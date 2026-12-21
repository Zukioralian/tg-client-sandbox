package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

public final class yy5 extends v5 implements xl3 {
    public Context c;
    public ActionBarContextView d;
    public ni3 e;
    public WeakReference f;
    public boolean h;
    public zl3 l;

    @Override // xl3
    public final boolean a(zl3 zl3Var, MenuItem menuItem) {
        return ((ir5) this.e.b).y(this, menuItem);
    }

    @Override // v5
    public final void b() {
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.x(this);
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
        return this.l;
    }

    @Override // v5
    public final lb6 e() {
        return new lb6(this.d.getContext());
    }

    @Override // v5
    public final CharSequence f() {
        return this.d.getSubtitle();
    }

    @Override // v5
    public final CharSequence g() {
        return this.d.getTitle();
    }

    @Override // v5
    public final void h() {
        this.e.y(this, this.l);
    }

    @Override // xl3
    public final void i(zl3 zl3Var) {
        h();
        r5 r5Var = this.d.d;
        if (r5Var != null) {
            r5Var.l();
        }
    }

    @Override // v5
    public final boolean j() {
        return this.d.E;
    }

    @Override // v5
    public final void k(View view) {
        this.d.setCustomView(view);
        this.f = view != null ? new WeakReference(view) : null;
    }

    @Override // v5
    public final void l(int i) {
        m(this.c.getString(i));
    }

    @Override // v5
    public final void m(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // v5
    public final void n(int i) {
        o(this.c.getString(i));
    }

    @Override // v5
    public final void o(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // v5
    public final void p(boolean z) {
        this.b = z;
        this.d.setTitleOptional(z);
    }
}
