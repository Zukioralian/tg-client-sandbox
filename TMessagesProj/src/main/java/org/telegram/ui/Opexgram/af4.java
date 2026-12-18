package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class af4 extends op4 {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new af4());
    }

    @Override
    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        cf4 cf4Var = (cf4) view;
        int i = uItem.intValue;
        cf4Var.h = uItem.intCallback;
        if (cf4Var.f != i) {
            cf4Var.f = i;
            int i2 = 0;
            while (true) {
                bf4[] bf4VarArr = cf4Var.e;
                if (i2 < bf4VarArr.length) {
                    bf4 bf4Var = bf4VarArr[i2];
                    boolean z2 = i2 == i;
                    bf4Var.r = z2;
                    bf4Var.p.set(z2 ? 1.0f : 0.0f, true);
                    bf4Var.invalidate();
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id && uItem.intValue == uItem2.intValue;
    }

    @Override
    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new cf4(context, resourcesProvider);
    }

    @Override
    public final boolean equals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id;
    }

    @Override
    public final boolean isClickable() {
        return false;
    }
}
