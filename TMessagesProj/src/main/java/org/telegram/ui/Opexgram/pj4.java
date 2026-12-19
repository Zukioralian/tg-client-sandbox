package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.SettingsActivity;

public final class pj4 extends UItem.UItemFactory {
    static {
        UItem.UItemFactory.setup(new pj4());
    }

    public static UItem a(int i, String str, int i2, int i3, int i4, boolean z) {
        UItem ofFactory = UItem.ofFactory(pj4.class);
        ofFactory.id = i;
        ofFactory.text = str;
        ofFactory.iconResId = i2;
        ofFactory.checked = z;
        ofFactory.longValue = (i4 << 32) | (i3 & 4294967295L);
        return ofFactory;
    }

    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        qj4 qj4Var = (qj4) view;
        CharSequence charSequence = uItem.text;
        int i = uItem.iconResId;
        long j = uItem.longValue;
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        boolean z2 = uItem.checked;
        TextView textView = qj4Var.d;
        boolean equals = TextUtils.equals(textView.getText(), charSequence);
        textView.setText(charSequence);
        ImageView imageView = qj4Var.c;
        imageView.setImageResource(i);
        boolean z3 = (i2 == 0 && i3 == 0) ? false : true;
        qj4Var.h = z3;
        qj4Var.l = i2;
        qj4Var.n = i3;
        imageView.setScaleType(z3 ? ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.CENTER);
        if (qj4Var.h) {
            SettingsActivity.SettingCell.Background background = new SettingsActivity.SettingCell.Background();
            background.setColor(i2, i3);
            Theme.ResourcesProvider resourcesProvider = qj4Var.a;
            background.setDrawBorder(resourcesProvider != null ? resourcesProvider.isDark() : Theme.isCurrentThemeDark());
            imageView.setPadding(AndroidUtilities.dp(3.0f), AndroidUtilities.dp(3.0f), AndroidUtilities.dp(3.0f), AndroidUtilities.dp(3.0f));
            imageView.setBackground(background);
        } else {
            imageView.setPadding(0, 0, 0, 0);
            imageView.setBackground(null);
        }
        qj4Var.b();
        qj4Var.b.setChecked(z2, equals);
        qj4Var.a(z2, equals);
        qj4Var.f = z;
        qj4Var.invalidate();
        qj4Var.setOnReorderTouchListener(new h5(universalRecyclerView, qj4Var, (byte) 2));
    }

    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id && uItem.checked == uItem2.checked && uItem.longValue == uItem2.longValue && TextUtils.equals(uItem.text, uItem2.text);
    }

    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new qj4(context, resourcesProvider);
    }

    public final boolean equals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id;
    }
}
