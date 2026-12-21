package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.identity.intents.model.UserAddress;
import java.util.ArrayList;

public final class ke7 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ ke7(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long j = 0;
        boolean z = true;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z2 = false;
        int i5 = 0;
        boolean z3 = false;
        int i6 = 0;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        int i7 = 0;
        String[] strArr = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        ArrayList arrayList = null;
        byte[][] bArr = null;
        String str6 = null;
        String str7 = null;
        Bundle bundle = null;
        String str8 = null;
        gi giVar = null;
        ha0 ha0Var = null;
        String str9 = null;
        Status status = null;
        Intent intent = null;
        switch (this.a) {
            case 0:
                int z7 = b09.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = b09.u(parcel, readInt);
                    } else if (c != 3) {
                        b09.y(parcel, readInt);
                    } else {
                        strArr = b09.i(parcel, readInt);
                    }
                }
                b09.m(parcel, z7);
                qt qtVar = new qt();
                qtVar.a = i;
                qtVar.b = strArr;
                return qtVar;
            case 1:
                int z8 = b09.z(parcel);
                while (parcel.dataPosition() < z8) {
                    int readInt2 = parcel.readInt();
                    if (((char) readInt2) != 1) {
                        b09.y(parcel, readInt2);
                    } else {
                        intent = (Intent) b09.g(parcel, readInt2, Intent.CREATOR);
                    }
                }
                b09.m(parcel, z8);
                return new wu0(intent);
            case 2:
                int z9 = b09.z(parcel);
                int i8 = 0;
                int i9 = 0;
                PendingIntent pendingIntent = null;
                String str10 = null;
                Integer num = null;
                while (parcel.dataPosition() < z9) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 1) {
                        i8 = b09.u(parcel, readInt3);
                    } else if (c2 == 2) {
                        i9 = b09.u(parcel, readInt3);
                    } else if (c2 == 3) {
                        pendingIntent = (PendingIntent) b09.g(parcel, readInt3, PendingIntent.CREATOR);
                    } else if (c2 == 4) {
                        str10 = b09.h(parcel, readInt3);
                    } else if (c2 != 5) {
                        b09.y(parcel, readInt3);
                    } else {
                        num = b09.v(parcel, readInt3);
                    }
                }
                b09.m(parcel, z9);
                return new sz0(i8, i9, pendingIntent, str10, num);
            case 3:
                int z10 = b09.z(parcel);
                i03 i03Var = null;
                while (parcel.dataPosition() < z10) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        status = (Status) b09.g(parcel, readInt4, Status.CREATOR);
                    } else if (c3 != 2) {
                        b09.y(parcel, readInt4);
                    } else {
                        i03Var = (i03) b09.g(parcel, readInt4, i03.CREATOR);
                    }
                }
                b09.m(parcel, z10);
                return new h03(status, i03Var);
            case 4:
                int z11 = b09.z(parcel);
                ga0 ga0Var = null;
                UserAddress userAddress = null;
                nt4 nt4Var = null;
                String str11 = null;
                Bundle bundle2 = null;
                String str12 = null;
                Bundle bundle3 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 1:
                            str9 = b09.h(parcel, readInt5);
                            break;
                        case 2:
                            ga0Var = (ga0) b09.g(parcel, readInt5, ga0.CREATOR);
                            break;
                        case 3:
                            userAddress = (UserAddress) b09.g(parcel, readInt5, UserAddress.CREATOR);
                            break;
                        case 4:
                            nt4Var = (nt4) b09.g(parcel, readInt5, nt4.CREATOR);
                            break;
                        case 5:
                            str11 = b09.h(parcel, readInt5);
                            break;
                        case 6:
                            bundle2 = b09.a(parcel, readInt5);
                            break;
                        case 7:
                            str12 = b09.h(parcel, readInt5);
                            break;
                        case '\b':
                            bundle3 = b09.a(parcel, readInt5);
                            break;
                        default:
                            b09.y(parcel, readInt5);
                            break;
                    }
                }
                b09.m(parcel, z11);
                dt4 dt4Var = new dt4();
                dt4Var.a = str9;
                dt4Var.b = ga0Var;
                dt4Var.c = userAddress;
                dt4Var.d = nt4Var;
                dt4Var.e = str11;
                dt4Var.f = bundle2;
                dt4Var.h = str12;
                dt4Var.l = bundle3;
                return dt4Var;
            case 5:
                int z12 = b09.z(parcel);
                long j2 = 0;
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                int i30 = 0;
                int i31 = 0;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                int i35 = 0;
                int i36 = 0;
                boolean z13 = false;
                boolean z14 = false;
                ArrayList arrayList2 = null;
                int[] iArr = null;
                String str13 = null;
                IBinder iBinder = null;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 2:
                            arrayList2 = b09.j(parcel, readInt6);
                            break;
                        case 3:
                            iArr = b09.d(parcel, readInt6);
                            break;
                        case 4:
                            j2 = b09.w(parcel, readInt6);
                            break;
                        case 5:
                            str13 = b09.h(parcel, readInt6);
                            break;
                        case 6:
                            i10 = b09.u(parcel, readInt6);
                            break;
                        case 7:
                            i11 = b09.u(parcel, readInt6);
                            break;
                        case '\b':
                            i12 = b09.u(parcel, readInt6);
                            break;
                        case '\t':
                            i13 = b09.u(parcel, readInt6);
                            break;
                        case '\n':
                            i14 = b09.u(parcel, readInt6);
                            break;
                        case 11:
                            i15 = b09.u(parcel, readInt6);
                            break;
                        case '\f':
                            i16 = b09.u(parcel, readInt6);
                            break;
                        case '\r':
                            i17 = b09.u(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            i18 = b09.u(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            i19 = b09.u(parcel, readInt6);
                            break;
                        case 16:
                            i20 = b09.u(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                            i21 = b09.u(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                            i22 = b09.u(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                            i23 = b09.u(parcel, readInt6);
                            break;
                        case 20:
                            i24 = b09.u(parcel, readInt6);
                            break;
                        case 21:
                            i25 = b09.u(parcel, readInt6);
                            break;
                        case 22:
                            i26 = b09.u(parcel, readInt6);
                            break;
                        case 23:
                            i27 = b09.u(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                            i28 = b09.u(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_FORK_LEFT /* 25 */:
                            i29 = b09.u(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                            i30 = b09.u(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                            i31 = b09.u(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                            i32 = b09.u(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                            i33 = b09.u(parcel, readInt6);
                            break;
                        case 30:
                            i34 = b09.u(parcel, readInt6);
                            break;
                        case 31:
                            i35 = b09.u(parcel, readInt6);
                            break;
                        case ' ':
                            i36 = b09.u(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                            iBinder = b09.t(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                            z13 = b09.n(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                            z14 = b09.n(parcel, readInt6);
                            break;
                        default:
                            b09.y(parcel, readInt6);
                            break;
                    }
                }
                b09.m(parcel, z12);
                return new c34(arrayList2, iArr, j2, str13, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, iBinder, z13, z14);
            case 6:
                int z15 = b09.z(parcel);
                boolean z16 = false;
                boolean z17 = false;
                while (parcel.dataPosition() < z15) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 2) {
                        i7 = b09.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        z16 = b09.n(parcel, readInt7);
                    } else if (c4 != 4) {
                        b09.y(parcel, readInt7);
                    } else {
                        z17 = b09.n(parcel, readInt7);
                    }
                }
                b09.m(parcel, z15);
                return new cs9(i7, z16, z17);
            case 7:
                int z18 = b09.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        b09.y(parcel, readInt8);
                    } else {
                        z6 = b09.n(parcel, readInt8);
                    }
                }
                b09.m(parcel, z18);
                return new wr9(z6);
            case 8:
                int z19 = b09.z(parcel);
                boolean z20 = false;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                boolean z25 = false;
                while (parcel.dataPosition() < z19) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 1:
                            z20 = b09.n(parcel, readInt9);
                            break;
                        case 2:
                            z21 = b09.n(parcel, readInt9);
                            break;
                        case 3:
                            z22 = b09.n(parcel, readInt9);
                            break;
                        case 4:
                            z23 = b09.n(parcel, readInt9);
                            break;
                        case 5:
                            z24 = b09.n(parcel, readInt9);
                            break;
                        case 6:
                            z25 = b09.n(parcel, readInt9);
                            break;
                        default:
                            b09.y(parcel, readInt9);
                            break;
                    }
                }
                b09.m(parcel, z19);
                return new i03(z20, z21, z22, z23, z24, z25);
            case 9:
                int z26 = b09.z(parcel);
                boolean z27 = false;
                boolean z28 = false;
                nu5 nu5Var = null;
                ArrayList arrayList3 = null;
                ot4 ot4Var = null;
                om6 om6Var = null;
                String str14 = null;
                Bundle bundle4 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            z5 = b09.n(parcel, readInt10);
                            break;
                        case 2:
                            z27 = b09.n(parcel, readInt10);
                            break;
                        case 3:
                            ha0Var = (ha0) b09.g(parcel, readInt10, ha0.CREATOR);
                            break;
                        case 4:
                            z28 = b09.n(parcel, readInt10);
                            break;
                        case 5:
                            nu5Var = (nu5) b09.g(parcel, readInt10, nu5.CREATOR);
                            break;
                        case 6:
                            arrayList3 = b09.e(parcel, readInt10);
                            break;
                        case 7:
                            ot4Var = (ot4) b09.g(parcel, readInt10, ot4.CREATOR);
                            break;
                        case '\b':
                            om6Var = (om6) b09.g(parcel, readInt10, om6.CREATOR);
                            break;
                        case '\t':
                            z = b09.n(parcel, readInt10);
                            break;
                        case '\n':
                            str14 = b09.h(parcel, readInt10);
                            break;
                        case 11:
                            bundle4 = b09.a(parcel, readInt10);
                            break;
                        default:
                            b09.y(parcel, readInt10);
                            break;
                    }
                }
                b09.m(parcel, z26);
                et4 et4Var = new et4();
                et4Var.a = z5;
                et4Var.b = z27;
                et4Var.c = ha0Var;
                et4Var.d = z28;
                et4Var.e = nu5Var;
                et4Var.f = arrayList3;
                et4Var.h = ot4Var;
                et4Var.l = om6Var;
                et4Var.n = z;
                et4Var.p = str14;
                et4Var.r = bundle4;
                return et4Var;
            case 10:
                int z29 = b09.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                int i37 = 0;
                int i38 = 0;
                qj7 qj7Var = null;
                while (parcel.dataPosition() < z29) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 2:
                            d = b09.q(parcel, readInt11);
                            break;
                        case 3:
                            z4 = b09.n(parcel, readInt11);
                            break;
                        case 4:
                            i37 = b09.u(parcel, readInt11);
                            break;
                        case 5:
                            giVar = (gi) b09.g(parcel, readInt11, gi.CREATOR);
                            break;
                        case 6:
                            i38 = b09.u(parcel, readInt11);
                            break;
                        case 7:
                            qj7Var = (qj7) b09.g(parcel, readInt11, qj7.CREATOR);
                            break;
                        case '\b':
                            d2 = b09.q(parcel, readInt11);
                            break;
                        default:
                            b09.y(parcel, readInt11);
                            break;
                    }
                }
                b09.m(parcel, z29);
                df7 df7Var = new df7();
                df7Var.a = d;
                df7Var.b = z4;
                df7Var.c = i37;
                df7Var.d = giVar;
                df7Var.e = i38;
                df7Var.f = qj7Var;
                df7Var.h = d2;
                return df7Var;
            case 11:
                int z30 = b09.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 1) {
                        b09.y(parcel, readInt12);
                    } else {
                        j = b09.w(parcel, readInt12);
                    }
                }
                b09.m(parcel, z30);
                return new ef7(j);
            case 12:
                int z31 = b09.z(parcel);
                long j3 = -1;
                long j4 = -1;
                int i39 = 1;
                int i40 = 1;
                while (parcel.dataPosition() < z31) {
                    int readInt13 = parcel.readInt();
                    char c5 = (char) readInt13;
                    if (c5 == 1) {
                        i39 = b09.u(parcel, readInt13);
                    } else if (c5 == 2) {
                        i40 = b09.u(parcel, readInt13);
                    } else if (c5 == 3) {
                        j3 = b09.w(parcel, readInt13);
                    } else if (c5 != 4) {
                        b09.y(parcel, readInt13);
                    } else {
                        j4 = b09.w(parcel, readInt13);
                    }
                }
                b09.m(parcel, z31);
                return new mf7(j3, i39, i40, j4);
            case 13:
                int z32 = b09.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt14 = parcel.readInt();
                    char c6 = (char) readInt14;
                    if (c6 == 2) {
                        i6 = b09.u(parcel, readInt14);
                    } else if (c6 != 3) {
                        b09.y(parcel, readInt14);
                    } else {
                        str8 = b09.h(parcel, readInt14);
                    }
                }
                b09.m(parcel, z32);
                nt4 nt4Var2 = new nt4();
                nt4Var2.a = i6;
                nt4Var2.b = str8;
                return nt4Var2;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                int z33 = b09.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        b09.y(parcel, readInt15);
                    } else {
                        z3 = b09.n(parcel, readInt15);
                    }
                }
                b09.m(parcel, z33);
                return new pf7(z3);
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                int z34 = b09.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt16 = parcel.readInt();
                    char c7 = (char) readInt16;
                    if (c7 == 2) {
                        i5 = b09.u(parcel, readInt16);
                    } else if (c7 != 3) {
                        b09.y(parcel, readInt16);
                    } else {
                        bundle = b09.a(parcel, readInt16);
                    }
                }
                b09.m(parcel, z34);
                ot4 ot4Var2 = new ot4();
                ot4Var2.a = i5;
                ot4Var2.b = bundle;
                return ot4Var2;
            case 16:
                int z35 = b09.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        b09.y(parcel, readInt17);
                    } else {
                        z2 = b09.n(parcel, readInt17);
                    }
                }
                b09.m(parcel, z35);
                return new b92(z2);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                int z36 = b09.z(parcel);
                int i41 = 0;
                int i42 = 0;
                int i43 = 0;
                boolean z37 = false;
                boolean z38 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        i41 = b09.u(parcel, readInt18);
                    } else if (c8 == 2) {
                        z37 = b09.n(parcel, readInt18);
                    } else if (c8 == 3) {
                        z38 = b09.n(parcel, readInt18);
                    } else if (c8 == 4) {
                        i42 = b09.u(parcel, readInt18);
                    } else if (c8 != 5) {
                        b09.y(parcel, readInt18);
                    } else {
                        i43 = b09.u(parcel, readInt18);
                    }
                }
                b09.m(parcel, z36);
                return new wg5(i41, i42, i43, z37, z38);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                int z39 = b09.z(parcel);
                while (parcel.dataPosition() < z39) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 1) {
                        b09.y(parcel, readInt19);
                    } else {
                        str7 = b09.h(parcel, readInt19);
                    }
                }
                b09.m(parcel, z39);
                return new gg7(str7);
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                int z40 = b09.z(parcel);
                byte[] bArr2 = null;
                byte[] bArr3 = null;
                byte[] bArr4 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt20 = parcel.readInt();
                    char c9 = (char) readInt20;
                    if (c9 == 1) {
                        bArr2 = b09.b(parcel, readInt20);
                    } else if (c9 == 2) {
                        bArr3 = b09.b(parcel, readInt20);
                    } else if (c9 == 3) {
                        bArr4 = b09.b(parcel, readInt20);
                    } else if (c9 != 4) {
                        b09.y(parcel, readInt20);
                    } else {
                        i4 = b09.u(parcel, readInt20);
                    }
                }
                b09.m(parcel, z40);
                return new sg7(bArr2 == null ? null : jk8.o(bArr2.length, bArr2), bArr3 == null ? null : jk8.o(bArr3.length, bArr3), bArr4 != null ? jk8.o(bArr4.length, bArr4) : null, i4);
            case 20:
                int z41 = b09.z(parcel);
                int i44 = 0;
                String str15 = null;
                while (parcel.dataPosition() < z41) {
                    int readInt21 = parcel.readInt();
                    char c10 = (char) readInt21;
                    if (c10 == 2) {
                        str6 = b09.h(parcel, readInt21);
                    } else if (c10 == 3) {
                        str15 = b09.h(parcel, readInt21);
                    } else if (c10 == 4) {
                        i3 = b09.u(parcel, readInt21);
                    } else if (c10 != 5) {
                        b09.y(parcel, readInt21);
                    } else {
                        i44 = b09.u(parcel, readInt21);
                    }
                }
                b09.m(parcel, z41);
                return new ah7(str6, str15, i3, i44);
            case 21:
                int z42 = b09.z(parcel);
                while (parcel.dataPosition() < z42) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 1) {
                        b09.y(parcel, readInt22);
                    } else {
                        bArr = b09.c(parcel, readInt22);
                    }
                }
                b09.m(parcel, z42);
                return new lh7(bArr);
            case 22:
                int z43 = b09.z(parcel);
                while (parcel.dataPosition() < z43) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 1) {
                        b09.y(parcel, readInt23);
                    } else {
                        arrayList = b09.j(parcel, readInt23);
                    }
                }
                b09.m(parcel, z43);
                nu5 nu5Var2 = new nu5();
                nu5Var2.a = arrayList;
                return nu5Var2;
            case 23:
                int z44 = b09.z(parcel);
                r55 r55Var = null;
                u55 u55Var = null;
                byte[] bArr5 = null;
                ArrayList arrayList4 = null;
                Double d3 = null;
                ArrayList arrayList5 = null;
                dq dqVar = null;
                Integer num2 = null;
                mh6 mh6Var = null;
                String str16 = null;
                wp wpVar = null;
                String str17 = null;
                ResultReceiver resultReceiver = null;
                while (parcel.dataPosition() < z44) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            r55Var = (r55) b09.g(parcel, readInt24, r55.CREATOR);
                            break;
                        case 3:
                            u55Var = (u55) b09.g(parcel, readInt24, u55.CREATOR);
                            break;
                        case 4:
                            bArr5 = b09.b(parcel, readInt24);
                            break;
                        case 5:
                            arrayList4 = b09.l(parcel, readInt24, q55.CREATOR);
                            break;
                        case 6:
                            int x = b09.x(parcel, readInt24);
                            if (x != 0) {
                                b09.B(parcel, x, 8);
                                d3 = Double.valueOf(parcel.readDouble());
                                break;
                            } else {
                                d3 = null;
                                break;
                            }
                        case 7:
                            arrayList5 = b09.l(parcel, readInt24, p55.CREATOR);
                            break;
                        case '\b':
                            dqVar = (dq) b09.g(parcel, readInt24, dq.CREATOR);
                            break;
                        case '\t':
                            num2 = b09.v(parcel, readInt24);
                            break;
                        case '\n':
                            mh6Var = (mh6) b09.g(parcel, readInt24, mh6.CREATOR);
                            break;
                        case 11:
                            str16 = b09.h(parcel, readInt24);
                            break;
                        case '\f':
                            wpVar = (wp) b09.g(parcel, readInt24, wp.CREATOR);
                            break;
                        case '\r':
                            str17 = b09.h(parcel, readInt24);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            resultReceiver = (ResultReceiver) b09.g(parcel, readInt24, ResultReceiver.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt24);
                            break;
                    }
                }
                b09.m(parcel, z44);
                return new o55(r55Var, u55Var, bArr5, arrayList4, d3, arrayList5, dqVar, num2, mh6Var, str16, wpVar, str17, resultReceiver);
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                int z45 = b09.z(parcel);
                String str18 = null;
                String str19 = null;
                byte[] bArr6 = null;
                aq aqVar = null;
                zp zpVar = null;
                bq bqVar = null;
                xp xpVar = null;
                String str20 = null;
                while (parcel.dataPosition() < z45) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str18 = b09.h(parcel, readInt25);
                            break;
                        case 2:
                            str19 = b09.h(parcel, readInt25);
                            break;
                        case 3:
                            bArr6 = b09.b(parcel, readInt25);
                            break;
                        case 4:
                            aqVar = (aq) b09.g(parcel, readInt25, aq.CREATOR);
                            break;
                        case 5:
                            zpVar = (zp) b09.g(parcel, readInt25, zp.CREATOR);
                            break;
                        case 6:
                            bqVar = (bq) b09.g(parcel, readInt25, bq.CREATOR);
                            break;
                        case 7:
                            xpVar = (xp) b09.g(parcel, readInt25, xp.CREATOR);
                            break;
                        case '\b':
                            str20 = b09.h(parcel, readInt25);
                            break;
                        case '\t':
                            b09.h(parcel, readInt25);
                            break;
                        default:
                            b09.y(parcel, readInt25);
                            break;
                    }
                }
                b09.m(parcel, z45);
                return new m55(str18, str19, bArr6, aqVar, zpVar, bqVar, xpVar, str20);
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                int z46 = b09.z(parcel);
                String str21 = null;
                while (parcel.dataPosition() < z46) {
                    int readInt26 = parcel.readInt();
                    char c11 = (char) readInt26;
                    if (c11 == 1) {
                        i2 = b09.u(parcel, readInt26);
                    } else if (c11 == 2) {
                        str5 = b09.h(parcel, readInt26);
                    } else if (c11 != 3) {
                        b09.y(parcel, readInt26);
                    } else {
                        str21 = b09.h(parcel, readInt26);
                    }
                }
                b09.m(parcel, z46);
                om6 om6Var2 = new om6();
                om6Var2.a = i2;
                om6Var2.b = str5;
                om6Var2.c = str21;
                return om6Var2;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                int z47 = b09.z(parcel);
                ArrayList arrayList6 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt27 = parcel.readInt();
                    char c12 = (char) readInt27;
                    if (c12 == 2) {
                        str4 = b09.h(parcel, readInt27);
                    } else if (c12 != 3) {
                        b09.y(parcel, readInt27);
                    } else {
                        arrayList6 = b09.l(parcel, readInt27, ti8.CREATOR);
                    }
                }
                b09.m(parcel, z47);
                return new fi7(str4, arrayList6);
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                int z48 = b09.z(parcel);
                byte[] bArr7 = null;
                ArrayList arrayList7 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt28 = parcel.readInt();
                    char c13 = (char) readInt28;
                    if (c13 == 2) {
                        str3 = b09.h(parcel, readInt28);
                    } else if (c13 == 3) {
                        bArr7 = b09.b(parcel, readInt28);
                    } else if (c13 != 4) {
                        b09.y(parcel, readInt28);
                    } else {
                        arrayList7 = b09.l(parcel, readInt28, Transport.CREATOR);
                    }
                }
                b09.m(parcel, z48);
                return new p55(str3, bArr7, arrayList7);
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                int z49 = b09.z(parcel);
                Integer num3 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt29 = parcel.readInt();
                    char c14 = (char) readInt29;
                    if (c14 == 2) {
                        str2 = b09.h(parcel, readInt29);
                    } else if (c14 != 3) {
                        b09.y(parcel, readInt29);
                    } else {
                        num3 = b09.v(parcel, readInt29);
                    }
                }
                b09.m(parcel, z49);
                return new q55(str2, num3.intValue());
            default:
                int z50 = b09.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z50) {
                    int readInt30 = parcel.readInt();
                    char c15 = (char) readInt30;
                    if (c15 == 2) {
                        str = b09.h(parcel, readInt30);
                    } else if (c15 == 3) {
                        str22 = b09.h(parcel, readInt30);
                    } else if (c15 != 4) {
                        b09.y(parcel, readInt30);
                    } else {
                        str23 = b09.h(parcel, readInt30);
                    }
                }
                b09.m(parcel, z50);
                return new r55(str, str22, str23);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new qt[i];
            case 1:
                return new wu0[i];
            case 2:
                return new sz0[i];
            case 3:
                return new h03[i];
            case 4:
                return new dt4[i];
            case 5:
                return new c34[i];
            case 6:
                return new cs9[i];
            case 7:
                return new wr9[i];
            case 8:
                return new i03[i];
            case 9:
                return new et4[i];
            case 10:
                return new df7[i];
            case 11:
                return new ef7[i];
            case 12:
                return new mf7[i];
            case 13:
                return new nt4[i];
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return new pf7[i];
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return new ot4[i];
            case 16:
                return new b92[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return new wg5[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return new gg7[i];
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return new sg7[i];
            case 20:
                return new ah7[i];
            case 21:
                return new lh7[i];
            case 22:
                return new nu5[i];
            case 23:
                return new o55[i];
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return new m55[i];
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return new om6[i];
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return new fi7[i];
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return new p55[i];
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return new q55[i];
            default:
                return new r55[i];
        }
    }
}
