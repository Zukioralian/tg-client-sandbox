package org.telegram.ui.Opexgram;
import android.R;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;

public abstract class zf extends hy0 {
    public xf c;
    public final yf d;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [yf] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zf(ContextThemeWrapper contextThemeWrapper, int i) {
        super(contextThemeWrapper, r2);
        int i2;
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(2130968755, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = i;
        }
        this.d = new kq2() { // from class: yf
            @Override // kq2
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return zf.this.d(keyEvent);
            }
        };
        mf c = c();
        if (i == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(2130968755, typedValue2, true);
            i = typedValue2.resourceId;
        }
        ((xf) c).Y = i;
        c.b();
    }

    @Override // hy0, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        xf xfVar = (xf) c();
        xfVar.m();
        ((ViewGroup) xfVar.F.findViewById(R.id.content)).addView(view, layoutParams);
        xfVar.h.a(xfVar.f.getCallback());
    }

    public final mf c() {
        xf xfVar = this.c;
        if (xfVar != null) {
            return xfVar;
        }
        int i = mf.a;
        xf xfVar2 = new xf(this, this);
        this.c = xfVar2;
        return xfVar2;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        xf xfVar = (xf) c();
        zf zfVar = xfVar.d;
        if (xfVar.d0) {
            xfVar.f.getDecorView().removeCallbacks(xfVar.f0);
        }
        xfVar.V = true;
        if (xfVar.X != -100) {
            zf zfVar2 = xfVar.d;
        }
        xf.m0.remove(xfVar.d.getClass().getName());
        uf ufVar = xfVar.b0;
        if (ufVar != null) {
            ufVar.c();
        }
        uf ufVar2 = xfVar.c0;
        if (ufVar2 != null) {
            ufVar2.c();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return us8.a(this.d, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        xf xfVar = (xf) c();
        xfVar.m();
        return xfVar.f.findViewById(i);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        xf xfVar = (xf) c();
        if (xfVar.l != null) {
            xfVar.r().getClass();
            xfVar.s(0);
        }
    }

    @Override // hy0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        xf xfVar = (xf) c();
        LayoutInflater from = LayoutInflater.from(xfVar.e);
        if (from.getFactory() == null) {
            from.setFactory2(xfVar);
        } else if (!(from.getFactory2() instanceof xf)) {
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
        super.onCreate(bundle);
        c().b();
    }

    @Override // hy0, android.app.Dialog
    public final void onStop() {
        mx6 mx6Var;
        super.onStop();
        n67 r = ((xf) c()).r();
        if (r == null || (mx6Var = r.s) == null) {
            return;
        }
        mx6Var.a();
    }

    @Override // hy0, android.app.Dialog
    public final void setContentView(int i) {
        xf xfVar = (xf) c();
        xfVar.m();
        ViewGroup viewGroup = (ViewGroup) xfVar.F.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(xfVar.e).inflate(i, viewGroup);
        xfVar.h.a(xfVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        mf c = c();
        String string = getContext().getString(i);
        xf xfVar = (xf) c;
        xfVar.n = string;
        ActionBarOverlayLayout actionBarOverlayLayout = xfVar.p;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(string);
            return;
        }
        n67 n67Var = xfVar.l;
        if (n67Var == null) {
            TextView textView = xfVar.G;
            if (textView != null) {
                textView.setText(string);
                return;
            }
            return;
        }
        ok6 ok6Var = (ok6) n67Var.e;
        if (ok6Var.g) {
            return;
        }
        Toolbar toolbar = ok6Var.a;
        ok6Var.h = string;
        if ((ok6Var.b & 8) != 0) {
            toolbar.setTitle(string);
            if (ok6Var.g) {
                mw6.m(toolbar.getRootView(), string);
            }
        }
    }

    @Override // hy0, android.app.Dialog
    public final void setContentView(View view) {
        xf xfVar = (xf) c();
        xfVar.m();
        ViewGroup viewGroup = (ViewGroup) xfVar.F.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        xfVar.h.a(xfVar.f.getCallback());
    }

    @Override // hy0, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        xf xfVar = (xf) c();
        xfVar.m();
        ViewGroup viewGroup = (ViewGroup) xfVar.F.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        xfVar.h.a(xfVar.f.getCallback());
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        xf xfVar = (xf) c();
        xfVar.n = charSequence;
        ActionBarOverlayLayout actionBarOverlayLayout = xfVar.p;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setWindowTitle(charSequence);
            return;
        }
        n67 n67Var = xfVar.l;
        if (n67Var != null) {
            ok6 ok6Var = (ok6) n67Var.e;
            if (ok6Var.g) {
                return;
            }
            Toolbar toolbar = ok6Var.a;
            ok6Var.h = charSequence;
            if ((ok6Var.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (ok6Var.g) {
                    mw6.m(toolbar.getRootView(), charSequence);
                    return;
                }
                return;
            }
            return;
        }
        TextView textView = xfVar.G;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
