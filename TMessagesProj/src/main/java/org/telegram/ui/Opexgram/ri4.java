package org.telegram.ui.Opexgram;
import android.content.Context;
import android.util.LongSparseArray;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

public final class ri4 extends pp4 {
    public static final int[] n = {5, 3, 1};
    public final Theme.ResourcesProvider e;
    public final qi4 f;
    public int h;
    public int l;

    public ri4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, 8, 8);
        this.e = resourcesProvider;
        setOrientation(1);
        setWillNotDraw(true);
        setImportantForAccessibility(4);
        qi4 qi4Var = new qi4(this, context);
        this.f = qi4Var;
        addView(qi4Var, LayoutHelper.createLinear(-1, 164));
        updateColors();
    }

    public final void updateColors() {
        qi4 qi4Var = this.f;
        Theme.ResourcesProvider resourcesProvider = qi4Var.P.e;
        qi4Var.z = n73.b(resourcesProvider);
        qi4Var.E = Theme.getColor(Theme.key_windowBackgroundWhite, resourcesProvider);
        int color = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        qi4Var.F = Theme.multAlpha(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, resourcesProvider), 0.7f);
        int color2 = Theme.getColor(Theme.key_windowBackgroundWhiteBlueIcon, resourcesProvider);
        LongSparseArray longSparseArray = uh4.a;
        int o = cw0.o(color2, 255);
        qi4Var.G = o;
        qi4Var.H = cw0.f(0.22f, qi4Var.E, o);
        qi4Var.I = cw0.f(0.07f, qi4Var.E, qi4Var.G);
        qi4Var.J = Theme.multAlpha(color, 0.16f);
        qi4Var.K = Theme.multAlpha(color, 0.09f);
        qi4Var.L = Theme.multAlpha(color, 0.1f);
        qi4Var.M = Theme.multAlpha(Theme.getColor(Theme.key_switchTrack, resourcesProvider), 0.3f);
        qi4Var.N = Theme.getColor(Theme.key_actionBarDefaultSubmenuBackground, resourcesProvider);
        qi4Var.O = Theme.multAlpha(-16777216, 0.08f);
        for (int i = 0; i < 3; i++) {
            qi4Var.r[i] = Theme.getColor(Theme.keys_avatar_background[n[i]], resourcesProvider);
        }
        qi4Var.invalidate();
    }
}
