package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.identity.intents.model.UserAddress;
import com.google.android.gms.wearable.ConnectionConfiguration;
import com.google.android.gms.wearable.internal.DataItemAssetParcelable;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

public final class py7 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ py7(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v82, types: [java.util.ArrayList] */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        String str = null;
        ti8 ti8Var = null;
        ParcelFileDescriptor parcelFileDescriptor = null;
        String str2 = null;
        ez7 ez7Var = null;
        ArrayList arrayList = null;
        ConnectionConfiguration[] connectionConfigurationArr = null;
        ConnectionConfiguration connectionConfiguration = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        xt xtVar = null;
        ParcelFileDescriptor parcelFileDescriptor2 = null;
        String str6 = null;
        ParcelFileDescriptor parcelFileDescriptor3 = null;
        r6 = null;
        JSONObject jSONObject = null;
        fi7 fi7Var = null;
        ArrayList arrayList2 = null;
        Uri uri = null;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        boolean z = false;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        switch (this.a) {
            case 0:
                int z2 = b09.z(parcel);
                String str7 = null;
                while (parcel.dataPosition() < z2) {
                    int readInt = parcel.readInt();
                    char c = (char) readInt;
                    if (c == 2) {
                        str = b09.h(parcel, readInt);
                    } else if (c != 3) {
                        b09.y(parcel, readInt);
                    } else {
                        str7 = b09.h(parcel, readInt);
                    }
                }
                b09.m(parcel, z2);
                return new DataItemAssetParcelable(str, str7);
            case 1:
                int z3 = b09.z(parcel);
                int i19 = 1;
                ay7 ay7Var = null;
                IBinder iBinder = null;
                IBinder iBinder2 = null;
                PendingIntent pendingIntent = null;
                IBinder iBinder3 = null;
                String str8 = null;
                while (parcel.dataPosition() < z3) {
                    int readInt2 = parcel.readInt();
                    switch ((char) readInt2) {
                        case 1:
                            i19 = b09.u(parcel, readInt2);
                            break;
                        case 2:
                            ay7Var = (ay7) b09.g(parcel, readInt2, ay7.CREATOR);
                            break;
                        case 3:
                            iBinder = b09.t(parcel, readInt2);
                            break;
                        case 4:
                            pendingIntent = (PendingIntent) b09.g(parcel, readInt2, PendingIntent.CREATOR);
                            break;
                        case 5:
                            iBinder2 = b09.t(parcel, readInt2);
                            break;
                        case 6:
                            iBinder3 = b09.t(parcel, readInt2);
                            break;
                        case 7:
                        default:
                            b09.y(parcel, readInt2);
                            break;
                        case '\b':
                            str8 = b09.h(parcel, readInt2);
                            break;
                    }
                }
                b09.m(parcel, z3);
                return new ly7(i19, ay7Var, iBinder, iBinder2, pendingIntent, iBinder3, str8);
            case 2:
                int z4 = b09.z(parcel);
                Bundle bundle = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z4) {
                    int readInt3 = parcel.readInt();
                    char c2 = (char) readInt3;
                    if (c2 == 2) {
                        uri = (Uri) b09.g(parcel, readInt3, Uri.CREATOR);
                    } else if (c2 == 4) {
                        bundle = b09.a(parcel, readInt3);
                    } else if (c2 != 5) {
                        b09.y(parcel, readInt3);
                    } else {
                        bArr = b09.b(parcel, readInt3);
                    }
                }
                b09.m(parcel, z4);
                return new ez7(uri, bundle, bArr);
            case 3:
                int z5 = b09.z(parcel);
                int i20 = 0;
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 2) {
                        i = b09.u(parcel, readInt4);
                    } else if (c3 != 3) {
                        b09.y(parcel, readInt4);
                    } else {
                        i20 = b09.u(parcel, readInt4);
                    }
                }
                b09.m(parcel, z5);
                return new wz7(i, i20);
            case 4:
                int z6 = b09.z(parcel);
                while (parcel.dataPosition() < z6) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i18 = b09.u(parcel, readInt5);
                    } else if (c4 != 3) {
                        b09.y(parcel, readInt5);
                    } else {
                        arrayList2 = b09.l(parcel, readInt5, fi7.CREATOR);
                    }
                }
                b09.m(parcel, z6);
                return new g08(i18, arrayList2);
            case 5:
                int z7 = b09.z(parcel);
                while (parcel.dataPosition() < z7) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 2) {
                        i17 = b09.u(parcel, readInt6);
                    } else if (c5 != 3) {
                        b09.y(parcel, readInt6);
                    } else {
                        fi7Var = (fi7) b09.g(parcel, readInt6, fi7.CREATOR);
                    }
                }
                b09.m(parcel, z7);
                return new r08(i17, fi7Var);
            case 6:
                int z8 = b09.z(parcel);
                ee3 ee3Var = null;
                String str9 = null;
                while (parcel.dataPosition() < z8) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 2) {
                        ee3Var = (ee3) b09.g(parcel, readInt7, ee3.CREATOR);
                    } else if (c6 != 3) {
                        b09.y(parcel, readInt7);
                    } else {
                        str9 = b09.h(parcel, readInt7);
                    }
                }
                b09.m(parcel, z8);
                Pattern pattern = ua0.a;
                if (str9 != null) {
                    try {
                        jSONObject = new JSONObject(str9);
                    } catch (JSONException unused) {
                    }
                }
                return new sr5(ee3Var, jSONObject);
            case 7:
                int z9 = b09.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt8 = parcel.readInt();
                    char c7 = (char) readInt8;
                    if (c7 == 2) {
                        i16 = b09.u(parcel, readInt8);
                    } else if (c7 != 3) {
                        b09.y(parcel, readInt8);
                    } else {
                        parcelFileDescriptor3 = (ParcelFileDescriptor) b09.g(parcel, readInt8, ParcelFileDescriptor.CREATOR);
                    }
                }
                b09.m(parcel, z9);
                return new d18(i16, parcelFileDescriptor3);
            case 8:
                int z10 = b09.z(parcel);
                float f = 0.0f;
                String str10 = null;
                String str11 = null;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                int i27 = 0;
                int i28 = 0;
                int i29 = 0;
                while (parcel.dataPosition() < z10) {
                    int readInt9 = parcel.readInt();
                    switch ((char) readInt9) {
                        case 2:
                            f = b09.r(parcel, readInt9);
                            break;
                        case 3:
                            i21 = b09.u(parcel, readInt9);
                            break;
                        case 4:
                            i22 = b09.u(parcel, readInt9);
                            break;
                        case 5:
                            i23 = b09.u(parcel, readInt9);
                            break;
                        case 6:
                            i24 = b09.u(parcel, readInt9);
                            break;
                        case 7:
                            i25 = b09.u(parcel, readInt9);
                            break;
                        case '\b':
                            i26 = b09.u(parcel, readInt9);
                            break;
                        case '\t':
                            i27 = b09.u(parcel, readInt9);
                            break;
                        case '\n':
                            str10 = b09.h(parcel, readInt9);
                            break;
                        case 11:
                            i28 = b09.u(parcel, readInt9);
                            break;
                        case '\f':
                            i29 = b09.u(parcel, readInt9);
                            break;
                        case '\r':
                            str11 = b09.h(parcel, readInt9);
                            break;
                        default:
                            b09.y(parcel, readInt9);
                            break;
                    }
                }
                b09.m(parcel, z10);
                return new oe6(f, i21, i22, i23, i24, i25, i26, i27, str10, i28, i29, str11);
            case 9:
                int z11 = b09.z(parcel);
                String str12 = null;
                while (parcel.dataPosition() < z11) {
                    int readInt10 = parcel.readInt();
                    char c8 = (char) readInt10;
                    if (c8 == 2) {
                        str6 = b09.h(parcel, readInt10);
                    } else if (c8 != 3) {
                        b09.y(parcel, readInt10);
                    } else {
                        str12 = b09.h(parcel, readInt10);
                    }
                }
                b09.m(parcel, z11);
                return new nt6(str6, str12);
            case 10:
                int z12 = b09.z(parcel);
                while (parcel.dataPosition() < z12) {
                    int readInt11 = parcel.readInt();
                    char c9 = (char) readInt11;
                    if (c9 == 2) {
                        i15 = b09.u(parcel, readInt11);
                    } else if (c9 != 3) {
                        b09.y(parcel, readInt11);
                    } else {
                        parcelFileDescriptor2 = (ParcelFileDescriptor) b09.g(parcel, readInt11, ParcelFileDescriptor.CREATOR);
                    }
                }
                b09.m(parcel, z12);
                return new p18(i15, parcelFileDescriptor2);
            case 11:
                int z13 = b09.z(parcel);
                int i30 = 0;
                int i31 = 0;
                while (parcel.dataPosition() < z13) {
                    int readInt12 = parcel.readInt();
                    char c10 = (char) readInt12;
                    if (c10 == 2) {
                        i14 = b09.u(parcel, readInt12);
                    } else if (c10 == 3) {
                        i30 = b09.u(parcel, readInt12);
                    } else if (c10 != 4) {
                        b09.y(parcel, readInt12);
                    } else {
                        i31 = b09.u(parcel, readInt12);
                    }
                }
                b09.m(parcel, z13);
                return new cv6(i14, i30, i31);
            case 12:
                int z14 = b09.z(parcel);
                boolean z15 = false;
                while (parcel.dataPosition() < z14) {
                    int readInt13 = parcel.readInt();
                    char c11 = (char) readInt13;
                    if (c11 == 2) {
                        i13 = b09.u(parcel, readInt13);
                    } else if (c11 != 3) {
                        b09.y(parcel, readInt13);
                    } else {
                        z15 = b09.n(parcel, readInt13);
                    }
                }
                b09.m(parcel, z14);
                return new c28(i13, z15);
            case 13:
                int z16 = b09.z(parcel);
                boolean z17 = false;
                boolean z18 = false;
                while (parcel.dataPosition() < z16) {
                    int readInt14 = parcel.readInt();
                    char c12 = (char) readInt14;
                    if (c12 == 2) {
                        i12 = b09.u(parcel, readInt14);
                    } else if (c12 == 3) {
                        z17 = b09.n(parcel, readInt14);
                    } else if (c12 != 4) {
                        b09.y(parcel, readInt14);
                    } else {
                        z18 = b09.n(parcel, readInt14);
                    }
                }
                b09.m(parcel, z16);
                return new n28(i12, z17, z18);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                int z19 = b09.z(parcel);
                boolean z20 = false;
                while (parcel.dataPosition() < z19) {
                    int readInt15 = parcel.readInt();
                    char c13 = (char) readInt15;
                    if (c13 == 2) {
                        i11 = b09.u(parcel, readInt15);
                    } else if (c13 != 3) {
                        b09.y(parcel, readInt15);
                    } else {
                        z20 = b09.n(parcel, readInt15);
                    }
                }
                b09.m(parcel, z19);
                return new l38(i11, z20);
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                int z21 = b09.z(parcel);
                while (parcel.dataPosition() < z21) {
                    int readInt16 = parcel.readInt();
                    if (((char) readInt16) != 1) {
                        b09.y(parcel, readInt16);
                    } else {
                        z = b09.n(parcel, readInt16);
                    }
                }
                b09.m(parcel, z21);
                return new yp(z);
            case 16:
                int z22 = b09.z(parcel);
                x08 x08Var = f18.b;
                l18 l18Var = l18.e;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                rw7 rw7Var = null;
                int i32 = 0;
                int i33 = 0;
                int i34 = 0;
                while (parcel.dataPosition() < z22) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 1:
                            i32 = b09.u(parcel, readInt17);
                            break;
                        case 2:
                            i33 = b09.u(parcel, readInt17);
                            break;
                        case 3:
                            str13 = b09.h(parcel, readInt17);
                            break;
                        case 4:
                            str14 = b09.h(parcel, readInt17);
                            break;
                        case 5:
                            i34 = b09.u(parcel, readInt17);
                            break;
                        case 6:
                            str15 = b09.h(parcel, readInt17);
                            break;
                        case 7:
                            rw7Var = (rw7) b09.g(parcel, readInt17, rw7.CREATOR);
                            break;
                        case '\b':
                            l18Var = b09.l(parcel, readInt17, nt1.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt17);
                            break;
                    }
                }
                b09.m(parcel, z22);
                return new rw7(i32, i33, str13, str14, str15, i34, l18Var, rw7Var);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                int z23 = b09.z(parcel);
                yd2[] yd2VarArr = null;
                int i35 = 0;
                boolean z24 = false;
                long j = 0;
                while (parcel.dataPosition() < z23) {
                    int readInt18 = parcel.readInt();
                    char c14 = (char) readInt18;
                    if (c14 == 2) {
                        j = b09.w(parcel, readInt18);
                    } else if (c14 == 3) {
                        yd2VarArr = (yd2[]) b09.k(parcel, readInt18, yd2.CREATOR);
                    } else if (c14 == 4) {
                        i35 = b09.u(parcel, readInt18);
                    } else if (c14 != 5) {
                        b09.y(parcel, readInt18);
                    } else {
                        z24 = b09.n(parcel, readInt18);
                    }
                }
                b09.m(parcel, z23);
                return new vw7(j, yd2VarArr, i35, z24);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                int z25 = b09.z(parcel);
                String str16 = null;
                String str17 = null;
                yt[] ytVarArr = null;
                vt[] vtVarArr = null;
                String[] strArr = null;
                qt[] qtVarArr = null;
                while (parcel.dataPosition() < z25) {
                    int readInt19 = parcel.readInt();
                    switch ((char) readInt19) {
                        case 2:
                            xtVar = (xt) b09.g(parcel, readInt19, xt.CREATOR);
                            break;
                        case 3:
                            str16 = b09.h(parcel, readInt19);
                            break;
                        case 4:
                            str17 = b09.h(parcel, readInt19);
                            break;
                        case 5:
                            ytVarArr = (yt[]) b09.k(parcel, readInt19, yt.CREATOR);
                            break;
                        case 6:
                            vtVarArr = (vt[]) b09.k(parcel, readInt19, vt.CREATOR);
                            break;
                        case 7:
                            strArr = b09.i(parcel, readInt19);
                            break;
                        case '\b':
                            qtVarArr = (qt[]) b09.k(parcel, readInt19, qt.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt19);
                            break;
                    }
                }
                b09.m(parcel, z25);
                tt ttVar = new tt();
                ttVar.a = xtVar;
                ttVar.b = str16;
                ttVar.c = str17;
                ttVar.d = ytVarArr;
                ttVar.e = vtVarArr;
                ttVar.f = strArr;
                ttVar.h = qtVarArr;
                return ttVar;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                int z26 = b09.z(parcel);
                float f2 = -1.0f;
                int i36 = 0;
                int i37 = 0;
                boolean z27 = false;
                boolean z28 = false;
                while (parcel.dataPosition() < z26) {
                    int readInt20 = parcel.readInt();
                    switch ((char) readInt20) {
                        case 2:
                            i10 = b09.u(parcel, readInt20);
                            break;
                        case 3:
                            i36 = b09.u(parcel, readInt20);
                            break;
                        case 4:
                            i37 = b09.u(parcel, readInt20);
                            break;
                        case 5:
                            z27 = b09.n(parcel, readInt20);
                            break;
                        case 6:
                            z28 = b09.n(parcel, readInt20);
                            break;
                        case 7:
                            f2 = b09.r(parcel, readInt20);
                            break;
                        default:
                            b09.y(parcel, readInt20);
                            break;
                    }
                }
                b09.m(parcel, z26);
                l88 l88Var = new l88();
                l88Var.a = i10;
                l88Var.b = i36;
                l88Var.c = i37;
                l88Var.d = z27;
                l88Var.e = z28;
                l88Var.f = f2;
                return l88Var;
            case 20:
                int z29 = b09.z(parcel);
                String str18 = null;
                UserAddress userAddress = null;
                int i38 = 0;
                String str19 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt21 = parcel.readInt();
                    char c15 = (char) readInt21;
                    if (c15 == 1) {
                        str5 = b09.h(parcel, readInt21);
                    } else if (c15 == 2) {
                        str19 = b09.h(parcel, readInt21);
                    } else if (c15 == 3) {
                        str18 = b09.h(parcel, readInt21);
                    } else if (c15 == 4) {
                        i38 = b09.u(parcel, readInt21);
                    } else if (c15 != 5) {
                        b09.y(parcel, readInt21);
                    } else {
                        userAddress = (UserAddress) b09.g(parcel, readInt21, UserAddress.CREATOR);
                    }
                }
                b09.m(parcel, z29);
                ga0 ga0Var = new ga0();
                ga0Var.a = str5;
                ga0Var.b = str19;
                ga0Var.c = str18;
                ga0Var.d = i38;
                ga0Var.e = userAddress;
                return ga0Var;
            case 21:
                int z30 = b09.z(parcel);
                PendingIntent pendingIntent2 = null;
                int i39 = 0;
                sz0 sz0Var = null;
                while (parcel.dataPosition() < z30) {
                    int readInt22 = parcel.readInt();
                    char c16 = (char) readInt22;
                    if (c16 == 1) {
                        i39 = b09.u(parcel, readInt22);
                    } else if (c16 == 2) {
                        str4 = b09.h(parcel, readInt22);
                    } else if (c16 == 3) {
                        pendingIntent2 = (PendingIntent) b09.g(parcel, readInt22, PendingIntent.CREATOR);
                    } else if (c16 != 4) {
                        b09.y(parcel, readInt22);
                    } else {
                        sz0Var = (sz0) b09.g(parcel, readInt22, sz0.CREATOR);
                    }
                }
                b09.m(parcel, z30);
                return new Status(i39, str4, pendingIntent2, sz0Var);
            case 22:
                int z31 = b09.z(parcel);
                while (parcel.dataPosition() < z31) {
                    int readInt23 = parcel.readInt();
                    char c17 = (char) readInt23;
                    if (c17 == 2) {
                        i9 = b09.u(parcel, readInt23);
                    } else if (c17 != 3) {
                        b09.y(parcel, readInt23);
                    } else {
                        str3 = b09.h(parcel, readInt23);
                    }
                }
                b09.m(parcel, z31);
                return new r38(i9, str3);
            case 23:
                int z32 = b09.z(parcel);
                while (parcel.dataPosition() < z32) {
                    int readInt24 = parcel.readInt();
                    char c18 = (char) readInt24;
                    if (c18 == 2) {
                        i8 = b09.u(parcel, readInt24);
                    } else if (c18 != 3) {
                        b09.y(parcel, readInt24);
                    } else {
                        connectionConfiguration = (ConnectionConfiguration) b09.g(parcel, readInt24, ConnectionConfiguration.CREATOR);
                    }
                }
                b09.m(parcel, z32);
                return new e48(i8, connectionConfiguration);
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                int z33 = b09.z(parcel);
                while (parcel.dataPosition() < z33) {
                    int readInt25 = parcel.readInt();
                    char c19 = (char) readInt25;
                    if (c19 == 2) {
                        i7 = b09.u(parcel, readInt25);
                    } else if (c19 != 3) {
                        b09.y(parcel, readInt25);
                    } else {
                        connectionConfigurationArr = (ConnectionConfiguration[]) b09.k(parcel, readInt25, ConnectionConfiguration.CREATOR);
                    }
                }
                b09.m(parcel, z33);
                return new n48(i7, connectionConfigurationArr);
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                int z34 = b09.z(parcel);
                while (parcel.dataPosition() < z34) {
                    int readInt26 = parcel.readInt();
                    char c20 = (char) readInt26;
                    if (c20 == 2) {
                        i6 = b09.u(parcel, readInt26);
                    } else if (c20 != 3) {
                        b09.y(parcel, readInt26);
                    } else {
                        arrayList = b09.l(parcel, readInt26, ti8.CREATOR);
                    }
                }
                b09.m(parcel, z34);
                return new y48(i6, arrayList);
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                int z35 = b09.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt27 = parcel.readInt();
                    char c21 = (char) readInt27;
                    if (c21 == 2) {
                        i5 = b09.u(parcel, readInt27);
                    } else if (c21 != 3) {
                        b09.y(parcel, readInt27);
                    } else {
                        ez7Var = (ez7) b09.g(parcel, readInt27, ez7.CREATOR);
                    }
                }
                b09.m(parcel, z35);
                return new h58(i5, ez7Var);
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                int z36 = b09.z(parcel);
                while (parcel.dataPosition() < z36) {
                    int readInt28 = parcel.readInt();
                    char c22 = (char) readInt28;
                    if (c22 == 2) {
                        i4 = b09.u(parcel, readInt28);
                    } else if (c22 != 3) {
                        b09.y(parcel, readInt28);
                    } else {
                        str2 = b09.h(parcel, readInt28);
                    }
                }
                b09.m(parcel, z36);
                return new q58(i4, str2);
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                int z37 = b09.z(parcel);
                while (parcel.dataPosition() < z37) {
                    int readInt29 = parcel.readInt();
                    char c23 = (char) readInt29;
                    if (c23 == 2) {
                        i3 = b09.u(parcel, readInt29);
                    } else if (c23 != 3) {
                        b09.y(parcel, readInt29);
                    } else {
                        parcelFileDescriptor = (ParcelFileDescriptor) b09.g(parcel, readInt29, ParcelFileDescriptor.CREATOR);
                    }
                }
                b09.m(parcel, z37);
                return new a68(i3, parcelFileDescriptor);
            default:
                int z38 = b09.z(parcel);
                while (parcel.dataPosition() < z38) {
                    int readInt30 = parcel.readInt();
                    char c24 = (char) readInt30;
                    if (c24 == 2) {
                        i2 = b09.u(parcel, readInt30);
                    } else if (c24 != 3) {
                        b09.y(parcel, readInt30);
                    } else {
                        ti8Var = (ti8) b09.g(parcel, readInt30, ti8.CREATOR);
                    }
                }
                b09.m(parcel, z38);
                return new j68(i2, ti8Var);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new DataItemAssetParcelable[i];
            case 1:
                return new ly7[i];
            case 2:
                return new ez7[i];
            case 3:
                return new wz7[i];
            case 4:
                return new g08[i];
            case 5:
                return new r08[i];
            case 6:
                return new sr5[i];
            case 7:
                return new d18[i];
            case 8:
                return new oe6[i];
            case 9:
                return new nt6[i];
            case 10:
                return new p18[i];
            case 11:
                return new cv6[i];
            case 12:
                return new c28[i];
            case 13:
                return new n28[i];
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return new l38[i];
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return new yp[i];
            case 16:
                return new rw7[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return new vw7[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return new tt[i];
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return new l88[i];
            case 20:
                return new ga0[i];
            case 21:
                return new Status[i];
            case 22:
                return new r38[i];
            case 23:
                return new e48[i];
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return new n48[i];
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return new y48[i];
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return new h58[i];
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return new q58[i];
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return new a68[i];
            default:
                return new j68[i];
        }
    }
}
