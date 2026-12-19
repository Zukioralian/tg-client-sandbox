package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class vf4 extends UItem.UItemFactory {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new vf4());
    }

    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        wf4 wf4Var = (wf4) view;
        CharSequence charSequence = uItem.text;
        CharSequence charSequence2 = uItem.subtext;
        wf4Var.b.setText(charSequence);
        LinkSpanDrawable.LinksTextView linksTextView = wf4Var.c;
        linksTextView.setText(charSequence2);
        linksTextView.setVisibility(TextUtils.isEmpty(charSequence2) ? 8 : 0);
        wf4Var.d = z;
        wf4Var.invalidate();
    }

    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id && TextUtils.equals(uItem.text, uItem2.text) && TextUtils.equals(uItem.subtext, uItem2.subtext);
    }

    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new wf4(context, resourcesProvider);
    }

    public final boolean equals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id;
    }
}
