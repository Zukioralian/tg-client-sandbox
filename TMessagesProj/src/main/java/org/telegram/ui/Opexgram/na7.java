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
                int z8 = b09.z(parcel);
                long j = 0;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                Uri uri2 = null;
                String str7 = null;
                String str8 = null;
                ArrayList arrayList5 = null;
                String str9 = null;
                String str10 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            str3 = b09.h(parcel, readInt4);
                            break;
                        case 3:
                            str4 = b09.h(parcel, readInt4);
                            break;
                        case 4:
                            str5 = b09.h(parcel, readInt4);
                            break;
                        case 5:
                            str6 = b09.h(parcel, readInt4);
                            break;
                        case 6:
                            uri2 = (Uri) b09.g(parcel, readInt4, Uri.CREATOR);
                            break;
                        case 7:
                            str7 = b09.h(parcel, readInt4);
                            break;
                        case '\b':
                            j = b09.w(parcel, readInt4);
                            break;
                        case '\t':
                            str8 = b09.h(parcel, readInt4);
                            break;
                        case '\n':
                            arrayList5 = b09.l(parcel, readInt4, Scope.CREATOR);
                            break;
                        case 11:
                            str9 = b09.h(parcel, readInt4);
                            break;
                        case '\f':
                            str10 = b09.h(parcel, readInt4);
                            break;
                        default:
                            b09.y(parcel, readInt4);
                            break;
                    }
                }
                b09.m(parcel, z8);
                return new GoogleSignInAccount(str3, str4, str5, str6, uri2, str7, j, str8, arrayList5, str9, str10);
            case 4:
                int z9 = b09.z(parcel);
                long j2 = 0;
                int i9 = 0;
                boolean z10 = false;
                int i10 = 0;
                String str11 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 1) {
                        i9 = b09.u(parcel, readInt5);
                    } else if (c3 == 2) {
                        str11 = b09.h(parcel, readInt5);
                    } else if (c3 == 3) {
                        j2 = b09.w(parcel, readInt5);
                    } else if (c3 == 4) {
                        i10 = b09.u(parcel, readInt5);
                    } else if (c3 != 5) {
                        b09.y(parcel, readInt5);
                    } else {
                        z10 = b09.n(parcel, readInt5);
                    }
                }
                b09.m(parcel, z9);
                return new za7(i9, str11, z10, j2, i10);
            case 5:
                int z11 = b09.z(parcel);
                boolean z12 = false;
                while (parcel.dataPosition() < z11) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 1) {
                        i6 = b09.u(parcel, readInt6);
                    } else if (c4 != 2) {
                        b09.y(parcel, readInt6);
                    } else {
                        z12 = b09.n(parcel, readInt6);
                    }
                }
                b09.m(parcel, z11);
                return new cw3(i6, z12);
            case 6:
                int z13 = b09.z(parcel);
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < z13) {
                    int readInt7 = parcel.readInt();
                    char c5 = (char) readInt7;
                    if (c5 == 1) {
                        arrayList4 = b09.l(parcel, readInt7, nt1.CREATOR);
                    } else if (c5 == 2) {
                        z4 = b09.n(parcel, readInt7);
                    } else if (c5 == 3) {
                        str12 = b09.h(parcel, readInt7);
                    } else if (c5 != 4) {
                        b09.y(parcel, readInt7);
                    } else {
                        str13 = b09.h(parcel, readInt7);
                    }
                }
                b09.m(parcel, z13);
                return new af(arrayList4, z4, str12, str13);
            case 7:
                int z14 = b09.z(parcel);
                int i11 = 0;
                int i12 = 0;
                String[] strArr = null;
                CursorWindow[] cursorWindowArr = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c6 = (char) readInt8;
                    if (c6 == 1) {
                        strArr = b09.i(parcel, readInt8);
                    } else if (c6 == 2) {
                        cursorWindowArr = (CursorWindow[]) b09.k(parcel, readInt8, CursorWindow.CREATOR);
                    } else if (c6 == 3) {
                        i12 = b09.u(parcel, readInt8);
                    } else if (c6 == 4) {
                        bundle = b09.a(parcel, readInt8);
                    } else if (c6 != 1000) {
                        b09.y(parcel, readInt8);
                    } else {
                        i11 = b09.u(parcel, readInt8);
                    }
                }
                b09.m(parcel, z14);
                DataHolder dataHolder = new DataHolder(i11, strArr, cursorWindowArr, i12, bundle);
                dataHolder.c = new Bundle();
                int i13 = 0;
                while (true) {
                    String[] strArr2 = dataHolder.b;
                    if (i13 >= strArr2.length) {
                        CursorWindow[] cursorWindowArr2 = dataHolder.d;
                        dataHolder.h = new int[cursorWindowArr2.length];
                        int i14 = 0;
                        for (int i15 = 0; i15 < cursorWindowArr2.length; i15++) {
                            dataHolder.h[i15] = i14;
                            i14 += cursorWindowArr2[i15].getNumRows() - (i14 - cursorWindowArr2[i15].getStartPosition());
                        }
                        dataHolder.l = i14;
                        return dataHolder;
                    }
                    dataHolder.c.putInt(strArr2[i13], i13);
                    i13++;
                }
            case 8:
                int z15 = b09.z(parcel);
                int i16 = 0;
                boolean z16 = false;
                boolean z17 = false;
                boolean z18 = false;
                ArrayList arrayList6 = null;
                Account account2 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 1:
                            i16 = b09.u(parcel, readInt9);
                            break;
                        case 2:
                            arrayList6 = b09.l(parcel, readInt9, Scope.CREATOR);
                            break;
                        case 3:
                            account2 = (Account) b09.g(parcel, readInt9, Account.CREATOR);
                            break;
                        case 4:
                            z16 = b09.n(parcel, readInt9);
                            break;
                        case 5:
                            z17 = b09.n(parcel, readInt9);
                            break;
                        case 6:
                            z18 = b09.n(parcel, readInt9);
                            break;
                        case 7:
                            str14 = b09.h(parcel, readInt9);
                            break;
                        case '\b':
                            str15 = b09.h(parcel, readInt9);
                            break;
                        case '\t':
                            arrayList3 = b09.l(parcel, readInt9, y82.CREATOR);
                            break;
                        case '\n':
                            str16 = b09.h(parcel, readInt9);
                            break;
                        default:
                            b09.y(parcel, readInt9);
                            break;
                    }
                }
                b09.m(parcel, z15);
                return new GoogleSignInOptions(i16, arrayList6, account2, z16, z17, z18, str14, str15, GoogleSignInOptions.c(arrayList3), str16);
            case 9:
                int z19 = b09.z(parcel);
                int i17 = 0;
                int i18 = 0;
                while (parcel.dataPosition() < z19) {
                    int readInt10 = parcel.readInt();
                    char c7 = (char) readInt10;
                    if (c7 == 1) {
                        i5 = b09.u(parcel, readInt10);
                    } else if (c7 == 2) {
                        uri = (Uri) b09.g(parcel, readInt10, Uri.CREATOR);
                    } else if (c7 == 3) {
                        i17 = b09.u(parcel, readInt10);
                    } else if (c7 != 4) {
                        b09.y(parcel, readInt10);
                    } else {
                        i18 = b09.u(parcel, readInt10);
                    }
                }
                b09.m(parcel, z19);
                return new d47(i5, uri, i17, i18);
            case 10:
                int z20 = b09.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt11 = parcel.readInt();
                    char c8 = (char) readInt11;
                    if (c8 == 1) {
                        arrayList2 = b09.j(parcel, readInt11);
                    } else if (c8 != 2) {
                        b09.y(parcel, readInt11);
                    } else {
                        str17 = b09.h(parcel, readInt11);
                    }
                }
                b09.m(parcel, z20);
                return new ic7(arrayList2, str17);
            case 11:
                int z21 = b09.z(parcel);
                while (parcel.dataPosition() < z21) {
                    int readInt12 = parcel.readInt();
                    char c9 = (char) readInt12;
                    if (c9 == 1) {
                        i4 = b09.u(parcel, readInt12);
                    } else if (c9 != 2) {
                        b09.y(parcel, readInt12);
                    } else {
                        ad7Var = (ad7) b09.g(parcel, readInt12, ad7.CREATOR);
                    }
                }
                b09.m(parcel, z21);
                return new lc7(i4, ad7Var);
            case 12:
                int z22 = b09.z(parcel);
                cd7 cd7Var = null;
                while (parcel.dataPosition() < z22) {
                    int readInt13 = parcel.readInt();
                    char c10 = (char) readInt13;
                    if (c10 == 1) {
                        i3 = b09.u(parcel, readInt13);
                    } else if (c10 == 2) {
                        sz0Var = (sz0) b09.g(parcel, readInt13, sz0.CREATOR);
                    } else if (c10 != 3) {
                        b09.y(parcel, readInt13);
                    } else {
                        cd7Var = (cd7) b09.g(parcel, readInt13, cd7.CREATOR);
                    }
                }
                b09.m(parcel, z22);
                return new rc7(i3, sz0Var, cd7Var);
            case 13:
                int z23 = b09.z(parcel);
                long j3 = 0;
                long j4 = 0;
                int i19 = -1;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt14 = parcel.readInt();
                    switch ((char) readInt14) {
                        case 1:
                            i20 = b09.u(parcel, readInt14);
                            break;
                        case 2:
                            i21 = b09.u(parcel, readInt14);
                            break;
                        case 3:
                            i22 = b09.u(parcel, readInt14);
                            break;
                        case 4:
                            j3 = b09.w(parcel, readInt14);
                            break;
                        case 5:
                            j4 = b09.w(parcel, readInt14);
                            break;
                        case 6:
                            str18 = b09.h(parcel, readInt14);
                            break;
                        case 7:
                            str19 = b09.h(parcel, readInt14);
                            break;
                        case '\b':
                            i23 = b09.u(parcel, readInt14);
                            break;
                        case '\t':
                            i19 = b09.u(parcel, readInt14);
                            break;
                        default:
                            b09.y(parcel, readInt14);
                            break;
                    }
                }
                b09.m(parcel, z23);
                return new bv3(i20, i21, i22, j3, j4, str18, str19, i23, i19);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                int z24 = b09.z(parcel);
                int i24 = 0;
                GoogleSignInAccount googleSignInAccount2 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 1) {
                        i2 = b09.u(parcel, readInt15);
                    } else if (c11 == 2) {
                        account = (Account) b09.g(parcel, readInt15, Account.CREATOR);
                    } else if (c11 == 3) {
                        i24 = b09.u(parcel, readInt15);
                    } else if (c11 != 4) {
                        b09.y(parcel, readInt15);
                    } else {
                        googleSignInAccount2 = (GoogleSignInAccount) b09.g(parcel, readInt15, GoogleSignInAccount.CREATOR);
                    }
                }
                b09.m(parcel, z24);
                return new ad7(i2, account, i24, googleSignInAccount2);
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                int z25 = b09.z(parcel);
                int i25 = 0;
                boolean z26 = false;
                boolean z27 = false;
                IBinder iBinder = null;
                sz0 sz0Var2 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 1) {
                        i25 = b09.u(parcel, readInt16);
                    } else if (c12 == 2) {
                        iBinder = b09.t(parcel, readInt16);
                    } else if (c12 == 3) {
                        sz0Var2 = (sz0) b09.g(parcel, readInt16, sz0.CREATOR);
                    } else if (c12 == 4) {
                        z26 = b09.n(parcel, readInt16);
                    } else if (c12 != 5) {
                        b09.y(parcel, readInt16);
                    } else {
                        z27 = b09.n(parcel, readInt16);
                    }
                }
                b09.m(parcel, z25);
                return new cd7(i25, iBinder, sz0Var2, z26, z27);
            case 16:
                int z28 = b09.z(parcel);
                String str20 = "";
                String str21 = "";
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 4) {
                        str20 = b09.h(parcel, readInt17);
                    } else if (c13 == 7) {
                        googleSignInAccount = (GoogleSignInAccount) b09.g(parcel, readInt17, GoogleSignInAccount.CREATOR);
                    } else if (c13 != '\b') {
                        b09.y(parcel, readInt17);
                    } else {
                        str21 = b09.h(parcel, readInt17);
                    }
                }
                b09.m(parcel, z28);
                return new SignInAccount(str20, googleSignInAccount, str21);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                int z29 = b09.z(parcel);
                boolean z30 = false;
                int i26 = 0;
                boolean z31 = false;
                ov ovVar = null;
                lv lvVar = null;
                String str22 = null;
                nv nvVar = null;
                mv mvVar = null;
                while (parcel.dataPosition() < z29) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 1:
                            ovVar = (ov) b09.g(parcel, readInt18, ov.CREATOR);
                            break;
                        case 2:
                            lvVar = (lv) b09.g(parcel, readInt18, lv.CREATOR);
                            break;
                        case 3:
                            str22 = b09.h(parcel, readInt18);
                            break;
                        case 4:
                            z30 = b09.n(parcel, readInt18);
                            break;
                        case 5:
                            i26 = b09.u(parcel, readInt18);
                            break;
                        case 6:
                            nvVar = (nv) b09.g(parcel, readInt18, nv.CREATOR);
                            break;
                        case 7:
                            mvVar = (mv) b09.g(parcel, readInt18, mv.CREATOR);
                            break;
                        case '\b':
                            z31 = b09.n(parcel, readInt18);
                            break;
                        default:
                            b09.y(parcel, readInt18);
                            break;
                    }
                }
                b09.m(parcel, z29);
                return new pv(ovVar, lvVar, str22, z30, i26, nvVar, mvVar, z31);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                int z32 = b09.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        b09.y(parcel, readInt19);
                    } else {
                        pendingIntent = (PendingIntent) b09.g(parcel, readInt19, PendingIntent.CREATOR);
                    }
                }
                b09.m(parcel, z32);
                return new qv(pendingIntent);
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                int z33 = b09.z(parcel);
                boolean z34 = false;
                boolean z35 = false;
                boolean z36 = false;
                String str23 = null;
                String str24 = null;
                String str25 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z33) {
                    int readInt20 = parcel.readInt();
                    switch ((char) readInt20) {
                        case 1:
                            z34 = b09.n(parcel, readInt20);
                            break;
                        case 2:
                            str23 = b09.h(parcel, readInt20);
                            break;
                        case 3:
                            str24 = b09.h(parcel, readInt20);
                            break;
                        case 4:
                            z35 = b09.n(parcel, readInt20);
                            break;
                        case 5:
                            str25 = b09.h(parcel, readInt20);
                            break;
                        case 6:
                            arrayList7 = b09.j(parcel, readInt20);
                            break;
                        case 7:
                            z36 = b09.n(parcel, readInt20);
                            break;
                        default:
                            b09.y(parcel, readInt20);
                            break;
                    }
                }
                b09.m(parcel, z33);
                return new lv(z34, str23, str24, z35, str25, arrayList7, z36);
            case 20:
                int z37 = b09.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt21 = parcel.readInt();
                    char c14 = (char) readInt21;
                    if (c14 == 1) {
                        z3 = b09.n(parcel, readInt21);
                    } else if (c14 != 2) {
                        b09.y(parcel, readInt21);
                    } else {
                        str2 = b09.h(parcel, readInt21);
                    }
                }
                b09.m(parcel, z37);
                return new mv(str2, z3);
            case 21:
                int z38 = b09.z(parcel);
                String str26 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    char c15 = (char) readInt22;
                    if (c15 == 1) {
                        z2 = b09.n(parcel, readInt22);
                    } else if (c15 == 2) {
                        bArr = b09.b(parcel, readInt22);
                    } else if (c15 != 3) {
                        b09.y(parcel, readInt22);
                    } else {
                        str26 = b09.h(parcel, readInt22);
                    }
                }
                b09.m(parcel, z38);
                return new nv(z2, bArr, str26);
            case 22:
                int z39 = b09.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        b09.y(parcel, readInt23);
                    } else {
                        z = b09.n(parcel, readInt23);
                    }
                }
                b09.m(parcel, z39);
                return new ov(z);
            case 23:
                int z40 = b09.z(parcel);
                GoogleSignInOptions googleSignInOptions = null;
                while (parcel.dataPosition() < z40) {
                    int readInt24 = parcel.readInt();
                    char c16 = (char) readInt24;
                    if (c16 == 2) {
                        str = b09.h(parcel, readInt24);
                    } else if (c16 != 5) {
                        b09.y(parcel, readInt24);
                    } else {
                        googleSignInOptions = (GoogleSignInOptions) b09.g(parcel, readInt24, GoogleSignInOptions.CREATOR);
                    }
                }
                b09.m(parcel, z40);
                return new SignInConfiguration(str, googleSignInOptions);
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                int z41 = b09.z(parcel);
                String str27 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                Uri uri3 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                m55 m55Var = null;
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str27 = b09.h(parcel, readInt25);
                            break;
                        case 2:
                            str28 = b09.h(parcel, readInt25);
                            break;
                        case 3:
                            str29 = b09.h(parcel, readInt25);
                            break;
                        case 4:
                            str30 = b09.h(parcel, readInt25);
                            break;
                        case 5:
                            uri3 = (Uri) b09.g(parcel, readInt25, Uri.CREATOR);
                            break;
                        case 6:
                            str31 = b09.h(parcel, readInt25);
                            break;
                        case 7:
                            str32 = b09.h(parcel, readInt25);
                            break;
                        case '\b':
                            str33 = b09.h(parcel, readInt25);
                            break;
                        case '\t':
                            m55Var = (m55) b09.g(parcel, readInt25, m55.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt25);
                            break;
                    }
                }
                b09.m(parcel, z41);
                return new av5(str27, str28, str29, str30, uri3, str31, str32, str33, m55Var);
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                try {
                    return Transport.a(parcel.readString());
                } catch (jn6 e) {
                    le6.i(e);
                    return null;
                }
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                try {
                    return kl.a(parcel.readString());
                } catch (jl e2) {
                    le6.i(e2);
                    return null;
                }
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                int z42 = b09.z(parcel);
                long j5 = 0;
                long j6 = 0;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                String str37 = null;
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                String str42 = null;
                nt6 nt6Var = null;
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    switch ((char) readInt26) {
                        case 2:
                            str34 = b09.h(parcel, readInt26);
                            break;
                        case 3:
                            str35 = b09.h(parcel, readInt26);
                            break;
                        case 4:
                            j5 = b09.w(parcel, readInt26);
                            break;
                        case 5:
                            str36 = b09.h(parcel, readInt26);
                            break;
                        case 6:
                            str37 = b09.h(parcel, readInt26);
                            break;
                        case 7:
                            str38 = b09.h(parcel, readInt26);
                            break;
                        case '\b':
                            str39 = b09.h(parcel, readInt26);
                            break;
                        case '\t':
                            str40 = b09.h(parcel, readInt26);
                            break;
                        case '\n':
                            str41 = b09.h(parcel, readInt26);
                            break;
                        case 11:
                            j6 = b09.w(parcel, readInt26);
                            break;
                        case '\f':
                            str42 = b09.h(parcel, readInt26);
                            break;
                        case '\r':
                            nt6Var = (nt6) b09.g(parcel, readInt26, nt6.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt26);
                            break;
                    }
                }
                b09.m(parcel, z42);
                return new o6(str34, str35, j5, str36, str37, str38, str39, str40, str41, j6, str42, nt6Var);
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                int z43 = b09.z(parcel);
                boolean z44 = false;
                boolean z45 = false;
                String str43 = null;
                String str44 = null;
                IBinder iBinder2 = null;
                c34 c34Var = null;
                while (parcel.dataPosition() < z43) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            str43 = b09.h(parcel, readInt27);
                            break;
                        case 3:
                            str44 = b09.h(parcel, readInt27);
                            break;
                        case 4:
                            iBinder2 = b09.t(parcel, readInt27);
                            break;
                        case 5:
                            c34Var = (c34) b09.g(parcel, readInt27, c34.CREATOR);
                            break;
                        case 6:
                            z44 = b09.n(parcel, readInt27);
                            break;
                        case 7:
                            z45 = b09.n(parcel, readInt27);
                            break;
                        default:
                            b09.y(parcel, readInt27);
                            break;
                    }
                }
                b09.m(parcel, z43);
                return new qa0(str43, str44, iBinder2, c34Var, z44, z45);
            default:
                int z46 = b09.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z46) {
                    int readInt28 = parcel.readInt();
                    char c17 = (char) readInt28;
                    if (c17 == 2) {
                        latLng = (LatLng) b09.g(parcel, readInt28, LatLng.CREATOR);
                    } else if (c17 == 3) {
                        f = b09.r(parcel, readInt28);
                    } else if (c17 == 4) {
                        f2 = b09.r(parcel, readInt28);
                    } else if (c17 != 5) {
                        b09.y(parcel, readInt28);
                    } else {
                        f3 = b09.r(parcel, readInt28);
                    }
                }
                b09.m(parcel, z46);
                return new CameraPosition(latLng, f, f2, f3);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new xd6[i];
            case 1:
                return new bw3[i];
            case 2:
                return new ma7[i];
            case 3:
                return new GoogleSignInAccount[i];
            case 4:
                return new za7[i];
            case 5:
                return new cw3[i];
            case 6:
                return new af[i];
            case 7:
                return new DataHolder[i];
            case 8:
                return new GoogleSignInOptions[i];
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
                return new SignInAccount[i];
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
                return new Transport[i];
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
