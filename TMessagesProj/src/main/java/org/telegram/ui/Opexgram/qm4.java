package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class qm4 extends op4 {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new qm4());
    }

    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        sm4 sm4Var = (sm4) view;
        int i = uItem.intValue;
        sm4Var.h = uItem.intCallback;
        if (sm4Var.f == i) {
            return;
        }
        sm4Var.f = i;
        int i2 = 0;
        while (true) {
            rm4[] rm4VarArr = sm4Var.e;
            if (i2 >= rm4VarArr.length) {
                return;
            }
            rm4 rm4Var = rm4VarArr[i2];
            boolean z2 = sm4.l[i2] == i;
            rm4Var.p = z2;
            rm4Var.r.set(z2 ? 1.0f : 0.0f, true);
            rm4Var.invalidate();
            i2++;
        }
    }

    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id && uItem.intValue == uItem2.intValue;
    }

    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new sm4(context, resourcesProvider);
    }

    public final boolean equals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id;
    }

    public final boolean isClickable() {
        return false;
    }
}
