package org.telegram.ui.Opexgram;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

public final class n67 implements e5 {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public sa1 e;
    public ActionBarContextView f;
    public final View g;
    public boolean h;
    public m67 i;
    public m67 j;
    public ni3 k;
    public boolean l;
    public boolean p;
    public boolean q;
    public mx6 s;
    public boolean t;
    public final ArrayList m = new ArrayList();
    public int n = 0;
    public boolean o = true;
    public boolean r = true;
    public final l67 u = new l67(this, (byte) 0);
    public final l67 v = new l67(this, (byte) 1);
    public final a76 w = new a76((Object) this, (byte) 2);

    public n67(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        b(decorView);
        if (z) {
            return;
        }
        this.g = decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        kx6 i;
        kx6 kx6Var;
        boolean z2 = this.q;
        if (z) {
            if (!z2) {
                this.q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                d(false);
            }
        } else if (z2) {
            this.q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            d(false);
        }
        ActionBarContainer actionBarContainer = this.d;
        WeakHashMap weakHashMap = mw6.a;
        boolean isLaidOut = actionBarContainer.isLaidOut();
        sa1 sa1Var = this.e;
        if (!isLaidOut) {
            if (z) {
                ((ok6) sa1Var).a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((ok6) sa1Var).a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z) {
            ok6 ok6Var = (ok6) sa1Var;
            i = mw6.a(ok6Var.a);
            i.a(0.0f);
            i.c(100L);
            i.d(new nk6(ok6Var, 4));
            kx6Var = this.f.i(0, 200L);
        } else {
            ok6 ok6Var2 = (ok6) sa1Var;
            kx6 a = mw6.a(ok6Var2.a);
            a.a(1.0f);
            a.c(200L);
            a.d(new nk6(ok6Var2, 0));
            i = this.f.i(8, 100L);
            kx6Var = a;
        }
        mx6 mx6Var = new mx6();
        ArrayList arrayList = (ArrayList) mx6Var.c;
        arrayList.add(i);
        View view = (View) i.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) kx6Var.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(kx6Var);
        mx6Var.b();
    }

    public final void b(View view) {
        sa1 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(2131296305);
        if (findViewById instanceof sa1) {
            wrapper = (sa1) findViewById;
        } else {
            if (!(findViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById != null ? findViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) findViewById).getWrapper();
        }
        this.e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(2131296313);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(2131296307);
        this.d = actionBarContainer;
        sa1 sa1Var = this.e;
        if (sa1Var == null || this.f == null || actionBarContainer == null) {
            le6.f(n67.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((ok6) sa1Var).a.getContext();
        this.a = context;
        if ((((ok6) this.e).b & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        this.e.getClass();
        if (context.getResources().getBoolean(2131034112)) {
            this.d.setTabContainer(null);
            ((ok6) this.e).getClass();
        } else {
            ((ok6) this.e).getClass();
            this.d.setTabContainer(null);
        }
        this.e.getClass();
        ((ok6) this.e).a.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, w75.a, 2130968581, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.l) {
                le6.f("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.t = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.d;
            WeakHashMap weakHashMap = mw6.a;
            ew6.i(actionBarContainer2, dimensionPixelSize);
        }
        obtainStyledAttributes.recycle();
    }

    public final void c(boolean z) {
        if (this.h) {
            return;
        }
        int i = z ? 4 : 0;
        ok6 ok6Var = (ok6) this.e;
        int i2 = ok6Var.b;
        this.h = true;
        ok6Var.a((i & 4) | (i2 & (-5)));
    }

    public final void d(boolean z) {
        boolean z2 = this.q || !this.p;
        boolean z3 = this.r;
        a76 a76Var = this.w;
        View view = this.g;
        if (!z2) {
            if (z3) {
                this.r = false;
                mx6 mx6Var = this.s;
                if (mx6Var != null) {
                    mx6Var.a();
                }
                int i = this.n;
                l67 l67Var = this.u;
                if (i != 0 || !z) {
                    l67Var.onAnimationEnd();
                    return;
                }
                this.d.setAlpha(1.0f);
                this.d.setTransitioning(true);
                mx6 mx6Var2 = new mx6();
                ArrayList arrayList = (ArrayList) mx6Var2.c;
                float f = -this.d.getHeight();
                if (z) {
                    this.d.getLocationInWindow(new int[]{0, 0});
                    f -= r13[1];
                }
                kx6 a = mw6.a(this.d);
                a.e(f);
                View view2 = (View) a.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(a76Var != null ? new jd(a76Var, view2, (byte) 27) : null);
                }
                if (!mx6Var2.b) {
                    arrayList.add(a);
                }
                if (this.o && view != null) {
                    kx6 a2 = mw6.a(view);
                    a2.e(f);
                    if (!mx6Var2.b) {
                        arrayList.add(a2);
                    }
                }
                boolean z4 = mx6Var2.b;
                if (!z4) {
                    mx6Var2.d = x;
                }
                if (!z4) {
                    mx6Var2.a = 250L;
                }
                if (!z4) {
                    mx6Var2.e = l67Var;
                }
                this.s = mx6Var2;
                mx6Var2.b();
                return;
            }
            return;
        }
        if (z3) {
            return;
        }
        this.r = true;
        mx6 mx6Var3 = this.s;
        if (mx6Var3 != null) {
            mx6Var3.a();
        }
        this.d.setVisibility(0);
        int i2 = this.n;
        l67 l67Var2 = this.v;
        if (i2 == 0 && z) {
            this.d.setTranslationY(0.0f);
            float f2 = -this.d.getHeight();
            if (z) {
                this.d.getLocationInWindow(new int[]{0, 0});
                f2 -= r13[1];
            }
            this.d.setTranslationY(f2);
            mx6 mx6Var4 = new mx6();
            ArrayList arrayList2 = (ArrayList) mx6Var4.c;
            kx6 a3 = mw6.a(this.d);
            a3.e(0.0f);
            View view3 = (View) a3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(a76Var != null ? new jd(a76Var, view3, (byte) 27) : null);
            }
            if (!mx6Var4.b) {
                arrayList2.add(a3);
            }
            if (this.o && view != null) {
                view.setTranslationY(f2);
                kx6 a4 = mw6.a(view);
                a4.e(0.0f);
                if (!mx6Var4.b) {
                    arrayList2.add(a4);
                }
            }
            boolean z5 = mx6Var4.b;
            if (!z5) {
                mx6Var4.d = y;
            }
            if (!z5) {
                mx6Var4.a = 250L;
            }
            if (!z5) {
                mx6Var4.e = l67Var2;
            }
            this.s = mx6Var4;
            mx6Var4.b();
        } else {
            this.d.setAlpha(1.0f);
            this.d.setTranslationY(0.0f);
            if (this.o && view != null) {
                view.setTranslationY(0.0f);
            }
            l67Var2.onAnimationEnd();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = mw6.a;
            cw6.c(actionBarOverlayLayout);
        }
    }

    public n67(zf zfVar) {
        b(zfVar.getWindow().getDecorView());
    }
}
