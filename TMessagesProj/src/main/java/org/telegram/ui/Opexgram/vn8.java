package org.telegram.ui.Opexgram;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.identity.intents.model.UserAddress;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.wallet.FullWallet;
import java.util.ArrayList;

public final class vn8 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ vn8(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int readInt;
        double d = 0.0d;
        int i = -1;
        long j = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        byte b = 0;
        int i8 = 0;
        int i9 = 0;
        boolean z2 = false;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        switch (this.a) {
            case 0:
                ArrayList arrayList = null;
                int z3 = b09.z(parcel);
                while (true) {
                    ArrayList arrayList2 = arrayList;
                    while (parcel.dataPosition() < z3) {
                        readInt = parcel.readInt();
                        char c = (char) readInt;
                        if (c == 2) {
                            i2 = b09.u(parcel, readInt);
                        } else if (c == 3) {
                            j = b09.w(parcel, readInt);
                        } else if (c != 4) {
                            b09.y(parcel, readInt);
                        }
                    }
                    b09.m(parcel, z3);
                    return new pn8(i2, j, arrayList2);
                    arrayList = b09.l(parcel, readInt, pj8.CREATOR);
                    break;
                }
                break;
            case 1:
                String str = null;
                float f = 0.0f;
                int z4 = b09.z(parcel);
                String str2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        str = b09.h(parcel, readInt2);
                    } else if (c2 == 3) {
                        f = b09.r(parcel, readInt2);
                    } else if (c2 == 4) {
                        str2 = b09.h(parcel, readInt2);
                    } else if (c2 != 5) {
                        b09.y(parcel, readInt2);
                    } else {
                        i12 = b09.u(parcel, readInt2);
                    }
                }
                b09.m(parcel, z4);
                return new wl8(f, i12, str2, str);
            case 2:
                int z5 = b09.z(parcel);
                float f2 = 0.5f;
                float f3 = 1.0f;
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                LatLng latLng = null;
                String str3 = null;
                String str4 = null;
                IBinder iBinder = null;
                float f4 = 0.0f;
                float f5 = 0.0f;
                float f6 = 0.0f;
                float f7 = 0.0f;
                float f8 = 0.0f;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) b09.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            str3 = b09.h(parcel, readInt3);
                            break;
                        case 4:
                            str4 = b09.h(parcel, readInt3);
                            break;
                        case 5:
                            iBinder = b09.t(parcel, readInt3);
                            break;
                        case 6:
                            f4 = b09.r(parcel, readInt3);
                            break;
                        case 7:
                            f5 = b09.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = b09.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = b09.n(parcel, readInt3);
                            break;
                        case '\n':
                            z8 = b09.n(parcel, readInt3);
                            break;
                        case 11:
                            f6 = b09.r(parcel, readInt3);
                            break;
                        case '\f':
                            f2 = b09.r(parcel, readInt3);
                            break;
                        case '\r':
                            f7 = b09.r(parcel, readInt3);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            f3 = b09.r(parcel, readInt3);
                            break;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            f8 = b09.r(parcel, readInt3);
                            break;
                        default:
                            b09.y(parcel, readInt3);
                            break;
                    }
                }
                b09.m(parcel, z5);
                n63 n63Var = new n63();
                n63Var.e = 0.5f;
                n63Var.f = 1.0f;
                n63Var.l = true;
                n63Var.n = false;
                n63Var.p = 0.0f;
                n63Var.r = 0.5f;
                n63Var.s = 0.0f;
                n63Var.t = 1.0f;
                n63Var.a = latLng;
                n63Var.b = str3;
                n63Var.c = str4;
                if (iBinder == null) {
                    n63Var.d = null;
                } else {
                    n63Var.d = new vg5(p44.r(iBinder));
                }
                n63Var.e = f4;
                n63Var.f = f5;
                n63Var.h = z6;
                n63Var.l = z7;
                n63Var.n = z8;
                n63Var.p = f6;
                n63Var.r = f2;
                n63Var.s = f7;
                n63Var.t = f3;
                n63Var.v = f8;
                return n63Var;
            case 3:
                int z9 = b09.z(parcel);
                boolean z10 = false;
                while (parcel.dataPosition() < z9) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i11 = b09.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        b09.y(parcel, readInt4);
                    } else {
                        z10 = b09.n(parcel, readInt4);
                    }
                }
                b09.m(parcel, z9);
                return new bm8(i11, z10);
            case 4:
                int z11 = b09.z(parcel);
                String str5 = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    switch ((char) readInt5) {
                        case 2:
                            str11 = b09.h(parcel, readInt5);
                            break;
                        case 3:
                            str5 = b09.h(parcel, readInt5);
                            break;
                        case 4:
                            str6 = b09.h(parcel, readInt5);
                            break;
                        case 5:
                            str7 = b09.h(parcel, readInt5);
                            break;
                        case 6:
                            str8 = b09.h(parcel, readInt5);
                            break;
                        case 7:
                            str9 = b09.h(parcel, readInt5);
                            break;
                        case '\b':
                            str10 = b09.h(parcel, readInt5);
                            break;
                        default:
                            b09.y(parcel, readInt5);
                            break;
                    }
                }
                b09.m(parcel, z11);
                xt xtVar = new xt();
                xtVar.a = str11;
                xtVar.b = str5;
                xtVar.c = str6;
                xtVar.d = str7;
                xtVar.e = str8;
                xtVar.f = str9;
                xtVar.h = str10;
                return xtVar;
            case 5:
                int z12 = b09.z(parcel);
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    switch ((char) readInt6) {
                        case 2:
                            i10 = b09.u(parcel, readInt6);
                            break;
                        case 3:
                            str13 = b09.h(parcel, readInt6);
                            break;
                        case 4:
                            d = b09.q(parcel, readInt6);
                            break;
                        case 5:
                            str12 = b09.h(parcel, readInt6);
                            break;
                        case 6:
                            j = b09.w(parcel, readInt6);
                            break;
                        case 7:
                            i = b09.u(parcel, readInt6);
                            break;
                        default:
                            b09.y(parcel, readInt6);
                            break;
                    }
                }
                b09.m(parcel, z12);
                u33 u33Var = new u33();
                u33Var.a = i10;
                u33Var.b = str13;
                u33Var.c = d;
                u33Var.d = str12;
                u33Var.e = j;
                u33Var.f = i;
                return u33Var;
            case 6:
                int z13 = b09.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z13) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        z2 = b09.n(parcel, readInt7);
                    } else if (c4 != 2) {
                        b09.y(parcel, readInt7);
                    } else {
                        bArr = b09.b(parcel, readInt7);
                    }
                }
                b09.m(parcel, z13);
                return new em8(z2, bArr == null ? null : jk8.o(bArr.length, bArr));
            case 7:
                int z14 = b09.z(parcel);
                boolean z15 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 2) {
                        i9 = b09.u(parcel, readInt8);
                    } else if (c5 != 3) {
                        b09.y(parcel, readInt8);
                    } else {
                        z15 = b09.n(parcel, readInt8);
                    }
                }
                b09.m(parcel, z14);
                s19 s19Var = new s19();
                s19Var.a = i9;
                s19Var.b = z15;
                return s19Var;
            case 8:
                int z16 = b09.z(parcel);
                byte[] bArr2 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 2) {
                        b09.y(parcel, readInt9);
                    } else {
                        bArr2 = b09.b(parcel, readInt9);
                    }
                }
                b09.m(parcel, z16);
                return new lr8(bArr2);
            case 9:
                int z17 = b09.z(parcel);
                Float f9 = null;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    char c6 = (char) readInt10;
                    if (c6 == 2) {
                        i8 = b09.u(parcel, readInt10);
                    } else if (c6 != 3) {
                        b09.y(parcel, readInt10);
                    } else {
                        f9 = b09.s(parcel, readInt10);
                    }
                }
                b09.m(parcel, z17);
                return new bt4(i8, f9);
            case 10:
                int z18 = b09.z(parcel);
                DataHolder dataHolder = null;
                ParcelFileDescriptor parcelFileDescriptor = null;
                byte[] bArr3 = null;
                String str14 = null;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    char c7 = (char) readInt11;
                    if (c7 == 2) {
                        str14 = b09.h(parcel, readInt11);
                    } else if (c7 == 3) {
                        dataHolder = (DataHolder) b09.g(parcel, readInt11, DataHolder.CREATOR);
                    } else if (c7 == 4) {
                        parcelFileDescriptor = (ParcelFileDescriptor) b09.g(parcel, readInt11, ParcelFileDescriptor.CREATOR);
                    } else if (c7 == 5) {
                        j = b09.w(parcel, readInt11);
                    } else if (c7 != 6) {
                        b09.y(parcel, readInt11);
                    } else {
                        bArr3 = b09.b(parcel, readInt11);
                    }
                }
                b09.m(parcel, z18);
                oi5 oi5Var = new oi5();
                oi5Var.a = str14;
                oi5Var.b = dataHolder;
                oi5Var.c = parcelFileDescriptor;
                oi5Var.d = j;
                oi5Var.e = bArr3;
                return oi5Var;
            case 11:
                int z19 = b09.z(parcel);
                double d2 = 0.0d;
                while (parcel.dataPosition() < z19) {
                    int readInt12 = parcel.readInt();
                    char c8 = (char) readInt12;
                    if (c8 == 2) {
                        d = b09.q(parcel, readInt12);
                    } else if (c8 != 3) {
                        b09.y(parcel, readInt12);
                    } else {
                        d2 = b09.q(parcel, readInt12);
                    }
                }
                b09.m(parcel, z19);
                wt wtVar = new wt();
                wtVar.a = d;
                wtVar.b = d2;
                return wtVar;
            case 12:
                int z20 = b09.z(parcel);
                u33 u33Var2 = null;
                ag6 ag6Var = null;
                String str15 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 2) {
                        str15 = b09.h(parcel, readInt13);
                    } else if (c9 == 3) {
                        u33Var2 = (u33) b09.g(parcel, readInt13, u33.CREATOR);
                    } else if (c9 != 5) {
                        b09.y(parcel, readInt13);
                    } else {
                        ag6Var = (ag6) b09.g(parcel, readInt13, ag6.CREATOR);
                    }
                }
                b09.m(parcel, z20);
                t33 t33Var = new t33();
                t33Var.a = str15;
                t33Var.b = u33Var2;
                t33Var.c = ag6Var;
                return t33Var;
            case 13:
                int z21 = b09.z(parcel);
                byte b2 = 0;
                String str16 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        b = b09.p(parcel, readInt14);
                    } else if (c10 == 3) {
                        b2 = b09.p(parcel, readInt14);
                    } else if (c10 != 4) {
                        b09.y(parcel, readInt14);
                    } else {
                        str16 = b09.h(parcel, readInt14);
                    }
                }
                b09.m(parcel, z21);
                return new nr8(b, b2, str16);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                int z22 = b09.z(parcel);
                byte[] bArr4 = null;
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                byte[] bArr7 = null;
                byte[] bArr8 = null;
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        bArr4 = b09.b(parcel, readInt15);
                    } else if (c11 == 3) {
                        bArr5 = b09.b(parcel, readInt15);
                    } else if (c11 == 4) {
                        bArr6 = b09.b(parcel, readInt15);
                    } else if (c11 == 5) {
                        bArr7 = b09.b(parcel, readInt15);
                    } else if (c11 != 6) {
                        b09.y(parcel, readInt15);
                    } else {
                        bArr8 = b09.b(parcel, readInt15);
                    }
                }
                b09.m(parcel, z22);
                return new zp(bArr4, bArr5, bArr6, bArr7, bArr8);
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                int z23 = b09.z(parcel);
                String str17 = null;
                String str18 = null;
                String str19 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 1) {
                        str19 = b09.h(parcel, readInt16);
                    } else if (c12 == 2) {
                        str17 = b09.h(parcel, readInt16);
                    } else if (c12 != 3) {
                        b09.y(parcel, readInt16);
                    } else {
                        str18 = b09.h(parcel, readInt16);
                    }
                }
                b09.m(parcel, z23);
                return new pr8(str19, str17, str18);
            case 16:
                int z24 = b09.z(parcel);
                int i13 = 0;
                int i14 = 0;
                float f10 = 0.0f;
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        i7 = b09.u(parcel, readInt17);
                    } else if (c13 == 3) {
                        i13 = b09.u(parcel, readInt17);
                    } else if (c13 == 4) {
                        f10 = b09.r(parcel, readInt17);
                    } else if (c13 != 5) {
                        b09.y(parcel, readInt17);
                    } else {
                        i14 = b09.u(parcel, readInt17);
                    }
                }
                b09.m(parcel, z24);
                return new kw8(f10, i7, i13, i14);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                int z25 = b09.z(parcel);
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 2) {
                        str21 = b09.h(parcel, readInt18);
                    } else if (c14 != 3) {
                        b09.y(parcel, readInt18);
                    } else {
                        str20 = b09.h(parcel, readInt18);
                    }
                }
                b09.m(parcel, z25);
                zt ztVar = new zt();
                ztVar.a = str21;
                ztVar.b = str20;
                return ztVar;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                int z26 = b09.z(parcel);
                String str22 = null;
                String str23 = null;
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    char c15 = (char) readInt19;
                    if (c15 == 2) {
                        str23 = b09.h(parcel, readInt19);
                    } else if (c15 != 3) {
                        b09.y(parcel, readInt19);
                    } else {
                        str22 = b09.h(parcel, readInt19);
                    }
                }
                b09.m(parcel, z26);
                je6 je6Var = new je6();
                je6Var.a = str23;
                je6Var.b = str22;
                return je6Var;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                int z27 = b09.z(parcel);
                nt1[] nt1VarArr = null;
                uz0 uz0Var = null;
                Bundle bundle = null;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c16 = (char) readInt20;
                    if (c16 == 1) {
                        bundle = b09.a(parcel, readInt20);
                    } else if (c16 == 2) {
                        nt1VarArr = (nt1[]) b09.k(parcel, readInt20, nt1.CREATOR);
                    } else if (c16 == 3) {
                        i6 = b09.u(parcel, readInt20);
                    } else if (c16 != 4) {
                        b09.y(parcel, readInt20);
                    } else {
                        uz0Var = (uz0) b09.g(parcel, readInt20, uz0.CREATOR);
                    }
                }
                b09.m(parcel, z27);
                rw8 rw8Var = new rw8();
                rw8Var.a = bundle;
                rw8Var.b = nt1VarArr;
                rw8Var.c = i6;
                rw8Var.d = uz0Var;
                return rw8Var;
            case 20:
                int z28 = b09.z(parcel);
                byte[] bArr9 = null;
                byte[] bArr10 = null;
                String[] strArr = null;
                byte[] bArr11 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    char c17 = (char) readInt21;
                    if (c17 == 2) {
                        bArr11 = b09.b(parcel, readInt21);
                    } else if (c17 == 3) {
                        bArr9 = b09.b(parcel, readInt21);
                    } else if (c17 == 4) {
                        bArr10 = b09.b(parcel, readInt21);
                    } else if (c17 != 5) {
                        b09.y(parcel, readInt21);
                    } else {
                        strArr = b09.i(parcel, readInt21);
                    }
                }
                b09.m(parcel, z28);
                return new aq(bArr11, bArr9, bArr10, strArr);
            case 21:
                int z29 = b09.z(parcel);
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    if (((char) readInt22) != 2) {
                        b09.y(parcel, readInt22);
                    } else {
                        z = b09.n(parcel, readInt22);
                    }
                }
                b09.m(parcel, z29);
                return new vw8(z);
            case 22:
                int z30 = b09.z(parcel);
                byte[] bArr12 = null;
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 2) {
                        b09.y(parcel, readInt23);
                    } else {
                        bArr12 = b09.b(parcel, readInt23);
                    }
                }
                b09.m(parcel, z30);
                return new t19(bArr12);
            case 23:
                int z31 = b09.z(parcel);
                String str24 = null;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    char c18 = (char) readInt24;
                    if (c18 == 2) {
                        i5 = b09.u(parcel, readInt24);
                    } else if (c18 != 3) {
                        b09.y(parcel, readInt24);
                    } else {
                        str24 = b09.h(parcel, readInt24);
                    }
                }
                b09.m(parcel, z31);
                yt ytVar = new yt();
                ytVar.a = i5;
                ytVar.b = str24;
                return ytVar;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                int z32 = b09.z(parcel);
                String str25 = null;
                ah7 ah7Var = null;
                String str26 = null;
                me7 me7Var = null;
                me7 me7Var2 = null;
                String[] strArr2 = null;
                UserAddress userAddress = null;
                UserAddress userAddress2 = null;
                rl2[] rl2VarArr = null;
                nt4 nt4Var = null;
                String str27 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 2:
                            str27 = b09.h(parcel, readInt25);
                            break;
                        case 3:
                            str25 = b09.h(parcel, readInt25);
                            break;
                        case 4:
                            ah7Var = (ah7) b09.g(parcel, readInt25, ah7.CREATOR);
                            break;
                        case 5:
                            str26 = b09.h(parcel, readInt25);
                            break;
                        case 6:
                            me7Var = (me7) b09.g(parcel, readInt25, me7.CREATOR);
                            break;
                        case 7:
                            me7Var2 = (me7) b09.g(parcel, readInt25, me7.CREATOR);
                            break;
                        case '\b':
                            strArr2 = b09.i(parcel, readInt25);
                            break;
                        case '\t':
                            userAddress = (UserAddress) b09.g(parcel, readInt25, UserAddress.CREATOR);
                            break;
                        case '\n':
                            userAddress2 = (UserAddress) b09.g(parcel, readInt25, UserAddress.CREATOR);
                            break;
                        case 11:
                            rl2VarArr = (rl2[]) b09.k(parcel, readInt25, rl2.CREATOR);
                            break;
                        case '\f':
                            nt4Var = (nt4) b09.g(parcel, readInt25, nt4.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt25);
                            break;
                    }
                }
                b09.m(parcel, z32);
                FullWallet fullWallet = new FullWallet();
                fullWallet.a = str27;
                fullWallet.b = str25;
                fullWallet.c = ah7Var;
                fullWallet.d = str26;
                fullWallet.e = me7Var;
                fullWallet.f = me7Var2;
                fullWallet.h = strArr2;
                fullWallet.l = userAddress;
                fullWallet.n = userAddress2;
                fullWallet.p = rl2VarArr;
                fullWallet.r = nt4Var;
                return fullWallet;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                int z33 = b09.z(parcel);
                long j2 = 0;
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c19 = (char) readInt26;
                    if (c19 == 2) {
                        j = b09.w(parcel, readInt26);
                    } else if (c19 != 3) {
                        b09.y(parcel, readInt26);
                    } else {
                        j2 = b09.w(parcel, readInt26);
                    }
                }
                b09.m(parcel, z33);
                ag6 ag6Var2 = new ag6();
                ag6Var2.a = j;
                ag6Var2.b = j2;
                return ag6Var2;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                int z34 = b09.z(parcel);
                boolean z35 = false;
                boolean z36 = false;
                int i15 = 0;
                wg5 wg5Var = null;
                int[] iArr = null;
                int[] iArr2 = null;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 1:
                            wg5Var = (wg5) b09.g(parcel, readInt27, wg5.CREATOR);
                            break;
                        case 2:
                            z35 = b09.n(parcel, readInt27);
                            break;
                        case 3:
                            z36 = b09.n(parcel, readInt27);
                            break;
                        case 4:
                            iArr = b09.d(parcel, readInt27);
                            break;
                        case 5:
                            i15 = b09.u(parcel, readInt27);
                            break;
                        case 6:
                            iArr2 = b09.d(parcel, readInt27);
                            break;
                        default:
                            b09.y(parcel, readInt27);
                            break;
                    }
                }
                b09.m(parcel, z34);
                return new uz0(wg5Var, z35, z36, iArr, i15, iArr2);
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                int z37 = b09.z(parcel);
                int i16 = 0;
                String str28 = null;
                while (parcel.dataPosition() < z37) {
                    int readInt28 = parcel.readInt();
                    char c20 = (char) readInt28;
                    if (c20 == 2) {
                        i4 = b09.u(parcel, readInt28);
                    } else if (c20 == 3) {
                        str28 = b09.h(parcel, readInt28);
                    } else if (c20 != 4) {
                        b09.y(parcel, readInt28);
                    } else {
                        i16 = b09.u(parcel, readInt28);
                    }
                }
                b09.m(parcel, z37);
                return new bq(i4, i16, str28);
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                int z38 = b09.z(parcel);
                nm9 nm9Var = null;
                byte[] bArr13 = null;
                String str29 = null;
                while (parcel.dataPosition() < z38) {
                    int readInt29 = parcel.readInt();
                    char c21 = (char) readInt29;
                    if (c21 == 1) {
                        str29 = b09.h(parcel, readInt29);
                    } else if (c21 == 3) {
                        nm9Var = (nm9) b09.g(parcel, readInt29, nm9.CREATOR);
                    } else if (c21 == 4) {
                        i = b09.u(parcel, readInt29);
                    } else if (c21 != 5) {
                        b09.y(parcel, readInt29);
                    } else {
                        bArr13 = b09.b(parcel, readInt29);
                    }
                }
                b09.m(parcel, z38);
                return new y19(str29, nm9Var, i, bArr13);
            default:
                int z39 = b09.z(parcel);
                String str30 = null;
                String str31 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt30 = parcel.readInt();
                    char c22 = (char) readInt30;
                    if (c22 == 2) {
                        str31 = b09.h(parcel, readInt30);
                    } else if (c22 == 3) {
                        str30 = b09.h(parcel, readInt30);
                    } else if (c22 != 4) {
                        b09.y(parcel, readInt30);
                    } else {
                        i3 = b09.u(parcel, readInt30);
                    }
                }
                b09.m(parcel, z39);
                bu buVar = new bu();
                buVar.a = str31;
                buVar.b = str30;
                buVar.c = i3;
                return buVar;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new pn8[i];
            case 1:
                return new wl8[i];
            case 2:
                return new n63[i];
            case 3:
                return new bm8[i];
            case 4:
                return new xt[i];
            case 5:
                return new u33[i];
            case 6:
                return new em8[i];
            case 7:
                return new s19[i];
            case 8:
                return new lr8[i];
            case 9:
                return new bt4[i];
            case 10:
                return new oi5[i];
            case 11:
                return new wt[i];
            case 12:
                return new t33[i];
            case 13:
                return new nr8[i];
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return new zp[i];
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return new pr8[i];
            case 16:
                return new kw8[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return new zt[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return new je6[i];
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return new rw8[i];
            case 20:
                return new aq[i];
            case 21:
                return new vw8[i];
            case 22:
                return new t19[i];
            case 23:
                return new yt[i];
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return new FullWallet[i];
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return new ag6[i];
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return new uz0[i];
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return new bq[i];
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return new y19[i];
            default:
                return new bu[i];
        }
    }
}
