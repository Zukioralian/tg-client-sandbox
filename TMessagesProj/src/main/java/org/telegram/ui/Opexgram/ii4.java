package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class ii4 extends UItem.UItemFactory {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new ii4());
    }

    public static UItem a(int i, CharSequence charSequence, String[] strArr, int i2, Utilities.Callback callback) {
        UItem ofFactory = UItem.ofFactory(ii4.class);
        int i3 = ji4.a;
        ofFactory.id = i;
        ofFactory.texts = strArr;
        ofFactory.object = null;
        ofFactory.intValue = i2;
        ofFactory.checked = false;
        ofFactory.intCallback = callback;
        ofFactory.text = charSequence;
        return ofFactory;
    }

    @Override
    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        ji4.a((ki4) view, uItem, universalRecyclerView);
    }

    @Override
    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return ji4.b(uItem, uItem2);
    }

    @Override
    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new ki4(context, resourcesProvider);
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
