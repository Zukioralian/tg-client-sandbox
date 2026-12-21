package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;

public final class dg extends EditText implements v54, tg6 {
    public final gf a;
    public final kh b;
    public final dh c;
    public final qe6 d;
    public final ni3 e;
    public cg f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968776);
        rg6.a(context);
        qf6.a(getContext(), this);
        gf gfVar = new gf(this);
        this.a = gfVar;
        gfVar.f(attributeSet, 2130968776);
        kh khVar = new kh(this);
        this.b = khVar;
        khVar.f(attributeSet, 2130968776);
        khVar.b();
        dh dhVar = new dh();
        dhVar.a = this;
        this.c = dhVar;
        this.d = new qe6();
        ni3 ni3Var = new ni3((EditText) this, (byte) 7);
        this.e = ni3Var;
        ni3Var.v(attributeSet, 2130968776);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = isFocusable();
        boolean isClickable = isClickable();
        boolean isLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener s = ni3Var.s(keyListener);
        if (s != keyListener) {
            super.setKeyListener(s);
            setRawInputType(inputType);
            setFocusable(isFocusable);
            setClickable(isClickable);
            setLongClickable(isLongClickable);
        }
    }

    private cg getSuperCaller() {
        cg cgVar = this.f;
        if (cgVar != null) {
            return cgVar;
        }
        cg cgVar2 = new cg(this);
        this.f = cgVar2;
        return cgVar2;
    }

    @Override // v54
    public final c21 a(c21 c21Var) {
        this.d.getClass();
        return qe6.a(this, c21Var);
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

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        dh dhVar;
        if (Build.VERSION.SDK_INT >= 28 || (dhVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = dhVar.b;
        return textClassifier == null ? ch.a(dhVar.a) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] g;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        kh.h(editorInfo, onCreateInputConnection, this);
        av7.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = mw6.g(this)) != null) {
            dn1.b(editorInfo, g);
            onCreateInputConnection = br8.a(onCreateInputConnection, editorInfo, new rr1(this, (byte) 27));
        }
        return this.e.w(onCreateInputConnection, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && mw6.g(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z = mg.a(dragEvent, this, activity);
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        y11 y11Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || mw6.g(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                y11Var = new x11(primaryClip, 1);
            } else {
                z11 z11Var = new z11();
                z11Var.b = primaryClip;
                z11Var.c = (byte) 1;
                y11Var = z11Var;
            }
            y11Var.d(i == 16908322 ? 0 : 1);
            mw6.j(this, y11Var.build());
        }
        return true;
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

    public void setEmojiCompatEnabled(boolean z) {
        this.e.F(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.s(keyListener));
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

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        dh dhVar;
        if (Build.VERSION.SDK_INT >= 28 || (dhVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            dhVar.b = textClassifier;
        }
    }
}
