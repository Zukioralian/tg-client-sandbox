package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.google.android.gms.wearable.ConnectionConfiguration;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

public final class vp7 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ vp7(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        float f = 0.0f;
        double d = 0.0d;
        long j = 0;
        int i = 0;
        LatLng latLng = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        ArrayList arrayList = null;
        String str7 = null;
        PointF[] pointFArr = null;
        String str8 = null;
        switch (this.a) {
            case 0:
                int z = b09.z(parcel);
                while (parcel.dataPosition() < z) {
                    int readInt = parcel.readInt();
                    if (((char) readInt) != 2) {
                        b09.y(parcel, readInt);
                    } else {
                        i = b09.u(parcel, readInt);
                    }
                }
                b09.m(parcel, z);
                return new pp7(i);
            case 1:
                int z2 = b09.z(parcel);
                long j2 = 0;
                long j3 = 0;
                boolean z3 = false;
                boolean z4 = false;
                while (parcel.dataPosition() < z2) {
                    int readInt2 = parcel.readInt();
                    char c = (char) readInt2;
                    if (c == 2) {
                        j2 = b09.w(parcel, readInt2);
                    } else if (c == 3) {
                        j3 = b09.w(parcel, readInt2);
                    } else if (c == 4) {
                        z3 = b09.n(parcel, readInt2);
                    } else if (c != 5) {
                        b09.y(parcel, readInt2);
                    } else {
                        z4 = b09.n(parcel, readInt2);
                    }
                }
                b09.m(parcel, z2);
                return new ce3(j2, j3, z3, z4);
            case 2:
                int z5 = b09.z(parcel);
                float f2 = 0.0f;
                int i2 = 0;
                boolean z6 = false;
                boolean z7 = false;
                ArrayList arrayList2 = null;
                while (parcel.dataPosition() < z5) {
                    int readInt3 = parcel.readInt();
                    switch ((char) readInt3) {
                        case 2:
                            latLng = (LatLng) b09.g(parcel, readInt3, LatLng.CREATOR);
                            break;
                        case 3:
                            d = b09.q(parcel, readInt3);
                            break;
                        case 4:
                            f = b09.r(parcel, readInt3);
                            break;
                        case 5:
                            i = b09.u(parcel, readInt3);
                            break;
                        case 6:
                            i2 = b09.u(parcel, readInt3);
                            break;
                        case 7:
                            f2 = b09.r(parcel, readInt3);
                            break;
                        case '\b':
                            z6 = b09.n(parcel, readInt3);
                            break;
                        case '\t':
                            z7 = b09.n(parcel, readInt3);
                            break;
                        case '\n':
                            arrayList2 = b09.l(parcel, readInt3, bt4.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt3);
                            break;
                    }
                }
                b09.m(parcel, z5);
                jt0 jt0Var = new jt0();
                jt0Var.a = latLng;
                jt0Var.b = d;
                jt0Var.c = f;
                jt0Var.d = i;
                jt0Var.e = i2;
                jt0Var.f = f2;
                jt0Var.h = z6;
                jt0Var.l = z7;
                jt0Var.n = arrayList2;
                return jt0Var;
            case 3:
                int z8 = b09.z(parcel);
                byte[] bArr = null;
                while (parcel.dataPosition() < z8) {
                    int readInt4 = parcel.readInt();
                    char c2 = (char) readInt4;
                    if (c2 == 2) {
                        str8 = b09.h(parcel, readInt4);
                    } else if (c2 == 3) {
                        bArr = b09.b(parcel, readInt4);
                    } else if (c2 != 4) {
                        b09.y(parcel, readInt4);
                    } else {
                        i = b09.u(parcel, readInt4);
                    }
                }
                b09.m(parcel, z8);
                return new yd2(i, str8, bArr);
            case 4:
                int z9 = b09.z(parcel);
                while (parcel.dataPosition() < z9) {
                    int readInt5 = parcel.readInt();
                    char c3 = (char) readInt5;
                    if (c3 == 2) {
                        pointFArr = (PointF[]) b09.k(parcel, readInt5, PointF.CREATOR);
                    } else if (c3 != 3) {
                        b09.y(parcel, readInt5);
                    } else {
                        i = b09.u(parcel, readInt5);
                    }
                }
                b09.m(parcel, z9);
                return new le7(pointFArr, i);
            case 5:
                int z10 = b09.z(parcel);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z11 = false;
                ag6 ag6Var = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                String str14 = null;
                String str15 = null;
                String str16 = null;
                String str17 = null;
                while (parcel.dataPosition() < z10) {
                    int readInt6 = parcel.readInt();
                    String str18 = str11;
                    switch ((char) readInt6) {
                        case 2:
                            str7 = b09.h(parcel, readInt6);
                            break;
                        case 3:
                            str12 = b09.h(parcel, readInt6);
                            break;
                        case 4:
                            str13 = b09.h(parcel, readInt6);
                            break;
                        case 5:
                            str14 = b09.h(parcel, readInt6);
                            break;
                        case 6:
                            str15 = b09.h(parcel, readInt6);
                            break;
                        case 7:
                            str16 = b09.h(parcel, readInt6);
                            break;
                        case '\b':
                            str10 = b09.h(parcel, readInt6);
                            break;
                        case '\t':
                            str9 = b09.h(parcel, readInt6);
                            break;
                        case '\n':
                            i = b09.u(parcel, readInt6);
                            break;
                        case 11:
                            arrayList3 = b09.l(parcel, readInt6, f27.CREATOR);
                            break;
                        case '\f':
                            ag6Var = (ag6) b09.g(parcel, readInt6, ag6.CREATOR);
                            break;
                        case '\r':
                            arrayList4 = b09.l(parcel, readInt6, LatLng.CREATOR);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            str11 = b09.h(parcel, readInt6);
                            continue;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            str17 = b09.h(parcel, readInt6);
                            break;
                        case 16:
                            arrayList6 = b09.l(parcel, readInt6, er2.CREATOR);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                            z11 = b09.n(parcel, readInt6);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                            arrayList7 = b09.l(parcel, readInt6, ls6.CREATOR);
                            break;
                        case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                            arrayList8 = b09.l(parcel, readInt6, je6.CREATOR);
                            break;
                        case 20:
                            arrayList9 = b09.l(parcel, readInt6, ls6.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt6);
                            break;
                    }
                    str11 = str18;
                }
                b09.m(parcel, z10);
                CommonWalletObject commonWalletObject = new CommonWalletObject();
                commonWalletObject.a = str7;
                commonWalletObject.b = str12;
                commonWalletObject.c = str13;
                commonWalletObject.d = str14;
                commonWalletObject.e = str15;
                commonWalletObject.f = str16;
                commonWalletObject.h = str10;
                commonWalletObject.l = str9;
                commonWalletObject.n = i;
                commonWalletObject.p = arrayList3;
                commonWalletObject.r = ag6Var;
                commonWalletObject.s = arrayList4;
                commonWalletObject.t = str11;
                commonWalletObject.v = str17;
                commonWalletObject.w = arrayList6;
                commonWalletObject.x = z11;
                commonWalletObject.y = arrayList7;
                commonWalletObject.z = arrayList8;
                commonWalletObject.E = arrayList9;
                return commonWalletObject;
            case 6:
                int z12 = b09.z(parcel);
                boolean z13 = true;
                int i3 = 0;
                int i4 = 0;
                while (parcel.dataPosition() < z12) {
                    int readInt7 = parcel.readInt();
                    char c4 = (char) readInt7;
                    if (c4 == 1) {
                        i = b09.u(parcel, readInt7);
                    } else if (c4 == 2) {
                        i3 = b09.u(parcel, readInt7);
                    } else if (c4 == 3) {
                        i4 = b09.u(parcel, readInt7);
                    } else if (c4 != 4) {
                        b09.y(parcel, readInt7);
                    } else {
                        z13 = b09.n(parcel, readInt7);
                    }
                }
                b09.m(parcel, z12);
                return new wx0(i, i3, i4, z13);
            case 7:
                int z14 = b09.z(parcel);
                gt6 gt6Var = null;
                p88 p88Var = null;
                yp ypVar = null;
                em8 em8Var = null;
                String str19 = null;
                while (parcel.dataPosition() < z14) {
                    int readInt8 = parcel.readInt();
                    char c5 = (char) readInt8;
                    if (c5 == 1) {
                        gt6Var = (gt6) b09.g(parcel, readInt8, gt6.CREATOR);
                    } else if (c5 == 2) {
                        p88Var = (p88) b09.g(parcel, readInt8, p88.CREATOR);
                    } else if (c5 == 3) {
                        ypVar = (yp) b09.g(parcel, readInt8, yp.CREATOR);
                    } else if (c5 == 4) {
                        em8Var = (em8) b09.g(parcel, readInt8, em8.CREATOR);
                    } else if (c5 != 5) {
                        b09.y(parcel, readInt8);
                    } else {
                        str19 = b09.h(parcel, readInt8);
                    }
                }
                b09.m(parcel, z14);
                return new xp(gt6Var, p88Var, ypVar, em8Var, str19);
            case 8:
                int z15 = b09.z(parcel);
                long j4 = 0;
                long j5 = 0;
                long j6 = 0;
                String str20 = null;
                String str21 = null;
                while (parcel.dataPosition() < z15) {
                    int readInt9 = parcel.readInt();
                    char c6 = (char) readInt9;
                    if (c6 == 2) {
                        j4 = b09.w(parcel, readInt9);
                    } else if (c6 == 3) {
                        j5 = b09.w(parcel, readInt9);
                    } else if (c6 == 4) {
                        str20 = b09.h(parcel, readInt9);
                    } else if (c6 == 5) {
                        str21 = b09.h(parcel, readInt9);
                    } else if (c6 != 6) {
                        b09.y(parcel, readInt9);
                    } else {
                        j6 = b09.w(parcel, readInt9);
                    }
                }
                b09.m(parcel, z15);
                return new q6(j4, j5, str20, str21, j6);
            case 9:
                int z16 = b09.z(parcel);
                double d2 = 0.0d;
                long j7 = 0;
                long j8 = 0;
                String str22 = null;
                MediaInfo mediaInfo = null;
                xe3 xe3Var = null;
                Boolean bool = null;
                long[] jArr = null;
                String str23 = null;
                String str24 = null;
                String str25 = null;
                String str26 = null;
                while (parcel.dataPosition() < z16) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 2:
                            mediaInfo = (MediaInfo) b09.g(parcel, readInt10, MediaInfo.CREATOR);
                            break;
                        case 3:
                            xe3Var = (xe3) b09.g(parcel, readInt10, xe3.CREATOR);
                            break;
                        case 4:
                            bool = b09.o(parcel, readInt10);
                            break;
                        case 5:
                            j7 = b09.w(parcel, readInt10);
                            break;
                        case 6:
                            d2 = b09.q(parcel, readInt10);
                            break;
                        case 7:
                            jArr = b09.f(parcel, readInt10);
                            break;
                        case '\b':
                            str22 = b09.h(parcel, readInt10);
                            break;
                        case '\t':
                            str23 = b09.h(parcel, readInt10);
                            break;
                        case '\n':
                            str24 = b09.h(parcel, readInt10);
                            break;
                        case 11:
                            str25 = b09.h(parcel, readInt10);
                            break;
                        case '\f':
                            str26 = b09.h(parcel, readInt10);
                            break;
                        case '\r':
                            j8 = b09.w(parcel, readInt10);
                            break;
                        default:
                            b09.y(parcel, readInt10);
                            break;
                    }
                }
                b09.m(parcel, z16);
                Pattern pattern = ua0.a;
                if (str22 != null) {
                    try {
                        jSONObject = new JSONObject(str22);
                    } catch (JSONException unused) {
                    }
                    return new ee3(mediaInfo, xe3Var, bool, j7, d2, jArr, jSONObject, str23, str24, str25, str26, j8);
                }
                jSONObject = null;
                return new ee3(mediaInfo, xe3Var, bool, j7, d2, jArr, jSONObject, str23, str24, str25, str26, j8);
            case 10:
                int z17 = b09.z(parcel);
                while (parcel.dataPosition() < z17) {
                    int readInt11 = parcel.readInt();
                    if (((char) readInt11) != 2) {
                        b09.y(parcel, readInt11);
                    } else {
                        i = b09.u(parcel, readInt11);
                    }
                }
                b09.m(parcel, z17);
                return new qr7(i);
            case 11:
                int z18 = b09.z(parcel);
                Bundle bundle = null;
                while (parcel.dataPosition() < z18) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        arrayList = b09.l(parcel, readInt12, d47.CREATOR);
                    } else if (c7 == 3) {
                        bundle = b09.a(parcel, readInt12);
                    } else if (c7 != 4) {
                        b09.y(parcel, readInt12);
                    } else {
                        i = b09.u(parcel, readInt12);
                    }
                }
                b09.m(parcel, z18);
                return new ge3(arrayList, bundle, i);
            case 12:
                int z19 = b09.z(parcel);
                ArrayList arrayList10 = null;
                ArrayList arrayList11 = null;
                while (parcel.dataPosition() < z19) {
                    int readInt13 = parcel.readInt();
                    char c8 = (char) readInt13;
                    if (c8 == 2) {
                        i = b09.u(parcel, readInt13);
                    } else if (c8 == 3) {
                        str6 = b09.h(parcel, readInt13);
                    } else if (c8 == 4) {
                        arrayList10 = b09.l(parcel, readInt13, ge3.CREATOR);
                    } else if (c8 == 5) {
                        arrayList11 = b09.l(parcel, readInt13, d47.CREATOR);
                    } else if (c8 != 6) {
                        b09.y(parcel, readInt13);
                    } else {
                        d = b09.q(parcel, readInt13);
                    }
                }
                b09.m(parcel, z19);
                we3 we3Var = new we3();
                we3Var.a = i;
                we3Var.b = str6;
                we3Var.c = arrayList10;
                we3Var.d = arrayList11;
                we3Var.e = d;
                return we3Var;
            case 13:
                int z20 = b09.z(parcel);
                int i5 = 0;
                boolean z21 = false;
                boolean z22 = false;
                boolean z23 = false;
                boolean z24 = false;
                while (parcel.dataPosition() < z20) {
                    int readInt14 = parcel.readInt();
                    char c9 = (char) readInt14;
                    if (c9 == 1) {
                        i5 = b09.u(parcel, readInt14);
                    } else if (c9 == 2) {
                        z21 = b09.n(parcel, readInt14);
                    } else if (c9 == 3) {
                        z22 = b09.n(parcel, readInt14);
                    } else if (c9 == 4) {
                        z23 = b09.n(parcel, readInt14);
                    } else if (c9 != 5) {
                        b09.y(parcel, readInt14);
                    } else {
                        z24 = b09.n(parcel, readInt14);
                    }
                }
                b09.m(parcel, z20);
                return new fs7(i5, z21, z22, z23, z24);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                int z25 = b09.z(parcel);
                int i6 = 0;
                int i7 = 0;
                boolean z26 = false;
                String str27 = null;
                String str28 = null;
                we3 we3Var2 = null;
                ArrayList arrayList12 = null;
                while (parcel.dataPosition() < z25) {
                    int readInt15 = parcel.readInt();
                    switch ((char) readInt15) {
                        case 2:
                            str5 = b09.h(parcel, readInt15);
                            break;
                        case 3:
                            str27 = b09.h(parcel, readInt15);
                            break;
                        case 4:
                            i = b09.u(parcel, readInt15);
                            break;
                        case 5:
                            str28 = b09.h(parcel, readInt15);
                            break;
                        case 6:
                            we3Var2 = (we3) b09.g(parcel, readInt15, we3.CREATOR);
                            break;
                        case 7:
                            i6 = b09.u(parcel, readInt15);
                            break;
                        case '\b':
                            arrayList12 = b09.l(parcel, readInt15, ye3.CREATOR);
                            break;
                        case '\t':
                            i7 = b09.u(parcel, readInt15);
                            break;
                        case '\n':
                            j = b09.w(parcel, readInt15);
                            break;
                        case 11:
                            z26 = b09.n(parcel, readInt15);
                            break;
                        default:
                            b09.y(parcel, readInt15);
                            break;
                    }
                }
                b09.m(parcel, z25);
                xe3 xe3Var2 = new xe3();
                xe3Var2.a = str5;
                xe3Var2.b = str27;
                xe3Var2.c = i;
                xe3Var2.d = str28;
                xe3Var2.e = we3Var2;
                xe3Var2.f = i6;
                xe3Var2.h = arrayList12;
                xe3Var2.l = i7;
                xe3Var2.n = j;
                xe3Var2.p = z26;
                return xe3Var2;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                int z27 = b09.z(parcel);
                double d3 = 0.0d;
                double d4 = 0.0d;
                double d5 = 0.0d;
                int i8 = 0;
                boolean z28 = false;
                MediaInfo mediaInfo2 = null;
                long[] jArr2 = null;
                String str29 = null;
                while (parcel.dataPosition() < z27) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 2:
                            mediaInfo2 = (MediaInfo) b09.g(parcel, readInt16, MediaInfo.CREATOR);
                            break;
                        case 3:
                            i8 = b09.u(parcel, readInt16);
                            break;
                        case 4:
                            z28 = b09.n(parcel, readInt16);
                            break;
                        case 5:
                            d3 = b09.q(parcel, readInt16);
                            break;
                        case 6:
                            d4 = b09.q(parcel, readInt16);
                            break;
                        case 7:
                            d5 = b09.q(parcel, readInt16);
                            break;
                        case '\b':
                            jArr2 = b09.f(parcel, readInt16);
                            break;
                        case '\t':
                            str29 = b09.h(parcel, readInt16);
                            break;
                        default:
                            b09.y(parcel, readInt16);
                            break;
                    }
                }
                b09.m(parcel, z27);
                return new ye3(mediaInfo2, i8, z28, d3, d4, d5, jArr2, str29);
            case 16:
                int z29 = b09.z(parcel);
                double d6 = 0.0d;
                double d7 = 0.0d;
                long j9 = 0;
                long j10 = 0;
                long j11 = 0;
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                boolean z30 = false;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                boolean z31 = false;
                MediaInfo mediaInfo3 = null;
                long[] jArr3 = null;
                String str30 = null;
                ArrayList arrayList13 = null;
                q6 q6Var = null;
                cv6 cv6Var = null;
                ce3 ce3Var = null;
                xe3 xe3Var3 = null;
                while (parcel.dataPosition() < z29) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 2:
                            mediaInfo3 = (MediaInfo) b09.g(parcel, readInt17, MediaInfo.CREATOR);
                            break;
                        case 3:
                            j9 = b09.w(parcel, readInt17);
                            break;
                        case 4:
                            i9 = b09.u(parcel, readInt17);
                            break;
                        case 5:
                            d6 = b09.q(parcel, readInt17);
                            break;
                        case 6:
                            i10 = b09.u(parcel, readInt17);
                            break;
                        case 7:
                            i11 = b09.u(parcel, readInt17);
                            break;
                        case '\b':
                            j10 = b09.w(parcel, readInt17);
                            break;
                        case '\t':
                            j11 = b09.w(parcel, readInt17);
                            break;
                        case '\n':
                            d7 = b09.q(parcel, readInt17);
                            break;
                        case 11:
                            z30 = b09.n(parcel, readInt17);
                            break;
                        case '\f':
                            jArr3 = b09.f(parcel, readInt17);
                            break;
                        case '\r':
                            i12 = b09.u(parcel, readInt17);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            i13 = b09.u(parcel, readInt17);
                            break;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            str30 = b09.h(parcel, readInt17);
                            break;
                        case 16:
                            i14 = b09.u(parcel, readInt17);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                            arrayList13 = b09.l(parcel, readInt17, ye3.CREATOR);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                            z31 = b09.n(parcel, readInt17);
                            break;
                        case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                            q6Var = (q6) b09.g(parcel, readInt17, q6.CREATOR);
                            break;
                        case 20:
                            cv6Var = (cv6) b09.g(parcel, readInt17, cv6.CREATOR);
                            break;
                        case 21:
                            ce3Var = (ce3) b09.g(parcel, readInt17, ce3.CREATOR);
                            break;
                        case 22:
                            xe3Var3 = (xe3) b09.g(parcel, readInt17, xe3.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt17);
                            break;
                    }
                }
                b09.m(parcel, z29);
                return new jl3(mediaInfo3, j9, i9, d6, i10, i11, j10, j11, d7, z30, jArr3, i12, i13, str30, i14, arrayList13, z31, q6Var, cv6Var, ce3Var, xe3Var3);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                int z32 = b09.z(parcel);
                long j12 = 0;
                int i15 = 0;
                int i16 = 0;
                String str31 = null;
                String str32 = null;
                String str33 = null;
                String str34 = null;
                String str35 = null;
                ArrayList arrayList14 = null;
                while (parcel.dataPosition() < z32) {
                    int readInt18 = parcel.readInt();
                    switch ((char) readInt18) {
                        case 2:
                            j12 = b09.w(parcel, readInt18);
                            break;
                        case 3:
                            i15 = b09.u(parcel, readInt18);
                            break;
                        case 4:
                            str32 = b09.h(parcel, readInt18);
                            break;
                        case 5:
                            str33 = b09.h(parcel, readInt18);
                            break;
                        case 6:
                            str34 = b09.h(parcel, readInt18);
                            break;
                        case 7:
                            str35 = b09.h(parcel, readInt18);
                            break;
                        case '\b':
                            i16 = b09.u(parcel, readInt18);
                            break;
                        case '\t':
                            arrayList14 = b09.j(parcel, readInt18);
                            break;
                        case '\n':
                            str31 = b09.h(parcel, readInt18);
                            break;
                        default:
                            b09.y(parcel, readInt18);
                            break;
                    }
                }
                b09.m(parcel, z32);
                Pattern pattern2 = ua0.a;
                if (str31 != null) {
                    try {
                        jSONObject2 = new JSONObject(str31);
                    } catch (JSONException unused2) {
                    }
                    return new MediaTrack(j12, i15, str32, str33, str34, str35, i16, arrayList14, jSONObject2);
                }
                jSONObject2 = null;
                return new MediaTrack(j12, i15, str32, str33, str34, str35, i16, arrayList14, jSONObject2);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                int z33 = b09.z(parcel);
                long j13 = 0;
                long j14 = 0;
                boolean z34 = false;
                while (parcel.dataPosition() < z33) {
                    int readInt19 = parcel.readInt();
                    char c10 = (char) readInt19;
                    if (c10 == 1) {
                        z34 = b09.n(parcel, readInt19);
                    } else if (c10 == 2) {
                        j14 = b09.w(parcel, readInt19);
                    } else if (c10 != 3) {
                        b09.y(parcel, readInt19);
                    } else {
                        j13 = b09.w(parcel, readInt19);
                    }
                }
                b09.m(parcel, z33);
                return new gq7(j13, j14, z34);
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                int z35 = b09.z(parcel);
                while (parcel.dataPosition() < z35) {
                    int readInt20 = parcel.readInt();
                    if (((char) readInt20) != 1) {
                        b09.y(parcel, readInt20);
                    } else {
                        str4 = b09.h(parcel, readInt20);
                    }
                }
                b09.m(parcel, z35);
                qq1 qq1Var = new qq1();
                qq1Var.a = str4;
                return qq1Var;
            case 20:
                int z36 = b09.z(parcel);
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                boolean z37 = false;
                while (parcel.dataPosition() < z36) {
                    int readInt21 = parcel.readInt();
                    switch ((char) readInt21) {
                        case 2:
                            i = b09.u(parcel, readInt21);
                            break;
                        case 3:
                            i17 = b09.u(parcel, readInt21);
                            break;
                        case 4:
                            i18 = b09.u(parcel, readInt21);
                            break;
                        case 5:
                            i19 = b09.u(parcel, readInt21);
                            break;
                        case 6:
                            i20 = b09.u(parcel, readInt21);
                            break;
                        case 7:
                            i21 = b09.u(parcel, readInt21);
                            break;
                        case '\b':
                            z37 = b09.n(parcel, readInt21);
                            break;
                        case '\t':
                            str3 = b09.h(parcel, readInt21);
                            break;
                        default:
                            b09.y(parcel, readInt21);
                            break;
                    }
                }
                b09.m(parcel, z36);
                rt rtVar = new rt();
                rtVar.a = i;
                rtVar.b = i17;
                rtVar.c = i18;
                rtVar.d = i19;
                rtVar.e = i20;
                rtVar.f = i21;
                rtVar.h = z37;
                rtVar.l = str3;
                return rtVar;
            case 21:
                int z38 = b09.z(parcel);
                float f3 = Float.MAX_VALUE;
                float f4 = Float.MAX_VALUE;
                float f5 = Float.MAX_VALUE;
                float f6 = 0.0f;
                float f7 = 0.0f;
                float f8 = 0.0f;
                float f9 = 0.0f;
                float f10 = 0.0f;
                float f11 = 0.0f;
                float f12 = 0.0f;
                float f13 = -1.0f;
                int i22 = 0;
                int i23 = 0;
                LandmarkParcel[] landmarkParcelArr = null;
                le7[] le7VarArr = null;
                while (parcel.dataPosition() < z38) {
                    int readInt22 = parcel.readInt();
                    switch ((char) readInt22) {
                        case 1:
                            i22 = b09.u(parcel, readInt22);
                            break;
                        case 2:
                            i23 = b09.u(parcel, readInt22);
                            break;
                        case 3:
                            f6 = b09.r(parcel, readInt22);
                            break;
                        case 4:
                            f7 = b09.r(parcel, readInt22);
                            break;
                        case 5:
                            f8 = b09.r(parcel, readInt22);
                            break;
                        case 6:
                            f9 = b09.r(parcel, readInt22);
                            break;
                        case 7:
                            f3 = b09.r(parcel, readInt22);
                            break;
                        case '\b':
                            f4 = b09.r(parcel, readInt22);
                            break;
                        case '\t':
                            landmarkParcelArr = (LandmarkParcel[]) b09.k(parcel, readInt22, LandmarkParcel.CREATOR);
                            break;
                        case '\n':
                            f10 = b09.r(parcel, readInt22);
                            break;
                        case 11:
                            f11 = b09.r(parcel, readInt22);
                            break;
                        case '\f':
                            f12 = b09.r(parcel, readInt22);
                            break;
                        case '\r':
                            le7VarArr = (le7[]) b09.k(parcel, readInt22, le7.CREATOR);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            f5 = b09.r(parcel, readInt22);
                            break;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            f13 = b09.r(parcel, readInt22);
                            break;
                        default:
                            b09.y(parcel, readInt22);
                            break;
                    }
                }
                b09.m(parcel, z38);
                return new FaceParcel(i22, i23, f6, f7, f8, f9, f3, f4, f5, landmarkParcelArr, f10, f11, f12, le7VarArr, f13);
            case 22:
                int z39 = b09.z(parcel);
                String str36 = null;
                while (parcel.dataPosition() < z39) {
                    int readInt23 = parcel.readInt();
                    char c11 = (char) readInt23;
                    if (c11 == 2) {
                        str2 = b09.h(parcel, readInt23);
                    } else if (c11 != 3) {
                        b09.y(parcel, readInt23);
                    } else {
                        str36 = b09.h(parcel, readInt23);
                    }
                }
                b09.m(parcel, z39);
                dr2 dr2Var = new dr2();
                dr2Var.a = str2;
                dr2Var.b = str36;
                return dr2Var;
            case 23:
                int z40 = b09.z(parcel);
                int i24 = 0;
                int i25 = 0;
                boolean z41 = false;
                boolean z42 = false;
                boolean z43 = false;
                int i26 = 0;
                String str37 = null;
                String str38 = null;
                String str39 = null;
                String str40 = null;
                String str41 = null;
                ArrayList arrayList15 = null;
                while (parcel.dataPosition() < z40) {
                    int readInt24 = parcel.readInt();
                    switch ((char) readInt24) {
                        case 2:
                            str37 = b09.h(parcel, readInt24);
                            break;
                        case 3:
                            str38 = b09.h(parcel, readInt24);
                            break;
                        case 4:
                            i24 = b09.u(parcel, readInt24);
                            break;
                        case 5:
                            i25 = b09.u(parcel, readInt24);
                            break;
                        case 6:
                            z41 = b09.n(parcel, readInt24);
                            break;
                        case 7:
                            z42 = b09.n(parcel, readInt24);
                            break;
                        case '\b':
                            str39 = b09.h(parcel, readInt24);
                            break;
                        case '\t':
                            z43 = b09.n(parcel, readInt24);
                            break;
                        case '\n':
                            str40 = b09.h(parcel, readInt24);
                            break;
                        case 11:
                            str41 = b09.h(parcel, readInt24);
                            break;
                        case '\f':
                            i26 = b09.u(parcel, readInt24);
                            break;
                        case '\r':
                            arrayList15 = b09.j(parcel, readInt24);
                            break;
                        default:
                            b09.y(parcel, readInt24);
                            break;
                    }
                }
                b09.m(parcel, z40);
                return new ConnectionConfiguration(str37, str38, i24, i25, z41, z42, str39, z43, str40, str41, i26, arrayList15);
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                int z44 = b09.z(parcel);
                String str42 = null;
                String str43 = null;
                String str44 = null;
                String str45 = null;
                al7 al7Var = null;
                String str46 = null;
                Bundle bundle2 = null;
                while (parcel.dataPosition() < z44) {
                    int readInt25 = parcel.readInt();
                    switch ((char) readInt25) {
                        case 1:
                            str42 = b09.h(parcel, readInt25);
                            break;
                        case 2:
                            str43 = b09.h(parcel, readInt25);
                            break;
                        case 3:
                            str44 = b09.h(parcel, readInt25);
                            break;
                        case 4:
                            str45 = b09.h(parcel, readInt25);
                            break;
                        case 5:
                            al7Var = (al7) b09.g(parcel, readInt25, al7.CREATOR);
                            break;
                        case 6:
                            str46 = b09.h(parcel, readInt25);
                            break;
                        case 7:
                            bundle2 = b09.a(parcel, readInt25);
                            break;
                        default:
                            b09.y(parcel, readInt25);
                            break;
                    }
                }
                b09.m(parcel, z44);
                return new sq7(str42, str43, str44, str45, al7Var, str46, bundle2);
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                int z45 = b09.z(parcel);
                while (parcel.dataPosition() < z45) {
                    int readInt26 = parcel.readInt();
                    char c12 = (char) readInt26;
                    if (c12 == 1) {
                        i = b09.u(parcel, readInt26);
                    } else if (c12 != 2) {
                        b09.y(parcel, readInt26);
                    } else {
                        str = b09.h(parcel, readInt26);
                    }
                }
                b09.m(parcel, z45);
                return new Scope(i, str);
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                int z46 = b09.z(parcel);
                xt1 xt1Var = null;
                xm9 xm9Var = null;
                xs6 xs6Var = null;
                wr9 wr9Var = null;
                ef7 ef7Var = null;
                pf7 pf7Var = null;
                ip9 ip9Var = null;
                gg7 gg7Var = null;
                b92 b92Var = null;
                lh7 lh7Var = null;
                wj7 wj7Var = null;
                sg7 sg7Var = null;
                while (parcel.dataPosition() < z46) {
                    int readInt27 = parcel.readInt();
                    switch ((char) readInt27) {
                        case 2:
                            xt1Var = (xt1) b09.g(parcel, readInt27, xt1.CREATOR);
                            break;
                        case 3:
                            xm9Var = (xm9) b09.g(parcel, readInt27, xm9.CREATOR);
                            break;
                        case 4:
                            xs6Var = (xs6) b09.g(parcel, readInt27, xs6.CREATOR);
                            break;
                        case 5:
                            wr9Var = (wr9) b09.g(parcel, readInt27, wr9.CREATOR);
                            break;
                        case 6:
                            ef7Var = (ef7) b09.g(parcel, readInt27, ef7.CREATOR);
                            break;
                        case 7:
                            pf7Var = (pf7) b09.g(parcel, readInt27, pf7.CREATOR);
                            break;
                        case '\b':
                            ip9Var = (ip9) b09.g(parcel, readInt27, ip9.CREATOR);
                            break;
                        case '\t':
                            gg7Var = (gg7) b09.g(parcel, readInt27, gg7.CREATOR);
                            break;
                        case '\n':
                            b92Var = (b92) b09.g(parcel, readInt27, b92.CREATOR);
                            break;
                        case 11:
                            lh7Var = (lh7) b09.g(parcel, readInt27, lh7.CREATOR);
                            break;
                        case '\f':
                            wj7Var = (wj7) b09.g(parcel, readInt27, wj7.CREATOR);
                            break;
                        case '\r':
                            sg7Var = (sg7) b09.g(parcel, readInt27, sg7.CREATOR);
                            break;
                        default:
                            b09.y(parcel, readInt27);
                            break;
                    }
                }
                b09.m(parcel, z46);
                return new wp(xt1Var, xm9Var, xs6Var, wr9Var, ef7Var, pf7Var, ip9Var, gg7Var, b92Var, lh7Var, wj7Var, sg7Var);
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                int z47 = b09.z(parcel);
                String str47 = null;
                String str48 = null;
                ArrayList arrayList16 = null;
                String str49 = null;
                Uri uri = null;
                String str50 = null;
                String str51 = null;
                Boolean bool2 = null;
                Boolean bool3 = null;
                while (parcel.dataPosition() < z47) {
                    int readInt28 = parcel.readInt();
                    switch ((char) readInt28) {
                        case 2:
                            str47 = b09.h(parcel, readInt28);
                            break;
                        case 3:
                            str48 = b09.h(parcel, readInt28);
                            break;
                        case 4:
                            b09.l(parcel, readInt28, d47.CREATOR);
                            break;
                        case 5:
                            arrayList16 = b09.j(parcel, readInt28);
                            break;
                        case 6:
                            str49 = b09.h(parcel, readInt28);
                            break;
                        case 7:
                            uri = (Uri) b09.g(parcel, readInt28, Uri.CREATOR);
                            break;
                        case '\b':
                            str50 = b09.h(parcel, readInt28);
                            break;
                        case '\t':
                            str51 = b09.h(parcel, readInt28);
                            break;
                        case '\n':
                            bool2 = b09.o(parcel, readInt28);
                            break;
                        case 11:
                            bool3 = b09.o(parcel, readInt28);
                            break;
                        default:
                            b09.y(parcel, readInt28);
                            break;
                    }
                }
                b09.m(parcel, z47);
                return new gi(str47, str48, arrayList16, str49, uri, str50, str51, bool2, bool3);
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                int z48 = b09.z(parcel);
                int i27 = 0;
                IBinder iBinder = null;
                IBinder iBinder2 = null;
                PendingIntent pendingIntent = null;
                String str52 = null;
                String str53 = null;
                while (parcel.dataPosition() < z48) {
                    int readInt29 = parcel.readInt();
                    switch ((char) readInt29) {
                        case 1:
                            i27 = b09.u(parcel, readInt29);
                            break;
                        case 2:
                            iBinder = b09.t(parcel, readInt29);
                            break;
                        case 3:
                            iBinder2 = b09.t(parcel, readInt29);
                            break;
                        case 4:
                            pendingIntent = (PendingIntent) b09.g(parcel, readInt29, PendingIntent.CREATOR);
                            break;
                        case 5:
                            str52 = b09.h(parcel, readInt29);
                            break;
                        case 6:
                            str53 = b09.h(parcel, readInt29);
                            break;
                        default:
                            b09.y(parcel, readInt29);
                            break;
                    }
                }
                b09.m(parcel, z48);
                return new nx7(i27, iBinder, iBinder2, pendingIntent, str52, str53);
            default:
                int z49 = b09.z(parcel);
                long j15 = Long.MAX_VALUE;
                boolean z50 = false;
                boolean z51 = false;
                boolean z52 = false;
                boolean z53 = false;
                LocationRequest locationRequest = null;
                ArrayList arrayList17 = null;
                String str54 = null;
                String str55 = null;
                while (parcel.dataPosition() < z49) {
                    int readInt30 = parcel.readInt();
                    char c13 = (char) readInt30;
                    if (c13 == 1) {
                        locationRequest = (LocationRequest) b09.g(parcel, readInt30, LocationRequest.CREATOR);
                    } else if (c13 != 5) {
                        switch (c13) {
                            case '\b':
                                z50 = b09.n(parcel, readInt30);
                                break;
                            case '\t':
                                z51 = b09.n(parcel, readInt30);
                                break;
                            case '\n':
                                str54 = b09.h(parcel, readInt30);
                                break;
                            case 11:
                                z52 = b09.n(parcel, readInt30);
                                break;
                            case '\f':
                                z53 = b09.n(parcel, readInt30);
                                break;
                            case '\r':
                                str55 = b09.h(parcel, readInt30);
                                break;
                            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                                j15 = b09.w(parcel, readInt30);
                                break;
                            default:
                                b09.y(parcel, readInt30);
                                break;
                        }
                    } else {
                        arrayList17 = b09.l(parcel, readInt30, gu0.CREATOR);
                    }
                }
                b09.m(parcel, z49);
                return new ay7(locationRequest, arrayList17, z50, z51, str54, z52, z53, str55, j15);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new pp7[i];
            case 1:
                return new ce3[i];
            case 2:
                return new jt0[i];
            case 3:
                return new yd2[i];
            case 4:
                return new le7[i];
            case 5:
                return new CommonWalletObject[i];
            case 6:
                return new wx0[i];
            case 7:
                return new xp[i];
            case 8:
                return new q6[i];
            case 9:
                return new ee3[i];
            case 10:
                return new qr7[i];
            case 11:
                return new ge3[i];
            case 12:
                return new we3[i];
            case 13:
                return new fs7[i];
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return new xe3[i];
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return new ye3[i];
            case 16:
                return new jl3[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return new MediaTrack[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return new gq7[i];
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return new qq1[i];
            case 20:
                return new rt[i];
            case 21:
                return new FaceParcel[i];
            case 22:
                return new dr2[i];
            case 23:
                return new ConnectionConfiguration[i];
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return new sq7[i];
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return new Scope[i];
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return new wp[i];
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return new gi[i];
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return new nx7[i];
            default:
                return new ay7[i];
        }
    }
}
