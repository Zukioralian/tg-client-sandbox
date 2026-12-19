package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.Components.ViewPagerFixed;

public abstract class j73 {
    public static boolean a(ActionBar actionBar) {
        i73 i73Var = actionBar.md3;
        return i73Var != null && i73Var.a;
    }

    public static void b(i73 i73Var, int i) {
        RecyclerView recyclerView = i73Var.i;
        int paddingTop = recyclerView.getPaddingTop();
        int i2 = i73Var.m;
        if (i2 < 0) {
            i73Var.l = paddingTop;
            i73Var.n = recyclerView.getClipToPadding();
        } else if (paddingTop != i2) {
            i73Var.l = paddingTop;
        }
        int i3 = i73Var.l + i;
        if (paddingTop != i3) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), i3, recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
        }
        if (recyclerView.getClipToPadding()) {
            recyclerView.setClipToPadding(false);
        }
        i73Var.m = i3;
    }

    public static void c(ActionBar actionBar, BaseFragment baseFragment) {
        UniversalRecyclerView d;
        Drawable background;
        w94.b();
        boolean z = false;
        boolean z2 = w94.d && baseFragment != null && !actionBar.isGlassMode() && actionBar.shouldAddToContainer() && (actionBar.getParent() instanceof ActionBarLayout.LayoutContainer);
        i73 i73Var = actionBar.md3;
        if (i73Var == null) {
            if (!z2) {
                return;
            }
            i73Var = new i73();
            i73Var.m = -1;
            i73Var.o = -1;
            actionBar.md3 = i73Var;
        }
        boolean z3 = i73Var.a;
        i73Var.a = z2;
        if (z2) {
            i73Var.j = baseFragment.getResourceProvider();
            View fragmentView = baseFragment.getFragmentView();
            i73Var.h = fragmentView;
            if (!(baseFragment instanceof UniversalFragment) || (d = ((UniversalFragment) baseFragment).listView) == null) {
                d = d(0, fragmentView);
            }
            if (i73Var.i != d) {
                f(i73Var);
                i73Var.e = false;
                i73Var.i = d;
                ValueAnimator valueAnimator = i73Var.k;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    i73Var.k = null;
                }
                boolean z4 = d != null && d.canScrollVertically(-1);
                i73Var.f = z4;
                i73Var.g = z4 ? 1.0f : 0.0f;
                if (d != null) {
                    d.addOnScrollListener(new h73(actionBar, (byte) 0));
                }
                if (d instanceof RecyclerListView) {
                    RecyclerListView recyclerListView = (RecyclerListView) d;
                    recyclerListView.addEdgeEffectListener(new s23(actionBar, recyclerListView, (byte) 7));
                }
            }
            int backgroundColor = actionBar.getBackgroundColor();
            if ((i73Var.i instanceof RecyclerListView) && (((background = actionBar.getBackground()) == null || (background instanceof ColorDrawable)) && !(i73Var.i.getAdapter() instanceof RecyclerListView.SectionsAdapter) && (backgroundColor == Theme.getColor(Theme.key_actionBarDefault, i73Var.j) || backgroundColor == e(i73Var)))) {
                z = true;
            }
            i73Var.d = z;
            if (!i73Var.b) {
                i73Var.b = true;
                actionBar.setTitleCentered(true);
            }
        } else {
            i73Var.d = false;
            f(i73Var);
            i73Var.e = false;
            if (i73Var.b) {
                i73Var.b = false;
                actionBar.setTitleCentered(false);
            }
        }
        if (z3 != z2) {
            actionBar.requestLayout();
        }
        Drawable background2 = actionBar.getBackground();
        if (background2 == null || (background2 instanceof ColorDrawable)) {
            actionBar.setBackgroundColor(actionBar.getBackgroundColor());
        }
    }

    public static RecyclerView d(int i, View view) {
        if (view != null && view.getVisibility() != 8 && !(view instanceof hx6) && !(view instanceof ViewPagerFixed)) {
            if (view instanceof RecyclerView) {
                RecyclerView recyclerView = (RecyclerView) view;
                ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
                LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                if ((layoutParams == null || layoutParams.height == -1) && (layoutManager instanceof LinearLayoutManager) && layoutManager.getOrientation() == 1) {
                    return recyclerView;
                }
                return null;
            }
            if (i < 3 && (view instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    RecyclerView d = d(i + 1, viewGroup.getChildAt(i2));
                    if (d != null) {
                        return d;
                    }
                }
            }
        }
        return null;
    }

    public static int e(i73 i73Var) {
        View view = i73Var.i;
        while (view != null) {
            Drawable background = view.getBackground();
            if (background instanceof ColorDrawable) {
                int color = ((ColorDrawable) background).getColor();
                if (Color.alpha(color) == 255) {
                    return color;
                }
            }
            if (view == i73Var.h) {
                return 0;
            }
            RecyclerView parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return 0;
    }

    public static void f(i73 i73Var) {
        RecyclerView recyclerView;
        if (i73Var.m < 0 || (recyclerView = i73Var.i) == null) {
            i73Var.m = -1;
            return;
        }
        if (recyclerView.getPaddingTop() == i73Var.m) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), i73Var.l, recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
        }
        boolean clipToPadding = recyclerView.getClipToPadding();
        boolean z = i73Var.n;
        if (clipToPadding != z) {
            recyclerView.setClipToPadding(z);
        }
        i73Var.m = -1;
    }

    public static int g(ActionBar actionBar, int i, boolean z) {
        if (a(actionBar)) {
            return AndroidUtilities.dp(z ? 56.0f : 16.0f);
        }
        return i;
    }
}
