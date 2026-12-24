package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.WeakHashMap;

public final class az5 extends jm3 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public boolean F;
    public final Context b;
    public final zl3 c;
    public final wl3 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final rm3 l;
    public km3 r;
    public View s;
    public View t;
    public sm3 v;
    public ViewTreeObserver w;
    public boolean x;
    public boolean y;
    public int z;
    public final qg n = new qg(this, (byte) (4));
    public final ja0 p = new ja0(this, (byte) (3));
    public int E = 0;

    public az5(Context context, zl3 zl3Var, View view, int i, boolean z) {
        this.b = context;
        this.c = zl3Var;
        this.e = z;
        this.d = new wl3(zl3Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.s = view;
        this.l = new rm3(context, null, i);
        zl3Var.b(this, context);
    }

    @Override // xu5
    public final boolean a() {
        return !this.x && this.l.K.isShowing();
    }

    @Override // tm3
    public final boolean b(fa6 fa6Var) {
        boolean z;
        if (fa6Var.hasVisibleItems()) {
            mm3 mm3Var = new mm3(this.b, fa6Var, this.t, this.e, this.h, 0);
            sm3 sm3Var = this.v;
            mm3Var.h = sm3Var;
            jm3 jm3Var = mm3Var.i;
            if (jm3Var != null) {
                jm3Var.g(sm3Var);
            }
            int size = fa6Var.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = fa6Var.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            mm3Var.g = z;
            jm3 jm3Var2 = mm3Var.i;
            if (jm3Var2 != null) {
                jm3Var2.n(z);
            }
            mm3Var.j = this.r;
            this.r = null;
            this.c.c(false);
            rm3 rm3Var = this.l;
            int i2 = rm3Var.f;
            int n = rm3Var.n();
            int i3 = this.E;
            View view = this.s;
            WeakHashMap weakHashMap = mw6.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.s.getWidth();
            }
            if (!mm3Var.b()) {
                if (mm3Var.e != null) {
                    mm3Var.d(i2, n, true, true);
                }
            }
            sm3 sm3Var2 = this.v;
            if (sm3Var2 != null) {
                sm3Var2.K(fa6Var);
            }
            return true;
        }
        return false;
    }

    @Override // tm3
    public final void c(zl3 zl3Var, boolean z) {
        if (zl3Var == this.c) {
            dismiss();
            sm3 sm3Var = this.v;
            if (sm3Var != null) {
                sm3Var.c(zl3Var, z);
            }
        }
    }

    @Override // tm3
    public final boolean d() {
        return false;
    }

    @Override // xu5
    public final void dismiss() {
        if (a()) {
            this.l.dismiss();
        }
    }

    @Override // xu5
    public final void e() {
        View view;
        if (a()) {
            return;
        }
        if (this.x || (view = this.s) == null) {
            le6.f("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.t = view;
        rm3 rm3Var = this.l;
        jg jgVar = rm3Var.K;
        jg jgVar2 = rm3Var.K;
        jgVar.setOnDismissListener(this);
        rm3Var.x = this;
        rm3Var.J = true;
        jgVar2.setFocusable(true);
        View view2 = this.t;
        boolean z = this.w == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.w = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.n);
        }
        view2.addOnAttachStateChangeListener(this.p);
        rm3Var.w = view2;
        rm3Var.s = this.E;
        boolean z2 = this.y;
        Context context = this.b;
        wl3 wl3Var = this.d;
        if (!z2) {
            this.z = jm3.l(wl3Var, context, this.f);
            this.y = true;
        }
        rm3Var.q(this.z);
        jgVar2.setInputMethodMode(2);
        Rect rect = this.a;
        rm3Var.I = rect != null ? new Rect(rect) : null;
        rm3Var.e();
        pl1 pl1Var = rm3Var.c;
        pl1Var.setOnKeyListener(this);
        if (this.F) {
            zl3 zl3Var = this.c;
            if (zl3Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) pl1Var, false);
                TextView textView = (TextView) frameLayout.findViewById(R.id.title);
                if (textView != null) {
                    textView.setText(zl3Var.m);
                }
                frameLayout.setEnabled(false);
                pl1Var.addHeaderView(frameLayout, null, false);
            }
        }
        rm3Var.o(wl3Var);
        rm3Var.e();
    }

    @Override // tm3
    public final void g(sm3 sm3Var) {
        this.v = sm3Var;
    }

    @Override // xu5
    public final pl1 getListView() {
        return this.l.c;
    }

    @Override // tm3
    public final void i() {
        this.y = false;
        wl3 wl3Var = this.d;
        if (wl3Var != null) {
            wl3Var.notifyDataSetChanged();
        }
    }

    @Override // jm3
    public final void m(View view) {
        this.s = view;
    }

    @Override // jm3
    public final void n(boolean z) {
        this.d.c = z;
    }

    @Override // jm3
    public final void o(int i) {
        this.E = i;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.x = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.w;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.w = this.t.getViewTreeObserver();
            }
            this.w.removeGlobalOnLayoutListener(this.n);
            this.w = null;
        }
        this.t.removeOnAttachStateChangeListener(this.p);
        km3 km3Var = this.r;
        if (km3Var != null) {
            km3Var.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // jm3
    public final void p(int i) {
        this.l.f = i;
    }

    @Override // jm3
    public final void q(PopupWindow.OnDismissListener onDismissListener) {
        this.r = (km3) onDismissListener;
    }

    @Override // jm3
    public final void r(boolean z) {
        this.F = z;
    }

    @Override // jm3
    public final void s(int i) {
        this.l.j(i);
    }
}
