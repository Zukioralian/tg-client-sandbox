package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class pg4 extends UItem.UItemFactory {
    public static final /* synthetic */ int a = 0;

    static {
        UItem.UItemFactory.setup(new pg4());
    }

    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        qg4 qg4Var = (qg4) view;
        int i = uItem.id;
        String str = (String) uItem.object;
        CharSequence charSequence = uItem.text;
        boolean z2 = uItem.checked;
        TextView textView = qg4Var.b;
        boolean z3 = qg4Var.d == i;
        qg4Var.d = i;
        if (!TextUtils.equals(qg4Var.e, str)) {
            qg4Var.e = str;
            textView.setTypeface(bh4.c(str, false));
        }
        textView.setText(charSequence);
        qg4Var.c.setChecked(z2, z3);
        qg4Var.f = z;
        qg4Var.invalidate();
    }

    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id && uItem.checked == uItem2.checked && TextUtils.equals(uItem.text, uItem2.text);
    }

    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new qg4(context, resourcesProvider);
    }

    public final boolean equals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id;
    }
}
