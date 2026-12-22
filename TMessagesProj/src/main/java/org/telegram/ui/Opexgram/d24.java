package org.telegram.ui.Opexgram;
import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

public final class d24 extends s24 {
    public IconCompat e;
    public IconCompat f;
    public boolean g;

    @Override // s24
    public final void b(n50 n50Var) {
        Notification.Builder builder = (Notification.Builder) n50Var.c;
        Context context = (Context) n50Var.b;
        Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(builder).setBigContentTitle(this.b);
        IconCompat iconCompat = this.e;
        if (iconCompat != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                c24.a(bigContentTitle, lq8.a(iconCompat, context));
            } else if (iconCompat.getType() == 1) {
                bigContentTitle = bigContentTitle.bigPicture(((BitmapDrawable) iconCompat.loadDrawable(context)).getBitmap());
            }
        }
        if (this.g) {
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 == null) {
                bigContentTitle.bigLargeIcon((Bitmap) null);
            } else {
                b24.a(bigContentTitle, lq8.a(iconCompat2, context));
            }
        }
        if (this.d) {
            bigContentTitle.setSummaryText(this.c);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            c24.c(bigContentTitle, false);
            c24.b(bigContentTitle, null);
        }
    }

    @Override // s24
    public final String c() {
        return "androidx.core.app.NotificationCompat$BigPictureStyle";
    }
}
