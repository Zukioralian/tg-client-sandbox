package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class kg4 extends op4 {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new kg4());
    }

    @Override
    public View createView(Context context, RecyclerListView listView, int currentAccount, int classGuid, Theme.ResourcesProvider resourcesProvider) {
        return new mg4(context, resourcesProvider);
    }

    @Override
    public void bindView(View view, UItem item, boolean divider, UniversalAdapter adapter, UniversalRecyclerView listView) {
        mg4 v = (mg4) view;
        int val = item.intValue;
        v.h = item.intCallback;
        if (v.f != val) {
            v.f = val;
            for (int i = 0; i < v.e.length; i++) {
                lg4 cell = v.e[i];
                boolean selected = mg4.r[i] == val;
                cell.r = selected;
                cell.d.force(selected);
                cell.invalidate();
            }
        }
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
