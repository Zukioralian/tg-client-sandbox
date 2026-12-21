package org.telegram.ui.Opexgram;
import android.app.Notification;

public abstract class w24 {
    public static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z) {
        return builder.setAuthenticationRequired(z);
    }
}
