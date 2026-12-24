package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;

public class ff extends AutoCompleteTextView implements tg6 {
    public static final int[] d = {R.attr.popupBackground};
    public final gf a;
    public final kh b;
    public final ni3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ff(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968624);
        rg6.a(context);
        qf6.a(getContext(), this);
        pw3 o = pw3.o(getContext(), attributeSet, d, 2130968624);
        if (((TypedArray) o.c).hasValue(0)) {
            setDropDownBackgroundDrawable(o.h(0));
        }
        o.t();
        gf gfVar = new gf(this);
        this.a = gfVar;
        gfVar.f(attributeSet, 2130968624);
        kh khVar = new kh(this);
        this.b = khVar;
        khVar.f(attributeSet, 2130968624);
        khVar.b();
        ni3 ni3Var = new ni3((EditText) this, (byte) 7);
        this.c = ni3Var;
        ni3Var.v(attributeSet, 2130968624);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = super.isFocusable();
        boolean isClickable = super.isClickable();
        boolean isLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener s = ni3Var.s(keyListener);
        if (s != keyListener) {
            super.setKeyListener(s);
            super.setRawInputType(inputType);
            super.setFocusable(isFocusable);
            super.setClickable(isClickable);
            super.setLongClickable(isLongClickable);
        }
    }

    @Override // android.widget.TextView, android.view.View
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

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return f29.d(super.getCustomSelectionActionModeCallback());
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

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        av7.a(editorInfo, onCreateInputConnection, this);
        return this.c.w(onCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(f29.e(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(ev7.a(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.c.F(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.c.s(keyListener));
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        kh khVar = this.b;
        if (khVar != null) {
            khVar.g(context, i);
        }
    }
}
