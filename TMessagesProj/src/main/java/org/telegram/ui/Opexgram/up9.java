package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class up9 implements Parcelable.Creator {
    public final /* synthetic */ byte a;

    public /* synthetic */ up9(byte b) {
        this.a = b;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        long j = 0;
        char c = 4;
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        int i3 = 0;
        String str = null;
        PendingIntent pendingIntent = null;
        ArrayList arrayList = null;
        String str2 = null;
        String str3 = null;
        switch (this.a) {
            case 0:
                int z3 = b09.z(parcel);
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                int i8 = 0;
                float[] fArr = null;
                Bitmap bitmap = null;
                while (parcel.dataPosition() < z3) {
                    int readInt = parcel.readInt();
                    switch ((char) readInt) {
                        case 1:
                            int x = b09.x(parcel, readInt);
                            int dataPosition = parcel.dataPosition();
                            if (x == 0) {
                                fArr = null;
                                break;
                            } else {
                                float[] createFloatArray = parcel.createFloatArray();
                                parcel.setDataPosition(dataPosition + x);
                                fArr = createFloatArray;
                                break;
                            }
                        case 2:
                            bitmap = (Bitmap) b09.g(parcel, readInt, Bitmap.CREATOR);
                            break;
                        case 3:
                            i4 = b09.u(parcel, readInt);
                            break;
                        case 4:
                            i5 = b09.u(parcel, readInt);
                            break;
                        case 5:
                            i6 = b09.u(parcel, readInt);
                            break;
                        case 6:
                            i7 = b09.u(parcel, readInt);
                            break;
                        case 7:
                            i8 = b09.u(parcel, readInt);
                            break;
                        default:
                            b09.y(parcel, readInt);
                            break;
                    }
                }
                b09.m(parcel, z3);
                return new sp9(fArr, bitmap, i4, i5, i6, i7, i8);
            case 1:
                int z4 = b09.z(parcel);
                ArrayList arrayList2 = null;
                float[] fArr2 = null;
                Bitmap bitmap2 = null;
                ArrayList arrayList3 = null;
                while (parcel.dataPosition() < z4) {
                    int readInt2 = parcel.readInt();
                    char c2 = (char) readInt2;
                    if (c2 == 1) {
                        arrayList2 = b09.l(parcel, readInt2, sp9.CREATOR);
                    } else if (c2 == 2) {
                        int x2 = b09.x(parcel, readInt2);
                        int dataPosition2 = parcel.dataPosition();
                        if (x2 == 0) {
                            fArr2 = null;
                        } else {
                            float[] createFloatArray2 = parcel.createFloatArray();
                            parcel.setDataPosition(dataPosition2 + x2);
                            fArr2 = createFloatArray2;
                        }
                    } else if (c2 == 3) {
                        bitmap2 = (Bitmap) b09.g(parcel, readInt2, Bitmap.CREATOR);
                    } else if (c2 != c) {
                        b09.y(parcel, readInt2);
                    } else {
                        int x3 = b09.x(parcel, readInt2);
                        int dataPosition3 = parcel.dataPosition();
                        if (x3 == 0) {
                            arrayList3 = null;
                        } else {
                            ArrayList arrayList4 = new ArrayList();
                            int readInt3 = parcel.readInt();
                            for (int i9 = 0; i9 < readInt3; i9++) {
                                arrayList4.add(Float.valueOf(parcel.readFloat()));
                            }
                            parcel.setDataPosition(dataPosition3 + x3);
                            arrayList3 = arrayList4;
                        }
                    }
                    c = 4;
                }
                b09.m(parcel, z4);
                return new vp9(arrayList2, fArr2, bitmap2, arrayList3);
            case 2:
                int z5 = b09.z(parcel);
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                boolean z9 = false;
                boolean z10 = false;
                while (parcel.dataPosition() < z5) {
                    int readInt4 = parcel.readInt();
                    char c3 = (char) readInt4;
                    if (c3 == 1) {
                        z6 = b09.n(parcel, readInt4);
                    } else if (c3 == 2) {
                        z7 = b09.n(parcel, readInt4);
                    } else if (c3 == 3) {
                        z8 = b09.n(parcel, readInt4);
                    } else if (c3 == 4) {
                        z9 = b09.n(parcel, readInt4);
                    } else if (c3 != 5) {
                        b09.y(parcel, readInt4);
                    } else {
                        z10 = b09.n(parcel, readInt4);
                    }
                }
                b09.m(parcel, z5);
                return new xp9(z6, z7, z8, z9, z10);
            case 3:
                int z11 = b09.z(parcel);
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                while (parcel.dataPosition() < z11) {
                    int readInt5 = parcel.readInt();
                    char c4 = (char) readInt5;
                    if (c4 == 2) {
                        i = b09.u(parcel, readInt5);
                    } else if (c4 == 3) {
                        i10 = b09.u(parcel, readInt5);
                    } else if (c4 == 4) {
                        i11 = b09.u(parcel, readInt5);
                    } else if (c4 == 5) {
                        j = b09.w(parcel, readInt5);
                    } else if (c4 != 6) {
                        b09.y(parcel, readInt5);
                    } else {
                        i12 = b09.u(parcel, readInt5);
                    }
                }
                b09.m(parcel, z11);
                rm9 rm9Var = new rm9();
                rm9Var.a = i;
                rm9Var.b = i10;
                rm9Var.c = i11;
                rm9Var.d = j;
                rm9Var.e = i12;
                return rm9Var;
            case 4:
                int z12 = b09.z(parcel);
                long j2 = Long.MAX_VALUE;
                int i13 = 0;
                boolean z13 = false;
                String str4 = null;
                rw7 rw7Var = null;
                while (parcel.dataPosition() < z12) {
                    int readInt6 = parcel.readInt();
                    char c5 = (char) readInt6;
                    if (c5 == 1) {
                        j2 = b09.w(parcel, readInt6);
                    } else if (c5 == 2) {
                        i13 = b09.u(parcel, readInt6);
                    } else if (c5 == 3) {
                        z13 = b09.n(parcel, readInt6);
                    } else if (c5 == 4) {
                        str4 = b09.h(parcel, readInt6);
                    } else if (c5 != 5) {
                        b09.y(parcel, readInt6);
                    } else {
                        rw7Var = (rw7) b09.g(parcel, readInt6, rw7.CREATOR);
                    }
                }
                b09.m(parcel, z12);
                return new pr2(j2, i13, z13, str4, rw7Var);
            case 5:
                int z14 = b09.z(parcel);
                String str5 = null;
                CommonWalletObject commonWalletObject = null;
                while (parcel.dataPosition() < z14) {
                    int readInt7 = parcel.readInt();
                    char c6 = (char) readInt7;
                    if (c6 == 1) {
                        i3 = b09.u(parcel, readInt7);
                    } else if (c6 == 2) {
                        str = b09.h(parcel, readInt7);
                    } else if (c6 == 3) {
                        str5 = b09.h(parcel, readInt7);
                    } else if (c6 != 4) {
                        b09.y(parcel, readInt7);
                    } else {
                        commonWalletObject = (CommonWalletObject) b09.g(parcel, readInt7, CommonWalletObject.CREATOR);
                    }
                }
                b09.m(parcel, z14);
                return new u44(i3, str, str5, commonWalletObject);
            case 6:
                int z15 = b09.z(parcel);
                while (parcel.dataPosition() < z15) {
                    int readInt8 = parcel.readInt();
                    if (((char) readInt8) != 1) {
                        b09.y(parcel, readInt8);
                    } else {
                        b09.n(parcel, readInt8);
                    }
                }
                b09.m(parcel, z15);
                return new ip9();
            case 7:
                int z16 = b09.z(parcel);
                while (parcel.dataPosition() < z16) {
                    int readInt9 = parcel.readInt();
                    if (((char) readInt9) != 1) {
                        b09.y(parcel, readInt9);
                    } else {
                        z2 = b09.n(parcel, readInt9);
                    }
                }
                b09.m(parcel, z16);
                return new jp9(z2);
            case 8:
                int z17 = b09.z(parcel);
                int i14 = 1000;
                long j3 = 0;
                int i15 = 1;
                int i16 = 1;
                mf7[] mf7VarArr = null;
                while (parcel.dataPosition() < z17) {
                    int readInt10 = parcel.readInt();
                    switch ((char) readInt10) {
                        case 1:
                            i15 = b09.u(parcel, readInt10);
                            break;
                        case 2:
                            i16 = b09.u(parcel, readInt10);
                            break;
                        case 3:
                            j3 = b09.w(parcel, readInt10);
                            break;
                        case 4:
                            i14 = b09.u(parcel, readInt10);
                            break;
                        case 5:
                            mf7VarArr = (mf7[]) b09.k(parcel, readInt10, mf7.CREATOR);
                            break;
                        case 6:
                            b09.n(parcel, readInt10);
                            break;
                        default:
                            b09.y(parcel, readInt10);
                            break;
                    }
                }
                b09.m(parcel, z17);
                return createLocationAvailability(i14, i15, i16, j3, mf7VarArr);
            case 9:
                try {
                    return wp1.a(parcel.readInt());
                } catch (vp1 e) {
                    throw new IllegalArgumentException(e);
                }
            case 10:
                int z18 = b09.z(parcel);
                long j4 = Long.MAX_VALUE;
                long j5 = Long.MAX_VALUE;
                WorkSource workSource = new WorkSource();
                long j6 = 0;
                int i17 = 102;
                long j7 = 3600000;
                int i18 = Integer.MAX_VALUE;
                boolean z19 = false;
                int i19 = 0;
                int i20 = 0;
                boolean z20 = false;
                String str6 = null;
                rw7 rw7Var2 = null;
                long j8 = 600000;
                float f = 0.0f;
                long j9 = -1;
                while (parcel.dataPosition() < z18) {
                    int readInt11 = parcel.readInt();
                    switch ((char) readInt11) {
                        case 1:
                            i17 = b09.u(parcel, readInt11);
                            break;
                        case 2:
                            j7 = b09.w(parcel, readInt11);
                            break;
                        case 3:
                            j8 = b09.w(parcel, readInt11);
                            break;
                        case 4:
                        default:
                            b09.y(parcel, readInt11);
                            break;
                        case 5:
                            j4 = b09.w(parcel, readInt11);
                            break;
                        case 6:
                            i18 = b09.u(parcel, readInt11);
                            break;
                        case 7:
                            f = b09.r(parcel, readInt11);
                            break;
                        case '\b':
                            j6 = b09.w(parcel, readInt11);
                            break;
                        case '\t':
                            z19 = b09.n(parcel, readInt11);
                            break;
                        case '\n':
                            j5 = b09.w(parcel, readInt11);
                            break;
                        case 11:
                            j9 = b09.w(parcel, readInt11);
                            break;
                        case '\f':
                            i19 = b09.u(parcel, readInt11);
                            break;
                        case '\r':
                            i20 = b09.u(parcel, readInt11);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                            str6 = b09.h(parcel, readInt11);
                            break;
                        case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                            z20 = b09.n(parcel, readInt11);
                            break;
                        case 16:
                            workSource = (WorkSource) b09.g(parcel, readInt11, WorkSource.CREATOR);
                            break;
                        case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                            rw7Var2 = (rw7) b09.g(parcel, readInt11, rw7.CREATOR);
                            break;
                    }
                }
                b09.m(parcel, z18);
                return new LocationRequest(i17, j7, j8, j6, j4, j5, i18, f, z19, j9, i19, i20, str6, z20, workSource, rw7Var2);
            case 11:
                int z21 = b09.z(parcel);
                String str7 = null;
                while (parcel.dataPosition() < z21) {
                    int readInt12 = parcel.readInt();
                    char c7 = (char) readInt12;
                    if (c7 == 2) {
                        str3 = b09.h(parcel, readInt12);
                    } else if (c7 == 3) {
                        i2 = b09.u(parcel, readInt12);
                    } else if (c7 != 4) {
                        b09.y(parcel, readInt12);
                    } else {
                        str7 = b09.h(parcel, readInt12);
                    }
                }
                b09.m(parcel, z21);
                return new t14(str3, i2, str7);
            case 12:
                int z22 = b09.z(parcel);
                int i21 = 0;
                String str8 = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String str13 = null;
                while (parcel.dataPosition() < z22) {
                    int readInt13 = parcel.readInt();
                    switch ((char) readInt13) {
                        case 1:
                            str8 = b09.h(parcel, readInt13);
                            break;
                        case 2:
                            str9 = b09.h(parcel, readInt13);
                            break;
                        case 3:
                            str10 = b09.h(parcel, readInt13);
                            break;
                        case 4:
                            str11 = b09.h(parcel, readInt13);
                            break;
                        case 5:
                            str12 = b09.h(parcel, readInt13);
                            break;
                        case 6:
                            i21 = b09.u(parcel, readInt13);
                            break;
                        case 7:
                            str13 = b09.h(parcel, readInt13);
                            break;
                        default:
                            b09.y(parcel, readInt13);
                            break;
                    }
                }
                b09.m(parcel, z22);
                return new ua5(str8, str9, str10, str11, str12, i21, str13);
            case 13:
                int z23 = b09.z(parcel);
                while (parcel.dataPosition() < z23) {
                    int readInt14 = parcel.readInt();
                    if (((char) readInt14) != 2) {
                        b09.y(parcel, readInt14);
                    } else {
                        str2 = b09.h(parcel, readInt14);
                    }
                }
                b09.m(parcel, z23);
                return new xt1(str2);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                int z24 = b09.z(parcel);
                List list = Collections.emptyList();
                while (parcel.dataPosition() < z24) {
                    int readInt15 = parcel.readInt();
                    if (((char) readInt15) != 1) {
                        b09.y(parcel, readInt15);
                    } else {
                        list = b09.l(parcel, readInt15, Location.CREATOR);
                    }
                }
                b09.m(parcel, z24);
                return LocationResult.create(list);
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                int z25 = b09.z(parcel);
                int i22 = 0;
                boolean z26 = false;
                boolean z27 = false;
                String str14 = null;
                String str15 = null;
                byte[] bArr = null;
                while (parcel.dataPosition() < z25) {
                    int readInt16 = parcel.readInt();
                    switch ((char) readInt16) {
                        case 1:
                            i22 = b09.u(parcel, readInt16);
                            break;
                        case 2:
                            z26 = b09.n(parcel, readInt16);
                            break;
                        case 3:
                            str14 = b09.h(parcel, readInt16);
                            break;
                        case 4:
                            str15 = b09.h(parcel, readInt16);
                            break;
                        case 5:
                            bArr = b09.b(parcel, readInt16);
                            break;
                        case 6:
                            z27 = b09.n(parcel, readInt16);
                            break;
                        default:
                            b09.y(parcel, readInt16);
                            break;
                    }
                }
                b09.m(parcel, z25);
                return new al7(i22, z26, str14, str15, bArr, z27);
            case 16:
                int z28 = b09.z(parcel);
                int i23 = -1;
                long j10 = 0;
                int i24 = 0;
                boolean z29 = false;
                int i25 = 0;
                pr8 pr8Var = null;
                String str16 = null;
                pf8 pf8Var = null;
                String str17 = null;
                while (parcel.dataPosition() < z28) {
                    int readInt17 = parcel.readInt();
                    switch ((char) readInt17) {
                        case 1:
                            pr8Var = (pr8) b09.g(parcel, readInt17, pr8.CREATOR);
                            break;
                        case 2:
                            j10 = b09.w(parcel, readInt17);
                            break;
                        case 3:
                            i24 = b09.u(parcel, readInt17);
                            break;
                        case 4:
                            str16 = b09.h(parcel, readInt17);
                            break;
                        case 5:
                            pf8Var = (pf8) b09.g(parcel, readInt17, pf8.CREATOR);
                            break;
                        case 6:
                            z29 = b09.n(parcel, readInt17);
                            break;
                        case 7:
                            i23 = b09.u(parcel, readInt17);
                            break;
                        case '\b':
                            i25 = b09.u(parcel, readInt17);
                            break;
                        case '\t':
                            str17 = b09.h(parcel, readInt17);
                            break;
                        default:
                            b09.y(parcel, readInt17);
                            break;
                    }
                }
                b09.m(parcel, z28);
                return new nr9(pr8Var, j10, i24, str16, pf8Var, z29, i23, i25, str17);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                int z30 = b09.z(parcel);
                boolean z31 = false;
                while (parcel.dataPosition() < z30) {
                    int readInt18 = parcel.readInt();
                    char c8 = (char) readInt18;
                    if (c8 == 1) {
                        arrayList = b09.l(parcel, readInt18, LocationRequest.CREATOR);
                    } else if (c8 == 2) {
                        z = b09.n(parcel, readInt18);
                    } else if (c8 != 3) {
                        b09.y(parcel, readInt18);
                    } else {
                        z31 = b09.n(parcel, readInt18);
                    }
                }
                b09.m(parcel, z30);
                return new f03(arrayList, z, z31);
            default:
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
                ct4 ct4Var = new ct4();
                ct4Var.a = pendingIntent;
                return ct4Var;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new sp9[i];
            case 1:
                return new vp9[i];
            case 2:
                return new xp9[i];
            case 3:
                return new rm9[i];
            case 4:
                return new pr2[i];
            case 5:
                return new u44[i];
            case 6:
                return new ip9[i];
            case 7:
                return new jp9[i];
            case 8:
                return new LocationAvailability[i];
            case 9:
                return new wp1[i];
            case 10:
                return new LocationRequest[i];
            case 11:
                return new t14[i];
            case 12:
                return new ua5[i];
            case 13:
                return new xt1[i];
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return new LocationResult[i];
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return new al7[i];
            case 16:
                return new nr9[i];
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return new f03[i];
            default:
                return new ct4[i];
        }
    }

    private static LocationAvailability createLocationAvailability(int i, int i2, int i3, long j, mf7[] mf7VarArr) {
        try {
            Class<?> zzacClass = Class.forName("com.google.android.gms.location.zzac");
            java.lang.reflect.Constructor<?> zzacCtor = zzacClass.getDeclaredConstructor(int.class, int.class, long.class, long.class);
            zzacCtor.setAccessible(true);
            Object zzacArr = java.lang.reflect.Array.newInstance(zzacClass, mf7VarArr == null ? 0 : mf7VarArr.length);
            if (mf7VarArr != null) {
                for (int k = 0; k < mf7VarArr.length; k++) {
                    mf7 m = mf7VarArr[k];
                    java.lang.reflect.Array.set(zzacArr, k, zzacCtor.newInstance(m.a, m.b, m.c, m.d));
                }
            }
            java.lang.reflect.Constructor<LocationAvailability> ctor = LocationAvailability.class.getDeclaredConstructor(int.class, int.class, int.class, long.class, zzacArr.getClass(), boolean.class);
            ctor.setAccessible(true);
            return ctor.newInstance(i, i2, i3, j, zzacArr, false);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
