package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

public final class vh extends ToggleButton implements tg6 {
    public final gf a;
    public final kh b;
    public eg c;

    public vh(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        qf6.a(getContext(), this);
        gf gfVar = new gf(this);
        this.a = gfVar;
        gfVar.f(attributeSet, R.attr.buttonStyleToggle);
        kh khVar = new kh(this);
        this.b = khVar;
        khVar.f(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyleToggle);
    }

    private eg getEmojiTextViewHelper() {
        eg egVar = this.c;
        if (egVar != null) {
            return egVar;
        }
        eg egVar2 = new eg(this);
        this.c = egVar2;
        return egVar2;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        gf gfVar = this.a;
        if (gfVar != null) {
            gfVar.b();
        }
        kh khVar = this.b;
        if (khVar != null) {
            khVar.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        gf gfVar = this.a;
        if (gfVar != null) {
            return gfVar.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        gf gfVar = this.a;
        if (gfVar != null) {
            return gfVar.e();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        gf gfVar = this.a;
        if (gfVar != null) {
            gfVar.g();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        gf gfVar = this.a;
        if (gfVar != null) {
            gfVar.h(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        kh khVar = this.b;
        if (khVar != null) {
            khVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        kh khVar = this.b;
        if (khVar != null) {
            khVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((pl8) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        gf gfVar = this.a;
        if (gfVar != null) {
            gfVar.l(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        gf gfVar = this.a;
        if (gfVar != null) {
            gfVar.m(mode);
        }
    }

    @Override // tg6
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        kh khVar = this.b;
        khVar.l(colorStateList);
        khVar.b();
    }

    @Override // tg6
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        kh khVar = this.b;
        khVar.m(mode);
        khVar.b();
    }
}
