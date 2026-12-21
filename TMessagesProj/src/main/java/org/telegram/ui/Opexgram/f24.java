package org.telegram.ui.Opexgram;
import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

public abstract class f24 {
    public static Notification.BubbleMetadata a(h24 h24Var) {
        PendingIntent pendingIntent;
        if (h24Var == null || (pendingIntent = h24Var.a) == null) {
            return null;
        }
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder();
        IconCompat iconCompat = h24Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder suppressNotification = builder.setIcon(lq8.a(iconCompat, null)).setIntent(pendingIntent).setDeleteIntent(null).setAutoExpandBubble((h24Var.d & 1) != 0).setSuppressNotification((h24Var.d & 2) != 0);
        int i = h24Var.c;
        if (i != 0) {
            suppressNotification.setDesiredHeight(i);
        }
        return suppressNotification.build();
    }
}
