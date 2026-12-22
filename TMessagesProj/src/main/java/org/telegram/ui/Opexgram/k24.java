package org.telegram.ui.Opexgram;
import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat;

public final class k24 extends s24 {
    public int[] e;
    public MediaSessionCompat.Token f;

    @Override // s24
    public final void b(n50 n50Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) n50Var.c;
        if (i >= 34) {
            z14.d(builder, z14.b(a24.a(z14.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            z14.d(builder, z14.b(z14.a(), this.e, this.f));
        }
    }
}
