package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class da4 extends op4 {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new da4());
    }

    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        fa4 fa4Var = (fa4) view;
        int i = uItem.intValue;
        fa4Var.h = uItem.intCallback;
        if (fa4Var.f == i) {
            return;
        }
        fa4Var.f = i;
        int i2 = 0;
        while (true) {
            ea4[] ea4VarArr = fa4Var.e;
            if (i2 >= ea4VarArr.length) {
                return;
            }
            ea4 ea4Var = ea4VarArr[i2];
            boolean z2 = ga4.d[i2] == i;
            ea4Var.f = z2;
            ea4Var.h.set(z2 ? 1.0f : 0.0f, true);
            ea4Var.invalidate();
            i2++;
        }
    }

    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id && uItem.intValue == uItem2.intValue;
    }

    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new fa4(context, resourcesProvider);
    }

    public final boolean equals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id;
    }

    public final boolean isClickable() {
        return false;
    }
}
