package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.XiaomiUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LinkSpanDrawable;

public final class j94 extends LinkSpanDrawable.LinksTextView {
    public final Theme.ResourcesProvider a;

    static {
    }

    public j94(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context, resourcesProvider);
        this.a = resourcesProvider;
        setDisablePaddingsOffsetY(true);
        setPadding(AndroidUtilities.dp(22.0f), AndroidUtilities.dp(12.0f), AndroidUtilities.dp(22.0f), AndroidUtilities.dp(6.0f));
        setTextSize(1, SharedConfig.fontSize);
        setTextColor(Theme.getColor(Theme.key_dialogTextBlack, resourcesProvider));
        setLinkTextColor(Theme.getColor(Theme.key_chat_messageLinkIn, resourcesProvider));
        setHighlightColor(Theme.getColor(Theme.key_chat_inTextSelectionHighlight, resourcesProvider));
        setTextIsSelectable(true);
        try {
            if (Build.VERSION.SDK_INT < 29 || XiaomiUtilities.isMIUI()) {
                return;
            }
            int color = Theme.getColor(Theme.key_chat_TextSelectionCursor, resourcesProvider);
            Drawable textSelectHandleLeft = getTextSelectHandleLeft();
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            textSelectHandleLeft.setColorFilter(color, mode);
            setTextSelectHandleLeft(textSelectHandleLeft);
            Drawable textSelectHandleRight = getTextSelectHandleRight();
            textSelectHandleRight.setColorFilter(color, mode);
            setTextSelectHandleRight(textSelectHandleRight);
        } catch (Exception unused) {
        }
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str2 : str.split("\n")) {
            String trim = str2.trim();
            boolean z2 = false;
            while (true) {
                if (!trim.startsWith("\u2022") && !trim.startsWith("-") && !trim.startsWith("\u2013") && !trim.startsWith("*")) {
                    break;
                }
                trim = trim.substring(1).trim();
                z2 = true;
            }
            while (trim.startsWith("#")) {
                trim = trim.substring(1).trim();
            }
            String replace = trim.replace("**", "");
            if (!replace.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                if (z2) {
                    sb.append("\u2022 ");
                }
                sb.append(replace);
                z = false;
            } else if (!z) {
                sb.append('\n');
                z = true;
            }
        }
        return sb.length() == 0 ? str.trim() : sb.toString().trim();
    }

    public final void c(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        setText(Emoji.replaceEmoji(charSequence, getPaint().getFontMetricsInt(), false));
    }
}
