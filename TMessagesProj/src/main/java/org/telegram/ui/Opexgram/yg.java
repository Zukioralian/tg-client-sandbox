package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;

public final class yg extends cx2 implements ah {
    public CharSequence O;
    public vg P;
    public final Rect Q;
    public int R;
    public final /* synthetic */ bh S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg(bh bhVar, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968938);
        this.S = bhVar;
        this.Q = new Rect();
        this.w = bhVar;
        this.J = true;
        this.K.setFocusable(true);
        this.x = new wg(this, (byte) 0);
    }

    @Override // ah
    public final CharSequence d() {
        return this.O;
    }

    @Override // ah
    public final void h(CharSequence charSequence) {
        this.O = charSequence;
    }

    @Override // ah
    public final void l(int i) {
        this.R = i;
    }

    @Override // ah
    public final void m(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        jg jgVar = this.K;
        boolean isShowing = jgVar.isShowing();
        r();
        jgVar.setInputMethodMode(2);
        e();
        pl1 pl1Var = this.c;
        byte b = 1;
        pl1Var.setChoiceMode(1);
        sg.d(pl1Var, i);
        sg.c(pl1Var, i2);
        bh bhVar = this.S;
        int selectedItemPosition = bhVar.getSelectedItemPosition();
        pl1 pl1Var2 = this.c;
        if (jgVar.isShowing() && pl1Var2 != null) {
            pl1Var2.setListSelectionHidden(false);
            pl1Var2.setSelection(selectedItemPosition);
            if (pl1Var2.getChoiceMode() != 0) {
                pl1Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (isShowing || (viewTreeObserver = bhVar.getViewTreeObserver()) == null) {
            return;
        }
        qg qgVar = new qg(this, b);
        viewTreeObserver.addOnGlobalLayoutListener(qgVar);
        jgVar.setOnDismissListener(new xg(this, qgVar));
    }

    @Override // cx2, ah
    public final void o(ListAdapter listAdapter) {
        super.o(listAdapter);
        this.P = (vg) listAdapter;
    }

    public final void r() {
        int i;
        jg jgVar = this.K;
        Drawable background = jgVar.getBackground();
        bh bhVar = this.S;
        Rect rect = bhVar.l;
        if (background != null) {
            background.getPadding(rect);
            i = px6.a(bhVar) ? rect.right : -rect.left;
        } else {
            i = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = bhVar.getPaddingLeft();
        int paddingRight = bhVar.getPaddingRight();
        int width = bhVar.getWidth();
        int i2 = bhVar.h;
        if (i2 == -2) {
            int a = bhVar.a(this.P, jgVar.getBackground());
            int i3 = (bhVar.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (a > i3) {
                a = i3;
            }
            q(Math.max(a, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            q((width - paddingLeft) - paddingRight);
        } else {
            q(i2);
        }
        this.f = px6.a(bhVar) ? (((width - paddingRight) - this.e) - this.R) + i : paddingLeft + this.R + i;
    }
}
