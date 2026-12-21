package org.telegram.ui.Opexgram;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.identity.intents.model.UserAddress;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

public final class yi7 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ yi7(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        JSONObject jSONObject;
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        int i2 = 0;
        int i3 = 0;
        boolean z3 = false;
        boolean z4 = false;
        int i4 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        ao7 ao7Var = null;
        ArrayList arrayList = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        bj7 bj7Var = null;
        String str12 = null;
        byte[] bArr = null;
        switch (this.a) {
            case 0:
                int z5 = b09.z(parcel);
                String str13 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 1) {
                        str = b09.h(parcel, readInt);
                    } else if (c != 2) {
                        b09.y(parcel, readInt);
                    } else {
                        str13 = b09.h(parcel, readInt);
                    }
                }
                b09.m(parcel, z5);
                return new a61(str, str13);
            case 1:
                try {
                    return t55.a(parcel.readString());
                } catch (s55 e) {
                    le6.i(e);
                    return null;
                }
            case 2:
                int z6 = b09.z(parcel);
                String str14 = null;
                String str15 = null;
                String str16 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        bArr = b09.b(parcel, readInt2);
                    } else if (c2 == 3) {
                        str14 = b09.h(parcel, readInt2);
                    } else if (c2 == 4) {
                        str15 = b09.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        b09.y(parcel, readInt2);
                    } else {
                        str16 = b09.h(parcel, readInt2);
                    }
                }
                b09.m(parcel, z6);
                return new u55(str14, bArr, str15, str16);
            case 3:
                int z7 = b09.z(parcel);
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                while (parcel.dataPosition() < z7) {
                    int readInt3 = parcel.readInt();
                    char c3 = (char) readInt3;
                    if (c3 == 2) {
                        f = b09.r(parcel, readInt3);
                    } else if (c3 == 3) {
                        f2 = b09.r(parcel, readInt3);
                    } else if (c3 != 4) {
                        b09.y(parcel, readInt3);
                    } else {
                        f3 = b09.r(parcel, readInt3);
                    }
                }
                b09.m(parcel, z7);
                return new bj7(f, f2, f3);
            case 4:
                int z8 = b09.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c4 = (char) readInt4;
                    if (c4 == 2) {
                        str12 = b09.h(parcel, readInt4);
                    } else if (c4 != 3) {
                        b09.y(parcel, readInt4);
                    } else {
                        bundle = b09.a(parcel, readInt4);
                    }
                }
                b09.m(parcel, z8);
                hj7 hj7Var = new hj7();
                hj7Var.a = str12;
                hj7Var.b = bundle;
                return hj7Var;
            case 5:
                String readString = parcel.readString();
                if (readString == null) {
                    readString = "";
                }
                try {
                    return wd5.a(readString);
                } catch (vd5 e2) {
                    le6.i(e2);
                    return null;
                }
            case 6:
                int z9 = b09.z(parcel);
                bj7 bj7Var2 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c5 = (char) readInt5;
                    if (c5 == 2) {
                        bj7Var = (bj7) b09.g(parcel, readInt5, bj7.CREATOR);
                    } else if (c5 != 3) {
                        b09.y(parcel, readInt5);
                    } else {
                        bj7Var2 = (bj7) b09.g(parcel, readInt5, bj7.CREATOR);
                    }
                }
                b09.m(parcel, z9);
                return new qj7(bj7Var, bj7Var2);
            case 7:
                int z10 = b09.z(parcel);
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    if (((char) readInt6) != 1) {
                        b09.y(parcel, readInt6);
                    } else {
                        str11 = b09.h(parcel, readInt6);
                    }
                }
                b09.m(parcel, z10);
                return new wj7(str11);
            case 8:
                try {
                    return kh6.a(parcel.readString());
                } catch (lh6 e3) {
                    le6.i(e3);
                    return null;
                }
            case 9:
                int z11 = b09.z(parcel);
                String str17 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        str10 = b09.h(parcel, readInt7);
                    } else if (c6 != 3) {
                        b09.y(parcel, readInt7);
                    } else {
                        str17 = b09.h(parcel, readInt7);
                    }
                }
                b09.m(parcel, z11);
                return new mh6(str10, str17);
            case 10:
                try {
                    return ml.a(parcel.readString());
                } catch (ll e4) {
                    le6.i(e4);
                    return null;
                }
            case 11:
                int z12 = b09.z(parcel);
                String str18 = null;
                String str19 = null;
                String str20 = null;
                String str21 = null;
                String str22 = null;
                String str23 = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                String str27 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt8 = parcel.readInt();
                    boolean z13 = z;
                    switch ((char) readInt8) {
                        case 2:
                            str9 = b09.h(parcel, readInt8);
                            break;
                        case 3:
                            str18 = b09.h(parcel, readInt8);
                            break;
                        case 4:
                            str19 = b09.h(parcel, readInt8);
                            break;
                        case 5:
                            str20 = b09.h(parcel, readInt8);
                            break;
                        case 6:
                            str21 = b09.h(parcel, readInt8);
                            break;
                        case 7:
                            str22 = b09.h(parcel, readInt8);
                            break;
                        case '\b':
                            str23 = b09.h(parcel, readInt8);
                            break;
                        case '\t':
                            str24 = b09.h(parcel, readInt8);
                            break;
                        case '\n':
                            str25 = b09.h(parcel, readInt8);
                            break;
                        case 11:
                            str26 = b09.h(parcel, readInt8);
                            break;
                        case '\f':
                            str27 = b09.h(parcel, readInt8);
                            break;
                        case '\r':
                            str28 = b09.h(parcel, readInt8);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            z = b09.n(parcel, readInt8);
                            continue;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            str29 = b09.h(parcel, readInt8);
                            break;
                        case 16:
                            str30 = b09.h(parcel, readInt8);
                            break;
                        default:
                            b09.y(parcel, readInt8);
                            break;
                    }
                    z = z13;
                }
                b09.m(parcel, z12);
                UserAddress userAddress = new UserAddress();
                userAddress.a = str9;
                userAddress.b = str18;
                userAddress.c = str19;
                userAddress.d = str20;
                userAddress.e = str21;
                userAddress.f = str22;
                userAddress.h = str23;
                userAddress.l = str24;
                userAddress.n = str25;
                userAddress.p = str26;
                userAddress.r = str27;
                userAddress.s = str28;
                userAddress.t = z;
                userAddress.v = str29;
                userAddress.w = str30;
                return userAddress;
            case 12:
                int z14 = b09.z(parcel);
                String str31 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    char c7 = (char) readInt9;
                    if (c7 == 1) {
                        str8 = b09.h(parcel, readInt9);
                    } else if (c7 != 2) {
                        b09.y(parcel, readInt9);
                    } else {
                        str31 = b09.h(parcel, readInt9);
                    }
                }
                b09.m(parcel, z14);
                pq1 pq1Var = new pq1();
                pq1Var.a = str8;
                pq1Var.b = str31;
                return pq1Var;
            case 13:
                int z15 = b09.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    if (((char) readInt10) != 2) {
                        b09.y(parcel, readInt10);
                    } else {
                        str7 = b09.h(parcel, readInt10);
                    }
                }
                b09.m(parcel, z15);
                return new je7(str7);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                int z16 = b09.z(parcel);
                int i5 = 0;
                boolean z17 = false;
                String str32 = null;
                Point[] pointArr = null;
                vt vtVar = null;
                yt ytVar = null;
                zt ztVar = null;
                bu buVar = null;
                au auVar = null;
                wt wtVar = null;
                byte[] bArr2 = null;
                tt ttVar = null;
                st stVar = null;
                ut utVar = null;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    wt wtVar2 = wtVar;
                    switch ((char) readInt11) {
                        case 2:
                            i4 = b09.u(parcel, readInt11);
                            break;
                        case 3:
                            str6 = b09.h(parcel, readInt11);
                            break;
                        case 4:
                            str32 = b09.h(parcel, readInt11);
                            break;
                        case 5:
                            i5 = b09.u(parcel, readInt11);
                            break;
                        case 6:
                            pointArr = (Point[]) b09.k(parcel, readInt11, Point.CREATOR);
                            break;
                        case 7:
                            vtVar = (vt) b09.g(parcel, readInt11, vt.CREATOR);
                            break;
                        case '\b':
                            ytVar = (yt) b09.g(parcel, readInt11, yt.CREATOR);
                            break;
                        case '\t':
                            ztVar = (zt) b09.g(parcel, readInt11, zt.CREATOR);
                            break;
                        case '\n':
                            buVar = (bu) b09.g(parcel, readInt11, bu.CREATOR);
                            break;
                        case 11:
                            auVar = (au) b09.g(parcel, readInt11, au.CREATOR);
                            break;
                        case '\f':
                            wtVar = (wt) b09.g(parcel, readInt11, wt.CREATOR);
                            continue;
                        case '\r':
                            stVar = (st) b09.g(parcel, readInt11, st.CREATOR);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            ttVar = (tt) b09.g(parcel, readInt11, tt.CREATOR);
                            break;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            utVar = (ut) b09.g(parcel, readInt11, ut.CREATOR);
                            break;
                        case 16:
                            bArr2 = b09.b(parcel, readInt11);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                            z17 = b09.n(parcel, readInt11);
                            break;
                        default:
                            b09.y(parcel, readInt11);
                            break;
                    }
                    wtVar = wtVar2;
                }
                b09.m(parcel, z16);
                cu cuVar = new cu();
                cuVar.a = i4;
                cuVar.b = str6;
                cuVar.w = bArr2;
                cuVar.c = str32;
                cuVar.d = i5;
                cuVar.e = pointArr;
                cuVar.x = z17;
                cuVar.f = vtVar;
                cuVar.h = ytVar;
                cuVar.l = ztVar;
                cuVar.n = buVar;
                cuVar.p = auVar;
                cuVar.r = wtVar;
                cuVar.s = stVar;
                cuVar.t = ttVar;
                cuVar.v = utVar;
                return cuVar;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                int z18 = b09.z(parcel);
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                String str37 = null;
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    switch ((char) readInt12) {
                        case 2:
                            str5 = b09.h(parcel, readInt12);
                            break;
                        case 3:
                            str33 = b09.h(parcel, readInt12);
                            break;
                        case 4:
                            str34 = b09.h(parcel, readInt12);
                            break;
                        case 5:
                            str35 = b09.h(parcel, readInt12);
                            break;
                        case 6:
                            str36 = b09.h(parcel, readInt12);
                            break;
                        case 7:
                            str37 = b09.h(parcel, readInt12);
                            break;
                        case '\b':
                            str38 = b09.h(parcel, readInt12);
                            break;
                        case '\t':
                            str39 = b09.h(parcel, readInt12);
                            break;
                        case '\n':
                            str40 = b09.h(parcel, readInt12);
                            break;
                        case 11:
                            z4 = b09.n(parcel, readInt12);
                            break;
                        case '\f':
                            str41 = b09.h(parcel, readInt12);
                            break;
                        default:
                            b09.y(parcel, readInt12);
                            break;
                    }
                }
                b09.m(parcel, z18);
                me7 me7Var = new me7();
                me7Var.a = str5;
                me7Var.b = str33;
                me7Var.c = str34;
                me7Var.d = str35;
                me7Var.e = str36;
                me7Var.f = str37;
                me7Var.h = str38;
                me7Var.l = str39;
                me7Var.n = str40;
                me7Var.p = z4;
                me7Var.r = str41;
                return me7Var;
            case 16:
                int z19 = b09.z(parcel);
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    if (((char) readInt13) != 2) {
                        b09.y(parcel, readInt13);
                    } else {
                        str4 = b09.h(parcel, readInt13);
                    }
                }
                b09.m(parcel, z19);
                return new re7(str4);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return new xw7(parcel.readStrongBinder());
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                int z20 = b09.z(parcel);
                long j = -1;
                int i6 = 0;
                boolean z21 = false;
                String str42 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c8 = (char) readInt14;
                    if (c8 == 1) {
                        str42 = b09.h(parcel, readInt14);
                    } else if (c8 == 2) {
                        i6 = b09.u(parcel, readInt14);
                    } else if (c8 == 3) {
                        j = b09.w(parcel, readInt14);
                    } else if (c8 != 4) {
                        b09.y(parcel, readInt14);
                    } else {
                        z21 = b09.n(parcel, readInt14);
                    }
                }
                b09.m(parcel, z20);
                return new nt1(str42, i6, j, z21);
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                int z22 = b09.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z23 = false;
                boolean z24 = false;
                boolean z25 = false;
                String str43 = null;
                String[] strArr = null;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            j2 = b09.w(parcel, readInt15);
                            break;
                        case 3:
                            str43 = b09.h(parcel, readInt15);
                            break;
                        case 4:
                            j3 = b09.w(parcel, readInt15);
                            break;
                        case 5:
                            z23 = b09.n(parcel, readInt15);
                            break;
                        case 6:
                            strArr = b09.i(parcel, readInt15);
                            break;
                        case 7:
                            z24 = b09.n(parcel, readInt15);
                            break;
                        case '\b':
                            z25 = b09.n(parcel, readInt15);
                            break;
                        default:
                            b09.y(parcel, readInt15);
                            break;
                    }
                }
                b09.m(parcel, z22);
                return new p6(j2, str43, j3, z23, strArr, z24, z25);
            case 20:
                int z26 = b09.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        b09.y(parcel, readInt16);
                    } else {
                        z3 = b09.n(parcel, readInt16);
                    }
                }
                b09.m(parcel, z26);
                return new xs6(z3);
            case 21:
                try {
                    return ys6.a(parcel.readString());
                } catch (tl7 e5) {
                    le6.i(e5);
                    return null;
                }
            case 22:
                int z27 = b09.z(parcel);
                while (parcel.dataPosition() < z27) {
                    int readInt17 = parcel.readInt();
                    if (((char) readInt17) != 1) {
                        b09.y(parcel, readInt17);
                    } else {
                        arrayList = b09.l(parcel, readInt17, ht6.CREATOR);
                    }
                }
                b09.m(parcel, z27);
                return new gt6(arrayList);
            case 23:
                int z28 = b09.z(parcel);
                short s = 0;
                short s2 = 0;
                while (parcel.dataPosition() < z28) {
                    int readInt18 = parcel.readInt();
                    char c9 = (char) readInt18;
                    if (c9 == 1) {
                        i3 = b09.u(parcel, readInt18);
                    } else if (c9 == 2) {
                        b09.A(parcel, readInt18, 4);
                        s = (short) parcel.readInt();
                    } else if (c9 != 3) {
                        b09.y(parcel, readInt18);
                    } else {
                        b09.A(parcel, readInt18, 4);
                        s2 = (short) parcel.readInt();
                    }
                }
                b09.m(parcel, z28);
                return new ht6(i3, s, s2);
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                int z29 = b09.z(parcel);
                int i7 = 0;
                int i8 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 2) {
                        ao7Var = (ao7) b09.g(parcel, readInt19, ao7.CREATOR);
                    } else if (c10 == 3) {
                        i2 = b09.u(parcel, readInt19);
                    } else if (c10 == 4) {
                        i7 = b09.u(parcel, readInt19);
                    } else if (c10 != 5) {
                        b09.y(parcel, readInt19);
                    } else {
                        i8 = b09.u(parcel, readInt19);
                    }
                }
                b09.m(parcel, z29);
                return new gm7(ao7Var, i2, i7, i8);
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                int z30 = b09.z(parcel);
                String str44 = null;
                String str45 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt20 = parcel.readInt();
                    char c11 = (char) readInt20;
                    if (c11 == 2) {
                        str3 = b09.h(parcel, readInt20);
                    } else if (c11 == 3) {
                        str44 = b09.h(parcel, readInt20);
                    } else if (c11 != 4) {
                        b09.y(parcel, readInt20);
                    } else {
                        str45 = b09.h(parcel, readInt20);
                    }
                }
                b09.m(parcel, z30);
                return new ao7(str3, str44, str45);
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                int z31 = b09.z(parcel);
                boolean z32 = false;
                a61 a61Var = null;
                while (parcel.dataPosition() < z31) {
                    int readInt21 = parcel.readInt();
                    char c12 = (char) readInt21;
                    if (c12 == 2) {
                        z2 = b09.n(parcel, readInt21);
                    } else if (c12 == 3) {
                        str2 = b09.h(parcel, readInt21);
                    } else if (c12 == 4) {
                        z32 = b09.n(parcel, readInt21);
                    } else if (c12 != 5) {
                        b09.y(parcel, readInt21);
                    } else {
                        a61Var = (a61) b09.g(parcel, readInt21, a61.CREATOR);
                    }
                }
                b09.m(parcel, z31);
                return new rt2(z2, str2, z32, a61Var);
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                int z33 = b09.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        b09.y(parcel, readInt22);
                    } else {
                        i = b09.u(parcel, readInt22);
                    }
                }
                b09.m(parcel, z33);
                return new fp7(i);
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                int z34 = b09.z(parcel);
                long j4 = 0;
                String str46 = null;
                String str47 = null;
                Integer num = null;
                String str48 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt23 = parcel.readInt();
                    char c13 = (char) readInt23;
                    if (c13 == 2) {
                        str47 = b09.h(parcel, readInt23);
                    } else if (c13 == 3) {
                        j4 = b09.w(parcel, readInt23);
                    } else if (c13 == 4) {
                        num = b09.v(parcel, readInt23);
                    } else if (c13 == 5) {
                        str48 = b09.h(parcel, readInt23);
                    } else if (c13 != 6) {
                        b09.y(parcel, readInt23);
                    } else {
                        str46 = b09.h(parcel, readInt23);
                    }
                }
                b09.m(parcel, z34);
                Pattern pattern = ua0.a;
                if (str46 != null) {
                    try {
                        jSONObject = new JSONObject(str46);
                    } catch (JSONException unused) {
                    }
                    return new MediaError(str47, j4, num, str48, jSONObject);
                }
                jSONObject = null;
                return new MediaError(str47, j4, num, str48, jSONObject);
            default:
                int z35 = b09.z(parcel);
                long j5 = 0;
                long j6 = 0;
                int i9 = 0;
                String str49 = null;
                String str50 = null;
                ge3 ge3Var = null;
                ArrayList arrayList2 = null;
                oe6 oe6Var = null;
                String str51 = null;
                ArrayList arrayList3 = null;
                ArrayList arrayList4 = null;
                String str52 = null;
                nt6 nt6Var = null;
                String str53 = null;
                String str54 = null;
                String str55 = null;
                String str56 = null;
                while (parcel.dataPosition() < z35) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str49 = b09.h(parcel, readInt24);
                            break;
                        case 3:
                            i9 = b09.u(parcel, readInt24);
                            break;
                        case 4:
                            str50 = b09.h(parcel, readInt24);
                            break;
                        case 5:
                            ge3Var = (ge3) b09.g(parcel, readInt24, ge3.CREATOR);
                            break;
                        case 6:
                            j5 = b09.w(parcel, readInt24);
                            break;
                        case 7:
                            arrayList2 = b09.l(parcel, readInt24, MediaTrack.CREATOR);
                            break;
                        case '\b':
                            oe6Var = (oe6) b09.g(parcel, readInt24, oe6.CREATOR);
                            break;
                        case '\t':
                            str51 = b09.h(parcel, readInt24);
                            break;
                        case '\n':
                            arrayList3 = b09.l(parcel, readInt24, p6.CREATOR);
                            break;
                        case 11:
                            arrayList4 = b09.l(parcel, readInt24, o6.CREATOR);
                            break;
                        case '\f':
                            str52 = b09.h(parcel, readInt24);
                            break;
                        case '\r':
                            nt6Var = (nt6) b09.g(parcel, readInt24, nt6.CREATOR);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            j6 = b09.w(parcel, readInt24);
                            break;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            str53 = b09.h(parcel, readInt24);
                            break;
                        case 16:
                            str54 = b09.h(parcel, readInt24);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                            str55 = b09.h(parcel, readInt24);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                            str56 = b09.h(parcel, readInt24);
                            break;
                        default:
                            b09.y(parcel, readInt24);
                            break;
                    }
                }
                b09.m(parcel, z35);
                return new MediaInfo(str49, i9, str50, ge3Var, j5, arrayList2, oe6Var, str51, arrayList3, arrayList4, str52, nt6Var, j6, str53, str54, str55, str56);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new a61[i];
            case 1:
                return new t55[i];
            case 2:
                return new u55[i];
            case 3:
                return new bj7[i];
            case 4:
                return new hj7[i];
            case 5:
                return new wd5[i];
            case 6:
                return new qj7[i];
            case 7:
                return new wj7[i];
            case 8:
                return new kh6[i];
            case 9:
                return new mh6[i];
            case 10:
                return new ml[i];
            case 11:
                return new UserAddress[i];
            case 12:
                return new pq1[i];
            case 13:
                return new je7[i];
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return new cu[i];
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return new me7[i];
            case 16:
                return new re7[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return new xw7[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return new nt1[i];
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return new p6[i];
            case 20:
                return new xs6[i];
            case 21:
                return new ys6[i];
            case 22:
                return new gt6[i];
            case 23:
                return new ht6[i];
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return new gm7[i];
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return new ao7[i];
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return new rt2[i];
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return new fp7[i];
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return new MediaError[i];
            default:
                return new MediaInfo[i];
        }
    }
}
