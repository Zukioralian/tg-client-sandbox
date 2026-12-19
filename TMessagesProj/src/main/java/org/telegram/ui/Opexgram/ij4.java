package org.telegram.ui.Opexgram;
import android.content.Context;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

public final class ij4 extends pp4 {
    public final hj4 e;

    public ij4(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, 10, 4);
        setOrientation(1);
        hj4 hj4Var = new hj4(context, resourcesProvider);
        this.e = hj4Var;
        addView(hj4Var, LayoutHelper.createLinear(-1, 112));
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        hj4 hj4Var = this.e;
        if (hj4Var != null) {
            hj4Var.invalidate();
        }
    }

    public final void updateColors() {
        hj4 hj4Var = this.e;
        hj4Var.getClass();
        int i = Theme.key_player_progress;
        Theme.ResourcesProvider resourcesProvider = hj4Var.a;
        hj4Var.e = Theme.getColor(i, resourcesProvider);
        hj4Var.f = Theme.multAlpha(Theme.getColor(Theme.key_switchTrack, resourcesProvider), 0.12f);
        hj4Var.invalidate();
    }
}
