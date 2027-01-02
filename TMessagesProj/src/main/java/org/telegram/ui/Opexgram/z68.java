package org.telegram.ui.Opexgram;
import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BinderWrapper;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;

public final class z68 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ z68(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        boolean z2 = false;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        String str = null;
        byte[] bArr = null;
        String str2 = null;
        String str3 = null;
        Status status = null;
        y19[] y19VarArr = null;
        ez7 ez7Var = null;
        String str4 = null;
        String str5 = null;
        ao7 ao7Var = null;
        String str6 = null;
        ArrayList arrayList = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        LatLng latLng = null;
        switch (this.a) {
            case 0:
                int z3 = b09.z(parcel);
                while (parcel.dataPosition() < z3) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        i = b09.u(parcel, readInt);
                    } else if (c != 3) {
                        b09.y(parcel, readInt);
                    } else {
                        str = b09.h(parcel, readInt);
                    }
                }
                b09.m(parcel, z3);
                return new t68(i, str);
            case 1:
                int z4 = b09.z(parcel);
                LatLng latLng2 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 2) {
                        latLng = (LatLng) b09.g(parcel, readInt2, LatLng.CREATOR);
                    } else if (c2 != 3) {
                        b09.y(parcel, readInt2);
                    } else {
                        latLng2 = (LatLng) b09.g(parcel, readInt2, LatLng.CREATOR);
                    }
                }
                b09.m(parcel, z4);
                return new LatLngBounds(latLng, latLng2);
            case 2:
                int z5 = b09.z(parcel);
                while (parcel.dataPosition() < z5) {
                    b09.y(parcel, parcel.readInt());
                }
                b09.m(parcel, z5);
                return new ok2();
            case 3:
                int z6 = b09.z(parcel);
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                rt rtVar = null;
                rt rtVar2 = null;
                while (parcel.dataPosition() < z6) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            str12 = b09.h(parcel, readInt3);
                            break;
                        case 3:
                            str13 = b09.h(parcel, readInt3);
                            break;
                        case 4:
                            str14 = b09.h(parcel, readInt3);
                            break;
                        case 5:
                            str15 = b09.h(parcel, readInt3);
                            break;
                        case 6:
                            str16 = b09.h(parcel, readInt3);
                            break;
                        case 7:
                            rtVar = (rt) b09.g(parcel, readInt3, rt.CREATOR);
                            break;
                        case '\b':
                            rtVar2 = (rt) b09.g(parcel, readInt3, rt.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt3);
                            break;
                    }
                }
                b09.m(parcel, z6);
                st stVar = new st();
                stVar.a = str12;
                stVar.b = str13;
                stVar.c = str14;
                stVar.d = str15;
                stVar.e = str16;
                stVar.f = rtVar;
                stVar.h = rtVar2;
                return stVar;
            case 4:
                int z7 = b09.z(parcel);
                boolean z8 = true;
                bl9 bl9Var = null;
                byte[] bArr2 = null;
                int[] iArr = null;
                String[] strArr = null;
                int[] iArr2 = null;
                byte[][] bArr3 = null;
                js1[] js1VarArr = null;
                while (parcel.dataPosition() < z7) {
                    int readInt4 = parcel.readInt();
                    switch ((char) readInt4) {
                        case 2:
                            bl9Var = (bl9) b09.g(parcel, readInt4, bl9.CREATOR);
                            break;
                        case 3:
                            bArr2 = b09.b(parcel, readInt4);
                            break;
                        case 4:
                            iArr = b09.d(parcel, readInt4);
                            break;
                        case 5:
                            strArr = b09.i(parcel, readInt4);
                            break;
                        case 6:
                            iArr2 = b09.d(parcel, readInt4);
                            break;
                        case 7:
                            bArr3 = b09.c(parcel, readInt4);
                            break;
                        case '\b':
                            z8 = b09.n(parcel, readInt4);
                            break;
                        case '\t':
                            js1VarArr = (js1[]) b09.k(parcel, readInt4, js1.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt4);
                            break;
                    }
                }
                b09.m(parcel, z7);
                return new f38(bl9Var, bArr2, iArr, strArr, iArr2, bArr3, z8, js1VarArr);
            case 5:
                int z9 = b09.z(parcel);
                ArrayList arrayList2 = new ArrayList();
                String str17 = null;
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        str11 = b09.h(parcel, readInt5);
                    } else if (c3 == 3) {
                        str17 = b09.h(parcel, readInt5);
                    } else if (c3 != 4) {
                        b09.y(parcel, readInt5);
                    } else {
                        arrayList2 = b09.l(parcel, readInt5, dr2.CREATOR);
                    }
                }
                b09.m(parcel, z9);
                er2 er2Var = new er2();
                er2Var.a = str11;
                er2Var.b = str17;
                er2Var.c = arrayList2;
                return er2Var;
            case 6:
                int z10 = b09.z(parcel);
                int i14 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    char c4 = (char) readInt6;
                    if (c4 == 1) {
                        str10 = b09.h(parcel, readInt6);
                    } else if (c4 == 2) {
                        i13 = b09.u(parcel, readInt6);
                    } else if (c4 != 3) {
                        b09.y(parcel, readInt6);
                    } else {
                        i14 = b09.u(parcel, readInt6);
                    }
                }
                b09.m(parcel, z10);
                return new tv8(str10, i13, i14);
            case 7:
                int z11 = b09.z(parcel);
                byte[] bArr4 = null;
                String str18 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt7 = parcel.readInt();
                    char c5 = (char) readInt7;
                    if (c5 == 2) {
                        i12 = b09.u(parcel, readInt7);
                    } else if (c5 == 3) {
                        str9 = b09.h(parcel, readInt7);
                    } else if (c5 == 4) {
                        bArr4 = b09.b(parcel, readInt7);
                    } else if (c5 != 5) {
                        b09.y(parcel, readInt7);
                    } else {
                        str18 = b09.h(parcel, readInt7);
                    }
                }
                b09.m(parcel, z11);
                return new bf8(i12, str9, str18, bArr4);
            case 8:
                int z12 = b09.z(parcel);
                double d = 0.0d;
                double d2 = 0.0d;
                while (parcel.dataPosition() < z12) {
                    int readInt8 = parcel.readInt();
                    char c6 = (char) readInt8;
                    if (c6 == 2) {
                        d = b09.q(parcel, readInt8);
                    } else if (c6 != 3) {
                        b09.y(parcel, readInt8);
                    } else {
                        d2 = b09.q(parcel, readInt8);
                    }
                }
                b09.m(parcel, z12);
                return new LatLng(d, d2);
            case 9:
                int z13 = b09.z(parcel);
                while (parcel.dataPosition() < z13) {
                    b09.y(parcel, parcel.readInt());
                }
                b09.m(parcel, z13);
                return new pk2();
            case 10:
                int z14 = b09.z(parcel);
                while (parcel.dataPosition() < z14) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 2) {
                        b09.y(parcel, readInt9);
                    } else {
                        str8 = b09.h(parcel, readInt9);
                    }
                }
                b09.m(parcel, z14);
                return new k88(str8);
            case 11:
                int z15 = b09.z(parcel);
                String str19 = null;
                String str20 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt10 = parcel.readInt();
                    char c7 = (char) readInt10;
                    if (c7 == 2) {
                        i11 = b09.u(parcel, readInt10);
                    } else if (c7 == 3) {
                        str7 = b09.h(parcel, readInt10);
                    } else if (c7 == 4) {
                        str19 = b09.h(parcel, readInt10);
                    } else if (c7 != 5) {
                        b09.y(parcel, readInt10);
                    } else {
                        str20 = b09.h(parcel, readInt10);
                    }
                }
                b09.m(parcel, z15);
                vt vtVar = new vt();
                vtVar.a = i11;
                vtVar.b = str7;
                vtVar.c = str19;
                vtVar.d = str20;
                return vtVar;
            case 12:
                int z16 = b09.z(parcel);
                boolean z17 = true;
                int i15 = 0;
                while (parcel.dataPosition() < z16) {
                    int readInt11 = parcel.readInt();
                    char c8 = (char) readInt11;
                    if (c8 == 1) {
                        arrayList = b09.e(parcel, readInt11);
                    } else if (c8 == 2) {
                        z17 = b09.n(parcel, readInt11);
                    } else if (c8 == 3) {
                        z2 = b09.n(parcel, readInt11);
                    } else if (c8 != 4) {
                        b09.y(parcel, readInt11);
                    } else {
                        i15 = b09.u(parcel, readInt11);
                    }
                }
                b09.m(parcel, z16);
                ha0 ha0Var = new ha0();
                ha0Var.a = arrayList;
                ha0Var.b = z17;
                ha0Var.c = z2;
                ha0Var.d = i15;
                return ha0Var;
            case 13:
                int z18 = b09.z(parcel);
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    if (((char) readInt12) != 2) {
                        b09.y(parcel, readInt12);
                    } else {
                        i10 = b09.u(parcel, readInt12);
                    }
                }
                b09.m(parcel, z18);
                return new m88(i10);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                int z19 = b09.z(parcel);
                byte[] bArr5 = null;
                byte[] bArr6 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c9 = (char) readInt13;
                    if (c9 == 1) {
                        bArr5 = b09.b(parcel, readInt13);
                    } else if (c9 != 2) {
                        b09.y(parcel, readInt13);
                    } else {
                        bArr6 = b09.b(parcel, readInt13);
                    }
                }
                b09.m(parcel, z19);
                return new p88(bArr5 == null ? null : jk8.o(bArr5.length, bArr5), bArr6 != null ? jk8.o(bArr6.length, bArr6) : null);
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                int z20 = b09.z(parcel);
                boolean z21 = false;
                String str21 = null;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c10 = (char) readInt14;
                    if (c10 == 2) {
                        str6 = b09.h(parcel, readInt14);
                    } else if (c10 == 3) {
                        str21 = b09.h(parcel, readInt14);
                    } else if (c10 == 4) {
                        i9 = b09.u(parcel, readInt14);
                    } else if (c10 != 5) {
                        b09.y(parcel, readInt14);
                    } else {
                        z21 = b09.n(parcel, readInt14);
                    }
                }
                b09.m(parcel, z20);
                return new ti8(i9, str6, str21, z21);
            case 16:
                int z22 = b09.z(parcel);
                while (parcel.dataPosition() < z22) {
                    int readInt15 = parcel.readInt();
                    char c11 = (char) readInt15;
                    if (c11 == 2) {
                        i8 = b09.u(parcel, readInt15);
                    } else if (c11 != 3) {
                        b09.y(parcel, readInt15);
                    } else {
                        ao7Var = (ao7) b09.g(parcel, readInt15, ao7.CREATOR);
                    }
                }
                b09.m(parcel, z22);
                return new fj8(i8, ao7Var);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                int z23 = b09.z(parcel);
                long j = 0;
                String str22 = null;
                while (parcel.dataPosition() < z23) {
                    int readInt16 = parcel.readInt();
                    char c12 = (char) readInt16;
                    if (c12 == 2) {
                        str5 = b09.h(parcel, readInt16);
                    } else if (c12 == 3) {
                        str22 = b09.h(parcel, readInt16);
                    } else if (c12 != 4) {
                        b09.y(parcel, readInt16);
                    } else {
                        j = b09.w(parcel, readInt16);
                    }
                }
                b09.m(parcel, z23);
                return new pj8(j, str5, str22);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                int z24 = b09.z(parcel);
                while (parcel.dataPosition() < z24) {
                    int readInt17 = parcel.readInt();
                    char c13 = (char) readInt17;
                    if (c13 == 2) {
                        i7 = b09.u(parcel, readInt17);
                    } else if (c13 != 3) {
                        b09.y(parcel, readInt17);
                    } else {
                        str4 = b09.h(parcel, readInt17);
                    }
                }
                b09.m(parcel, z24);
                return new dk8(i7, str4);
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                int z25 = b09.z(parcel);
                while (parcel.dataPosition() < z25) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 2) {
                        i6 = b09.u(parcel, readInt18);
                    } else if (c14 != 3) {
                        b09.y(parcel, readInt18);
                    } else {
                        ez7Var = (ez7) b09.g(parcel, readInt18, ez7.CREATOR);
                    }
                }
                b09.m(parcel, z25);
                return new pk8(i6, ez7Var);
            case 20:
                int z26 = b09.z(parcel);
                while (parcel.dataPosition() < z26) {
                    int readInt19 = parcel.readInt();
                    if (((char) readInt19) != 2) {
                        b09.y(parcel, readInt19);
                    } else {
                        i5 = b09.u(parcel, readInt19);
                    }
                }
                b09.m(parcel, z26);
                return new nl8(i5);
            case 21:
                int z27 = b09.z(parcel);
                String str23 = null;
                Account account = null;
                while (parcel.dataPosition() < z27) {
                    int readInt20 = parcel.readInt();
                    char c15 = (char) readInt20;
                    if (c15 == 1) {
                        y19VarArr = (y19[]) b09.k(parcel, readInt20, y19.CREATOR);
                    } else if (c15 == 2) {
                        str23 = b09.h(parcel, readInt20);
                    } else if (c15 == 3) {
                        z = b09.n(parcel, readInt20);
                    } else if (c15 != 4) {
                        b09.y(parcel, readInt20);
                    } else {
                        account = (Account) b09.g(parcel, readInt20, Account.CREATOR);
                    }
                }
                b09.m(parcel, z27);
                return new pf8(y19VarArr, str23, z, account);
            case 22:
                int z28 = b09.z(parcel);
                while (parcel.dataPosition() < z28) {
                    int readInt21 = parcel.readInt();
                    if (((char) readInt21) != 1) {
                        b09.y(parcel, readInt21);
                    } else {
                        status = (Status) b09.g(parcel, readInt21, Status.CREATOR);
                    }
                }
                b09.m(parcel, z28);
                return new qf8(status);
            case 23:
                int z29 = b09.z(parcel);
                int i16 = 0;
                int i17 = 0;
                while (parcel.dataPosition() < z29) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 2) {
                        i4 = b09.u(parcel, readInt22);
                    } else if (c16 == 3) {
                        i16 = b09.u(parcel, readInt22);
                    } else if (c16 != 4) {
                        b09.y(parcel, readInt22);
                    } else {
                        i17 = b09.u(parcel, readInt22);
                    }
                }
                b09.m(parcel, z29);
                return new ui2(i4, i16, i17);
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                int z30 = b09.z(parcel);
                while (parcel.dataPosition() < z30) {
                    int readInt23 = parcel.readInt();
                    if (((char) readInt23) != 2) {
                        b09.y(parcel, readInt23);
                    } else {
                        str3 = b09.h(parcel, readInt23);
                    }
                }
                b09.m(parcel, z30);
                return new a63(str3);
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                int z31 = b09.z(parcel);
                String str24 = null;
                byte[] bArr7 = null;
                byte[][] bArr8 = null;
                byte[][] bArr9 = null;
                byte[][] bArr10 = null;
                byte[][] bArr11 = null;
                int[] iArr3 = null;
                byte[][] bArr12 = null;
                while (parcel.dataPosition() < z31) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str24 = b09.h(parcel, readInt24);
                            break;
                        case 3:
                            bArr7 = b09.b(parcel, readInt24);
                            break;
                        case 4:
                            bArr8 = b09.c(parcel, readInt24);
                            break;
                        case 5:
                            bArr9 = b09.c(parcel, readInt24);
                            break;
                        case 6:
                            bArr10 = b09.c(parcel, readInt24);
                            break;
                        case 7:
                            bArr11 = b09.c(parcel, readInt24);
                            break;
                        case '\b':
                            iArr3 = b09.d(parcel, readInt24);
                            break;
                        case '\t':
                            bArr12 = b09.c(parcel, readInt24);
                            break;
                        default:
                            b09.y(parcel, readInt24);
                            break;
                    }
                }
                b09.m(parcel, z31);
                return new js1(str24, bArr7, bArr8, bArr9, bArr10, bArr11, iArr3, bArr12);
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                int z32 = b09.z(parcel);
                String str25 = null;
                String str26 = null;
                String str27 = null;
                String str28 = null;
                String str29 = null;
                String str30 = null;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                String str35 = null;
                String str36 = null;
                String str37 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt25 = parcel.readInt();
                    String str38 = str37;
                    switch ((char) readInt25) {
                        case 2:
                            str2 = b09.h(parcel, readInt25);
                            break;
                        case 3:
                            str26 = b09.h(parcel, readInt25);
                            break;
                        case 4:
                            str27 = b09.h(parcel, readInt25);
                            break;
                        case 5:
                            str28 = b09.h(parcel, readInt25);
                            break;
                        case 6:
                            str29 = b09.h(parcel, readInt25);
                            break;
                        case 7:
                            str30 = b09.h(parcel, readInt25);
                            break;
                        case '\b':
                            str31 = b09.h(parcel, readInt25);
                            break;
                        case '\t':
                            str32 = b09.h(parcel, readInt25);
                            break;
                        case '\n':
                            str33 = b09.h(parcel, readInt25);
                            break;
                        case 11:
                            str34 = b09.h(parcel, readInt25);
                            break;
                        case '\f':
                            str35 = b09.h(parcel, readInt25);
                            break;
                        case '\r':
                            str36 = b09.h(parcel, readInt25);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            str37 = b09.h(parcel, readInt25);
                            continue;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            str25 = b09.h(parcel, readInt25);
                            break;
                        default:
                            b09.y(parcel, readInt25);
                            break;
                    }
                    str37 = str38;
                }
                b09.m(parcel, z32);
                ut utVar = new ut();
                utVar.a = str2;
                utVar.b = str26;
                utVar.c = str27;
                utVar.d = str28;
                utVar.e = str29;
                utVar.f = str30;
                utVar.h = str31;
                utVar.l = str32;
                utVar.n = str33;
                utVar.p = str34;
                utVar.r = str35;
                utVar.s = str36;
                utVar.t = str37;
                utVar.v = str25;
                return utVar;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return com.google.android.gms.common.internal.BinderWrapper.CREATOR.createFromParcel(parcel);
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                int z33 = b09.z(parcel);
                int i18 = 0;
                while (parcel.dataPosition() < z33) {
                    int readInt26 = parcel.readInt();
                    char c17 = (char) readInt26;
                    if (c17 == 1) {
                        i3 = b09.u(parcel, readInt26);
                    } else if (c17 == 2) {
                        i18 = b09.u(parcel, readInt26);
                    } else if (c17 != 3) {
                        b09.y(parcel, readInt26);
                    } else {
                        bArr = b09.b(parcel, readInt26);
                    }
                }
                b09.m(parcel, z33);
                return new lm8(i3, i18, bArr);
            default:
                int z34 = b09.z(parcel);
                int i19 = 0;
                while (parcel.dataPosition() < z34) {
                    int readInt27 = parcel.readInt();
                    char c18 = (char) readInt27;
                    if (c18 == 2) {
                        i2 = b09.u(parcel, readInt27);
                    } else if (c18 != 3) {
                        b09.y(parcel, readInt27);
                    } else {
                        i19 = b09.u(parcel, readInt27);
                    }
                }
                b09.m(parcel, z34);
                return new xm8(i2, i19);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new t68[i];
            case 1:
                return new LatLngBounds[i];
            case 2:
                return new ok2[i];
            case 3:
                return new st[i];
            case 4:
                return new f38[i];
            case 5:
                return new er2[i];
            case 6:
                return new tv8[i];
            case 7:
                return new bf8[i];
            case 8:
                return new LatLng[i];
            case 9:
                return new pk2[i];
            case 10:
                return new k88[i];
            case 11:
                return new vt[i];
            case 12:
                return new ha0[i];
            case 13:
                return new m88[i];
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return new p88[i];
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return new ti8[i];
            case 16:
                return new fj8[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return new pj8[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return new dk8[i];
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return new pk8[i];
            case 20:
                return new nl8[i];
            case 21:
                return new pf8[i];
            case 22:
                return new qf8[i];
            case 23:
                return new ui2[i];
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return new a63[i];
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return new js1[i];
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return new ut[i];
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return new BinderWrapper[i];
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return new lm8[i];
            default:
                return new xm8[i];
        }
    }
}
