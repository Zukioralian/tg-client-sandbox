package org.telegram.ui.Opexgram;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;

public final class me extends Drawable.ConstantState {
    public final Drawable.ConstantState a;

    public me(Drawable.ConstantState constantState) {
        this.a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        ne neVar = new ne(null);
        Drawable newDrawable = this.a.newDrawable();
        neVar.a = newDrawable;
        newDrawable.setCallback(neVar.d);
        return neVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        ne neVar = new ne(null);
        Drawable newDrawable = this.a.newDrawable(resources);
        neVar.a = newDrawable;
        newDrawable.setCallback(neVar.d);
        return neVar;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        ne neVar = new ne(null);
        Drawable newDrawable = this.a.newDrawable(resources, theme);
        neVar.a = newDrawable;
        newDrawable.setCallback(neVar.d);
        return neVar;
    }
}
