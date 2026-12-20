package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

public final class fa6 extends zl3 implements SubMenu {
    public final em3 A;
    public final zl3 z;

    public fa6(Context context, zl3 zl3Var, em3 em3Var) {
        super(context);
        this.z = zl3Var;
        this.A = em3Var;
    }

    @Override // zl3
    public final boolean d(em3 em3Var) {
        return this.z.d(em3Var);
    }

    @Override // zl3
    public final boolean e(zl3 zl3Var, MenuItem menuItem) {
        return super.e(zl3Var, menuItem) || this.z.e(zl3Var, menuItem);
    }

    @Override // zl3
    public final boolean f(em3 em3Var) {
        return this.z.f(em3Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // zl3
    public final String j() {
        int i = this.A.a;
        if (i == 0) {
            return null;
        }
        return rq5.o(i, "android:menu:actionviewstates:");
    }

    @Override // zl3
    public final zl3 k() {
        return this.z.k();
    }

    @Override // zl3
    public final boolean m() {
        return this.z.m();
    }

    @Override // zl3
    public final boolean n() {
        return this.z.n();
    }

    @Override // zl3
    public final boolean o() {
        return this.z.o();
    }

    @Override // zl3, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // zl3, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
