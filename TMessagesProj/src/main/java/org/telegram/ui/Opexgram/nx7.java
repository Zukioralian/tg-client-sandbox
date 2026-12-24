package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

public final class nx7 extends x2 {
    public static final Parcelable.Creator<nx7> CREATOR = new vp7((byte) (28));
    public final int a;
    public final IBinder b;
    public final IBinder c;
    public final PendingIntent d;
    public final String e;
    public final String f;

    public nx7(int i, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str, String str2) {
        this.a = i;
        this.b = iBinder;
        this.c = iBinder2;
        this.d = pendingIntent;
        this.e = Build.VERSION.SDK_INT >= 30 ? null : str;
        this.f = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        d09.f(parcel, 2, this.b);
        d09.f(parcel, 3, this.c);
        d09.k(parcel, 4, this.d, i);
        d09.l(parcel, 5, this.e);
        d09.l(parcel, 6, this.f);
        d09.s(parcel, r);
    }
}
