package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.Stars.StarsIntroActivity;

public final class ek5 extends UItem.UItemFactory {
    static {
        UItem.UItemFactory.setup(new ek5());
    }

    public static UItem a(int i, mm4 mm4Var) {
        String formatShortDateTime;
        int i2;
        int i3;
        UItem ofFactory = UItem.ofFactory(ek5.class);
        ofFactory.id = mm4Var.a.hashCode();
        ofFactory.object = mm4Var;
        ofFactory.textValue = DialogObject.getName(i, mm4Var.b);
        ofFactory.text = fk5.a(mm4Var);
        int[] iArr = om4.g;
        if (mm4Var.h) {
            formatShortDateTime = LocaleController.getString(R.string.OpexgramScheduledGiftWhenOnline);
        } else {
            formatShortDateTime = LocaleController.formatShortDateTime((mm4Var.l != 0 || (i2 = mm4Var.j) <= (i3 = mm4Var.i)) ? mm4Var.i : Math.max(i3, i2));
        }
        ofFactory.subtext = formatShortDateTime;
        return ofFactory;
    }

    public final void bindView(View view, UItem uItem, boolean z, UniversalAdapter universalAdapter, UniversalRecyclerView universalRecyclerView) {
        String formatShortDateTime;
        int i;
        int i2;
        fk5 fk5Var = (fk5) view;
        mm4 mm4Var = (mm4) uItem.object;
        CharSequence charSequence = uItem.textValue;
        fk5Var.h = z;
        fk5Var.c.setText(charSequence);
        TextView textView = fk5Var.d;
        int[] iArr = om4.g;
        if (mm4Var.h) {
            formatShortDateTime = LocaleController.getString(R.string.OpexgramScheduledGiftWhenOnline);
        } else {
            formatShortDateTime = LocaleController.formatShortDateTime((mm4Var.l != 0 || (i = mm4Var.j) <= (i2 = mm4Var.i)) ? mm4Var.i : Math.max(i2, i));
        }
        textView.setText(formatShortDateTime);
        TextView textView2 = fk5Var.e;
        textView2.setText(fk5.a(mm4Var));
        int i3 = mm4Var.l;
        textView2.setTextColor(Theme.getColor(i3 == 1 ? Theme.key_windowBackgroundWhiteBlueText : i3 == 2 ? Theme.key_text_RedRegular : (i3 != 0 || mm4Var.j <= mm4Var.i) ? Theme.key_windowBackgroundWhiteGrayText2 : Theme.key_color_orange, fk5Var.a));
        fk5Var.f.setText(StarsIntroActivity.replaceStarsWithPlain("\u2b50\ufe0f " + LocaleController.formatNumber(mm4Var.f, ','), 0.8f));
        long j = fk5Var.l;
        long j2 = mm4Var.c;
        if (j != j2) {
            fk5Var.l = j2;
            TL_stars.StarGift starGift = mm4Var.p;
            BackupImageView backupImageView = fk5Var.b;
            if (starGift != null) {
                StarsIntroActivity.setGiftImage(backupImageView.getImageReceiver(), mm4Var.p, 44);
            } else {
                backupImageView.setImageResource(R.drawable.menu_stars_gift);
            }
        }
        fk5Var.invalidate();
    }

    public final boolean contentsEquals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id && TextUtils.equals(uItem.text, uItem2.text) && TextUtils.equals(uItem.subtext, uItem2.subtext);
    }

    public final View createView(Context context, RecyclerListView recyclerListView, int i, int i2, Theme.ResourcesProvider resourcesProvider) {
        return new fk5(context, resourcesProvider);
    }

    public final boolean equals(UItem uItem, UItem uItem2) {
        return uItem.id == uItem2.id;
    }
}
