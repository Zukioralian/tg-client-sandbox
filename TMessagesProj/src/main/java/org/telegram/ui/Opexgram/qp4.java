package org.telegram.ui.Opexgram;

import android.content.Context;
import android.text.SpannableStringBuilder;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.Components.URLSpanNoUnderline;

public abstract class qp4 {
    static {
        li7.a(-190243302151720L);
    }

    public static void a(Context context) {
        if (context != null) {
            Browser.openUrl(context, li7.a(-190011373917736L).concat(li7.a(-190071503459880L).substring(1)));
        }
    }

    public static CharSequence b() {
        String string = LocaleController.getString(R.string.OpexgramUnsupportedMedia);
        int indexOf = string.indexOf(li7.a(-190114453132840L));
        if (indexOf < 0) {
            return string;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
        spannableStringBuilder.setSpan(new URLSpanNoUnderline(li7.a(-190157402805800L)), indexOf, li7.a(-190200352478760L).length() + indexOf, 33);
        return spannableStringBuilder;
    }
}
