package org.telegram.ui.Opexgram;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatAttachAlert;

public abstract class wl4 {
    public static SpannableStringBuilder a(ChatAttachAlert chatAttachAlert, MediaController.PhotoEntry photoEntry) {
        CharSequence text = chatAttachAlert.getCommentView() != null ? chatAttachAlert.getCommentView().getText() : null;
        if (TextUtils.isEmpty(text) && (text = photoEntry.caption) == null) {
            text = "";
        }
        return new SpannableStringBuilder(text);
    }
}
