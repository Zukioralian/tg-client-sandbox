package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class ig4 extends UItem.UItemFactory {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new ig4());
    }

    @Override
    public View createView(Context context, RecyclerListView listView, int currentAccount, int classGuid, Theme.ResourcesProvider resourcesProvider) {
        return new jg4(context, currentAccount, resourcesProvider);
    }

    @Override
    public void bindView(View view, UItem item, boolean divider, UniversalAdapter adapter, UniversalRecyclerView listView) {
        ((jg4) view).a();
    }

    @Override
    public boolean isClickable() {
        return false;
    }

    @Override
    public boolean equals(UItem a2, UItem b) {
        return a2.id == b.id;
    }

    @Override
    public boolean contentsEquals(UItem a2, UItem b) {
        return a2.id == b.id && a2.intValue == b.intValue;
    }
}
