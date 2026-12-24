package org.telegram.ui.Opexgram;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class bm4 extends UItem.UItemFactory {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new bm4());
    }

    @Override
    public View createView(Context context, RecyclerListView listView, int currentAccount, int classGuid, Theme.ResourcesProvider resourcesProvider) {
        return new gm4(context, currentAccount, resourcesProvider);
    }

    @Override
    public void bindView(View view, UItem item, boolean divider, UniversalAdapter adapter, UniversalRecyclerView listView) {
        gm4 v = (gm4) view;
        boolean sameId = v.s == item.id;
        v.s = item.id;
        v.d(listView);
        v.t = item.text;
        v.v = (cm4) item.object;
        v.a(item.text, item.iconResId, gm4.j(), item.clickCallback, sameId);
        xl4.h();
        v.w = Math.max(1, xl4.l(xl4.h ? 1 : 0));
        if (!v.y && v.z == null) {
            xl4.h();
            v.x = xl4.i;
            v.n.setProgress(v.h(v.x), false);
        }
        v.i(sameId);
        v.l.invalidate();
        v.p.invalidate();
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
        return a2.id == b.id && a2.longValue == b.longValue && a2.iconResId == b.iconResId && TextUtils.equals(a2.text, b.text);
    }
}
