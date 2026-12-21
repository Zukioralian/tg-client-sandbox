package org.telegram.ui.Opexgram;
import android.app.Notification;

public abstract class v24 {
    public static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z) {
        return builder.setAllowGeneratedReplies(z);
    }
}
