package org.telegram.ui.Opexgram;

import android.view.View;

import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class ye4 extends UItem.UItemFactory {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new ye4());
    }

    @Override
    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        ((ze4) view).setStyle(uItem.intValue);
    }

    @Override
    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id && uItem.intValue == uItem2.intValue;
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
