package org.telegram.ui.Opexgram;
import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Intent;
import android.database.CursorWindow;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

public final class na7 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ na7(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z4 = false;
        int i6 = 0;
        int i7 = 0;
        ArrayList arrayList = null;
        LatLng latLng = null;
        String str = null;
        byte[] bArr = null;
        String str2 = null;
        PendingIntent pendingIntent = null;
        GoogleSignInAccount googleSignInAccount = null;
        Account account = null;
        sz0 sz0Var = null;
        ad7 ad7Var = null;
        ArrayList arrayList2 = null;
        Uri uri = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        Intent intent = null;
        PendingIntent pendingIntent2 = null;
        switch (this.a) {
            case 0:
                int z5 = b09.z(parcel);
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        i = b09.u(parcel, readInt);
                    } else if (c != 2) {
                        b09.y(parcel, readInt);
                    } else {
                        arrayList = b09.l(parcel, readInt, bv3.CREATOR);
                    }
                }
                b09.m(parcel, z5);
                return new xd6(i, arrayList);
            case 1:
                int z6 = b09.z(parcel);
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        b09.y(parcel, readInt2);
                    } else {
                        pendingIntent2 = (PendingIntent) b09.g(parcel, readInt2, PendingIntent.CREATOR);
                    }
                }
                b09.m(parcel, z6);
                return new bw3(pendingIntent2);
            case 2:
                int z7 = b09.z(parcel);
                int i8 = 0;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i7 = b09.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i8 = b09.u(parcel, readInt3);
                    } else if (c2 != 3) {
                        b09.y(parcel, readInt3);
                    } else {
                        intent = (Intent) b09.g(parcel, readInt3, Intent.CREATOR);
                    }
                }
                b09.m(parcel, z7);
                return new ma7(i7, i8, intent);
            case 3:
                return GoogleSignInAccount.CREATOR.createFromParcel(parcel);
            case 4:
                return new za7[i];
            case 5:
                return new cw3[i];
            case 6:
                return new af[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return GoogleSignInOptions.CREATOR.createFromParcel(parcel);
            case 9:
                return new d47[i];
            case 10:
                return new ic7[i];
            case 11:
                return new lc7[i];
            case 12:
                return new rc7[i];
            case 13:
                return new bv3[i];
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return new ad7[i];
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return new cd7[i];
            case 16:
                return SignInAccount.CREATOR.createFromParcel(parcel);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return new pv[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return new qv[i];
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return new lv[i];
            case 20:
                return new mv[i];
            case 21:
                return new nv[i];
            case 22:
                return new ov[i];
            case 23:
                return new SignInConfiguration[i];
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return new av5[i];
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                try { return Transport.fromString(parcel.readString()); } catch (Exception e) { le6.i(e); return null; }
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return new kl[i];
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return new o6[i];
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return new qa0[i];
            default:
                return new CameraPosition[i];
        }
    }
}
