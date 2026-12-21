package org.telegram.ui.Opexgram;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import java.util.regex.Pattern;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;

public abstract class jk4 {
    public static Pattern a;

    public static void a(View view, int i) {
        if (view == null || !(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        float f = i;
        if (marginLayoutParams.topMargin != AndroidUtilities.dp(f)) {
            marginLayoutParams.topMargin = AndroidUtilities.dp(f);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public static CharSequence b(Runnable runnable, String str) {
        String formatString = LocaleController.formatString(R.string.OpexgramPackOwner, new Object[]{str});
        int indexOf = formatString.indexOf(str);
        if (runnable == null || indexOf < 0) {
            return formatString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(formatString);
        spannableStringBuilder.setSpan(new ik4(str, runnable), indexOf, str.length() + indexOf, 0);
        return spannableStringBuilder;
    }
}
