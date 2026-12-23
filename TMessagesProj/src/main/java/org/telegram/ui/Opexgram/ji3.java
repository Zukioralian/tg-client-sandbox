package org.telegram.ui.Opexgram;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat.QueueItem;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.car.app.navigation.model.Maneuver;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;

public final class ji3 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ji3(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i = 0;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        PendingIntent pendingIntent = null;
        String str = null;
        ArrayList arrayList = null;
        String str2 = null;
        ArrayList arrayList2 = null;
        String str3 = null;
        zh2 zh2Var = null;
        Bundle bundle = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                return new li3(parcel);
            case 1:
                return new MediaSessionCompat.QueueItem(parcel);
            case 2:
                MediaSession.Token token = (MediaSession.Token) parcel.readParcelable(null);
                token.getClass();
                return new mi3(token, null);
            case 3:
                return new MediaSessionCompat.Token(parcel.readParcelable(null), null);
            case 4:
                nz3 nz3Var = new nz3(parcel);
                nz3Var.a = parcel.readInt();
                return nz3Var;
            case 5:
                return ParcelImpl.CREATOR.createFromParcel(parcel);
            case 6:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.a = parcel.readInt();
                parcelableVolumeInfo.c = parcel.readInt();
                parcelableVolumeInfo.d = parcel.readInt();
                parcelableVolumeInfo.e = parcel.readInt();
                parcelableVolumeInfo.b = parcel.readInt();
                return parcelableVolumeInfo;
            case 7:
                int z2 = b09.z(parcel);
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 1) {
                        b09.y(parcel, readInt);
                    } else {
                        pendingIntent = (PendingIntent) b09.g(parcel, readInt, PendingIntent.CREATOR);
                    }
                }
                b09.m(parcel, z2);
                return new nu4(pendingIntent);
            case 8:
                int z3 = b09.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        b09.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) b09.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                b09.m(parcel, z3);
                return new ou4(pendingIntent2);
            case 9:
                return new nx4(parcel);
            case 10:
                return new PlaybackStateCompat(parcel);
            case 11:
                return new mx4(parcel);
            case 12:
                return new h85(parcel.readInt(), parcel.readFloat());
            case 13:
                return new RatingCompat(parcel.readInt(), parcel.readFloat());
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                int z4 = b09.z(parcel);
                while (parcel.dataPosition() < z4) {
                    b09.y(parcel, parcel.readInt());
                }
                b09.m(parcel, z4);
                return new sa5();
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                int z5 = b09.z(parcel);
                while (parcel.dataPosition() < z5) {
                    b09.y(parcel, parcel.readInt());
                }
                b09.m(parcel, z5);
                return new ta5();
            case 16:
                int z6 = b09.z(parcel);
                while (parcel.dataPosition() < z6) {
                    b09.y(parcel, parcel.readInt());
                }
                b09.m(parcel, z6);
                return new eb5();
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                int z7 = b09.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    if (((char) readInt3) != 2) {
                        b09.y(parcel, readInt3);
                    } else {
                        bundle = b09.a(parcel, readInt3);
                    }
                }
                b09.m(parcel, z7);
                return new tb5(bundle);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                se5 se5Var = new se5();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int i5 = re5.b;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface(zh2.h);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof zh2)) {
                        yh2 yh2Var = new yh2();
                        yh2Var.a = readStrongBinder;
                        zh2Var = yh2Var;
                    } else {
                        zh2Var = (zh2) queryLocalInterface;
                    }
                }
                se5Var.a = zh2Var;
                return se5Var;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                int z8 = b09.z(parcel);
                while (parcel.dataPosition() < z8) {
                    b09.y(parcel, parcel.readInt());
                }
                b09.m(parcel, z8);
                return new fv5();
            case 20:
                return new b96(parcel);
            case 21:
                int z9 = b09.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    if (((char) readInt4) != 1) {
                        b09.y(parcel, readInt4);
                    } else {
                        str3 = b09.h(parcel, readInt4);
                    }
                }
                b09.m(parcel, z9);
                return new j97(str3);
            case 22:
                int z10 = b09.z(parcel);
                String str4 = null;
                int i6 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt5 = parcel.readInt();
                    char c = (char) readInt5;
                    if (c == 1) {
                        i = b09.u(parcel, readInt5);
                    } else if (c == 2) {
                        str4 = b09.h(parcel, readInt5);
                    } else if (c != 3) {
                        b09.y(parcel, readInt5);
                    } else {
                        i6 = b09.u(parcel, readInt5);
                    }
                }
                b09.m(parcel, z10);
                return new n97(i, i6, str4);
            case 23:
                int z11 = b09.z(parcel);
                String str5 = null;
                int i7 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c2 = (char) readInt6;
                    if (c2 == 1) {
                        i4 = b09.u(parcel, readInt6);
                    } else if (c2 == 2) {
                        str5 = b09.h(parcel, readInt6);
                    } else if (c2 != 3) {
                        b09.y(parcel, readInt6);
                    } else {
                        i7 = b09.u(parcel, readInt6);
                    }
                }
                b09.m(parcel, z11);
                return new eu6(i4, i7, str5);
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                int z12 = b09.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        b09.y(parcel, readInt7);
                    } else {
                        arrayList2 = b09.l(parcel, readInt7, n97.CREATOR);
                    }
                }
                b09.m(parcel, z12);
                return new r97(arrayList2);
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                int z13 = b09.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        b09.y(parcel, readInt8);
                    } else {
                        str2 = b09.h(parcel, readInt8);
                    }
                }
                b09.m(parcel, z13);
                return new v97(str2);
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                int z14 = b09.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        b09.y(parcel, readInt9);
                    } else {
                        arrayList = b09.e(parcel, readInt9);
                    }
                }
                b09.m(parcel, z14);
                return new aa7(arrayList);
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                int z15 = b09.z(parcel);
                Bundle bundle2 = null;
                int i8 = 0;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c3 = (char) readInt10;
                    if (c3 == 1) {
                        i3 = b09.u(parcel, readInt10);
                    } else if (c3 == 2) {
                        i8 = b09.u(parcel, readInt10);
                    } else if (c3 != 3) {
                        b09.y(parcel, readInt10);
                    } else {
                        bundle2 = b09.a(parcel, readInt10);
                    }
                }
                b09.m(parcel, z15);
                return new y82(i3, i8, bundle2);
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                int z16 = b09.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c4 = (char) readInt11;
                    if (c4 == 1) {
                        i2 = b09.u(parcel, readInt11);
                    } else if (c4 != 2) {
                        b09.y(parcel, readInt11);
                    } else {
                        str = b09.h(parcel, readInt11);
                    }
                }
                b09.m(parcel, z16);
                return new gu0(i2, str);
            default:
                int z17 = b09.z(parcel);
                int i9 = 0;
                while (parcel.dataPosition() < z17) {
                    int readInt12 = parcel.readInt();
                    char c5 = (char) readInt12;
                    if (c5 == 1) {
                        z = b09.n(parcel, readInt12);
                    } else if (c5 != 2) {
                        b09.y(parcel, readInt12);
                    } else {
                        i9 = b09.u(parcel, readInt12);
                    }
                }
                b09.m(parcel, z17);
                return new aw3(z, i9);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new li3[i];
            case 1:
                return new MediaSessionCompat.QueueItem[i];
            case 2:
                return new mi3[i];
            case 3:
                return new MediaSessionCompat.Token[i];
            case 4:
                return new nz3[i];
            case 5:
                return new ParcelImpl[i];
            case 6:
                return new ParcelableVolumeInfo[i];
            case 7:
                return new nu4[i];
            case 8:
                return new ou4[i];
            case 9:
                return new nx4[i];
            case 10:
                return new PlaybackStateCompat[i];
            case 11:
                return new mx4[i];
            case 12:
                return new h85[i];
            case 13:
                return new RatingCompat[i];
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return new sa5[i];
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return new ta5[i];
            case 16:
                return new eb5[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return new tb5[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return new se5[i];
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return new fv5[i];
            case 20:
                return new b96[i];
            case 21:
                return new j97[i];
            case 22:
                return new n97[i];
            case 23:
                return new eu6[i];
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return new r97[i];
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return new v97[i];
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return new aa7[i];
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return new y82[i];
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return new gu0[i];
            default:
                return new aw3[i];
        }
    }
}
