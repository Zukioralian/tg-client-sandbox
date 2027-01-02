package org.telegram.ui.Opexgram;
import android.support.v4.media.session.MediaSessionCompat;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.session.MediaSessionCompat.QueueItem;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.ref.WeakReference;

public final class ba3 extends Binder implements ph2 {
    public final WeakReference a;

    public ba3(rf3 rf3Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.a = new WeakReference(rf3Var);
    }

    @Override // ph2
    public final void h(int i) {
        rf3 rf3Var = (rf3) this.a.get();
        if (rf3Var != null) {
            rf3Var.e(12, Integer.valueOf(i), null);
        }
    }

    @Override // ph2
    public final void m(PlaybackStateCompat playbackStateCompat) {
        rf3 rf3Var = (rf3) this.a.get();
        if (rf3Var != null) {
            rf3Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // ph2
    public final void onRepeatModeChanged(int i) {
        rf3 rf3Var = (rf3) this.a.get();
        if (rf3Var != null) {
            rf3Var.e(9, Integer.valueOf(i), null);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        switch (i) {
            case 1:
                String readString = parcel.readString();
                Bundle bundle = (Bundle) sp8.a(parcel, Bundle.CREATOR);
                rf3 rf3Var = (rf3) this.a.get();
                if (rf3Var != null) {
                    rf3Var.e(1, readString, bundle);
                }
                return true;
            case 2:
                h12.d();
                return false;
            case 3:
                m((PlaybackStateCompat) sp8.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                h12.d();
                return false;
            case 5:
                parcel.createTypedArrayList(MediaSessionCompat.QueueItem.CREATOR);
                h12.d();
                return false;
            case 6:
                h12.d();
                return false;
            case 7:
                h12.d();
                return false;
            case 8:
                h12.d();
                return false;
            case 9:
                onRepeatModeChanged(parcel.readInt());
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                rf3 rf3Var2 = (rf3) this.a.get();
                if (rf3Var2 != null) {
                    rf3Var2.e(11, Boolean.valueOf(z), null);
                }
                return true;
            case 12:
                h(parcel.readInt());
                return true;
            case 13:
                rf3 rf3Var3 = (rf3) this.a.get();
                if (rf3Var3 != null) {
                    rf3Var3.e(13, null, null);
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
