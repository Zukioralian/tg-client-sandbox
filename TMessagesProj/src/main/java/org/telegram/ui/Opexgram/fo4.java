package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class fo4 extends op4 {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new fo4());
    }

    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        ho4 ho4Var = (ho4) view;
        int i = uItem.intValue;
        ho4Var.h = uItem.intCallback;
        int i2 = ho4Var.f;
        if (i2 == i) {
            return;
        }
        boolean z2 = i2 != -1;
        ho4Var.f = i;
        int i3 = 0;
        while (true) {
            go4[] go4VarArr = ho4Var.e;
            if (i3 >= go4VarArr.length) {
                return;
            }
            go4 go4Var = go4VarArr[i3];
            boolean z3 = ho4.l[i3] == i;
            go4Var.n = z3;
            if (!z2) {
                go4Var.p.set(z3 ? 1.0f : 0.0f, true);
            }
            go4Var.invalidate();
            i3++;
        }
    }

    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id && uItem.intValue == uItem2.intValue;
    }

    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new ho4(context, resourcesProvider);
    }

    public final boolean equals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id;
    }

    public final boolean isClickable() {
        return false;
    }
}
