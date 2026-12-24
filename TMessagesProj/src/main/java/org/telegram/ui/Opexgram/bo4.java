package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class bo4 extends UItem.UItemFactory {
    static {
        UItem.UItemFactory.setup(new bo4());
    }

    public static UItem a(int i, String str, int i2, int i3, int i4, int i5, boolean z, Utilities.CallbackReturn<Integer, String> callbackReturn, Utilities.Callback<Integer> callback, Runnable runnable) {
        UItem ofFactory = UItem.ofFactory(bo4.class);
        ofFactory.id = i;
        ofFactory.text = str;
        ofFactory.intValue = i5;
        ofFactory.accent = z;
        ofFactory.object = new co4(i2, i3, i4, callbackReturn, callback, runnable);
        return ofFactory;
    }

    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        co4 co4Var = (co4) uItem.object;
        do4 do4Var = (do4) view;
        CharSequence charSequence = uItem.text;
        int i = co4Var.a;
        int i2 = co4Var.b;
        byte b = co4Var.c;
        int i3 = uItem.intValue;
        boolean z2 = uItem.accent;
        boolean z3 = true;
        boolean z4 = !z2;
        Utilities.CallbackReturn callbackReturn = co4Var.d;
        Utilities.Callback callback = co4Var.e;
        Runnable runnable = co4Var.f;
        if (!z || (universalRecyclerView != null && universalRecyclerView.splitSections())) {
            z3 = false;
        }
        do4Var.a(charSequence, i, i2, b, i3, z4, callbackReturn, callback, runnable, z3);
    }

    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id && uItem.intValue == uItem2.intValue && uItem.accent == uItem2.accent && TextUtils.equals(uItem.text, uItem2.text);
    }

    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new do4(context, resourcesProvider);
    }

    public final boolean equals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id;
    }

    public final boolean isClickable() {
        return false;
    }
}
