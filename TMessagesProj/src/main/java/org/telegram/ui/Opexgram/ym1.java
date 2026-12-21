package org.telegram.ui.Opexgram;
import android.view.Surface;
import android.view.View;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.EditTextCaption;
import org.telegram.ui.Components.Premium.boosts.UserSelectorBottomSheet;
import org.telegram.ui.Components.RecyclerListView;

public final /* synthetic */ class ym1 implements EditTextCaption.InputDialogCallback, m01, RecyclerListView.OnItemClickListenerExtended {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ym1(rk3 rk3Var, Surface surface, int i, int i2) {
        this.c = rk3Var;
        this.d = surface;
        this.a = i;
        this.b = i2;
    }

    @Override // m01
    public final void accept(Object obj) {
        rk3 rk3Var = (rk3) this.c;
        Surface surface = (Surface) this.d;
        ky4 ky4Var = (ky4) obj;
        ((wi3) rk3Var.a.get()).getClass();
        if (surface == null) {
            ky4Var.K(null);
            rk3Var.n = null;
        } else {
            pk3 pk3Var = new pk3(surface, this.a, this.b);
            rk3Var.n = pk3Var;
            ky4Var.K(pk3Var);
        }
    }

    public final boolean hasDoubleTap(View view, int i) {
        return false;
    }

    public final void onDoubleTap(View view, int i, float f, float f2) {
    }

    public final void onItemClick(View view, int i, float f, float f2) {
        UserSelectorBottomSheet.n0((UserSelectorBottomSheet) this.c, this.a, (Theme.ResourcesProvider) this.d, this.b, view, i, f, f2);
    }

    public final void run(String str) {
        EditTextCaption.r((EditTextCaption) this.c, this.a, this.b, (Runnable) this.d, str);
    }

    public /* synthetic */ ym1(EditTextCaption editTextCaption, int i, int i2, Runnable runnable) {
        this.c = editTextCaption;
        this.a = i;
        this.b = i2;
        this.d = runnable;
    }

    public /* synthetic */ ym1(UserSelectorBottomSheet userSelectorBottomSheet, int i, Theme.ResourcesProvider resourcesProvider, int i2) {
        this.c = userSelectorBottomSheet;
        this.a = i;
        this.d = resourcesProvider;
        this.b = i2;
    }
}
