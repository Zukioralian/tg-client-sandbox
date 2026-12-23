package org.telegram.ui.Opexgram;
import android.R;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;

public final class xf extends mf implements xl3, LayoutInflater.Factory2 {
    public static final nv5 m0 = new nv5(0);
    public static final int[] n0 = {android.R.attr.windowBackground};
    public static final boolean o0 = !"robolectric".equals(Build.FINGERPRINT);
    public boolean E;
    public ViewGroup F;
    public TextView G;
    public View H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public wf[] Q;
    public wf R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public Configuration W;
    public final int X;
    public int Y;
    public int Z;
    public boolean a0;
    public uf b0;
    public uf c0;
    public final zf d;
    public boolean d0;
    public final Context e;
    public int e0;
    public Window f;
    public final nf f0;
    public boolean g0;
    public tf h;
    public Rect h0;
    public Rect i0;
    public xh j0;
    public OnBackInvokedDispatcher k0;
    public n67 l;
    public OnBackInvokedCallback l0;
    public CharSequence n;
    public ActionBarOverlayLayout p;
    public vg5 r;
    public w72 s;
    public v5 t;
    public ActionBarContextView v;
    public PopupWindow w;
    public nf x;
    public kx6 y;
    public final boolean z;

    public xf(zf zfVar, zf zfVar2) {
        Context context = zfVar.getContext();
        Window window = zfVar.getWindow();
        this.y = null;
        this.z = true;
        this.X = -100;
        this.f0 = new nf(this, (byte) 0);
        this.e = context;
        this.d = zfVar;
        while (context != null && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (this.X == -100) {
            String name = this.d.getClass().getName();
            nv5 nv5Var = m0;
            Integer num = (Integer) nv5Var.get(name);
            if (num != null) {
                this.X = num.intValue();
                nv5Var.remove(this.d.getClass().getName());
            }
        }
        if (window != null) {
            f(window);
        }
        bg.c();
    }

    @Override // xl3
    public final boolean a(zl3 zl3Var, MenuItem menuItem) {
        wf wfVar;
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.V) {
            zl3 k = zl3Var.k();
            wf[] wfVarArr = this.Q;
            int length = wfVarArr != null ? wfVarArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    wfVar = wfVarArr[i];
                    if (wfVar != null && wfVar.h == k) {
                        break;
                    }
                    i++;
                } else {
                    wfVar = null;
                    break;
                }
            }
            if (wfVar != null) {
                return callback.onMenuItemSelected(wfVar.a, menuItem);
            }
        }
        return false;
    }

    @Override // mf
    public final void b() {
        this.T = true;
        e(false);
        n();
        this.W = new Configuration(this.e.getResources().getConfiguration());
        this.U = true;
    }

    @Override // mf
    public final boolean d(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.O && i == 108) {
            return false;
        }
        if (this.K && i == 1) {
            this.K = false;
        }
        if (i == 1) {
            x();
            this.O = true;
            return true;
        }
        if (i == 2) {
            x();
            this.I = true;
            return true;
        }
        if (i == 5) {
            x();
            this.J = true;
            return true;
        }
        if (i == 10) {
            x();
            this.M = true;
            return true;
        }
        if (i == 108) {
            x();
            this.K = true;
            return true;
        }
        if (i != 109) {
            return this.f.requestFeature(i);
        }
        x();
        this.L = true;
        return true;
    }

    public final boolean e(boolean z) {
        Object obj;
        boolean z2 = false;
        if (this.V) {
            return false;
        }
        int i = this.X;
        if (i == -100) {
            i = mf.a;
        }
        Context context = this.e;
        int i2 = -1;
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            le6.f("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return false;
                        }
                        uf ufVar = this.c0;
                        if (ufVar == null) {
                            ufVar = new uf(this, context);
                            this.c0 = ufVar;
                        }
                        i2 = ufVar.f();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    i2 = p(context).f();
                }
            }
            i2 = i;
        }
        int i3 = i2 != 1 ? i2 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration = new Configuration();
        configuration.fontScale = 0.0f;
        configuration.uiMode = i3 | (configuration.uiMode & (-49));
        this.a0 = true;
        Configuration configuration2 = this.W;
        if (configuration2 == null) {
            configuration2 = context.getResources().getConfiguration();
        }
        int i4 = configuration2.uiMode & 48;
        int i5 = configuration.uiMode & 48;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 24) {
            qf.b(configuration2);
        } else {
            gz2.b(pf.a(configuration2.locale));
        }
        if ((i4 != i5 ? (char) 512 : (char) 0) != 0) {
            Resources resources = context.getResources();
            Configuration configuration3 = new Configuration(resources.getConfiguration());
            configuration3.uiMode = i5 | (resources.getConfiguration().uiMode & (-49));
            Object obj2 = null;
            resources.updateConfiguration(configuration3, null);
            if (i6 < 26 && i6 < 28) {
                if (i6 >= 24) {
                    if (!xz8.h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            xz8.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e);
                        }
                        xz8.h = true;
                    }
                    Field field = xz8.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e2) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e2);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!xz8.b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    xz8.a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e3) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e3);
                                }
                                xz8.b = true;
                            }
                            Field field2 = xz8.a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e4) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e4);
                                }
                            }
                            if (obj2 != null) {
                                xz8.a(obj2);
                            }
                        }
                    }
                } else {
                    if (!xz8.b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            xz8.a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e5) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e5);
                        }
                        xz8.b = true;
                    }
                    Field field3 = xz8.a;
                    if (field3 != null) {
                        try {
                            obj2 = field3.get(resources);
                        } catch (IllegalAccessException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e6);
                        }
                    }
                    if (obj2 != null) {
                        xz8.a(obj2);
                    }
                }
            }
            int i7 = this.Y;
            if (i7 != 0) {
                context.setTheme(i7);
                context.getTheme().applyStyle(this.Y, true);
            }
            z2 = true;
        }
        if (i == 0) {
            p(context).j();
        } else {
            uf ufVar2 = this.b0;
            if (ufVar2 != null) {
                ufVar2.c();
            }
        }
        uf ufVar3 = this.c0;
        if (i == 3) {
            if (ufVar3 == null) {
                ufVar3 = new uf(this, context);
                this.c0 = ufVar3;
            }
            ufVar3.j();
        } else if (ufVar3 != null) {
            ufVar3.c();
        }
        return z2;
    }

    public final void f(Window window) {
        Drawable drawable;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        int resourceId;
        if (this.f != null) {
            le6.f("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof tf) {
            le6.f("AppCompat has already installed itself into the Window");
            return;
        }
        tf tfVar = new tf(this, callback);
        this.h = tfVar;
        window.setCallback(tfVar);
        Context context = this.e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, n0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = null;
        } else {
            bg a = bg.a();
            synchronized (a) {
                drawable = a.a.g(context, resourceId, true);
            }
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.f = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.k0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.l0) != null) {
            sf.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.l0 = null;
        }
        this.k0 = null;
        y();
    }

    public final void g(int i, wf wfVar, zl3 zl3Var) {
        if (zl3Var == null) {
            if (wfVar == null && i >= 0) {
                wf[] wfVarArr = this.Q;
                if (i < wfVarArr.length) {
                    wfVar = wfVarArr[i];
                }
            }
            if (wfVar != null) {
                zl3Var = wfVar.h;
            }
        }
        if ((wfVar == null || wfVar.m) && !this.V) {
            tf tfVar = this.h;
            Window.Callback callback = this.f.getCallback();
            tfVar.getClass();
            try {
                tfVar.d = true;
                callback.onPanelClosed(i, zl3Var);
            } finally {
                tfVar.d = false;
            }
        }
    }

    public final void h(zl3 zl3Var) {
        r5 r5Var;
        if (this.P) {
            return;
        }
        this.P = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.p;
        actionBarOverlayLayout.e();
        ActionMenuView actionMenuView = ((ok6) actionBarOverlayLayout.e).a.a;
        if (actionMenuView != null && (r5Var = actionMenuView.F) != null) {
            r5Var.e();
            o5 o5Var = r5Var.F;
            if (o5Var != null && o5Var.b()) {
                o5Var.i.dismiss();
            }
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !this.V) {
            callback.onPanelClosed(108, zl3Var);
        }
        this.P = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:

        if (r6.k() != false) goto L20;
     */
    @Override // xl3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(zl3 zl3Var) {
        ActionMenuView actionMenuView;
        r5 r5Var;
        r5 r5Var2;
        r5 r5Var3;
        ActionBarOverlayLayout actionBarOverlayLayout = this.p;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.e();
            Toolbar toolbar = ((ok6) actionBarOverlayLayout.e).a;
            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.E) {
                if (ViewConfiguration.get(this.e).hasPermanentMenuKey()) {
                    ActionBarOverlayLayout actionBarOverlayLayout2 = this.p;
                    actionBarOverlayLayout2.e();
                    ActionMenuView actionMenuView2 = ((ok6) actionBarOverlayLayout2.e).a.a;
                    if (actionMenuView2 != null) {
                        r5 r5Var4 = actionMenuView2.F;
                        if (r5Var4 != null) {
                            if (r5Var4.G == null) {
                            }
                        }
                    }
                }
                Window.Callback callback = this.f.getCallback();
                ActionBarOverlayLayout actionBarOverlayLayout3 = this.p;
                actionBarOverlayLayout3.e();
                ActionMenuView actionMenuView3 = ((ok6) actionBarOverlayLayout3.e).a.a;
                if (actionMenuView3 != null && (r5Var2 = actionMenuView3.F) != null && r5Var2.k()) {
                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.p;
                    actionBarOverlayLayout4.e();
                    ActionMenuView actionMenuView4 = ((ok6) actionBarOverlayLayout4.e).a.a;
                    if (actionMenuView4 != null && (r5Var3 = actionMenuView4.F) != null) {
                        r5Var3.e();
                    }
                    if (this.V) {
                        return;
                    }
                    callback.onPanelClosed(108, q(0).h);
                    return;
                }
                if (callback == null || this.V) {
                    return;
                }
                if (this.d0 && (this.e0 & 1) != 0) {
                    View decorView = this.f.getDecorView();
                    nf nfVar = this.f0;
                    decorView.removeCallbacks(nfVar);
                    nfVar.run();
                }
                wf q = q(0);
                zl3 zl3Var2 = q.h;
                if (zl3Var2 == null || q.o || !callback.onPreparePanel(0, q.g, zl3Var2)) {
                    return;
                }
                callback.onMenuOpened(108, q.h);
                ActionBarOverlayLayout actionBarOverlayLayout5 = this.p;
                actionBarOverlayLayout5.e();
                ActionMenuView actionMenuView5 = ((ok6) actionBarOverlayLayout5.e).a.a;
                if (actionMenuView5 == null || (r5Var = actionMenuView5.F) == null) {
                    return;
                }
                r5Var.l();
                return;
            }
        }
        wf q2 = q(0);
        q2.n = true;
        j(q2, false);
        u(q2, null);
    }

    public final void j(wf wfVar, boolean z) {
        vf vfVar;
        ActionBarOverlayLayout actionBarOverlayLayout;
        r5 r5Var;
        if (z && wfVar.a == 0 && (actionBarOverlayLayout = this.p) != null) {
            actionBarOverlayLayout.e();
            ActionMenuView actionMenuView = ((ok6) actionBarOverlayLayout.e).a.a;
            if (actionMenuView != null && (r5Var = actionMenuView.F) != null && r5Var.k()) {
                h(wfVar.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.e.getSystemService("window");
        if (windowManager != null && wfVar.m && (vfVar = wfVar.e) != null) {
            windowManager.removeView(vfVar);
            if (z) {
                g(wfVar.a, wfVar, null);
            }
        }
        wfVar.k = false;
        wfVar.l = false;
        wfVar.m = false;
        wfVar.f = null;
        wfVar.n = true;
        if (this.R == wfVar) {
            this.R = null;
        }
        if (wfVar.a == 0) {
            y();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:

        if (r4.dispatchKeyEvent(r7) != false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00cf, code lost:

        if (r6.e() != false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00f3, code lost:

        if (r6.l() != false) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(KeyEvent keyEvent) {
        View decorView;
        boolean z;
        boolean z2;
        ActionMenuView actionMenuView;
        r5 r5Var;
        zf zfVar = this.d;
        if ((!(zfVar instanceof kq2) && !yz4.z(zfVar)) || (decorView = this.f.getDecorView()) == null || !mw6.d(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                tf tfVar = this.h;
                Window.Callback callback = this.f.getCallback();
                tfVar.getClass();
                try {
                    tfVar.c = true;
                } finally {
                    tfVar.c = false;
                }
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyEvent.getAction() == 0) {
                if (keyCode == 4) {
                    this.S = (keyEvent.getFlags() & ConnectionsManager.RequestFlagNeedQuickAck) != 0;
                    return false;
                }
                if (keyCode == 82) {
                    if (keyEvent.getRepeatCount() == 0) {
                        wf q = q(0);
                        if (!q.m) {
                            w(q, keyEvent);
                            return true;
                        }
                    }
                }
                return false;
            }
            if (keyCode != 4) {
                if (keyCode == 82) {
                    if (this.t == null) {
                        wf q2 = q(0);
                        ActionBarOverlayLayout actionBarOverlayLayout = this.p;
                        Context context = this.e;
                        if (actionBarOverlayLayout != null) {
                            actionBarOverlayLayout.e();
                            Toolbar toolbar = ((ok6) actionBarOverlayLayout.e).a;
                            if (toolbar.getVisibility() == 0 && (actionMenuView = toolbar.a) != null && actionMenuView.E && !ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                ActionBarOverlayLayout actionBarOverlayLayout2 = this.p;
                                actionBarOverlayLayout2.e();
                                ActionMenuView actionMenuView2 = ((ok6) actionBarOverlayLayout2.e).a.a;
                                if (actionMenuView2 == null || (r5Var = actionMenuView2.F) == null || !r5Var.k()) {
                                    if (!this.V && w(q2, keyEvent)) {
                                        ActionBarOverlayLayout actionBarOverlayLayout3 = this.p;
                                        actionBarOverlayLayout3.e();
                                        ActionMenuView actionMenuView3 = ((ok6) actionBarOverlayLayout3.e).a.a;
                                        if (actionMenuView3 != null) {
                                            r5 r5Var2 = actionMenuView3.F;
                                            if (r5Var2 != null) {
                                            }
                                        }
                                    }
                                    z = false;
                                } else {
                                    ActionBarOverlayLayout actionBarOverlayLayout4 = this.p;
                                    actionBarOverlayLayout4.e();
                                    ActionMenuView actionMenuView4 = ((ok6) actionBarOverlayLayout4.e).a.a;
                                    if (actionMenuView4 != null) {
                                        r5 r5Var3 = actionMenuView4.F;
                                        if (r5Var3 != null) {
                                        }
                                    }
                                    z = false;
                                }
                                if (z) {
                                    AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                    if (audioManager != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                    Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                    return true;
                                }
                            }
                        }
                        boolean z3 = q2.m;
                        if (z3 || q2.l) {
                            j(q2, true);
                            z = z3;
                            if (z) {
                            }
                        } else {
                            if (q2.k) {
                                if (q2.o) {
                                    q2.k = false;
                                    z2 = w(q2, keyEvent);
                                } else {
                                    z2 = true;
                                }
                                if (z2) {
                                    u(q2, keyEvent);
                                    z = true;
                                    if (z) {
                                    }
                                }
                            }
                            z = false;
                            if (z) {
                            }
                        }
                    }
                }
                return false;
            }
            if (!t()) {
                return false;
            }
        }
        return true;
    }

    public final void l(int i) {
        wf q = q(i);
        if (q.h != null) {
            Bundle bundle = new Bundle();
            q.h.t(bundle);
            if (bundle.size() > 0) {
                q.p = bundle;
            }
            q.h.w();
            q.h.clear();
        }
        q.o = true;
        q.n = true;
        if ((i == 108 || i == 0) && this.p != null) {
            wf q2 = q(0);
            q2.k = false;
            w(q2, null);
        }
    }

    public final void m() {
        ViewGroup viewGroup;
        if (this.E) {
            return;
        }
        Context context = this.e;
        int[] iArr = w75.j;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!obtainStyledAttributes.hasValue(117)) {
            obtainStyledAttributes.recycle();
            le6.f("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (obtainStyledAttributes.getBoolean(126, false)) {
            d(1);
        } else if (obtainStyledAttributes.getBoolean(117, false)) {
            d(108);
        }
        if (obtainStyledAttributes.getBoolean(118, false)) {
            d(109);
        }
        if (obtainStyledAttributes.getBoolean(119, false)) {
            d(10);
        }
        this.N = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
        n();
        this.f.getDecorView();
        LayoutInflater from = LayoutInflater.from(context);
        if (this.O) {
            viewGroup = this.M ? (ViewGroup) from.inflate(2131492886, (ViewGroup) null) : (ViewGroup) from.inflate(2131492885, (ViewGroup) null);
        } else if (this.N) {
            viewGroup = (ViewGroup) from.inflate(2131492876, (ViewGroup) null);
            this.L = false;
            this.K = false;
        } else if (this.K) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(2130968585, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new i21(context, typedValue.resourceId) : context).inflate(2131492887, (ViewGroup) null);
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) viewGroup.findViewById(2131296413);
            this.p = actionBarOverlayLayout;
            actionBarOverlayLayout.setWindowCallback(this.f.getCallback());
            if (this.L) {
                this.p.d(109);
            }
            if (this.I) {
                this.p.d(2);
            }
            if (this.J) {
                this.p.d(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.K + ", windowActionBarOverlay: " + this.L + ", android:windowIsFloating: " + this.N + ", windowActionModeOverlay: " + this.M + ", windowNoTitle: " + this.O + " }");
        }
        j53 j53Var = new j53((Object) this, (byte) 3);
        WeakHashMap weakHashMap = mw6.a;
        ew6.j(viewGroup, j53Var);
        if (this.p == null) {
            this.G = (TextView) viewGroup.findViewById(2131296715);
        }
        Method method = px6.a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, null);
        } catch (IllegalAccessException e) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(2131296306);
        ViewGroup viewGroup2 = (ViewGroup) this.f.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new zd7(this));
        this.F = viewGroup;
        CharSequence charSequence = this.n;
        if (!TextUtils.isEmpty(charSequence)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.p;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setWindowTitle(charSequence);
            } else {
                n67 n67Var = this.l;
                if (n67Var != null) {
                    ok6 ok6Var = (ok6) n67Var.e;
                    if (!ok6Var.g) {
                        Toolbar toolbar = ok6Var.a;
                        ok6Var.h = charSequence;
                        if ((ok6Var.b & 8) != 0) {
                            toolbar.setTitle(charSequence);
                            if (ok6Var.g) {
                                mw6.m(toolbar.getRootView(), charSequence);
                            }
                        }
                    }
                } else {
                    TextView textView = this.G;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.F.findViewById(R.id.content);
        View decorView = this.f.getDecorView();
        contentFrameLayout2.h.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = mw6.a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        obtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        obtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (obtainStyledAttributes2.hasValue(122)) {
            obtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (obtainStyledAttributes2.hasValue(123)) {
            obtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (obtainStyledAttributes2.hasValue(120)) {
            obtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (obtainStyledAttributes2.hasValue(121)) {
            obtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        obtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.E = true;
        wf q = q(0);
        if (this.V || q.h != null) {
            return;
        }
        s(108);
    }

    public final void n() {
        if (this.f != null) {
            return;
        }
        le6.f("We have not been given a Window");
    }

    public final Context o() {
        Context context;
        n67 r = r();
        if (r != null) {
            if (r.b == null) {
                TypedValue typedValue = new TypedValue();
                r.a.getTheme().resolveAttribute(2130968586, typedValue, true);
                int i = typedValue.resourceId;
                if (i != 0) {
                    r.b = new ContextThemeWrapper(r.a, i);
                } else {
                    r.b = r.a;
                }
            }
            context = r.b;
        } else {
            context = null;
        }
        return context == null ? this.e : context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x00fd, code lost:

        if (r10.equals("ImageButton") == false) goto L66;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View lgVar;
        xh xhVar = this.j0;
        View view2 = null;
        if (xhVar == null) {
            int[] iArr = w75.j;
            Context context2 = this.e;
            String string = context2.obtainStyledAttributes(iArr).getString(116);
            if (string == null) {
                xhVar = new xh();
                this.j0 = xhVar;
            } else {
                try {
                    xh xhVar2 = (xh) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                    this.j0 = xhVar2;
                    xhVar = xhVar2;
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    xhVar = new xh();
                    this.j0 = xhVar;
                }
            }
        }
        int i = bu6.a;
        xhVar.getClass();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, w75.y, 0, 0);
        char c = 4;
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        obtainStyledAttributes.recycle();
        Context i21Var = (resourceId == 0 || ((context instanceof i21) && ((i21) context).a == resourceId)) ? context : new i21(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -937446323:
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                lgVar = new lg(i21Var, attributeSet);
                break;
            case 1:
                lgVar = new kf(i21Var, attributeSet);
                break;
            case 2:
                lgVar = new ig(i21Var, attributeSet);
                break;
            case 3:
                lgVar = new nh(i21Var, attributeSet);
                break;
            case 4:
                lgVar = new fg(i21Var, attributeSet, 2130968812);
                break;
            case 5:
                lgVar = new ng(i21Var, attributeSet);
                break;
            case 6:
                lgVar = new bh(i21Var, attributeSet);
                break;
            case 7:
                lgVar = new kg(i21Var, attributeSet);
                break;
            case '\b':
                lgVar = new vh(i21Var, attributeSet);
                break;
            case '\t':
                lgVar = new hg(i21Var, attributeSet, 0);
                break;
            case '\n':
                lgVar = new ff(i21Var, attributeSet);
                break;
            case 11:
                lgVar = new jf(i21Var, attributeSet);
                break;
            case '\f':
                lgVar = new dg(i21Var, attributeSet);
                break;
            case '\r':
                lgVar = new hf(i21Var, attributeSet);
                break;
            default:
                lgVar = null;
                break;
        }
        if (lgVar == null && context != i21Var) {
            Object[] objArr = xhVar.a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = i21Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = xh.g;
                        if (i2 < 3) {
                            View a = xhVar.a(i21Var, str, strArr[i2]);
                            if (a != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = a;
                            } else {
                                i2++;
                            }
                        }
                    }
                } else {
                    View a2 = xhVar.a(i21Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = a2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            lgVar = view2;
        }
        if (lgVar != null) {
            Context context3 = lgVar.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = mw6.a;
                if (lgVar.hasOnClickListeners()) {
                    TypedArray obtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, xh.c);
                    String string2 = obtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        lgVar.setOnClickListener(new wh(lgVar, string2));
                    }
                    obtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray obtainStyledAttributes3 = i21Var.obtainStyledAttributes(attributeSet, xh.d);
                if (obtainStyledAttributes3.hasValue(0)) {
                    boolean z = obtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = mw6.a;
                    new aw6(2131296685, Boolean.class, 0, 28, (byte) 2).a(lgVar, Boolean.valueOf(z));
                }
                obtainStyledAttributes3.recycle();
                TypedArray obtainStyledAttributes4 = i21Var.obtainStyledAttributes(attributeSet, xh.e);
                if (obtainStyledAttributes4.hasValue(0)) {
                    mw6.m(lgVar, obtainStyledAttributes4.getString(0));
                }
                obtainStyledAttributes4.recycle();
                TypedArray obtainStyledAttributes5 = i21Var.obtainStyledAttributes(attributeSet, xh.f);
                if (obtainStyledAttributes5.hasValue(0)) {
                    boolean z2 = obtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = mw6.a;
                    new aw6(2131296691, Boolean.class, 0, 28, (byte) 0).a(lgVar, Boolean.valueOf(z2));
                }
                obtainStyledAttributes5.recycle();
            }
        }
        return lgVar;
    }

    public final vd1 p(Context context) {
        uf ufVar = this.b0;
        if (ufVar == null) {
            pw3 pw3Var = pw3.e;
            if (pw3Var == null) {
                Context applicationContext = context.getApplicationContext();
                pw3Var = new pw3(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
                pw3.e = pw3Var;
            }
            ufVar = new uf(this, pw3Var);
            this.b0 = ufVar;
        }
        return ufVar;
    }

    public final wf q(int i) {
        wf[] wfVarArr = this.Q;
        if (wfVarArr == null || wfVarArr.length <= i) {
            wf[] wfVarArr2 = new wf[i + 1];
            if (wfVarArr != null) {
                System.arraycopy(wfVarArr, 0, wfVarArr2, 0, wfVarArr.length);
            }
            this.Q = wfVarArr2;
            wfVarArr = wfVarArr2;
        }
        wf wfVar = wfVarArr[i];
        if (wfVar != null) {
            return wfVar;
        }
        wf wfVar2 = new wf();
        wfVar2.a = i;
        wfVar2.n = false;
        wfVarArr[i] = wfVar2;
        return wfVar2;
    }

    public final n67 r() {
        n67 n67Var;
        m();
        if (this.K && (n67Var = this.l) == null) {
            zf zfVar = this.d;
            if (yz4.z(zfVar)) {
                n67Var = new n67(zfVar);
                this.l = n67Var;
            }
            if (n67Var != null) {
                n67Var.c(this.g0);
            }
        }
        return this.l;
    }

    public final void s(int i) {
        this.e0 |= 1 << i;
        if (this.d0) {
            return;
        }
        View decorView = this.f.getDecorView();
        WeakHashMap weakHashMap = mw6.a;
        decorView.postOnAnimation(this.f0);
        this.d0 = true;
    }

    public final boolean t() {
        sa1 sa1Var;
        jk6 jk6Var;
        boolean z = this.S;
        this.S = false;
        wf q = q(0);
        if (!q.m) {
            v5 v5Var = this.t;
            if (v5Var != null) {
                v5Var.b();
                return true;
            }
            n67 r = r();
            if (r == null || (sa1Var = r.e) == null || (jk6Var = ((ok6) sa1Var).a.a0) == null || jk6Var.b == null) {
                return false;
            }
            jk6 jk6Var2 = ((ok6) sa1Var).a.a0;
            em3 em3Var = jk6Var2 == null ? null : jk6Var2.b;
            if (em3Var != null) {
                em3Var.collapseActionView();
            }
        } else if (!z) {
            j(q, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x014e, code lost:

        if (r5.getCount() > 0) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0133, code lost:

        if (r15 != null) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(wf wfVar, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        boolean z = wfVar.m;
        int i2 = wfVar.a;
        if (z || this.V) {
            return;
        }
        Context context = this.e;
        if (i2 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.f.getCallback();
        if (callback != null && !callback.onMenuOpened(i2, wfVar.h)) {
            j(wfVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || !w(wfVar, keyEvent)) {
            return;
        }
        vf vfVar = wfVar.e;
        if (vfVar != null) {
            boolean z2 = wfVar.n;
            if (!z2) {
                View view = wfVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                    wfVar.l = false;
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                    layoutParams2.gravity = wfVar.c;
                    layoutParams2.windowAnimations = wfVar.d;
                    windowManager.addView(wfVar.e, layoutParams2);
                    wfVar.m = true;
                    if (i2 == 0) {
                        y();
                        return;
                    }
                    return;
                }
                i = -2;
                wfVar.l = false;
                WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
                layoutParams22.gravity = wfVar.c;
                layoutParams22.windowAnimations = wfVar.d;
                windowManager.addView(wfVar.e, layoutParams22);
                wfVar.m = true;
                if (i2 == 0) {
                }
            } else if (z2 && vfVar.getChildCount() > 0) {
                wfVar.e.removeAllViews();
            }
        } else {
            Context o = o();
            TypedValue typedValue = new TypedValue();
            Resources.Theme newTheme = o.getResources().newTheme();
            newTheme.setTo(o.getTheme());
            newTheme.resolveAttribute(2130968578, typedValue, true);
            int i3 = typedValue.resourceId;
            if (i3 != 0) {
                newTheme.applyStyle(i3, true);
            }
            newTheme.resolveAttribute(2130968893, typedValue, true);
            int i4 = typedValue.resourceId;
            if (i4 != 0) {
                newTheme.applyStyle(i4, true);
            } else {
                newTheme.applyStyle(2131755290, true);
            }
            i21 i21Var = new i21(o, 0);
            i21Var.getTheme().setTo(newTheme);
            wfVar.j = i21Var;
            TypedArray obtainStyledAttributes = i21Var.obtainStyledAttributes(w75.j);
            wfVar.b = obtainStyledAttributes.getResourceId(86, 0);
            wfVar.d = obtainStyledAttributes.getResourceId(1, 0);
            obtainStyledAttributes.recycle();
            wfVar.e = new vf(this, wfVar.j);
            wfVar.c = (byte) 81;
        }
        View view2 = wfVar.g;
        if (view2 == null) {
            if (wfVar.h != null) {
                w72 w72Var = this.s;
                if (w72Var == null) {
                    w72Var = new w72((Object) this, (byte) 5);
                    this.s = w72Var;
                }
                if (wfVar.i == null) {
                    vw2 vw2Var = new vw2(wfVar.j);
                    wfVar.i = vw2Var;
                    vw2Var.e = w72Var;
                    zl3 zl3Var = wfVar.h;
                    zl3Var.b(vw2Var, zl3Var.a);
                }
                vw2 vw2Var2 = wfVar.i;
                vf vfVar2 = wfVar.e;
                if (vw2Var2.d == null) {
                    vw2Var2.d = (ExpandedMenuView) vw2Var2.b.inflate(2131492877, (ViewGroup) vfVar2, false);
                    uw2 uw2Var = vw2Var2.f;
                    if (uw2Var == null) {
                        uw2Var = new uw2(vw2Var2);
                        vw2Var2.f = uw2Var;
                    }
                    vw2Var2.d.setAdapter((ListAdapter) uw2Var);
                    vw2Var2.d.setOnItemClickListener(vw2Var2);
                }
                ExpandedMenuView expandedMenuView = vw2Var2.d;
                wfVar.f = expandedMenuView;
            }
            wfVar.n = true;
        }
        wfVar.f = view2;
        if (wfVar.f != null) {
            if (wfVar.g == null) {
                vw2 vw2Var3 = wfVar.i;
                uw2 uw2Var2 = vw2Var3.f;
                if (uw2Var2 == null) {
                    uw2Var2 = new uw2(vw2Var3);
                    vw2Var3.f = uw2Var2;
                }
            }
            ViewGroup.LayoutParams layoutParams3 = wfVar.f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            wfVar.e.setBackgroundResource(wfVar.b);
            ViewParent parent = wfVar.f.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(wfVar.f);
            }
            wfVar.e.addView(wfVar.f, layoutParams3);
            if (!wfVar.f.hasFocus()) {
                wfVar.f.requestFocus();
            }
            i = -2;
            wfVar.l = false;
            WindowManager.LayoutParams layoutParams222 = new WindowManager.LayoutParams(i, -2, 0, 0, 1002, 8519680, -3);
            layoutParams222.gravity = wfVar.c;
            layoutParams222.windowAnimations = wfVar.d;
            windowManager.addView(wfVar.e, layoutParams222);
            wfVar.m = true;
            if (i2 == 0) {
            }
        }
        wfVar.n = true;
    }

    public final boolean v(wf wfVar, int i, KeyEvent keyEvent) {
        zl3 zl3Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((wfVar.k || w(wfVar, keyEvent)) && (zl3Var = wfVar.h) != null) {
            return zl3Var.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0047, code lost:

        if (r13.o != false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x00c7, code lost:

        if (r6 != null) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w(wf wfVar, KeyEvent keyEvent) {
        Resources.Theme theme;
        ActionBarOverlayLayout actionBarOverlayLayout;
        ActionBarOverlayLayout actionBarOverlayLayout2;
        ActionBarOverlayLayout actionBarOverlayLayout3;
        ActionBarOverlayLayout actionBarOverlayLayout4;
        if (!this.V) {
            boolean z = wfVar.k;
            int i = wfVar.a;
            if (z) {
                return true;
            }
            wf wfVar2 = this.R;
            if (wfVar2 != null && wfVar2 != wfVar) {
                j(wfVar2, false);
            }
            Window.Callback callback = this.f.getCallback();
            if (callback != null) {
                wfVar.g = callback.onCreatePanelView(i);
            }
            boolean z2 = i == 0 || i == 108;
            if (z2 && (actionBarOverlayLayout4 = this.p) != null) {
                actionBarOverlayLayout4.e();
                ((ok6) actionBarOverlayLayout4.e).l = true;
            }
            if (wfVar.g == null) {
                zl3 zl3Var = wfVar.h;
                if (zl3Var == null) {
                    Context context = this.e;
                    if ((i == 0 || i == 108) && this.p != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme2 = context.getTheme();
                        theme2.resolveAttribute(2130968585, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            theme = context.getResources().newTheme();
                            theme.setTo(theme2);
                            theme.applyStyle(typedValue.resourceId, true);
                            theme.resolveAttribute(2130968586, typedValue, true);
                        } else {
                            theme2.resolveAttribute(2130968586, typedValue, true);
                            theme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (theme == null) {
                                theme = context.getResources().newTheme();
                                theme.setTo(theme2);
                            }
                            theme.applyStyle(typedValue.resourceId, true);
                        }
                        if (theme != null) {
                            i21 i21Var = new i21(context, 0);
                            i21Var.getTheme().setTo(theme);
                            context = i21Var;
                        }
                    }
                    zl3 zl3Var2 = new zl3(context);
                    zl3Var2.e = this;
                    zl3 zl3Var3 = wfVar.h;
                    if (zl3Var2 != zl3Var3) {
                        if (zl3Var3 != null) {
                            zl3Var3.r(wfVar.i);
                        }
                        wfVar.h = zl3Var2;
                        vw2 vw2Var = wfVar.i;
                        if (vw2Var != null) {
                            zl3Var2.b(vw2Var, zl3Var2.a);
                        }
                    }
                    zl3Var = wfVar.h;
                }
                if (z2 && (actionBarOverlayLayout2 = this.p) != null) {
                    vg5 vg5Var = this.r;
                    if (vg5Var == null) {
                        vg5Var = new vg5((Object) this, (byte) 4);
                        this.r = vg5Var;
                    }
                    actionBarOverlayLayout2.f(zl3Var, vg5Var);
                }
                wfVar.h.w();
                if (callback.onCreatePanelMenu(i, wfVar.h)) {
                    wfVar.o = false;
                    wfVar.h.w();
                    Bundle bundle = wfVar.p;
                    if (bundle != null) {
                        wfVar.h.s(bundle);
                        wfVar.p = null;
                    }
                    if (!callback.onPreparePanel(0, wfVar.g, wfVar.h)) {
                        if (z2 && (actionBarOverlayLayout3 = this.p) != null) {
                            actionBarOverlayLayout3.f(null, this.r);
                        }
                        wfVar.h.v();
                        return false;
                    }
                    wfVar.h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                    wfVar.h.v();
                } else {
                    zl3 zl3Var4 = wfVar.h;
                    if (zl3Var4 != null) {
                        if (zl3Var4 != null) {
                            zl3Var4.r(wfVar.i);
                        }
                        wfVar.h = null;
                    }
                    if (z2 && (actionBarOverlayLayout = this.p) != null) {
                        actionBarOverlayLayout.f(null, this.r);
                    }
                }
            }
            wfVar.k = true;
            wfVar.l = false;
            this.R = wfVar;
            return true;
        }
        return false;
    }

    public final void x() {
        if (this.E) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void y() {
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.k0 != null && (q(0).m || this.t != null)) {
                z = true;
            }
            OnBackInvokedCallback onBackInvokedCallback = this.l0;
            if (z) {
                if (onBackInvokedCallback == null) {
                    this.l0 = sf.b(this.k0, this);
                }
            } else if (onBackInvokedCallback != null) {
                sf.c(this.k0, onBackInvokedCallback);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
