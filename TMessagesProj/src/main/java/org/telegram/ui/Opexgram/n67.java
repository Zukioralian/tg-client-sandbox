package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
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
import androidx.appcompat.widget.DecorToolbar;
import androidx.core.view.ViewPropertyAnimatorCompat;
import java.util.ArrayList;
import java.util.WeakHashMap;

public final class n67 implements e5, ActionBarOverlayLayout.ActionBarVisibilityCallback {
    public static final AccelerateInterpolator x = new AccelerateInterpolator();
    public static final DecelerateInterpolator y = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public ActionBarOverlayLayout c;
    public ActionBarContainer d;
    public DecorToolbar e;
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
        this.g = z ? null : decorView.findViewById(R.id.content);
    }

    public final void a(boolean z) {
        ViewPropertyAnimatorCompat first;
        ViewPropertyAnimatorCompat second;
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
        DecorToolbar toolbar = this.e;
        if (!isLaidOut) {
            toolbar.setVisibility(z ? View.INVISIBLE : View.VISIBLE);
            this.f.setVisibility(z ? View.VISIBLE : View.GONE);
            return;
        }
        if (z) {
            first = toolbar.setupAnimatorToVisibility(View.INVISIBLE, 100L);
            second = this.f.setupAnimatorToVisibility(View.VISIBLE, 200L);
        } else {
            first = this.f.setupAnimatorToVisibility(View.GONE, 100L);
            second = toolbar.setupAnimatorToVisibility(View.VISIBLE, 200L);
        }
        second.setStartDelay(first.getDuration());
        first.start();
        second.start();
    }

    public final void b(View view) {
        DecorToolbar wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(2131296413);
        this.c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback findViewById = view.findViewById(2131296305);
        if (findViewById instanceof DecorToolbar) {
            wrapper = (DecorToolbar) findViewById;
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
        DecorToolbar toolbar = this.e;
        if (toolbar == null || this.f == null || actionBarContainer == null) {
            le6.f(n67.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = toolbar.getContext();
        this.a = context;
        if ((this.e.getDisplayOptions() & 4) != 0) {
            this.h = true;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        if (context.getResources().getBoolean(2131034112)) {
            this.d.setTabContainer(null);
            this.e.setEmbeddedTabView(null);
        } else {
            this.e.setEmbeddedTabView(null);
            this.d.setTabContainer(null);
        }
        this.e.setCollapsible(false);
        this.c.setHasNonEmbeddedTabs(false);
        TypedArray obtainStyledAttributes = this.a.obtainStyledAttributes(null, w75.a, 2130968581, 0);
        if (obtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.c;
            if (!actionBarOverlayLayout2.isInOverlayMode()) {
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
        int i2 = this.e.getDisplayOptions();
        this.h = true;
        this.e.setDisplayOptions((i & 4) | (i2 & (-5)));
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
                    int[] location = new int[]{0, 0};
                    this.d.getLocationInWindow(location);
                    f -= location[1];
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
                int[] location = new int[]{0, 0};
                this.d.getLocationInWindow(location);
                f2 -= location[1];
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

    @Override public void onWindowVisibilityChanged(int visibility) {
        this.n = visibility;
    }

    @Override public void showForSystem() {
        if (this.p) {
            this.p = false;
            d(true);
        }
    }

    @Override public void hideForSystem() {
        if (!this.p) {
            this.p = true;
            d(true);
        }
    }

    @Override public void enableContentAnimations(boolean enabled) {
        this.o = enabled;
    }

    @Override public void onContentScrollStarted() {
        if (this.s != null) {
            this.s.a();
            this.s = null;
        }
    }

    @Override public void onContentScrollStopped() {
        // The DEX overlay has no action-bar callback on scroll completion.
    }

    public n67(zf zfVar) {
        this.g = null;
        b(zfVar.getWindow().getDecorView());
    }
}
