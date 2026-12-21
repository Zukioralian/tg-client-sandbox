package org.telegram.ui.Opexgram;
import android.accounts.Account;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identity.intents.model.UserAddress;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.MaskedWallet;
import java.util.ArrayList;

public final class t99 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ t99(byte b) {
        this.a = b;
    }

    public static void a(n62 n62Var, Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        int i2 = n62Var.a;
        d09.q(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = n62Var.b;
        d09.q(parcel, 2, 4);
        parcel.writeInt(i3);
        int i4 = n62Var.c;
        d09.q(parcel, 3, 4);
        parcel.writeInt(i4);
        d09.l(parcel, 4, n62Var.d);
        d09.f(parcel, 5, n62Var.e);
        d09.o(parcel, 6, n62Var.f, i);
        d09.b(parcel, 7, n62Var.h);
        d09.k(parcel, 8, n62Var.l, i);
        d09.o(parcel, 10, n62Var.n, i);
        d09.o(parcel, 11, n62Var.p, i);
        boolean z = n62Var.r;
        d09.q(parcel, 12, 4);
        parcel.writeInt(z ? 1 : 0);
        int i5 = n62Var.s;
        d09.q(parcel, 13, 4);
        parcel.writeInt(i5);
        boolean z2 = n62Var.t;
        d09.q(parcel, 14, 4);
        parcel.writeInt(z2 ? 1 : 0);
        d09.l(parcel, 15, n62Var.v);
        d09.s(parcel, r);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        float f = 0.0f;
        int i = 0;
        boolean z = false;
        int i2 = 0;
        int i3 = 0;
        boolean z2 = false;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        String str = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        String str2 = null;
        String str3 = null;
        ArrayList arrayList3 = null;
        String[] strArr = null;
        ArrayList arrayList4 = null;
        PendingIntent pendingIntent = null;
        Status status = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        Bundle bundle = null;
        String str7 = null;
        byte[] bArr = null;
        String str8 = null;
        switch (this.a) {
            case 0:
                int z3 = b09.z(parcel);
                float f2 = 0.0f;
                int i9 = 0;
                while (parcel.dataPosition() < z3) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        i = b09.u(parcel, readInt);
                    } else if (c == 2) {
                        f = b09.r(parcel, readInt);
                    } else if (c == 3) {
                        f2 = b09.r(parcel, readInt);
                    } else if (c != 4) {
                        b09.y(parcel, readInt);
                    } else {
                        i9 = b09.u(parcel, readInt);
                    }
                }
                b09.m(parcel, z3);
                return new LandmarkParcel(i, f, f2, i9);
            case 1:
                int z4 = b09.z(parcel);
                String str9 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        str = b09.h(parcel, readInt2);
                    } else if (c2 != 3) {
                        b09.y(parcel, readInt2);
                    } else {
                        str9 = b09.h(parcel, readInt2);
                    }
                }
                b09.m(parcel, z4);
                ls6 ls6Var = new ls6();
                ls6Var.a = str;
                ls6Var.b = str9;
                return ls6Var;
            case 2:
                int z5 = b09.z(parcel);
                int i10 = 0;
                byte b = 0;
                byte b2 = 0;
                byte b3 = 0;
                byte b4 = 0;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            i10 = b09.u(parcel, readInt3);
                            break;
                        case 3:
                            str10 = b09.h(parcel, readInt3);
                            break;
                        case 4:
                            str11 = b09.h(parcel, readInt3);
                            break;
                        case 5:
                            str12 = b09.h(parcel, readInt3);
                            break;
                        case 6:
                            str13 = b09.h(parcel, readInt3);
                            break;
                        case 7:
                            str14 = b09.h(parcel, readInt3);
                            break;
                        case '\b':
                            str15 = b09.h(parcel, readInt3);
                            break;
                        case '\t':
                            b = b09.p(parcel, readInt3);
                            break;
                        case '\n':
                            b2 = b09.p(parcel, readInt3);
                            break;
                        case 11:
                            b3 = b09.p(parcel, readInt3);
                            break;
                        case '\f':
                            b4 = b09.p(parcel, readInt3);
                            break;
                        case '\r':
                            str16 = b09.h(parcel, readInt3);
                            break;
                        default:
                            b09.y(parcel, readInt3);
                            break;
                    }
                }
                b09.m(parcel, z5);
                return new f69(i10, str10, str11, str12, str13, str14, str15, b, b2, b3, b4, str16);
            case 3:
                int z6 = b09.z(parcel);
                Bundle bundle2 = new Bundle();
                Scope[] scopeArr = n62.w;
                nt1[] nt1VarArr = n62.x;
                nt1[] nt1VarArr2 = nt1VarArr;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                boolean z7 = false;
                int i14 = 0;
                boolean z8 = false;
                String str17 = null;
                IBinder iBinder = null;
                Account account = null;
                String str18 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 1:
                            i11 = b09.u(parcel, readInt4);
                            break;
                        case 2:
                            i12 = b09.u(parcel, readInt4);
                            break;
                        case 3:
                            i13 = b09.u(parcel, readInt4);
                            break;
                        case 4:
                            str17 = b09.h(parcel, readInt4);
                            break;
                        case 5:
                            iBinder = b09.t(parcel, readInt4);
                            break;
                        case 6:
                            scopeArr = (Scope[]) b09.k(parcel, readInt4, Scope.CREATOR);
                            break;
                        case 7:
                            bundle2 = b09.a(parcel, readInt4);
                            break;
                        case '\b':
                            account = (Account) b09.g(parcel, readInt4, Account.CREATOR);
                            break;
                        case '\t':
                        default:
                            b09.y(parcel, readInt4);
                            break;
                        case '\n':
                            nt1VarArr = (nt1[]) b09.k(parcel, readInt4, nt1.CREATOR);
                            break;
                        case 11:
                            nt1VarArr2 = (nt1[]) b09.k(parcel, readInt4, nt1.CREATOR);
                            break;
                        case '\f':
                            z7 = b09.n(parcel, readInt4);
                            break;
                        case '\r':
                            i14 = b09.u(parcel, readInt4);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            z8 = b09.n(parcel, readInt4);
                            break;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            str18 = b09.h(parcel, readInt4);
                            break;
                    }
                }
                b09.m(parcel, z6);
                return new n62(i11, i12, i13, str17, iBinder, scopeArr, bundle2, account, nt1VarArr, nt1VarArr2, z7, i14, z8, str18);
            case 4:
                int z9 = b09.z(parcel);
                Boolean bool = null;
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        str8 = b09.h(parcel, readInt5);
                    } else if (c3 == 3) {
                        bool = b09.o(parcel, readInt5);
                    } else if (c3 == 4) {
                        str19 = b09.h(parcel, readInt5);
                    } else if (c3 != 5) {
                        b09.y(parcel, readInt5);
                    } else {
                        str20 = b09.h(parcel, readInt5);
                    }
                }
                b09.m(parcel, z9);
                return new dq(str8, bool, str19, str20);
            case 5:
                int z10 = b09.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 2) {
                        b09.y(parcel, readInt6);
                    } else {
                        i8 = b09.u(parcel, readInt6);
                    }
                }
                b09.m(parcel, z10);
                return new h69(i8);
            case 6:
                int z11 = b09.z(parcel);
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    if (((char) readInt7) != 1) {
                        b09.y(parcel, readInt7);
                    } else {
                        bArr = b09.b(parcel, readInt7);
                    }
                }
                b09.m(parcel, z11);
                return new s99(bArr);
            case 7:
                int z12 = b09.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt8 = parcel.readInt();
                    char c4 = (char) readInt8;
                    if (c4 == 2) {
                        str7 = b09.h(parcel, readInt8);
                    } else if (c4 != 3) {
                        b09.y(parcel, readInt8);
                    } else {
                        str21 = b09.h(parcel, readInt8);
                    }
                }
                b09.m(parcel, z12);
                au auVar = new au();
                auVar.a = str7;
                auVar.b = str21;
                return auVar;
            case 8:
                int z13 = b09.z(parcel);
                while (parcel.dataPosition() < z13) {
                    int readInt9 = parcel.readInt();
                    char c5 = (char) readInt9;
                    if (c5 == 1) {
                        i7 = b09.u(parcel, readInt9);
                    } else if (c5 != 2) {
                        b09.y(parcel, readInt9);
                    } else {
                        bundle = b09.a(parcel, readInt9);
                    }
                }
                b09.m(parcel, z13);
                return new o99(i7, bundle);
            case 9:
                int z14 = b09.z(parcel);
                double d = 0.0d;
                boolean z15 = false;
                boolean z16 = false;
                boolean z17 = false;
                boolean z18 = false;
                boolean z19 = false;
                boolean z20 = false;
                boolean z21 = false;
                boolean z22 = false;
                String str22 = null;
                ArrayList arrayList5 = null;
                rt2 rt2Var = null;
                qa0 qa0Var = null;
                ArrayList arrayList6 = null;
                vw8 vw8Var = null;
                h69 h69Var = null;
                while (parcel.dataPosition() < z14) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 2:
                            str22 = b09.h(parcel, readInt10);
                            break;
                        case 3:
                            arrayList5 = b09.j(parcel, readInt10);
                            break;
                        case 4:
                            z15 = b09.n(parcel, readInt10);
                            break;
                        case 5:
                            rt2Var = (rt2) b09.g(parcel, readInt10, rt2.CREATOR);
                            break;
                        case 6:
                            z16 = b09.n(parcel, readInt10);
                            break;
                        case 7:
                            qa0Var = (qa0) b09.g(parcel, readInt10, qa0.CREATOR);
                            break;
                        case '\b':
                            z17 = b09.n(parcel, readInt10);
                            break;
                        case '\t':
                            d = b09.q(parcel, readInt10);
                            break;
                        case '\n':
                            z18 = b09.n(parcel, readInt10);
                            break;
                        case 11:
                            z19 = b09.n(parcel, readInt10);
                            break;
                        case '\f':
                            z20 = b09.n(parcel, readInt10);
                            break;
                        case '\r':
                            arrayList6 = b09.j(parcel, readInt10);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            z21 = b09.n(parcel, readInt10);
                            break;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            b09.u(parcel, readInt10);
                            break;
                        case 16:
                            z22 = b09.n(parcel, readInt10);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                            vw8Var = (vw8) b09.g(parcel, readInt10, vw8.CREATOR);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                            h69Var = (h69) b09.g(parcel, readInt10, h69.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt10);
                            break;
                    }
                }
                b09.m(parcel, z14);
                return new ra0(str22, arrayList5, z15, rt2Var, z16, qa0Var, z17, d, z18, z19, z20, arrayList6, z21, z22, vw8Var, h69Var);
            case 10:
                int z23 = b09.z(parcel);
                String str23 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt11 = parcel.readInt();
                    char c6 = (char) readInt11;
                    if (c6 == 2) {
                        str6 = b09.h(parcel, readInt11);
                    } else if (c6 == 3) {
                        str23 = b09.h(parcel, readInt11);
                    } else if (c6 != 4) {
                        b09.y(parcel, readInt11);
                    } else {
                        i6 = b09.u(parcel, readInt11);
                    }
                }
                b09.m(parcel, z23);
                rl2 rl2Var = new rl2();
                rl2Var.a = str6;
                rl2Var.b = str23;
                rl2Var.c = i6;
                return rl2Var;
            case 11:
                int z24 = b09.z(parcel);
                String str24 = null;
                ag6 ag6Var = null;
                ls6 ls6Var2 = null;
                ls6 ls6Var3 = null;
                while (parcel.dataPosition() < z24) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        str5 = b09.h(parcel, readInt12);
                    } else if (c7 == 3) {
                        str24 = b09.h(parcel, readInt12);
                    } else if (c7 == 4) {
                        ag6Var = (ag6) b09.g(parcel, readInt12, ag6.CREATOR);
                    } else if (c7 == 5) {
                        ls6Var2 = (ls6) b09.g(parcel, readInt12, ls6.CREATOR);
                    } else if (c7 != 6) {
                        b09.y(parcel, readInt12);
                    } else {
                        ls6Var3 = (ls6) b09.g(parcel, readInt12, ls6.CREATOR);
                    }
                }
                b09.m(parcel, z24);
                f27 f27Var = new f27();
                f27Var.a = str5;
                f27Var.b = str24;
                f27Var.c = ag6Var;
                f27Var.d = ls6Var2;
                f27Var.e = ls6Var3;
                return f27Var;
            case 12:
                int z25 = b09.z(parcel);
                String str25 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 1) {
                        str4 = b09.h(parcel, readInt13);
                    } else if (c8 == 2) {
                        f = b09.r(parcel, readInt13);
                    } else if (c8 == 3) {
                        str25 = b09.h(parcel, readInt13);
                    } else if (c8 != 4) {
                        b09.y(parcel, readInt13);
                    } else {
                        i5 = b09.u(parcel, readInt13);
                    }
                }
                b09.m(parcel, z25);
                return new zf9(f, i5, str4, str25);
            case 13:
                int z26 = b09.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        f = b09.r(parcel, readInt14);
                    } else if (c9 != 2) {
                        b09.y(parcel, readInt14);
                    } else {
                        i4 = b09.u(parcel, readInt14);
                    }
                }
                b09.m(parcel, z26);
                return new eg9(f, i4);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                int z27 = b09.z(parcel);
                ArrayList arrayList7 = null;
                String[] strArr2 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt15 = parcel.readInt();
                    char c10 = (char) readInt15;
                    if (c10 == 1) {
                        status = (Status) b09.g(parcel, readInt15, Status.CREATOR);
                    } else if (c10 == 2) {
                        arrayList7 = b09.l(parcel, readInt15, nr9.CREATOR);
                    } else if (c10 != 3) {
                        b09.y(parcel, readInt15);
                    } else {
                        strArr2 = b09.i(parcel, readInt15);
                    }
                }
                b09.m(parcel, z27);
                se9 se9Var = new se9();
                se9Var.a = status;
                se9Var.b = arrayList7;
                se9Var.c = strArr2;
                return se9Var;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                int z28 = b09.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        b09.y(parcel, readInt16);
                    } else {
                        pendingIntent = (PendingIntent) b09.g(parcel, readInt16, PendingIntent.CREATOR);
                    }
                }
                b09.m(parcel, z28);
                return new we9(pendingIntent);
            case 16:
                int z29 = b09.z(parcel);
                String str26 = null;
                String str27 = null;
                tv8 tv8Var = null;
                String str28 = null;
                String str29 = null;
                Float f3 = null;
                vm9 vm9Var = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 1:
                            str26 = b09.h(parcel, readInt17);
                            break;
                        case 2:
                            str27 = b09.h(parcel, readInt17);
                            break;
                        case 3:
                            tv8Var = (tv8) b09.g(parcel, readInt17, tv8.CREATOR);
                            break;
                        case 4:
                            str28 = b09.h(parcel, readInt17);
                            break;
                        case 5:
                            str29 = b09.h(parcel, readInt17);
                            break;
                        case 6:
                            f3 = b09.s(parcel, readInt17);
                            break;
                        case 7:
                            vm9Var = (vm9) b09.g(parcel, readInt17, vm9.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt17);
                            break;
                    }
                }
                b09.m(parcel, z29);
                return new ye9(str26, str27, tv8Var, str28, str29, f3, vm9Var);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                try {
                    return y60.a(parcel.readInt());
                } catch (x60 e) {
                    le6.i(e);
                    return null;
                }
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                int z30 = b09.z(parcel);
                String str30 = null;
                String str31 = null;
                ArrayList arrayList8 = null;
                String str32 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            arrayList4 = b09.e(parcel, readInt18);
                            break;
                        case 3:
                        default:
                            b09.y(parcel, readInt18);
                            break;
                        case 4:
                            str30 = b09.h(parcel, readInt18);
                            break;
                        case 5:
                            str31 = b09.h(parcel, readInt18);
                            break;
                        case 6:
                            arrayList8 = b09.e(parcel, readInt18);
                            break;
                        case 7:
                            z2 = b09.n(parcel, readInt18);
                            break;
                        case '\b':
                            str32 = b09.h(parcel, readInt18);
                            break;
                    }
                }
                b09.m(parcel, z30);
                qm2 qm2Var = new qm2();
                qm2Var.a = arrayList4;
                qm2Var.b = str30;
                qm2Var.c = str31;
                qm2Var.d = arrayList8;
                qm2Var.e = z2;
                qm2Var.f = str32;
                return qm2Var;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                int z31 = b09.z(parcel);
                int[] iArr = null;
                RemoteViews remoteViews = null;
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z31) {
                    int readInt19 = parcel.readInt();
                    char c11 = (char) readInt19;
                    if (c11 == 1) {
                        strArr = b09.i(parcel, readInt19);
                    } else if (c11 == 2) {
                        iArr = b09.d(parcel, readInt19);
                    } else if (c11 == 3) {
                        remoteViews = (RemoteViews) b09.g(parcel, readInt19, RemoteViews.CREATOR);
                    } else if (c11 != 4) {
                        b09.y(parcel, readInt19);
                    } else {
                        bArr2 = b09.b(parcel, readInt19);
                    }
                }
                b09.m(parcel, z31);
                bj9 bj9Var = new bj9();
                bj9Var.a = strArr;
                bj9Var.b = iArr;
                bj9Var.c = remoteViews;
                bj9Var.d = bArr2;
                return bj9Var;
            case 20:
                int z32 = b09.z(parcel);
                tv8 tv8Var2 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt20 = parcel.readInt();
                    char c12 = (char) readInt20;
                    if (c12 == 1) {
                        i3 = b09.u(parcel, readInt20);
                    } else if (c12 == 2) {
                        arrayList3 = b09.l(parcel, readInt20, ye9.CREATOR);
                    } else if (c12 != 3) {
                        b09.y(parcel, readInt20);
                    } else {
                        tv8Var2 = (tv8) b09.g(parcel, readInt20, tv8.CREATOR);
                    }
                }
                b09.m(parcel, z32);
                return new cj9(i3, arrayList3, tv8Var2);
            case 21:
                int z33 = b09.z(parcel);
                long j = 0;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                while (parcel.dataPosition() < z33) {
                    int readInt21 = parcel.readInt();
                    char c13 = (char) readInt21;
                    if (c13 == 1) {
                        j = b09.w(parcel, readInt21);
                    } else if (c13 == 2) {
                        bArr3 = b09.b(parcel, readInt21);
                    } else if (c13 == 3) {
                        bArr4 = b09.b(parcel, readInt21);
                    } else if (c13 != 4) {
                        b09.y(parcel, readInt21);
                    } else {
                        bArr5 = b09.b(parcel, readInt21);
                    }
                }
                b09.m(parcel, z33);
                return new ij9(j, bArr3, bArr4, bArr5);
            case 22:
                int z34 = b09.z(parcel);
                int i15 = -1;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                boolean z35 = false;
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                String str37 = null;
                ArrayList arrayList9 = null;
                String str38 = null;
                String str39 = null;
                String str40 = null;
                byte[] bArr6 = null;
                String str41 = null;
                cs9 cs9Var = null;
                Integer num = null;
                while (parcel.dataPosition() < z34) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 2:
                            str33 = b09.h(parcel, readInt22);
                            break;
                        case 3:
                            str34 = b09.h(parcel, readInt22);
                            break;
                        case 4:
                            str35 = b09.h(parcel, readInt22);
                            break;
                        case 5:
                            str36 = b09.h(parcel, readInt22);
                            break;
                        case 6:
                            str37 = b09.h(parcel, readInt22);
                            break;
                        case 7:
                            i16 = b09.u(parcel, readInt22);
                            break;
                        case '\b':
                            arrayList9 = b09.l(parcel, readInt22, d47.CREATOR);
                            break;
                        case '\t':
                            i17 = b09.u(parcel, readInt22);
                            break;
                        case '\n':
                            i15 = b09.u(parcel, readInt22);
                            break;
                        case 11:
                            str38 = b09.h(parcel, readInt22);
                            break;
                        case '\f':
                            str39 = b09.h(parcel, readInt22);
                            break;
                        case '\r':
                            i18 = b09.u(parcel, readInt22);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            str40 = b09.h(parcel, readInt22);
                            break;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            bArr6 = b09.b(parcel, readInt22);
                            break;
                        case 16:
                            str41 = b09.h(parcel, readInt22);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                            z35 = b09.n(parcel, readInt22);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                            cs9Var = (cs9) b09.g(parcel, readInt22, cs9.CREATOR);
                            break;
                        case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                            num = b09.v(parcel, readInt22);
                            break;
                        default:
                            b09.y(parcel, readInt22);
                            break;
                    }
                }
                b09.m(parcel, z34);
                return new CastDevice(str33, str34, str35, str36, str37, i16, arrayList9, i17, i15, str38, str39, i18, str40, bArr6, str41, z35, cs9Var, num);
            case 23:
                int z36 = b09.z(parcel);
                ArrayList arrayList10 = new ArrayList();
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = arrayList11;
                ArrayList arrayList14 = arrayList12;
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                ArrayList arrayList17 = new ArrayList();
                boolean z37 = false;
                ag6 ag6Var2 = null;
                String str42 = null;
                String str43 = null;
                String str44 = null;
                String str45 = null;
                String str46 = null;
                String str47 = null;
                String str48 = null;
                String str49 = null;
                String str50 = null;
                String str51 = null;
                String str52 = null;
                t33 t33Var = null;
                while (parcel.dataPosition() < z36) {
                    int readInt23 = parcel.readInt();
                    ag6 ag6Var3 = ag6Var2;
                    switch ((char) readInt23) {
                        case 2:
                            ag6Var2 = ag6Var3;
                            str3 = b09.h(parcel, readInt23);
                            continue;
                        case 3:
                            ag6Var2 = ag6Var3;
                            str46 = b09.h(parcel, readInt23);
                            continue;
                        case 4:
                            ag6Var2 = ag6Var3;
                            str47 = b09.h(parcel, readInt23);
                            continue;
                        case 5:
                            ag6Var2 = ag6Var3;
                            str48 = b09.h(parcel, readInt23);
                            continue;
                        case 6:
                            ag6Var2 = ag6Var3;
                            str49 = b09.h(parcel, readInt23);
                            continue;
                        case 7:
                            ag6Var2 = ag6Var3;
                            str50 = b09.h(parcel, readInt23);
                            continue;
                        case '\b':
                            ag6Var2 = ag6Var3;
                            str44 = b09.h(parcel, readInt23);
                            continue;
                        case '\t':
                            ag6Var2 = ag6Var3;
                            str43 = b09.h(parcel, readInt23);
                            continue;
                        case '\n':
                            ag6Var2 = ag6Var3;
                            str42 = b09.h(parcel, readInt23);
                            continue;
                        case 11:
                            ag6Var2 = ag6Var3;
                            str45 = b09.h(parcel, readInt23);
                            continue;
                        case '\f':
                            ag6Var2 = ag6Var3;
                            i2 = b09.u(parcel, readInt23);
                            continue;
                        case '\r':
                            arrayList10 = b09.l(parcel, readInt23, f27.CREATOR);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            ag6Var2 = (ag6) b09.g(parcel, readInt23, ag6.CREATOR);
                            continue;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            ag6Var2 = ag6Var3;
                            arrayList13 = b09.l(parcel, readInt23, LatLng.CREATOR);
                            continue;
                        case 16:
                            ag6Var2 = ag6Var3;
                            str51 = b09.h(parcel, readInt23);
                            continue;
                        case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                            ag6Var2 = ag6Var3;
                            str52 = b09.h(parcel, readInt23);
                            continue;
                        case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                            ag6Var2 = ag6Var3;
                            arrayList14 = b09.l(parcel, readInt23, er2.CREATOR);
                            continue;
                        case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                            ag6Var2 = ag6Var3;
                            z37 = b09.n(parcel, readInt23);
                            continue;
                        case 20:
                            ag6Var2 = ag6Var3;
                            arrayList15 = b09.l(parcel, readInt23, ls6.CREATOR);
                            continue;
                        case 21:
                            ag6Var2 = ag6Var3;
                            arrayList16 = b09.l(parcel, readInt23, je6.CREATOR);
                            continue;
                        case 22:
                            ag6Var2 = ag6Var3;
                            arrayList17 = b09.l(parcel, readInt23, ls6.CREATOR);
                            continue;
                        case 23:
                            ag6Var2 = ag6Var3;
                            t33Var = (t33) b09.g(parcel, readInt23, t33.CREATOR);
                            continue;
                        default:
                            b09.y(parcel, readInt23);
                            break;
                    }
                    ag6Var2 = ag6Var3;
                }
                b09.m(parcel, z36);
                v33 v33Var = new v33();
                v33Var.a = str3;
                v33Var.b = str46;
                v33Var.c = str47;
                v33Var.d = str48;
                v33Var.e = str49;
                v33Var.f = str50;
                v33Var.h = str44;
                v33Var.l = str43;
                v33Var.n = str42;
                v33Var.p = str45;
                v33Var.r = i2;
                v33Var.s = arrayList10;
                v33Var.t = ag6Var2;
                v33Var.v = arrayList13;
                v33Var.w = str51;
                v33Var.x = str52;
                v33Var.y = arrayList14;
                v33Var.z = z37;
                v33Var.E = arrayList15;
                v33Var.F = arrayList16;
                v33Var.G = arrayList17;
                v33Var.H = t33Var;
                return v33Var;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                int z38 = b09.z(parcel);
                boolean z39 = true;
                int i19 = 0;
                int i20 = 0;
                boolean z40 = false;
                int i21 = 0;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str53 = b09.h(parcel, readInt24);
                            break;
                        case 3:
                            i19 = b09.u(parcel, readInt24);
                            break;
                        case 4:
                            i20 = b09.u(parcel, readInt24);
                            break;
                        case 5:
                            str54 = b09.h(parcel, readInt24);
                            break;
                        case 6:
                            str55 = b09.h(parcel, readInt24);
                            break;
                        case 7:
                            z39 = b09.n(parcel, readInt24);
                            break;
                        case '\b':
                            str56 = b09.h(parcel, readInt24);
                            break;
                        case '\t':
                            z40 = b09.n(parcel, readInt24);
                            break;
                        case '\n':
                            i21 = b09.u(parcel, readInt24);
                            break;
                        default:
                            b09.y(parcel, readInt24);
                            break;
                    }
                }
                b09.m(parcel, z38);
                return new bl9(str53, i19, i20, str54, str55, z39, str56, z40, i21);
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                int z41 = b09.z(parcel);
                String str57 = null;
                String[] strArr3 = null;
                String str58 = null;
                me7 me7Var = null;
                me7 me7Var2 = null;
                v33[] v33VarArr = null;
                u44[] u44VarArr = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                rl2[] rl2VarArr = null;
                while (parcel.dataPosition() < z41) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 2:
                            str2 = b09.h(parcel, readInt25);
                            break;
                        case 3:
                            str57 = b09.h(parcel, readInt25);
                            break;
                        case 4:
                            strArr3 = b09.i(parcel, readInt25);
                            break;
                        case 5:
                            str58 = b09.h(parcel, readInt25);
                            break;
                        case 6:
                            me7Var = (me7) b09.g(parcel, readInt25, me7.CREATOR);
                            break;
                        case 7:
                            me7Var2 = (me7) b09.g(parcel, readInt25, me7.CREATOR);
                            break;
                        case '\b':
                            v33VarArr = (v33[]) b09.k(parcel, readInt25, v33.CREATOR);
                            break;
                        case '\t':
                            u44VarArr = (u44[]) b09.k(parcel, readInt25, u44.CREATOR);
                            break;
                        case '\n':
                            userAddress = (UserAddress) b09.g(parcel, readInt25, UserAddress.CREATOR);
                            break;
                        case 11:
                            userAddress2 = (UserAddress) b09.g(parcel, readInt25, UserAddress.CREATOR);
                            break;
                        case '\f':
                            rl2VarArr = (rl2[]) b09.k(parcel, readInt25, rl2.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt25);
                            break;
                    }
                }
                b09.m(parcel, z41);
                MaskedWallet maskedWallet = new MaskedWallet();
                maskedWallet.a = str2;
                maskedWallet.b = str57;
                maskedWallet.c = strArr3;
                maskedWallet.d = str58;
                maskedWallet.e = me7Var;
                maskedWallet.f = me7Var2;
                maskedWallet.h = v33VarArr;
                maskedWallet.l = u44VarArr;
                maskedWallet.n = userAddress;
                maskedWallet.p = userAddress2;
                maskedWallet.r = rl2VarArr;
                return maskedWallet;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                int z42 = b09.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt26 = parcel.readInt();
                    char c14 = (char) readInt26;
                    if (c14 == 1) {
                        z = b09.n(parcel, readInt26);
                    } else if (c14 != 2) {
                        b09.y(parcel, readInt26);
                    } else {
                        arrayList2 = b09.j(parcel, readInt26);
                    }
                }
                b09.m(parcel, z42);
                return new vm9(z, arrayList2);
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                int z43 = b09.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt27 = parcel.readInt();
                    if (((char) readInt27) != 1) {
                        b09.y(parcel, readInt27);
                    } else {
                        arrayList = b09.l(parcel, readInt27, ij9.CREATOR);
                    }
                }
                b09.m(parcel, z43);
                return new xm9(arrayList);
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                int z44 = b09.z(parcel);
                int i22 = 1;
                boolean z45 = false;
                boolean z46 = false;
                String str59 = null;
                String str60 = null;
                String str61 = null;
                o99[] o99VarArr = null;
                String str62 = null;
                jp9 jp9Var = null;
                while (parcel.dataPosition() < z44) {
                    int readInt28 = parcel.readInt();
                    char c15 = (char) readInt28;
                    if (c15 == 11) {
                        str62 = b09.h(parcel, readInt28);
                    } else if (c15 != '\f') {
                        switch (c15) {
                            case 1:
                                str59 = b09.h(parcel, readInt28);
                                break;
                            case 2:
                                str60 = b09.h(parcel, readInt28);
                                break;
                            case 3:
                                z45 = b09.n(parcel, readInt28);
                                break;
                            case 4:
                                i22 = b09.u(parcel, readInt28);
                                break;
                            case 5:
                                z46 = b09.n(parcel, readInt28);
                                break;
                            case 6:
                                str61 = b09.h(parcel, readInt28);
                                break;
                            case 7:
                                o99VarArr = (o99[]) b09.k(parcel, readInt28, o99.CREATOR);
                                break;
                            default:
                                b09.y(parcel, readInt28);
                                break;
                        }
                    } else {
                        jp9Var = (jp9) b09.g(parcel, readInt28, jp9.CREATOR);
                    }
                }
                b09.m(parcel, z44);
                return new nm9(str59, str60, z45, i22, z46, str61, o99VarArr, str62, jp9Var);
            default:
                int z47 = b09.z(parcel);
                long j2 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                while (parcel.dataPosition() < z47) {
                    int readInt29 = parcel.readInt();
                    char c16 = (char) readInt29;
                    if (c16 == 1) {
                        i23 = b09.u(parcel, readInt29);
                    } else if (c16 == 2) {
                        i24 = b09.u(parcel, readInt29);
                    } else if (c16 == 3) {
                        i25 = b09.u(parcel, readInt29);
                    } else if (c16 == 4) {
                        i26 = b09.u(parcel, readInt29);
                    } else if (c16 != 5) {
                        b09.y(parcel, readInt29);
                    } else {
                        j2 = b09.w(parcel, readInt29);
                    }
                }
                b09.m(parcel, z47);
                return new fp9(i23, i24, i25, j2, i26);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new LandmarkParcel[i];
            case 1:
                return new ls6[i];
            case 2:
                return new f69[i];
            case 3:
                return new n62[i];
            case 4:
                return new dq[i];
            case 5:
                return new h69[i];
            case 6:
                return new s99[i];
            case 7:
                return new au[i];
            case 8:
                return new o99[i];
            case 9:
                return new ra0[i];
            case 10:
                return new rl2[i];
            case 11:
                return new f27[i];
            case 12:
                return new zf9[i];
            case 13:
                return new eg9[i];
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return new se9[i];
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return new we9[i];
            case 16:
                return new ye9[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return new y60[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return new qm2[i];
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return new bj9[i];
            case 20:
                return new cj9[i];
            case 21:
                return new ij9[i];
            case 22:
                return new CastDevice[i];
            case 23:
                return new v33[i];
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return new bl9[i];
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return new MaskedWallet[i];
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return new vm9[i];
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return new xm9[i];
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return new nm9[i];
            default:
                return new fp9[i];
        }
    }
}
