package org.telegram.ui.Opexgram;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class xn4 extends UItem.UItemFactory {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new xn4());
    }

    @Override
    public View createView(Context context, RecyclerListView listView, int currentAccount, int classGuid, Theme.ResourcesProvider resourcesProvider) {
        return new yn4(context, currentAccount, resourcesProvider);
    }

    @Override
    public void bindView(View view, UItem item, boolean divider, UniversalAdapter adapter, UniversalRecyclerView listView) {
        yn4 v = (yn4) view;
        boolean sameId = v.r == item.id;
        v.r = item.id;
        v.d(listView);
        v.a(item.text, item.iconResId, item.textValue, item.clickCallback, sameId);
        v.t = item.intCallback;
        int val = item.intValue;
        if (v.s == val) {
            return;
        }
        v.s = val;
        for (wn4 cell : v.n) {
            boolean selected = cell.a == val;
            cell.h = selected;
            if (!sameId) {
                cell.f.set(selected ? 1.0f : 0.0f, true);
            }
            cell.invalidate();
        }
        if (sameId) {
            v.e();
        } else {
            v.v = true;
            v.requestLayout();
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
        return a2.id == b.id
                && a2.intValue == b.intValue
                && a2.longValue == b.longValue
                && a2.iconResId == b.iconResId
                && TextUtils.equals(a2.text, b.text)
                && TextUtils.equals(a2.textValue, b.textValue);
    }
}
