package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class ja4 extends op4 {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new ja4());
    }

    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        la4 la4Var = (la4) view;
        int i = uItem.intValue;
        Utilities.Callback callback = uItem.intCallback;
        ka4[] ka4VarArr = la4Var.e;
        la4Var.h = callback;
        boolean z2 = la4Var.f >= 0;
        la4Var.f = i;
        int i2 = 0;
        while (i2 < ka4VarArr.length) {
            ka4 ka4Var = ka4VarArr[i2];
            boolean z3 = i2 == i;
            ka4Var.l = z3;
            if (!z2) {
                ka4Var.n.set(z3 ? 1.0f : 0.0f, true);
            }
            ka4Var.invalidate();
            ka4 ka4Var2 = ka4VarArr[i2];
            ka4Var2.b.g(true);
            ka4Var2.invalidate();
            i2++;
        }
    }

    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return false;
    }

    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new la4(context, resourcesProvider);
    }

    public final boolean equals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id;
    }

    public final boolean isClickable() {
        return false;
    }
}
