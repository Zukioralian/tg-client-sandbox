package org.telegram.ui.Opexgram;
import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;

public abstract class g24 {
    public static Notification.BubbleMetadata a(h24 h24Var) {
        if (h24Var == null) {
            return null;
        }
        PendingIntent pendingIntent = h24Var.a;
        IconCompat iconCompat = h24Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, lq8.a(iconCompat, null));
        builder.setDeleteIntent(null).setAutoExpandBubble((h24Var.d & 1) != 0).setSuppressNotification((h24Var.d & 2) != 0);
        int i = h24Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
