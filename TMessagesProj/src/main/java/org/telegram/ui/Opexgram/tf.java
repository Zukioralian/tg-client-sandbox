package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

public final class tf implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final /* synthetic */ xf e;

    public tf(xf xfVar, Window.Callback callback) {
        this.e = xfVar;
        if (callback != null) {
            this.a = callback;
        } else {
            bq2.j("Window callback may not be null");
            throw null;
        }
    }

    public final void a(Window.Callback callback) {
        try {
            this.b = true;
            callback.onContentChanged();
        } finally {
            this.b = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.a.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.a.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        j67.a(this.a, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.c;
        Window.Callback callback = this.a;
        return z ? callback.dispatchKeyEvent(keyEvent) : this.e.k(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:

        if (r0 == false) goto L17;
     */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        boolean z;
        zl3 zl3Var;
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            xf xfVar = this.e;
            n67 r = xfVar.r();
            if (r != null) {
                m67 m67Var = r.i;
                if (m67Var == null || (zl3Var = m67Var.d) == null) {
                    z = false;
                } else {
                    zl3Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    z = zl3Var.performShortcut(keyCode, keyEvent, 0);
                }
            }
            wf wfVar = xfVar.R;
            if (wfVar == null || !xfVar.v(wfVar, keyEvent.getKeyCode(), keyEvent)) {
                if (xfVar.R == null) {
                    wf q = xfVar.q(0);
                    xfVar.w(q, keyEvent);
                    boolean v = xfVar.v(q, keyEvent.getKeyCode(), keyEvent);
                    q.k = false;
                    if (!v) {
                    }
                }
                return false;
            }
            wf wfVar2 = xfVar.R;
            if (wfVar2 != null) {
                wfVar2.l = true;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.b) {
            this.a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof zl3)) {
            return this.a.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.a.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.a.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        n67 r;
        b(i, menu);
        if (i == 108 && (r = this.e.r()) != null) {
            ArrayList arrayList = r.m;
            if (true != r.l) {
                r.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    be4.c();
                    return false;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.d) {
            this.a.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        xf xfVar = this.e;
        if (i != 108) {
            if (i == 0) {
                wf q = xfVar.q(i);
                if (q.m) {
                    xfVar.j(q, false);
                    return;
                }
                return;
            }
            return;
        }
        n67 r = xfVar.r();
        if (r != null) {
            ArrayList arrayList = r.m;
            if (r.l) {
                r.l = false;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    be4.c();
                }
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        k67.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        zl3 zl3Var = menu instanceof zl3 ? (zl3) menu : null;
        if (i == 0 && zl3Var == null) {
            return false;
        }
        if (zl3Var != null) {
            zl3Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (zl3Var != null) {
            zl3Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        zl3 zl3Var = this.e.q(0).h;
        if (zl3Var != null) {
            d(list, zl3Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return i67.a(this.a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.a.onWindowFocusChanged(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0195  */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        boolean z;
        ViewGroup viewGroup;
        xf xfVar = this.e;
        Context context = xfVar.e;
        if (!xfVar.z || i != 0) {
            return i67.b(this.a, callback, i);
        }
        ir5 ir5Var = new ir5(context, callback);
        v5 v5Var = xfVar.t;
        if (v5Var != null) {
            v5Var.b();
        }
        ni3 ni3Var = new ni3(xfVar, ir5Var);
        n67 r = xfVar.r();
        byte b = 1;
        if (r != null) {
            m67 m67Var = r.i;
            if (m67Var != null) {
                m67Var.b();
            }
            r.c.setHideOnContentScrollEnabled(false);
            r.f.e();
            m67 m67Var2 = new m67(r, r.f.getContext(), ni3Var);
            zl3 zl3Var = m67Var2.d;
            zl3Var.w();
            try {
                if (((ir5) m67Var2.e.b).z(m67Var2, zl3Var)) {
                    r.i = m67Var2;
                    m67Var2.h();
                    r.f.c(m67Var2);
                    r.a(true);
                } else {
                    m67Var2 = null;
                }
                xfVar.t = m67Var2;
            } finally {
                zl3Var.v();
            }
        }
        if (xfVar.t == null) {
            kx6 kx6Var = xfVar.y;
            if (kx6Var != null) {
                kx6Var.b();
            }
            v5 v5Var2 = xfVar.t;
            if (v5Var2 != null) {
                v5Var2.b();
            }
            if (xfVar.v == null) {
                if (xfVar.N) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(2130968585, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme newTheme = context.getResources().newTheme();
                        newTheme.setTo(theme);
                        newTheme.applyStyle(typedValue.resourceId, true);
                        i21 i21Var = new i21(context, 0);
                        i21Var.getTheme().setTo(newTheme);
                        context = i21Var;
                    }
                    xfVar.v = new ActionBarContextView(context);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, 2130968600);
                    xfVar.w = popupWindow;
                    popupWindow.setWindowLayoutType(2);
                    xfVar.w.setContentView(xfVar.v);
                    xfVar.w.setWidth(-1);
                    context.getTheme().resolveAttribute(2130968579, typedValue, true);
                    xfVar.v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    xfVar.w.setHeight(-2);
                    xfVar.x = new nf(xfVar, b);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) xfVar.F.findViewById(2131296319);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(xfVar.o()));
                        xfVar.v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (xfVar.v != null) {
                kx6 kx6Var2 = xfVar.y;
                if (kx6Var2 != null) {
                    kx6Var2.b();
                }
                xfVar.v.e();
                Context context2 = xfVar.v.getContext();
                ActionBarContextView actionBarContextView = xfVar.v;
                yy5 yy5Var = new yy5();
                yy5Var.c = context2;
                yy5Var.d = actionBarContextView;
                yy5Var.e = ni3Var;
                zl3 zl3Var2 = new zl3(actionBarContextView.getContext());
                zl3Var2.l = true;
                yy5Var.l = zl3Var2;
                zl3Var2.e = yy5Var;
                if (ir5Var.z(yy5Var, zl3Var2)) {
                    yy5Var.h();
                    xfVar.v.c(yy5Var);
                    xfVar.t = yy5Var;
                    if (xfVar.E && (viewGroup = xfVar.F) != null) {
                        WeakHashMap weakHashMap = mw6.a;
                        if (viewGroup.isLaidOut()) {
                            z = true;
                            ActionBarContextView actionBarContextView2 = xfVar.v;
                            if (z) {
                                actionBarContextView2.setAlpha(1.0f);
                                xfVar.v.setVisibility(0);
                                if (xfVar.v.getParent() instanceof View) {
                                    View view = (View) xfVar.v.getParent();
                                    WeakHashMap weakHashMap2 = mw6.a;
                                    cw6.c(view);
                                }
                            } else {
                                actionBarContextView2.setAlpha(0.0f);
                                kx6 a = mw6.a(xfVar.v);
                                a.a(1.0f);
                                xfVar.y = a;
                                a.d(new of(xfVar, b));
                            }
                            if (xfVar.w != null) {
                                xfVar.f.getDecorView().post(xfVar.x);
                            }
                        }
                    }
                    z = false;
                    ActionBarContextView actionBarContextView22 = xfVar.v;
                    if (z) {
                    }
                    if (xfVar.w != null) {
                    }
                } else {
                    xfVar.t = null;
                }
            }
            xfVar.y();
            xfVar.t = xfVar.t;
        }
        xfVar.y();
        v5 v5Var3 = xfVar.t;
        if (v5Var3 != null) {
            return ir5Var.o(v5Var3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
