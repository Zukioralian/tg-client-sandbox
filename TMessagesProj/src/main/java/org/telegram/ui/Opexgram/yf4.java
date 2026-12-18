package org.telegram.ui.Opexgram;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.URLSpanNoUnderline;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class yf4 extends UniversalFragment {
    public static final xf4[] a = {
            new xf4("PESSDES", R.string.OpexgramCreditsPessdes),
            new xf4("dev_angel_7553", R.string.OpexgramCreditsBeta),
            new xf4("nvrstxp", R.string.OpexgramCreditsBeta),
            new xf4("sterepando", R.string.OpexgramCreditsShapes),
            new xf4("the8055u", R.string.OpexgramCreditsDesign),
            new xf4("laystax", R.string.OpexgramCreditsApi),
            new xf4("mkultra6969", R.string.OpexgramCreditsDomain)
    };
    public static final String[] b = {
            "esyle", "Windukk", "pixwet", "alobxpl", "Reembees", "zwylair", "balsammist",
            "NeoKirilX", "Catalyst_Kyokai", "Lu4ikk1", "S0cket_UWU", "lochium",
            "Stepancheks", "TGmgmdch", "legal26"
    };

    @Override
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.listView.setSections();
        return createView;
    }

    @Override
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        arrayList.add(UItem.asShadow(AndroidUtilities.replaceSingleTag(
                LocaleController.getString(R.string.OpexgramCreditsInfo),
                new e74(this, (byte) 7)
        )));
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramCreditsPeople)));
        for (int i = 0; i < a.length; i++) {
            int i2 = vf4.a;
            UItem ofFactory = UItem.ofFactory(vf4.class);
            ofFactory.id = i + 100;
            ofFactory.text = "@" + a[i].c;
            ofFactory.subtext = LocaleController.getString(a[i].b);
            ofFactory.enabled = true;
            arrayList.add(ofFactory);
        }
        String string = LocaleController.getString(R.string.OpexgramCreditsIdeasTitle);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i3 = 0; i3 < b.length; i3++) {
            if (i3 > 0) {
                spannableStringBuilder.append(", ");
            }
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append("@").append(b[i3]);
            spannableStringBuilder.setSpan(
                    new URLSpanNoUnderline("https://t.me/" + b[i3]),
                    length,
                    spannableStringBuilder.length(),
                    33
            );
        }
        int i4 = vf4.a;
        UItem ofFactory2 = UItem.ofFactory(vf4.class);
        ofFactory2.id = 2;
        ofFactory2.text = string;
        ofFactory2.subtext = spannableStringBuilder;
        ofFactory2.enabled = false;
        arrayList.add(ofFactory2);
        arrayList.add(UItem.asShadow(LocaleController.getString(R.string.OpexgramCreditsJoin)));
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramCredits);
    }

    @Override
    public final void onClick(UItem uItem, View view, int i, float f, float f2) {
        int i2 = uItem.id - 100;
        if (i2 >= 0 && i2 < a.length) {
            Browser.openUrl(getContext(), "https://t.me/" + a[i2].c);
        }
    }

    @Override
    public final boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }
}
