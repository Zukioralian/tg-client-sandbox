package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;

public final class kg extends RadioButton implements tg6 {
    public final lf a;
    public final gf b;
    public final kh c;
    public eg d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968907);
        rg6.a(context);
        qf6.a(getContext(), this);
        lf lfVar = new lf(this);
        this.a = lfVar;
        lfVar.c(attributeSet, 2130968907);
        gf gfVar = new gf(this);
        this.b = gfVar;
        gfVar.f(attributeSet, 2130968907);
        kh khVar = new kh(this);
        this.c = khVar;
        khVar.f(attributeSet, 2130968907);
        getEmojiTextViewHelper().a(attributeSet, 2130968907);
    }

    private eg getEmojiTextViewHelper() {
        eg egVar = this.d;
        if (egVar != null) {
            return egVar;
        }
        eg egVar2 = new eg(this);
        this.d = egVar2;
        return egVar2;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        gf gfVar = this.b;
        if (gfVar != null) {
            gfVar.b();
        }
        kh khVar = this.c;
        if (khVar != null) {
            khVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        lf lfVar = this.a;
        if (lfVar != null) {
            lfVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        gf gfVar = this.b;
        if (gfVar != null) {
            return gfVar.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        gf gfVar = this.b;
        if (gfVar != null) {
            return gfVar.e();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        lf lfVar = this.a;
        if (lfVar != null) {
            return lfVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        lf lfVar = this.a;
        if (lfVar != null) {
            return lfVar.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        gf gfVar = this.b;
        if (gfVar != null) {
            gfVar.g();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        gf gfVar = this.b;
        if (gfVar != null) {
            gfVar.h(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        lf lfVar = this.a;
        if (lfVar != null) {
            if (lfVar.e) {
                lfVar.e = false;
            } else {
                lfVar.e = true;
                lfVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        kh khVar = this.c;
        if (khVar != null) {
            khVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        kh khVar = this.c;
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
        gf gfVar = this.b;
        if (gfVar != null) {
            gfVar.l(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        gf gfVar = this.b;
        if (gfVar != null) {
            gfVar.m(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        lf lfVar = this.a;
        if (lfVar != null) {
            lfVar.a = colorStateList;
            lfVar.c = true;
            lfVar.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        lf lfVar = this.a;
        if (lfVar != null) {
            lfVar.b = mode;
            lfVar.d = true;
            lfVar.a();
        }
    }

    @Override // tg6
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        kh khVar = this.c;
        khVar.l(colorStateList);
        khVar.b();
    }

    @Override // tg6
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        kh khVar = this.c;
        khVar.m(mode);
        khVar.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(ev7.a(getContext(), i));
    }
}
