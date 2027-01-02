package android.support.v4.media.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import androidx.car.app.navigation.model.Maneuver;
import org.telegram.ui.Opexgram.bi3;
import org.telegram.ui.Opexgram.h12;
import org.telegram.ui.Opexgram.nh2;
import org.telegram.ui.Opexgram.ph2;
import org.telegram.ui.Opexgram.rj3;
import org.telegram.ui.Opexgram.th2;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;


public final class d extends Binder implements th2 {
    public static final /* synthetic */ int b = 0;
    public final AtomicReference a;

    public d(bi3 bi3Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaSession");
        this.a = new AtomicReference(bi3Var);
    }

    @Override // th2
    public final PlaybackStateCompat g() {
        bi3 bi3Var = (bi3) this.a.get();
        if (bi3Var == null) {
            return null;
        }
        PlaybackStateCompat playbackStateCompat = bi3Var.f;
        MediaMetadataCompat mediaMetadataCompat = bi3Var.h;
        if (playbackStateCompat != null) {
            float f = playbackStateCompat.d;
            long j = playbackStateCompat.l;
            int i = playbackStateCompat.a;
            long j2 = playbackStateCompat.b;
            long j3 = -1;
            if (j2 != -1 && ((i == 3 || i == 4 || i == 5) && j > 0)) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j4 = ((long) (f * (elapsedRealtime - j))) + j2;
                if (mediaMetadataCompat != null) {
                    Bundle bundle = mediaMetadataCompat.a;
                    if (bundle.containsKey("android.media.metadata.DURATION")) {
                        j3 = bundle.getLong("android.media.metadata.DURATION", 0L);
                    }
                }
                long j5 = (j3 < 0 || j4 <= j3) ? j4 < 0 ? 0L : j4 : j3;
                ArrayList arrayList = new ArrayList();
                long j6 = playbackStateCompat.c;
                long j7 = playbackStateCompat.e;
                int i2 = playbackStateCompat.f;
                CharSequence charSequence = playbackStateCompat.h;
                ArrayList arrayList2 = playbackStateCompat.n;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                return new PlaybackStateCompat(playbackStateCompat.a, j5, j6, playbackStateCompat.d, j7, i2, charSequence, elapsedRealtime, arrayList, playbackStateCompat.p, playbackStateCompat.r);
            }
        }
        return playbackStateCompat;
    }

    @Override // th2
    public final void k(ph2 ph2Var) {
        bi3 bi3Var = (bi3) this.a.get();
        if (bi3Var == null) {
            return;
        }
        bi3Var.e.unregister(ph2Var);
        Binder.getCallingPid();
        Binder.getCallingUid();
        synchronized (bi3Var.d) {
        }
    }

    @Override // th2
    public final void l(ph2 ph2Var) {
        bi3 bi3Var = (bi3) this.a.get();
        if (bi3Var == null) {
            return;
        }
        bi3Var.e.register(ph2Var, new rj3("android.media.session.MediaController", Binder.getCallingPid(), Binder.getCallingUid()));
        synchronized (bi3Var.d) {
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws android.os.RemoteException {
        int i3;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("android.support.v4.media.session.IMediaSession");
            return true;
        }
        ph2 ph2Var = null;
        ph2 ph2Var2 = null;
        AtomicReference atomicReference = this.a;
        switch (i) {
            case 1:
                parcel.readString();
                h12.d();
                return false;
            case 2:
                h12.d();
                return false;
            case 3:
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof ph2)) {
                        nh2 nh2Var = new nh2();
                        nh2Var.a = readStrongBinder;
                        ph2Var = nh2Var;
                    } else {
                        ph2Var = (ph2) queryLocalInterface;
                    }
                }
                l(ph2Var);
                parcel2.writeNoException();
                return true;
            case 4:
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof ph2)) {
                        nh2 nh2Var2 = new nh2();
                        nh2Var2.a = readStrongBinder2;
                        ph2Var2 = nh2Var2;
                    } else {
                        ph2Var2 = (ph2) queryLocalInterface2;
                    }
                }
                k(ph2Var2);
                parcel2.writeNoException();
                return true;
            case 5:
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
                h12.d();
                return false;
            case 10:
                h12.d();
                return false;
            case 11:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                h12.d();
                return false;
            case 12:
                parcel.readInt();
                parcel.readInt();
                parcel.readString();
                h12.d();
                return false;
            case 13:
                h12.d();
                return false;
            case 14:
                parcel.readString();
                h12.d();
                return false;
            case 15:
                parcel.readString();
                h12.d();
                return false;
            case 16:
                h12.d();
                return false;
            case 17:
                parcel.readLong();
                h12.d();
                return false;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                h12.d();
                return false;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                h12.d();
                return false;
            case 20:
                h12.d();
                return false;
            case 21:
                h12.d();
                return false;
            case 22:
                h12.d();
                return false;
            case 23:
                h12.d();
                return false;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                parcel.readLong();
                h12.d();
                return false;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                h12.d();
                return false;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                parcel.readString();
                h12.d();
                return false;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                h12.d();
                return false;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                PlaybackStateCompat g = g();
                parcel2.writeNoException();
                if (g == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                g.writeToParcel(parcel2, 1);
                return true;
            case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                parcel2.writeNoException();
                parcel2.writeInt(-1);
                return true;
            case 30:
                h12.d();
                return false;
            case 31:
                h12.d();
                return false;
            case 32:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                h12.d();
                return false;
            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                parcel.readString();
                h12.d();
                return false;
            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                parcel.readString();
                h12.d();
                return false;
            case Maneuver.TYPE_STRAIGHT /* 36 */:
                h12.d();
                return false;
            case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                bi3 bi3Var = (bi3) atomicReference.get();
                i3 = bi3Var != null ? bi3Var.i : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case Maneuver.TYPE_DESTINATION /* 39 */:
                parcel.readInt();
                h12.d();
                return false;
            case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                parcel.readInt();
                parcel2.writeNoException();
                return true;
            case Maneuver.TYPE_DESTINATION_LEFT /* 41 */:
                h12.d();
                return false;
            case Maneuver.TYPE_DESTINATION_RIGHT /* 42 */:
                parcel.readInt();
                h12.d();
                return false;
            case Maneuver.TYPE_ROUNDABOUT_ENTER_CW /* 43 */:
                h12.d();
                return false;
            case Maneuver.TYPE_ROUNDABOUT_EXIT_CW /* 44 */:
                parcel.readInt();
                h12.d();
                return false;
            case Maneuver.TYPE_ROUNDABOUT_ENTER_CCW /* 45 */:
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case Maneuver.TYPE_ROUNDABOUT_EXIT_CCW /* 46 */:
                parcel.readInt();
                h12.d();
                return false;
            case Maneuver.TYPE_FERRY_BOAT_LEFT /* 47 */:
                bi3 bi3Var2 = (bi3) atomicReference.get();
                i3 = bi3Var2 != null ? bi3Var2.j : -1;
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 48:
                parcel.readInt();
                h12.d();
                return false;
            case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                parcel.readFloat();
                h12.d();
                return false;
            case Maneuver.TYPE_FERRY_TRAIN_RIGHT /* 50 */:
                ((bi3) atomicReference.get()).getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            case 51:
                h12.d();
                return false;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
