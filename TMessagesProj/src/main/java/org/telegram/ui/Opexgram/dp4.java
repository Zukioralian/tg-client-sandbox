package org.telegram.ui.Opexgram;

import android.text.SpannableStringBuilder;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.FilterCreateActivity;

public abstract class dp4 {

    public static SpannableStringBuilder a(int color, String text, String tag) {
        SpannableStringBuilder builder = new SpannableStringBuilder(text);
        builder.append(" ");
        FilterCreateActivity.NewSpan span = new FilterCreateActivity.NewSpan(9.0f);
        span.setText(tag);
        span.setColor(color);
        builder.setSpan(span, builder.length() - 1, builder.length(), 0);
        return builder;
    }

    public static SpannableStringBuilder b(String text) {
        return a(Theme.getColor(Theme.key_featuredStickers_addButton), text, LocaleController.getString(R.string.OpexgramTagNew));
    }
}
