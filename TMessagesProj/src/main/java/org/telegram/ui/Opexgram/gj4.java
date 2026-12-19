package org.telegram.ui.Opexgram;
import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class gj4 extends op4 {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new gj4());
    }

    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        ((ij4) view).e.invalidate();
    }

    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id;
    }

    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new ij4(context, resourcesProvider);
    }

    public final boolean equals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id;
    }

    public final boolean isClickable() {
        return false;
    }
}
