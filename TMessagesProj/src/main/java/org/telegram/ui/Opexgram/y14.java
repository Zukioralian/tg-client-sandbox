package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

public final class y14 {
    public final Bundle a;
    public IconCompat b;
    public final qb5[] c;
    public final boolean d;
    public final boolean e;
    public final byte f;
    public final int g;
    public final CharSequence h;
    public final PendingIntent i;

    /* JADX WARN: Multi-variable type inference failed */
    public y14(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, qb5[] qb5VarArr, boolean z, int i, boolean z2) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null && iconCompat.getType() == 2) {
            this.g = iconCompat.getResId();
        }
        this.h = j24.c(charSequence);
        this.i = pendingIntent;
        this.a = bundle;
        this.c = qb5VarArr;
        this.d = z;
        this.f = (byte) i;
        this.e = z2;
    }

    public final IconCompat a() {
        int i;
        IconCompat iconCompat = this.b;
        if (iconCompat != null || (i = this.g) == 0) {
            return iconCompat;
        }
        IconCompat e = IconCompat.createWithResource(null, "", i);
        this.b = e;
        return e;
    }
}
