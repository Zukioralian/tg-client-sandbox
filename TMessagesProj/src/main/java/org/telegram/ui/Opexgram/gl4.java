package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class gl4 extends UItem.UItemFactory {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new gl4());
    }

    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        hl4 hl4Var = (hl4) view;
        int i = universalAdapter == null ? 0 : universalAdapter.currentAccount;
        String str = (String) uItem.object;
        CharSequence charSequence = uItem.text;
        hl4Var.b.a(i, str);
        hl4Var.c.setText(charSequence);
        hl4Var.f = z;
        hl4Var.invalidate();
        hl4Var.setOnReorderTouchListener(new h5(universalRecyclerView, hl4Var, (byte) 3));
    }

    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return TextUtils.equals((String) uItem.object, (String) uItem2.object) && TextUtils.equals(uItem.text, uItem2.text);
    }

    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new hl4(context, resourcesProvider);
    }

    public final boolean equals(UItem uItem, UItem uItem2) {
        return TextUtils.equals((String) uItem.object, (String) uItem2.object);
    }
}
