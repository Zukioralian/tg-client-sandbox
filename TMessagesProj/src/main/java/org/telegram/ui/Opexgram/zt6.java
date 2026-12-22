package org.telegram.ui.Opexgram;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

public final class zt6 extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public zt6(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        au6 au6Var = new au6();
        au6Var.a = (VectorDrawable) this.a.newDrawable();
        return au6Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        au6 au6Var = new au6();
        au6Var.a = (VectorDrawable) this.a.newDrawable(resources);
        return au6Var;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        au6 au6Var = new au6();
        au6Var.a = (VectorDrawable) this.a.newDrawable(resources, theme);
        return au6Var;
    }
}
