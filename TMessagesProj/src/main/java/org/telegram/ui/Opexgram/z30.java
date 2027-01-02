package org.telegram.ui.Opexgram;
import android.util.Pair;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Objects;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;

public abstract class z30 {
    public static final byte[] a;

    static {
        String str = et6.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(sr4 sr4Var) {
        int i = sr4Var.b;
        sr4Var.O(4);
        if (sr4Var.m() != 1751411826) {
            i += 4;
        }
        sr4Var.N(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:312:0x057d, code lost:

        if (r11 != 2) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:553:0x016c, code lost:

        if (r11 == (-1)) goto L92;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:239:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x07ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x064e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(sr4 sr4Var, int i, int i2, int i3, int i4, String str, boolean z, bl1 bl1Var, v30 v30Var, int i5) {
        try {
        int i6;
        int i7;
        int i8;
        int i9;
        int m;
        int i10;
        int i11;
        int i12;
        bl1 bl1Var2;
        String str2;
        String str3;
        int i13;
        int i14;
        int i15 = 0;
        int i16 = 0;
        String str4;
        int i17;
        t30 t30Var;
        String str5;
        List list;
        int A;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24 = 0;
        int i25;
        int i26;
        boolean e = false;
        int f = 0;
        int f2 = 0;
        int i27 = 0;
        int i28 = 0;
        boolean z2 = false;
        int i29;
        boolean e2;
        int i30;
        String str6;
        int i31 = i;
        int i32 = i3;
        sr4Var.N(i2 + 16);
        if (z) {
            i6 = sr4Var.H();
            sr4Var.O(6);
        } else {
            sr4Var.O(8);
            i6 = 0;
        }
        if (i6 == 0 || i6 == 1) {
            i7 = 4;
            i8 = 2;
            i9 = 0;
            int H = sr4Var.H();
            sr4Var.O(6);
            int B = sr4Var.B();
            sr4Var.N(sr4Var.b - 4);
            m = sr4Var.m();
            if (i6 == 1) {
                sr4Var.O(16);
            }
            i10 = H;
            i11 = B;
            i12 = -1;
        } else {
            if (i6 != 2) {
                return;
            }
            sr4Var.O(16);
            i9 = 0;
            i11 = (int) Math.round(Double.longBitsToDouble(sr4Var.u()));
            i10 = sr4Var.E();
            sr4Var.O(4);
            i8 = 2;
            int E = sr4Var.E();
            int E2 = sr4Var.E();
            boolean z3 = (E2 & 1) != 0;
            boolean z4 = (E2 & 2) != 0;
            if (z3) {
                i7 = 4;
                i12 = et6.C(E, z4 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
            } else {
                i7 = 4;
                i12 = et6.F(E, z4 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
            }
            if (i12 == 0) {
                i12 = -1;
            }
            sr4Var.O(8);
            m = 0;
        }
        if (i31 == 1767992678) {
            i11 = -1;
            i10 = -1;
        } else {
            if (i31 != 1935764850) {
                i11 = i31 == 1935767394 ? t90.AUDIO_CONTENT_SAMPLING_RATE : 8000;
            }
            i10 = 1;
        }
        int i33 = sr4Var.b;
        if (i31 == 1701733217) {
            Pair h = h(sr4Var, i2, i32);
            if (h != null) {
                i31 = ((Integer) h.first).intValue();
                bl1Var2 = bl1Var == null ? null : bl1Var.a(((zl6) h.second).b);
                ((zl6[]) v30Var.c)[i5] = (zl6) h.second;
            } else {
                bl1Var2 = bl1Var;
            }
            sr4Var.N(i33);
        } else {
            bl1Var2 = bl1Var;
        }
        String str7 = "audio/mhm1";
        if (i31 == 1633889587) {
            str2 = "audio/ac3";
        } else if (i31 == 1700998451) {
            str2 = "audio/eac3";
        } else if (i31 == 1633889588) {
            str2 = "audio/ac4";
        } else if (i31 == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (i31 == 1685353320 || i31 == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (i31 == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (i31 == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (i31 == 1935764850) {
            str2 = "audio/3gpp";
        } else if (i31 == 1935767394) {
            str2 = "audio/amr-wb";
        } else {
            if (i31 != 1936684916) {
                if (i31 == 1953984371) {
                    i12 = 268435456;
                } else if (i31 != 1819304813) {
                    str2 = (i31 == 778924082 || i31 == 778924083) ? "audio/mpeg" : i31 == 1835557169 ? "audio/mha1" : i31 == 1835560241 ? "audio/mhm1" : i31 == 1634492771 ? "audio/alac" : i31 == 1634492791 ? "audio/g711-alaw" : i31 == 1970037111 ? "audio/g711-mlaw" : i31 == 1332770163 ? "audio/opus" : i31 == 1716281667 ? "audio/flac" : i31 == 1835823201 ? "audio/true-hd" : i31 == 1767992678 ? "audio/iamf" : null;
                }
                str2 = "audio/raw";
            }
            i12 = i8;
            str2 = "audio/raw";
        }
        t30 t30Var2 = null;
        String str8 = null;
        List list2 = null;
        r30 r30Var = null;
        while (i33 - i2 < i32) {
            sr4Var.N(i33);
            int m2 = sr4Var.m();
            int i34 = i12;
            gn8.a("childAtomSize must be positive", m2 > 0);
            int m3 = sr4Var.m();
            String str9 = str8;
            if (m3 == 1835557187) {
                sr4Var.N(i33 + 8);
                sr4Var.O(1);
                int A2 = sr4Var.A();
                sr4Var.O(1);
                if (Objects.equals(str2, str7)) {
                    Object[] objArr = new Object[1];
                    objArr[i9] = Integer.valueOf(A2);
                    str8 = String.format("mhm1.%02X", objArr);
                } else {
                    Object[] objArr2 = new Object[1];
                    objArr2[i9] = Integer.valueOf(A2);
                    str8 = String.format("mha1.%02X", objArr2);
                }
                int H2 = sr4Var.H();
                byte[] bArr = new byte[H2];
                str3 = str2;
                int i35 = i9;
                sr4Var.k(i35, H2, bArr);
                list2 = list2 == null ? sj2.u(bArr) : sj2.v(bArr, (byte[]) list2.get(i35));
            } else {
                str3 = str2;
                if (m3 == 1835557200) {
                    sr4Var.N(i33 + 8);
                    int A3 = sr4Var.A();
                    if (A3 > 0) {
                        byte[] bArr2 = new byte[A3];
                        sr4Var.k(0, A3, bArr2);
                        list2 = list2 == null ? sj2.u(bArr2) : sj2.v((byte[]) list2.get(0), bArr2);
                    }
                    str8 = str9;
                } else {
                    if (m3 == 1702061171) {
                        i13 = m2;
                        i14 = i33;
                        i15 = i14;
                    } else if (z && m3 == 2002876005) {
                        i15 = sr4Var.b;
                        gn8.a(null, i15 >= i33);
                        while (true) {
                            if (i15 - i33 < m2) {
                                sr4Var.N(i15);
                                int m4 = sr4Var.m();
                                gn8.a("childAtomSize must be positive", m4 > 0);
                                i13 = m2;
                                if (sr4Var.m() != 1702061171) {
                                    i15 += m4;
                                    m2 = i13;
                                } else {
                                    break;
                                }
                            } else {
                                i13 = m2;
                                i15 = -1;
                                break;
                            }
                        }
                        i14 = i33;
                    } else {
                        i13 = m2;
                        if (m3 == 1651798644) {
                            sr4Var.N(i33 + 8);
                            sr4Var.O(i7);
                            t30Var = t30Var2;
                            str8 = str9;
                            str4 = str7;
                            r30Var = new r30(sr4Var.C(), sr4Var.C());
                            i14 = i33;
                            i12 = i34;
                            i17 = 0;
                            i16 = i31;
                        } else {
                            String str10 = str7;
                            int[] iArr = p30.d;
                            int[] iArr2 = p30.b;
                            if (m3 == 1684103987) {
                                sr4Var.N(i33 + 8);
                                String num = Integer.toString(i4);
                                cb0 cb0Var = new cb0();
                                cb0Var.k(sr4Var);
                                int i36 = iArr2[cb0Var.f(i8)];
                                cb0Var.n(8);
                                int i37 = iArr[cb0Var.f(3)];
                                if (cb0Var.f(1) != 0) {
                                    i37++;
                                }
                                int i38 = p30.e[cb0Var.f(5)] * 1000;
                                cb0Var.c();
                                sr4Var.N(cb0Var.d());
                                s02 s02Var = new s02();
                                s02Var.a = num;
                                s02Var.s = ev3.n("audio/ac3");
                                s02Var.M = i37;
                                s02Var.O = i36;
                                s02Var.w = bl1Var2;
                                s02Var.d = str;
                                s02Var.i = i38;
                                s02Var.j = i38;
                                v30Var.d = new t02(s02Var);
                                str4 = str10;
                                i14 = i33;
                                list = list2;
                                i16 = i31;
                            } else if (m3 == 1684366131) {
                                sr4Var.N(i33 + 8);
                                String num2 = Integer.toString(i4);
                                cb0 cb0Var2 = new cb0();
                                cb0Var2.k(sr4Var);
                                int f3 = cb0Var2.f(13) * 1000;
                                str4 = str10;
                                cb0Var2.n(3);
                                int i39 = iArr2[cb0Var2.f(2)];
                                cb0Var2.n(10);
                                int i40 = iArr[cb0Var2.f(3)];
                                if (cb0Var2.f(1) != 0) {
                                    i40++;
                                }
                                cb0Var2.n(3);
                                int f4 = cb0Var2.f(4);
                                cb0Var2.n(1);
                                if (f4 > 0) {
                                    int i41 = i40;
                                    cb0Var2.n(6);
                                    i40 = cb0Var2.f(1) != 0 ? i41 + 2 : i41;
                                    cb0Var2.n(1);
                                }
                                i14 = i33;
                                if (cb0Var2.b() > 7) {
                                    cb0Var2.n(7);
                                    if (cb0Var2.f(1) != 0) {
                                        str6 = "audio/eac3-joc";
                                        cb0Var2.c();
                                        sr4Var.N(cb0Var2.d());
                                        s02 s02Var2 = new s02();
                                        s02Var2.a = num2;
                                        s02Var2.s = ev3.n(str6);
                                        s02Var2.M = i40;
                                        s02Var2.O = i39;
                                        s02Var2.w = bl1Var2;
                                        s02Var2.d = str;
                                        s02Var2.j = f3;
                                        v30Var.d = new t02(s02Var2);
                                        i16 = i31;
                                        list = list2;
                                    }
                                }
                                str6 = "audio/eac3";
                                cb0Var2.c();
                                sr4Var.N(cb0Var2.d());
                                s02 s02Var22 = new s02();
                                s02Var22.a = num2;
                                s02Var22.s = ev3.n(str6);
                                s02Var22.M = i40;
                                s02Var22.O = i39;
                                s02Var22.w = bl1Var2;
                                s02Var22.d = str;
                                s02Var22.j = f3;
                                v30Var.d = new t02(s02Var22);
                                i16 = i31;
                                list = list2;
                            } else {
                                str4 = str10;
                                i14 = i33;
                                if (m3 == 1684103988) {
                                    sr4Var.N(i14 + 8);
                                    String num3 = Integer.toString(i4);
                                    cb0 cb0Var3 = new cb0();
                                    cb0Var3.k(sr4Var);
                                    int b = cb0Var3.b();
                                    int f5 = cb0Var3.f(3);
                                    if (f5 > 1) {
                                        throw wr4.d("Unsupported AC-4 DSI version: " + f5);
                                    }
                                    int f6 = cb0Var3.f(7);
                                    int i42 = cb0Var3.e() ? 48000 : 44100;
                                    cb0Var3.n(4);
                                    int f7 = cb0Var3.f(9);
                                    if (f6 > 1) {
                                        if (f5 == 0) {
                                            throw wr4.d("Invalid AC-4 DSI version: " + f5);
                                        }
                                        if (cb0Var3.e()) {
                                            cb0Var3.n(16);
                                            if (cb0Var3.e()) {
                                                cb0Var3.n(ConnectionsManager.RequestFlagNeedQuickAck);
                                            }
                                        }
                                    }
                                    if (f5 == 1) {
                                        i19 = f6;
                                        if (cb0Var3.b() < 66) {
                                            throw wr4.d("Invalid AC-4 DSI bitrate.");
                                        }
                                        cb0Var3.n(66);
                                        cb0Var3.c();
                                    } else {
                                        i19 = f6;
                                    }
                                    e3 e3Var = new e3();
                                    e3Var.a = true;
                                    e3Var.b = -1;
                                    e3Var.c = -1;
                                    e3Var.d = true;
                                    list = list2;
                                    e3Var.e = 2;
                                    e3Var.f = 1;
                                    e3Var.g = 0;
                                    int i43 = 0;
                                    while (i43 < f7) {
                                        if (f5 == 0) {
                                            i21 = i11;
                                            e = cb0Var3.e();
                                            f = cb0Var3.f(5);
                                            f2 = cb0Var3.f(5);
                                            i27 = 0;
                                            i28 = 0;
                                            z2 = false;
                                        } else {
                                            int i44 = f7;
                                            int f8 = cb0Var3.f(8);
                                            i21 = i11;
                                            int f9 = cb0Var3.f(8);
                                            if (f9 == 255) {
                                                f9 = cb0Var3.f(16) + f9;
                                            }
                                            if (f8 > 2) {
                                                cb0Var3.n(f9 << 3);
                                                i43++;
                                                f7 = i44;
                                                i11 = i21;
                                            } else {
                                                int b2 = (b - cb0Var3.b()) / 8;
                                                int i45 = f9;
                                                int f10 = cb0Var3.f(5);
                                                z2 = f10 == 31;
                                                f = f10;
                                                i28 = b2;
                                                i27 = i45;
                                                f2 = f8;
                                                e = false;
                                            }
                                        }
                                        e3Var.f = f2;
                                        i22 = i10;
                                        if (e || z2 || f != 6) {
                                            i20 = i31;
                                            e3Var.g = cb0Var3.f(3);
                                            if (cb0Var3.e()) {
                                                cb0Var3.n(5);
                                            }
                                            cb0Var3.n(2);
                                            int i46 = 1;
                                            if (f5 == 1 && (f2 == 1 || f2 == 2)) {
                                                cb0Var3.n(2);
                                            }
                                            cb0Var3.n(5);
                                            cb0Var3.n(10);
                                            if (f5 == 1) {
                                                if (f2 > 0) {
                                                    e3Var.a = cb0Var3.e();
                                                }
                                                if (e3Var.a) {
                                                    if (f2 != 1) {
                                                        i30 = 2;
                                                    }
                                                    int f11 = cb0Var3.f(5);
                                                    if (f11 >= 0 && f11 <= 15) {
                                                        e3Var.b = f11;
                                                    }
                                                    if (f11 < 11 || f11 > 14) {
                                                        i30 = 2;
                                                    } else {
                                                        e3Var.d = cb0Var3.e();
                                                        i30 = 2;
                                                        e3Var.e = cb0Var3.f(2);
                                                    }
                                                    cb0Var3.n(24);
                                                    i46 = 1;
                                                } else {
                                                    i30 = 2;
                                                }
                                                if (f2 == i46 || f2 == i30) {
                                                    if (cb0Var3.e() && cb0Var3.e()) {
                                                        cb0Var3.n(i30);
                                                    }
                                                    if (cb0Var3.e()) {
                                                        cb0Var3.m();
                                                        int i47 = 8;
                                                        int f12 = cb0Var3.f(8);
                                                        i29 = f2;
                                                        int i48 = 0;
                                                        while (i48 < f12) {
                                                            cb0Var3.n(i47);
                                                            i48++;
                                                            i47 = 8;
                                                        }
                                                        if (e && !z2) {
                                                            cb0Var3.m();
                                                            if (f == 0 || f == 1 || f == 2) {
                                                                int i49 = 0;
                                                                if (i29 == 0) {
                                                                    while (i49 < 2) {
                                                                        b50.d(cb0Var3, e3Var);
                                                                        i49++;
                                                                    }
                                                                } else {
                                                                    for (int i50 = 2; i49 < i50; i50 = 2) {
                                                                        b50.e(cb0Var3, e3Var);
                                                                        i49++;
                                                                    }
                                                                }
                                                            } else if (f == 3 || f == 4) {
                                                                int i51 = 0;
                                                                if (i29 == 0) {
                                                                    while (i51 < 3) {
                                                                        b50.d(cb0Var3, e3Var);
                                                                        i51++;
                                                                    }
                                                                } else {
                                                                    for (int i52 = 3; i51 < i52; i52 = 3) {
                                                                        b50.e(cb0Var3, e3Var);
                                                                        i51++;
                                                                    }
                                                                }
                                                            } else if (f != 5) {
                                                                int f13 = cb0Var3.f(7);
                                                                for (int i53 = 0; i53 < f13; i53++) {
                                                                    cb0Var3.n(8);
                                                                }
                                                            } else if (i29 == 0) {
                                                                b50.d(cb0Var3, e3Var);
                                                            } else {
                                                                int f14 = cb0Var3.f(3);
                                                                for (int i54 = 0; i54 < f14 + 2; i54++) {
                                                                    b50.e(cb0Var3, e3Var);
                                                                }
                                                            }
                                                        } else if (i29 != 0) {
                                                            b50.d(cb0Var3, e3Var);
                                                        } else {
                                                            b50.e(cb0Var3, e3Var);
                                                        }
                                                        cb0Var3.m();
                                                        e2 = cb0Var3.e();
                                                    }
                                                }
                                            }
                                            i29 = f2;
                                            if (e) {
                                            }
                                            if (i29 != 0) {
                                            }
                                            cb0Var3.m();
                                            e2 = cb0Var3.e();
                                        } else {
                                            i20 = i31;
                                            i29 = f2;
                                            e2 = true;
                                        }
                                        if (e2) {
                                            int f15 = cb0Var3.f(7);
                                            for (int i55 = 0; i55 < f15; i55++) {
                                                cb0Var3.n(15);
                                            }
                                        }
                                        if (i29 > 0) {
                                            if (cb0Var3.e()) {
                                                if (cb0Var3.b() < 66) {
                                                    throw wr4.d("Can't parse bitrate DSI.");
                                                }
                                                cb0Var3.n(66);
                                            }
                                            if (cb0Var3.e()) {
                                                cb0Var3.c();
                                                cb0Var3.o(cb0Var3.f(16));
                                                int f16 = cb0Var3.f(5);
                                                for (int i56 = 0; i56 < f16; i56++) {
                                                    cb0Var3.n(3);
                                                    cb0Var3.n(8);
                                                }
                                            }
                                        }
                                        i23 = 8;
                                        cb0Var3.c();
                                        if (f5 == 1) {
                                            int b3 = ((b - cb0Var3.b()) / 8) - i28;
                                            if (i27 < b3) {
                                                throw wr4.d("pres_bytes is smaller than presentation bytes read.");
                                            }
                                            cb0Var3.o(i27 - b3);
                                        }
                                        if (e3Var.a && e3Var.b == -1) {
                                            throw wr4.d("Can't determine channel mode of presentation " + i43);
                                        }
                                        if (e3Var.a) {
                                            int i57 = e3Var.c;
                                            int i58 = e3Var.g;
                                            if (i57 > 0) {
                                                i24 = i57 + 1;
                                                if (i58 == 4 && i24 == 17) {
                                                    i24 = 21;
                                                }
                                            } else {
                                                if (i58 != 0) {
                                                    if (i58 == 1) {
                                                        i24 = 6;
                                                    } else if (i58 == 2) {
                                                        i24 = i23;
                                                    } else if (i58 == 3) {
                                                        i24 = 10;
                                                    } else if (i58 != 4) {
                                                        ak7.f("Ac4Util", "AC-4 level " + e3Var.g + " has not been defined.");
                                                    } else {
                                                        i24 = 12;
                                                    }
                                                }
                                                i24 = 2;
                                            }
                                        } else {
                                            int i59 = e3Var.b;
                                            boolean z5 = e3Var.d;
                                            int i60 = e3Var.e;
                                            switch (i59) {
                                                case 0:
                                                    i25 = 11;
                                                    i26 = 1;
                                                    break;
                                                case 1:
                                                    i25 = 11;
                                                    i26 = 2;
                                                    break;
                                                case 2:
                                                    i25 = 11;
                                                    i26 = 3;
                                                    break;
                                                case 3:
                                                    i25 = 11;
                                                    i26 = 5;
                                                    break;
                                                case 4:
                                                    i25 = 11;
                                                    i26 = 6;
                                                    break;
                                                case 5:
                                                case 7:
                                                case 9:
                                                    i25 = 11;
                                                    i26 = 7;
                                                    break;
                                                case 6:
                                                case 8:
                                                case 10:
                                                    i26 = i23;
                                                    i25 = 11;
                                                    break;
                                                case 11:
                                                    i25 = 11;
                                                    i26 = 11;
                                                    break;
                                                case 12:
                                                    i26 = 12;
                                                    i25 = 11;
                                                    break;
                                                case 13:
                                                    i25 = 11;
                                                    i26 = 13;
                                                    break;
                                                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                                                    i25 = 11;
                                                    i26 = 14;
                                                    break;
                                                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                                                    i25 = 11;
                                                    i26 = 24;
                                                    break;
                                                default:
                                                    i25 = 11;
                                                    i26 = -1;
                                                    break;
                                            }
                                            if (i59 == i25 || i59 == 12 || i59 == 13 || i59 == 14) {
                                                if (!z5) {
                                                    i26 -= 2;
                                                }
                                                if (i60 == 0) {
                                                    i26 -= 4;
                                                } else if (i60 == 1) {
                                                    i26 -= 2;
                                                }
                                            }
                                            i24 = i26;
                                        }
                                        if (i24 > 0) {
                                            throw wr4.d("Cannot determine channel count of presentation.");
                                        }
                                        Object[] objArr3 = {Integer.valueOf(i19), Integer.valueOf(e3Var.f), Integer.valueOf(e3Var.g)};
                                        String str11 = et6.a;
                                        String format = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr3);
                                        s02 s02Var3 = new s02();
                                        s02Var3.a = num3;
                                        s02Var3.s = ev3.n("audio/ac4");
                                        s02Var3.M = i24;
                                        s02Var3.O = i42;
                                        s02Var3.w = bl1Var2;
                                        s02Var3.d = str;
                                        s02Var3.k = format;
                                        v30Var.d = new t02(s02Var3);
                                        i11 = i21;
                                        i10 = i22;
                                        i16 = i20;
                                    }
                                    i20 = i31;
                                    i21 = i11;
                                    i22 = i10;
                                    i23 = 8;
                                    if (e3Var.a) {
                                    }
                                    if (i24 > 0) {
                                    }
                                } else {
                                    int i61 = i31;
                                    int i62 = i11;
                                    int i63 = i10;
                                    list = list2;
                                    if (m3 == 1684892784) {
                                        if (m <= 0) {
                                            throw wr4.a("Invalid sample rate for Dolby TrueHD MLP stream: " + m, null);
                                        }
                                        t30Var = t30Var2;
                                        str8 = str9;
                                        i11 = m;
                                        i12 = i34;
                                        list2 = list;
                                        i16 = i61;
                                        i10 = 2;
                                    } else if (m3 == 1684305011 || m3 == 1969517683) {
                                        i16 = i61;
                                        s02 s02Var4 = new s02();
                                        s02Var4.a = Integer.toString(i4);
                                        s02Var4.s = ev3.n(str3);
                                        i10 = i63;
                                        s02Var4.M = i10;
                                        i11 = i62;
                                        s02Var4.O = i11;
                                        s02Var4.w = bl1Var2;
                                        s02Var4.d = str;
                                        v30Var.d = new t02(s02Var4);
                                    } else {
                                        if (m3 == 1682927731) {
                                            int i64 = i13 - 8;
                                            byte[] bArr3 = a;
                                            byte[] copyOf = Arrays.copyOf(bArr3, bArr3.length + i64);
                                            sr4Var.N(i14 + 8);
                                            sr4Var.k(bArr3.length, i64, copyOf);
                                            list2 = jy8.a(copyOf);
                                        } else if (m3 == 1684425825) {
                                            byte[] bArr4 = new byte[i13 - 8];
                                            bArr4[0] = 102;
                                            bArr4[1] = 76;
                                            bArr4[2] = 97;
                                            bArr4[3] = 67;
                                            sr4Var.N(i14 + 12);
                                            sr4Var.k(4, i13 - 12, bArr4);
                                            list2 = sj2.u(bArr4);
                                        } else if (m3 == 1634492771) {
                                            int i65 = i13 - 12;
                                            byte[] bArr5 = new byte[i65];
                                            sr4Var.N(i14 + 12);
                                            sr4Var.k(0, i65, bArr5);
                                            byte[] bArr6 = dv0.a;
                                            sr4 sr4Var2 = new sr4(bArr5);
                                            sr4Var2.N(5);
                                            int A4 = sr4Var2.A();
                                            sr4Var2.N(9);
                                            int A5 = sr4Var2.A();
                                            sr4Var2.N(20);
                                            int[] iArr3 = {sr4Var2.E(), A5, A4};
                                            int i66 = iArr3[0];
                                            i10 = iArr3[1];
                                            int i67 = iArr3[2];
                                            String str12 = et6.a;
                                            int F = et6.F(i67, ByteOrder.LITTLE_ENDIAN);
                                            if (F == 0) {
                                                F = -1;
                                            }
                                            list2 = sj2.u(bArr5);
                                            str8 = str9;
                                            i12 = F;
                                            i11 = i66;
                                            i16 = i61;
                                            i17 = 0;
                                            t30Var = t30Var2;
                                        } else if (m3 == 1767990114) {
                                            sr4Var.N(i14 + 9);
                                            int F2 = sr4Var.F();
                                            byte[] bArr7 = new byte[F2];
                                            sr4Var.k(0, F2, bArr7);
                                            byte[] bArr8 = dv0.a;
                                            sr4 sr4Var3 = new sr4(bArr7);
                                            String str13 = null;
                                            String str14 = null;
                                            while (sr4Var3.a() > 0 && (str13 == null || str14 == null)) {
                                                int A6 = sr4Var3.A();
                                                int i68 = A6 >> 3;
                                                boolean z6 = (A6 & 2) != 0;
                                                boolean z7 = (A6 & 1) != 0;
                                                int F3 = sr4Var3.F();
                                                if (i68 > 4 && i68 < 24 && z6) {
                                                    do {
                                                        A = sr4Var3.A();
                                                    } while ((A & ConnectionsManager.RequestFlagNeedQuickAck) != 0);
                                                    for (i18 = ConnectionsManager.RequestFlagNeedQuickAck; (sr4Var3.A() & i18) != 0; i18 = ConnectionsManager.RequestFlagNeedQuickAck) {
                                                    }
                                                }
                                                if (z7) {
                                                    sr4Var3.O(sr4Var3.F());
                                                }
                                                int i69 = sr4Var3.b + F3;
                                                if (i68 == 31) {
                                                    sr4Var3.O(4);
                                                    Object[] objArr4 = {Integer.valueOf(sr4Var3.A()), Integer.valueOf(sr4Var3.A())};
                                                    String str15 = et6.a;
                                                    str13 = String.format(Locale.US, "iamf.%03X.%03X", objArr4);
                                                } else if (i68 == 0) {
                                                    while ((sr4Var3.A() & ConnectionsManager.RequestFlagNeedQuickAck) != 0) {
                                                    }
                                                    str14 = sr4Var3.y(4, StandardCharsets.UTF_8);
                                                    if (str14.equals("mp4a")) {
                                                        while ((sr4Var3.A() & ConnectionsManager.RequestFlagNeedQuickAck) != 0) {
                                                        }
                                                        sr4Var3.O(2);
                                                        cb0 cb0Var4 = new cb0();
                                                        cb0Var4.k(sr4Var3);
                                                        int f17 = cb0Var4.f(5);
                                                        if (f17 == 31) {
                                                            f17 = cb0Var4.f(6) + 32;
                                                        }
                                                        str14 = str14 + ".40." + f17;
                                                    }
                                                }
                                                sr4Var3.N(i69);
                                            }
                                            str8 = (str13 == null || str14 == null) ? null : x93.j(str13, ".", str14);
                                            t30Var = t30Var2;
                                            list2 = sj2.u(bArr7);
                                            i12 = i34;
                                            i11 = i62;
                                            i10 = i63;
                                            i16 = i61;
                                        } else if (m3 == 1885564227) {
                                            sr4Var.N(i14 + 12);
                                            ByteOrder byteOrder = (sr4Var.A() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                            int A7 = sr4Var.A();
                                            i16 = i61;
                                            int F4 = i16 == 1768973165 ? et6.F(A7, byteOrder) : i16 == 1718641517 ? et6.C(A7, byteOrder) : i34;
                                            if (F4 == 0) {
                                                F4 = -1;
                                            }
                                            t30Var = t30Var2;
                                            str8 = str9;
                                            i12 = F4;
                                            if (F4 != -1) {
                                                str3 = "audio/raw";
                                            }
                                            list2 = list;
                                            i11 = i62;
                                            i10 = i63;
                                        } else {
                                            i16 = i61;
                                            i11 = i62;
                                            i10 = i63;
                                        }
                                        t30Var = t30Var2;
                                        str8 = str9;
                                        i12 = i34;
                                        i11 = i62;
                                        i10 = i63;
                                        i16 = i61;
                                    }
                                    i17 = 0;
                                }
                            }
                            t30Var = t30Var2;
                            str8 = str9;
                            i12 = i34;
                            list2 = list;
                            i17 = 0;
                        }
                        i32 = i3;
                        t30Var2 = t30Var;
                        i9 = i17;
                        str7 = str4;
                        i8 = 2;
                        i7 = 4;
                        i33 = i14 + i13;
                        i31 = i16;
                        str2 = str3;
                    }
                    i16 = i31;
                    str4 = str7;
                    List list3 = list2;
                    if (i15 != -1) {
                        t30Var = c(sr4Var, i15);
                        str5 = (String) t30Var.c;
                        byte[] bArr9 = (byte[]) t30Var.d;
                        if (bArr9 != null) {
                            if ("audio/vorbis".equals(str5)) {
                                oj2 oj2Var = d07.a;
                                sr4 sr4Var4 = new sr4(bArr9);
                                sr4Var4.O(1);
                                int i70 = 0;
                                while (sr4Var4.a() > 0 && sr4Var4.j() == 255) {
                                    i70 += 255;
                                    sr4Var4.O(1);
                                }
                                int A8 = sr4Var4.A() + i70;
                                int i71 = 0;
                                while (sr4Var4.a() > 0 && sr4Var4.j() == 255) {
                                    i71 += 255;
                                    sr4Var4.O(1);
                                }
                                int A9 = sr4Var4.A() + i71;
                                byte[] bArr10 = new byte[A8];
                                int i72 = sr4Var4.b;
                                i17 = 0;
                                System.arraycopy(bArr9, i72, bArr10, 0, A8);
                                int i73 = i72 + A8 + A9;
                                int length = bArr9.length - i73;
                                byte[] bArr11 = new byte[length];
                                System.arraycopy(bArr9, i73, bArr11, 0, length);
                                list2 = sj2.v(bArr10, bArr11);
                                str8 = str9;
                            } else {
                                i17 = 0;
                                if ("audio/mp4a-latm".equals(str5)) {
                                    n0 c = dt.c(new cb0(bArr9, bArr9.length), false);
                                    i11 = c.a;
                                    i10 = c.b;
                                    str8 = c.c;
                                } else {
                                    str8 = str9;
                                }
                                list2 = sj2.u(bArr9);
                            }
                            str3 = str5;
                            i12 = i34;
                            i32 = i3;
                            t30Var2 = t30Var;
                            i9 = i17;
                            str7 = str4;
                            i8 = 2;
                            i7 = 4;
                            i33 = i14 + i13;
                            i31 = i16;
                            str2 = str3;
                        } else {
                            i17 = 0;
                            str8 = str9;
                        }
                    } else {
                        i17 = 0;
                        t30Var = t30Var2;
                        str8 = str9;
                        str5 = str3;
                    }
                    list2 = list3;
                    str3 = str5;
                    i12 = i34;
                    i32 = i3;
                    t30Var2 = t30Var;
                    i9 = i17;
                    str7 = str4;
                    i8 = 2;
                    i7 = 4;
                    i33 = i14 + i13;
                    i31 = i16;
                    str2 = str3;
                }
            }
            i16 = i31;
            i13 = m2;
            str4 = str7;
            i14 = i33;
            i12 = i34;
            i17 = 0;
            t30Var = t30Var2;
            i32 = i3;
            t30Var2 = t30Var;
            i9 = i17;
            str7 = str4;
            i8 = 2;
            i7 = 4;
            i33 = i14 + i13;
            i31 = i16;
            str2 = str3;
        }
        String str16 = str2;
        String str17 = str8;
        int i74 = i12;
        List list4 = list2;
        if (((t02) v30Var.d) != null || str16 == null) {
            return;
        }
        s02 s02Var5 = new s02();
        s02Var5.a = Integer.toString(i4);
        s02Var5.s = ev3.n(str16);
        s02Var5.k = str17;
        s02Var5.M = i10;
        s02Var5.O = i11;
        s02Var5.P = i74;
        s02Var5.v = list4;
        s02Var5.w = bl1Var2;
        s02Var5.d = str;
        if (t30Var2 != null) {
            t30 t30Var3 = t30Var2;
            s02Var5.i = wr8.d(t30Var3.a);
            s02Var5.j = wr8.d(t30Var3.b);
        } else {
            r30 r30Var2 = r30Var;
            if (r30Var2 != null) {
                s02Var5.i = wr8.d(r30Var2.a);
                s02Var5.j = wr8.d(r30Var2.b);
            }
        }
        v30Var.d = new t02(s02Var5);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static t30 c(sr4 sr4Var, int i) {
        sr4Var.N(i + 12);
        sr4Var.O(1);
        d(sr4Var);
        sr4Var.O(2);
        int A = sr4Var.A();
        if ((A & ConnectionsManager.RequestFlagNeedQuickAck) != 0) {
            sr4Var.O(2);
        }
        if ((A & 64) != 0) {
            sr4Var.O(sr4Var.A());
        }
        if ((A & 32) != 0) {
            sr4Var.O(2);
        }
        sr4Var.O(1);
        d(sr4Var);
        String e = ev3.e(sr4Var.A());
        if ("audio/mpeg".equals(e) || "audio/vnd.dts".equals(e) || "audio/vnd.dts.hd".equals(e)) {
            return new t30(e, null, -1L, -1L);
        }
        sr4Var.O(4);
        long C = sr4Var.C();
        long C2 = sr4Var.C();
        sr4Var.O(1);
        int d = d(sr4Var);
        long j = C2;
        byte[] bArr = new byte[d];
        sr4Var.k(0, d, bArr);
        if (j <= 0) {
            j = -1;
        }
        return new t30(e, bArr, j, C > 0 ? C : -1L);
    }

    public static int d(sr4 sr4Var) {
        int A = sr4Var.A();
        int i = A & 127;
        while ((A & ConnectionsManager.RequestFlagNeedQuickAck) == 128) {
            A = sr4Var.A();
            i = (i << 7) | (A & 127);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0088, code lost:

        r9 = r14.m();
        r10 = r14.m();
        r11 = r11 - 16;
        r12 = new byte[r11];
        r14.k(0, r11, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0097, code lost:

        r11 = new g83(r8, r12, r10, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009d, code lost:

        xu0.v("Failed to parse metadata entry with key: ", r8, "MetadataUtil");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static tu3 f(ax3 ax3Var) {
        bx3 e = ax3Var.e(1751411826);
        bx3 e2 = ax3Var.e(1801812339);
        bx3 e3 = ax3Var.e(1768715124);
        if (e == null || e2 == null || e3 == null) {
            return null;
        }
        sr4 sr4Var = e.c;
        sr4Var.N(16);
        if (sr4Var.m() != 1835299937) {
            return null;
        }
        sr4 sr4Var2 = e2.c;
        sr4Var2.N(12);
        int m = sr4Var2.m();
        String[] strArr = new String[m];
        for (int i = 0; i < m; i++) {
            int m2 = sr4Var2.m();
            sr4Var2.O(4);
            strArr[i] = sr4Var2.y(m2 - 8, StandardCharsets.UTF_8);
        }
        sr4 sr4Var3 = e3.c;
        sr4Var3.N(8);
        ArrayList arrayList = new ArrayList();
        while (sr4Var3.a() > 8) {
            int i2 = sr4Var3.b;
            int m3 = sr4Var3.m();
            int m4 = sr4Var3.m() - 1;
            if (m4 < 0 || m4 >= m) {
                yz4.t(m4, "Skipped metadata with unknown key index: ", "BoxParsers");
            } else {
                String str = strArr[m4];
                int i3 = i2 + m3;
                while (true) {
                    int i4 = sr4Var3.b;
                    if (i4 >= i3) {
                        break;
                    }
                    int m5 = sr4Var3.m();
                    if (sr4Var3.m() == 1684108385) {
                        break;
                    }
                    sr4Var3.N(i4 + m5);
                }
                g83 g83Var = null;
                if (g83Var != null) {
                    arrayList.add(g83Var);
                }
            }
            sr4Var3.N(i2 + m3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new tu3(arrayList);
    }

    public static hx3 g(sr4 sr4Var) {
        long u;
        long u2;
        sr4Var.N(8);
        if (e(sr4Var.m()) == 0) {
            u = sr4Var.C();
            u2 = sr4Var.C();
        } else {
            u = sr4Var.u();
            u2 = sr4Var.u();
        }
        return new hx3(u, u2, sr4Var.C());
    }

    public static Pair h(sr4 sr4Var, int i, int i2) {
        Integer num;
        zl6 zl6Var;
        Pair create;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        int i5 = sr4Var.b;
        while (i5 - i < i2) {
            sr4Var.N(i5);
            int m = sr4Var.m();
            gn8.a("childAtomSize must be positive", m > 0);
            if (sr4Var.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer num3 = null;
                String str = null;
                while (i6 - i5 < m) {
                    sr4Var.N(i6);
                    int m2 = sr4Var.m();
                    int m3 = sr4Var.m();
                    if (m3 == 1718775137) {
                        num3 = Integer.valueOf(sr4Var.m());
                    } else if (m3 == 1935894637) {
                        sr4Var.O(4);
                        str = sr4Var.y(4, StandardCharsets.UTF_8);
                    } else if (m3 == 1935894633) {
                        i8 = i6;
                        i7 = m2;
                    }
                    i6 += m2;
                }
                byte[] bArr = null;
                if ("cenc".equals(str) || "cbc1".equals(str) || "cens".equals(str) || "cbcs".equals(str)) {
                    gn8.a("frma atom is mandatory", num3 != null);
                    gn8.a("schi atom is mandatory", i8 != -1);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            num = num3;
                            zl6Var = null;
                            break;
                        }
                        sr4Var.N(i9);
                        int m4 = sr4Var.m();
                        if (sr4Var.m() == 1952804451) {
                            int e = e(sr4Var.m());
                            sr4Var.O(1);
                            if (e == 0) {
                                sr4Var.O(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int A = sr4Var.A();
                                i3 = A & 15;
                                i4 = (A & 240) >> 4;
                            }
                            if (sr4Var.A() == 1) {
                                num2 = num3;
                                z = true;
                            } else {
                                num2 = num3;
                                z = false;
                            }
                            int A2 = sr4Var.A();
                            byte[] bArr2 = new byte[16];
                            sr4Var.k(0, 16, bArr2);
                            if (z && A2 == 0) {
                                int A3 = sr4Var.A();
                                byte[] bArr3 = new byte[A3];
                                sr4Var.k(0, A3, bArr3);
                                bArr = bArr3;
                            }
                            num = num2;
                            zl6Var = new zl6(z, str, A2, bArr2, i4, i3, bArr);
                        } else {
                            i9 += m4;
                        }
                    }
                    gn8.a("tenc atom is mandatory", zl6Var != null);
                    String str2 = et6.a;
                    create = Pair.create(num, zl6Var);
                } else {
                    create = null;
                }
                if (create != null) {
                    return create;
                }
            }
            i5 += m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0c67  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0c74  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0c7a  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0c6e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static v30 i(sr4 sr4Var, x30 x30Var, String str, bl1 bl1Var, boolean z) {
        try {
        int i;
        bl1 bl1Var2;
        int i2;
        String str2 = null;
        String str3 = null;
        int i3;
        int i4;
        int i5;
        int i6;
        i01 i01Var;
        int i7;
        String str4;
        String str5 = null;
        x30 x30Var2 = null;
        int i8;
        ir5 ir5Var;
        String str6;
        int i9;
        String str7 = null;
        int i10;
        int i11;
        int i12;
        int i13;
        byte[] bArr;
        int i14;
        int i15;
        int i16;
        int i17;
        j53 j53Var;
        String str8;
        int i18;
        int i19;
        int i20;
        int i21;
        bl1 bl1Var3;
        int i22 = 0;
        int i23 = 0;
        String str9 = null;
        gb5 gb5Var = null;
        sr4 sr4Var2 = sr4Var;
        x30 x30Var3 = x30Var;
        String str10 = str;
        int i24 = x30Var3.a;
        sr4Var2.N(12);
        int m = sr4Var2.m();
        v30 v30Var = new v30();
        v30Var.c = new zl6[m];
        boolean z2 = false;
        v30Var.b = false;
        int i25 = 0;
        while (i25 < m) {
            int i26 = sr4Var2.b;
            int m2 = sr4Var2.m();
            String str11 = "childAtomSize must be positive";
            gn8.a("childAtomSize must be positive", m2 > 0 ? true : z2);
            int m3 = sr4Var2.m();
            byte b = 3;
            String str12 = null;
            int i27 = 8;
            if (m3 == 1635148593 || m3 == 1635148595 || m3 == 1701733238 || m3 == 1831958048 || m3 == 1836070006 || m3 == 1752589105 || m3 == 1751479857 || m3 == 1987470129 || m3 == 1987471665 || m3 == 1932670515 || m3 == 1211250227 || m3 == 1748121139 || m3 == 1987063864 || m3 == 1987063865 || m3 == 1635135537 || m3 == 1685479798 || m3 == 1685479729 || m3 == 1685481573 || m3 == 1685481521 || m3 == 1634760241 || m3 == 1684108849 || m3 == 1634743416 || m3 == 1634743400 || m3 == 1634755432 || m3 == 1634755438 || m3 == 1634755443 || m3 == 1634755439) {
                int i28 = m3;
                sr4Var2.N(i26 + 16);
                sr4Var2.O(16);
                int H = sr4Var2.H();
                int H2 = sr4Var2.H();
                sr4Var2.O(50);
                int i29 = sr4Var2.b;
                if (i28 == 1701733238) {
                    Pair h = h(sr4Var2, i26, m2);
                    if (h != null) {
                        int intValue = ((Integer) h.first).intValue();
                        bl1Var3 = bl1Var == null ? null : bl1Var.a(((zl6) h.second).b);
                        ((zl6[]) v30Var.c)[i25] = (zl6) h.second;
                        i28 = intValue;
                    } else {
                        bl1Var3 = bl1Var;
                    }
                    sr4Var2.N(i29);
                    i = i28;
                    bl1Var2 = bl1Var3;
                } else {
                    i = i28;
                    bl1Var2 = bl1Var;
                }
                i2 = i26;
                if (i == 1831958048) {
                    str2 = "video/mpeg";
                } else {
                    if (i == 1211250227) {
                        str3 = "video/3gpp";
                    } else if (i == 1634743416 || i == 1634743400 || i == 1634755432 || i == 1634755438 || i == 1634755443 || i == 1634755439) {
                        str2 = "video/prores";
                    } else {
                        str3 = null;
                    }
                    bl1 bl1Var4 = bl1Var2;
                    i3 = i25;
                    i4 = i24;
                    i5 = i29;
                    i6 = m;
                    ir5 ir5Var2 = null;
                    List list = null;
                    String str13 = null;
                    byte[] bArr2 = null;
                    ByteBuffer byteBuffer = null;
                    i01Var = null;
                    r30 r30Var = null;
                    t30 t30Var = null;
                    int i30 = 8;
                    int i31 = 8;
                    String str14 = str3;
                    float f = 1.0f;
                    int i32 = -1;
                    int i33 = -1;
                    int i34 = -1;
                    int i35 = -1;
                    boolean z3 = false;
                    int i36 = -1;
                    int i37 = -1;
                    int i38 = -1;
                    int i39 = -1;
                    while (i5 - i2 < m2) {
                        sr4Var2.N(i5);
                        int i40 = sr4Var2.b;
                        int i41 = i5;
                        int m4 = sr4Var2.m();
                        if (m4 == 0 && sr4Var2.b - i2 == m2) {
                            break;
                        }
                        gn8.a(str11, m4 > 0);
                        int m5 = sr4Var2.m();
                        int i42 = m2;
                        if (m5 == 1635148611) {
                            gn8.a(str12, str14 == null);
                            sr4Var2.N(i40 + 8);
                            gs a2 = gs.a(sr4Var2);
                            list = a2.a;
                            v30Var.a = a2.b;
                            float f2 = !z3 ? a2.k : f;
                            String str15 = a2.l;
                            int i43 = a2.j;
                            i35 = a2.g;
                            int i44 = a2.h;
                            int i45 = a2.i;
                            int i46 = a2.e;
                            i10 = a2.f;
                            ir5Var = ir5Var2;
                            str6 = str11;
                            f = f2;
                            i8 = i45;
                            i36 = i43;
                            i9 = i46;
                            i11 = i;
                            str14 = "video/avc";
                            str13 = str15;
                            i34 = i44;
                            i12 = i27;
                        } else {
                            int i47 = i;
                            if (m5 == 1752589123) {
                                gn8.a(null, str14 == null);
                                sr4Var2.N(i40 + 8);
                                ze2 a3 = ze2.a(sr4Var2, false, null);
                                list = a3.a;
                                v30Var.a = a3.b;
                                float f3 = !z3 ? a3.l : f;
                                int i48 = a3.m;
                                int i49 = a3.c;
                                String str16 = a3.n;
                                int i50 = a3.k;
                                if (i50 != -1) {
                                    i32 = i50;
                                }
                                int i51 = a3.d;
                                int i52 = a3.e;
                                int i53 = a3.h;
                                int i54 = a3.i;
                                int i55 = i32;
                                int i56 = a3.j;
                                int i57 = a3.f;
                                i10 = a3.g;
                                ir5Var = a3.o;
                                str6 = str11;
                                i39 = i51;
                                f = f3;
                                i38 = i52;
                                i35 = i53;
                                i34 = i54;
                                i12 = i27;
                                i32 = i55;
                                i8 = i56;
                                i9 = i57;
                                i11 = i47;
                                i37 = i49;
                                str13 = str16;
                                i36 = i48;
                                str14 = "video/hevc";
                            } else {
                                int i58 = i32;
                                if (m5 == 1818785347) {
                                    gn8.a("lhvC must follow hvcC atom", "video/hevc".equals(str14));
                                    gn8.a("must have at least two layers", ir5Var2 != null && ((sj2) ir5Var2.b).size() >= 2);
                                    sr4Var2.N(i40 + 8);
                                    ir5Var2.getClass();
                                    ze2 a4 = ze2.a(sr4Var2, true, ir5Var2);
                                    gn8.a("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", v30Var.a == a4.b);
                                    int i59 = a4.h;
                                    if (i59 != -1) {
                                        gn8.a("colorSpace must be the same for both views", i35 == i59);
                                    }
                                    int i60 = a4.i;
                                    if (i60 != -1) {
                                        gn8.a("colorRange must be the same for both views", i34 == i60);
                                    }
                                    int i61 = a4.j;
                                    if (i61 != -1) {
                                        gn8.a("colorTransfer must be the same for both views", i33 == i61);
                                    }
                                    gn8.a("bitdepthLuma must be the same for both views", i30 == a4.f);
                                    gn8.a("bitdepthChroma must be the same for both views", i31 == a4.g);
                                    if (list != null) {
                                        pj2 p = sj2.p();
                                        p.d(list);
                                        p.d(a4.a);
                                        list = p.f();
                                    } else {
                                        gn8.a("initializationData must be already set from hvcC atom", false);
                                    }
                                    str13 = a4.n;
                                    str14 = "video/mv-hevc";
                                    i8 = i33;
                                    str6 = str11;
                                    i9 = i30;
                                    i10 = i31;
                                    i12 = i27;
                                    i11 = i47;
                                    i32 = i58;
                                } else {
                                    if (m5 == 1987470147) {
                                        gn8.a(null, str14 == null);
                                        sr4Var2.N(i40 + 8);
                                        try {
                                            if (sr4Var2.m() != 0) {
                                                throw wr4.a("Unsupported VVC version", null);
                                            }
                                            int A = sr4Var2.A();
                                            int i62 = (A >> 1) & 3;
                                            boolean z4 = (A & 1) != 0;
                                            int i63 = i62 + 1;
                                            str8 = "L";
                                            if (z4) {
                                                sr4Var2.O(1);
                                                int A2 = (sr4Var2.A() >> 4) & 7;
                                                i19 = (sr4Var2.A() >> 5) & 7;
                                                int A3 = sr4Var2.A() & 63;
                                                int A4 = sr4Var2.A();
                                                int i64 = (A4 >> 1) & 127;
                                                str8 = (A4 & 1) != 0 ? "H" : "L";
                                                i20 = sr4Var2.A();
                                                sr4Var2.O(A3);
                                                int i65 = 1;
                                                if (A2 > 1) {
                                                    int A5 = sr4Var2.A();
                                                    int i66 = 0;
                                                    while (i66 < A2 - 1) {
                                                        if (((A5 >> (7 - i66)) & i65) != 0) {
                                                            sr4Var2.O(i65);
                                                        }
                                                        i66++;
                                                        i65 = 1;
                                                    }
                                                }
                                                sr4Var2.O(sr4Var2.A() << 2);
                                                sr4Var2.O(6);
                                                i18 = i64;
                                            } else {
                                                i18 = 0;
                                                i19 = 0;
                                                i20 = 0;
                                            }
                                            int A6 = sr4Var2.A();
                                            int i67 = sr4Var2.b;
                                            int i68 = i34;
                                            int i69 = i19;
                                            int i70 = 0;
                                            int i71 = 0;
                                            while (true) {
                                                i21 = 13;
                                                if (i71 >= A6) {
                                                    break;
                                                }
                                                int i72 = i71;
                                                int A7 = sr4Var2.A() & 31;
                                                int H3 = (A7 == 13 || A7 == 12) ? 1 : sr4Var2.H();
                                                int i73 = 0;
                                                while (i73 < H3) {
                                                    int i74 = i70;
                                                    int H4 = sr4Var2.H();
                                                    sr4Var2.O(H4);
                                                    i73++;
                                                    i70 = H4 + 4 + i74;
                                                }
                                                i71 = i72 + 1;
                                            }
                                            sr4Var2.N(i67);
                                            byte[] bArr3 = new byte[i70];
                                            int i75 = 0;
                                            int i76 = 0;
                                            while (i75 < A6) {
                                                int i77 = A6;
                                                int A8 = sr4Var2.A() & 31;
                                                int H5 = (A8 == i21 || A8 == 12) ? 1 : sr4Var2.H();
                                                int i78 = 0;
                                                while (i78 < H5) {
                                                    int i79 = H5;
                                                    int H6 = sr4Var2.H();
                                                    System.arraycopy(ok7.a, 0, bArr3, i76, 4);
                                                    int i80 = i76 + 4;
                                                    sr4Var2.k(i80, H6, bArr3);
                                                    i76 = i80 + H6;
                                                    i78++;
                                                    H5 = i79;
                                                    i75 = i75;
                                                    i33 = i33;
                                                }
                                                i75++;
                                                A6 = i77;
                                                i21 = 13;
                                            }
                                            i8 = i33;
                                            Locale locale = Locale.US;
                                            String str17 = "vvc1." + i18 + "." + str8 + i20;
                                            list = sj2.u(bArr3);
                                            int i81 = i69 + 8;
                                            v30Var.a = i63;
                                            str13 = str17;
                                            i9 = i81;
                                            i10 = i9;
                                            str14 = "video/vvc";
                                            str6 = str11;
                                            i12 = i27;
                                            i11 = i47;
                                            i32 = i58;
                                            i34 = i68;
                                            i36 = 16;
                                        } catch (ArrayIndexOutOfBoundsException e) {
                                            throw wr4.a("Error parsing VVC configuration", e);
                                        }
                                    } else {
                                        int i82 = 2;
                                        i8 = i33;
                                        int i83 = i34;
                                        if (m5 == 1986361461) {
                                            sr4Var2.N(i40 + 8);
                                            int i84 = sr4Var2.b;
                                            j53 j53Var2 = null;
                                            while (i84 - i40 < m4) {
                                                sr4Var2.N(i84);
                                                int m6 = sr4Var2.m();
                                                gn8.a(str11, m6 > 0);
                                                if (sr4Var2.m() == 1702454643) {
                                                    sr4Var2.N(i84 + 8);
                                                    int i85 = sr4Var2.b;
                                                    while (true) {
                                                        if (i85 - i84 >= m6) {
                                                            i16 = i84;
                                                            i17 = m6;
                                                            j53Var = null;
                                                            break;
                                                        }
                                                        sr4Var2.N(i85);
                                                        int m7 = sr4Var2.m();
                                                        gn8.a(str11, m7 > 0);
                                                        if (sr4Var2.m() == 1937011305) {
                                                            sr4Var2.O(4);
                                                            int A9 = sr4Var2.A();
                                                            i16 = i84;
                                                            boolean z5 = (A9 & 1) == 1;
                                                            boolean z6 = (A9 & 2) == i82;
                                                            i17 = m6;
                                                            boolean z7 = (A9 & 8) == i27;
                                                            wm wmVar = new wm();
                                                            wmVar.a = z5;
                                                            wmVar.b = z6;
                                                            wmVar.c = z7;
                                                            j53Var = new j53((Object) wmVar, (byte) 6);
                                                        } else {
                                                            i85 += m7;
                                                            i27 = 8;
                                                            i82 = 2;
                                                        }
                                                    }
                                                    j53Var2 = j53Var;
                                                } else {
                                                    i16 = i84;
                                                    i17 = m6;
                                                }
                                                i84 = i16 + i17;
                                                i27 = 8;
                                                i82 = 2;
                                            }
                                            zd7 zd7Var = j53Var2 == null ? null : new zd7((Object) j53Var2);
                                            if (zd7Var != null) {
                                                wm wmVar2 = (wm) ((j53) zd7Var.a).b;
                                                boolean z8 = wmVar2.c;
                                                if (ir5Var2 == null || ((sj2) ir5Var2.b).size() < 2) {
                                                    i32 = i58;
                                                    if (i32 == -1) {
                                                        i32 = z8 ? 5 : 4;
                                                    }
                                                    ir5Var = ir5Var2;
                                                    str6 = str11;
                                                    i9 = i30;
                                                    i10 = i31;
                                                    i11 = i47;
                                                } else {
                                                    gn8.a("both eye views must be marked as available", wmVar2.a && wmVar2.b);
                                                    gn8.a("for MV-HEVC, eye_views_reversed must be set to false", !z8);
                                                }
                                            }
                                            i32 = i58;
                                            ir5Var = ir5Var2;
                                            str6 = str11;
                                            i9 = i30;
                                            i10 = i31;
                                            i11 = i47;
                                        } else {
                                            i32 = i58;
                                            if (m5 == 1685480259 || m5 == 1685485123 || m5 == 1685485379) {
                                                ir5Var = ir5Var2;
                                                str6 = str11;
                                                i9 = i30;
                                                str7 = str14;
                                                i10 = i31;
                                                i11 = i47;
                                                i12 = 8;
                                                i8 = i8;
                                                i01Var = i01.a(sr4Var2);
                                            } else {
                                                if (m5 == 1987076931) {
                                                    gn8.a(null, str14 == null);
                                                    String str18 = i47 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                    sr4Var2.N(i40 + 12);
                                                    byte A10 = (byte) sr4Var2.A();
                                                    byte A11 = (byte) sr4Var2.A();
                                                    int A12 = sr4Var2.A();
                                                    int i86 = A12 >> 4;
                                                    byte b2 = (byte) ((A12 >> 1) & 7);
                                                    if (str18.equals("video/x-vnd.on2.vp9")) {
                                                        byte[] bArr4 = dv0.a;
                                                        byte[] bArr5 = new byte[12];
                                                        bArr5[0] = 1;
                                                        bArr5[1] = 1;
                                                        bArr5[2] = A10;
                                                        bArr5[b] = 2;
                                                        bArr5[4] = 1;
                                                        bArr5[5] = A11;
                                                        bArr5[6] = b;
                                                        bArr5[7] = 1;
                                                        bArr5[8] = (byte) i86;
                                                        bArr5[9] = 4;
                                                        bArr5[10] = 1;
                                                        bArr5[11] = b2;
                                                        list = sj2.u(bArr5);
                                                    }
                                                    boolean z9 = (A12 & 1) != 0;
                                                    int A13 = sr4Var2.A();
                                                    int A14 = sr4Var2.A();
                                                    i35 = xv0.f(A13);
                                                    int i87 = z9 ? 1 : 2;
                                                    ir5Var = ir5Var2;
                                                    i8 = xv0.g(A14);
                                                    str6 = str11;
                                                    str14 = str18;
                                                    i11 = i47;
                                                    i9 = i86;
                                                    i10 = i9;
                                                    i34 = i87;
                                                } else {
                                                    int i88 = 11;
                                                    if (m5 == 1635135811) {
                                                        int i89 = m4 - 8;
                                                        byte[] bArr6 = new byte[i89];
                                                        sr4Var2.k(0, i89, bArr6);
                                                        list = sj2.u(bArr6);
                                                        cs b3 = cs.b(bArr6);
                                                        if (b3 != null) {
                                                            i30 = b3.a;
                                                            i35 = b3.b;
                                                            i14 = b3.c;
                                                            int i90 = b3.d;
                                                            str13 = b3.e;
                                                            i31 = i30;
                                                            i15 = i90;
                                                        } else {
                                                            i14 = i83;
                                                            i15 = i8;
                                                        }
                                                        str14 = "video/av01";
                                                        ir5Var = ir5Var2;
                                                        i8 = i15;
                                                        str6 = str11;
                                                        i9 = i30;
                                                        i11 = i47;
                                                        i34 = i14;
                                                        i10 = i31;
                                                    } else if (m5 == 1668050025) {
                                                        ByteBuffer order = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                        order.position(21);
                                                        order.putShort(sr4Var2.x());
                                                        order.putShort(sr4Var2.x());
                                                        ir5Var = ir5Var2;
                                                        byteBuffer = order;
                                                        str6 = str11;
                                                        i9 = i30;
                                                        i11 = i47;
                                                        i10 = i31;
                                                    } else {
                                                        if (m5 == 1835295606) {
                                                            ByteBuffer order2 = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                            short x = sr4Var2.x();
                                                            short x2 = sr4Var2.x();
                                                            short x3 = sr4Var2.x();
                                                            ir5Var = ir5Var2;
                                                            short x4 = sr4Var2.x();
                                                            str6 = str11;
                                                            short x5 = sr4Var2.x();
                                                            i9 = i30;
                                                            short x6 = sr4Var2.x();
                                                            i11 = i47;
                                                            short x7 = sr4Var2.x();
                                                            str7 = str14;
                                                            short x8 = sr4Var2.x();
                                                            long C = sr4Var2.C();
                                                            long C2 = sr4Var2.C();
                                                            i10 = i31;
                                                            order2.position(1);
                                                            order2.putShort(x5);
                                                            order2.putShort(x6);
                                                            order2.putShort(x);
                                                            order2.putShort(x2);
                                                            order2.putShort(x3);
                                                            order2.putShort(x4);
                                                            order2.putShort(x7);
                                                            order2.putShort(x8);
                                                            order2.putShort((short) (C / 10000));
                                                            order2.putShort((short) (C2 / 10000));
                                                            byteBuffer = order2;
                                                        } else {
                                                            ir5Var = ir5Var2;
                                                            str6 = str11;
                                                            i9 = i30;
                                                            i11 = i47;
                                                            str7 = str14;
                                                            i10 = i31;
                                                            if (m5 == 1681012275) {
                                                                gn8.a(null, str7 == null);
                                                                str14 = "video/3gpp";
                                                            } else if (m5 == 1702061171) {
                                                                gn8.a(null, str7 == null);
                                                                t30 c = c(sr4Var2, i40);
                                                                String str19 = (String) c.c;
                                                                byte[] bArr7 = (byte[]) c.d;
                                                                if (bArr7 != null) {
                                                                    list = sj2.u(bArr7);
                                                                }
                                                                t30Var = c;
                                                                str14 = str19;
                                                            } else if (m5 == 1651798644) {
                                                                sr4Var2.N(i40 + 8);
                                                                sr4Var2.O(4);
                                                                r30Var = new r30(sr4Var2.C(), sr4Var2.C());
                                                            } else if (m5 == 1885434736) {
                                                                sr4Var2.N(i40 + 8);
                                                                f = sr4Var2.E() / sr4Var2.E();
                                                                i34 = i83;
                                                                str14 = str7;
                                                                i12 = 8;
                                                                z3 = true;
                                                            } else if (m5 == 1937126244) {
                                                                int i91 = i40 + 8;
                                                                while (true) {
                                                                    if (i91 - i40 >= m4) {
                                                                        bArr = null;
                                                                        break;
                                                                    }
                                                                    sr4Var2.N(i91);
                                                                    int m8 = sr4Var2.m();
                                                                    if (sr4Var2.m() == 1886547818) {
                                                                        bArr = Arrays.copyOfRange(sr4Var2.a, i91, m8 + i91);
                                                                        break;
                                                                    }
                                                                    i91 += m8;
                                                                }
                                                                bArr2 = bArr;
                                                            } else if (m5 == 1936995172) {
                                                                int A15 = sr4Var2.A();
                                                                byte b4 = b;
                                                                sr4Var2.O(b4);
                                                                if (A15 == 0) {
                                                                    int A16 = sr4Var2.A();
                                                                    if (A16 == 0) {
                                                                        i32 = 0;
                                                                    } else if (A16 == 1) {
                                                                        i32 = 1;
                                                                    } else if (A16 == 2) {
                                                                        i32 = 2;
                                                                    } else if (A16 == b4) {
                                                                        i32 = 3;
                                                                    }
                                                                }
                                                                i34 = i83;
                                                                str14 = str7;
                                                                i12 = 8;
                                                                b = 3;
                                                            } else if (m5 == 1634760259) {
                                                                int i92 = m4 - 12;
                                                                byte[] bArr8 = new byte[i92];
                                                                sr4Var2.N(i40 + 12);
                                                                sr4Var2.k(0, i92, bArr8);
                                                                byte[] bArr9 = dv0.a;
                                                                wy8.b(i92, "Invalid APV CSD length: %s", i92 >= 17);
                                                                byte b5 = bArr8[0];
                                                                wy8.b(b5, "Invalid APV CSD version: %s", b5 == 1);
                                                                int i93 = bArr8[5] & 255;
                                                                int i94 = bArr8[6] & 255;
                                                                int i95 = bArr8[7] & 255;
                                                                String str20 = et6.a;
                                                                Locale locale2 = Locale.US;
                                                                StringBuilder s = xu0.s("apv1.apvf", i93, ".apvl", i94, ".apvb");
                                                                s.append(i95);
                                                                str13 = s.toString();
                                                                list = sj2.u(bArr8);
                                                                sr4 sr4Var3 = new sr4(bArr8);
                                                                cb0 cb0Var = new cb0(bArr8, i92);
                                                                b = 3;
                                                                cb0Var.l(sr4Var3.b << 3);
                                                                cb0Var.o(1);
                                                                i12 = 8;
                                                                int f4 = cb0Var.f(8);
                                                                int i96 = 0;
                                                                int i97 = -1;
                                                                int i98 = -1;
                                                                int i99 = -1;
                                                                int i100 = -1;
                                                                int i101 = -1;
                                                                while (i96 < f4) {
                                                                    cb0Var.o(1);
                                                                    int f5 = cb0Var.f(8);
                                                                    int i102 = i101;
                                                                    int i103 = i100;
                                                                    int i104 = i99;
                                                                    int i105 = i98;
                                                                    int i106 = i97;
                                                                    int i107 = 0;
                                                                    while (i107 < f5) {
                                                                        cb0Var.n(6);
                                                                        boolean e2 = cb0Var.e();
                                                                        cb0Var.m();
                                                                        cb0Var.o(i88);
                                                                        cb0Var.n(4);
                                                                        i102 = cb0Var.f(4) + 8;
                                                                        cb0Var.o(1);
                                                                        if (e2) {
                                                                            int f6 = cb0Var.f(8);
                                                                            int f7 = cb0Var.f(8);
                                                                            cb0Var.o(1);
                                                                            boolean e3 = cb0Var.e();
                                                                            int f8 = xv0.f(f6);
                                                                            i104 = e3 ? 1 : 2;
                                                                            i103 = f8;
                                                                            i106 = xv0.g(f7);
                                                                        }
                                                                        i107++;
                                                                        i105 = i102;
                                                                        i88 = 11;
                                                                    }
                                                                    i96++;
                                                                    i97 = i106;
                                                                    i98 = i105;
                                                                    i99 = i104;
                                                                    i100 = i103;
                                                                    i101 = i102;
                                                                    i88 = 11;
                                                                }
                                                                str14 = "video/apv";
                                                                i8 = i97;
                                                                i9 = i98;
                                                                i34 = i99;
                                                                i35 = i100;
                                                                i10 = i101;
                                                            } else {
                                                                i12 = 8;
                                                                b = 3;
                                                                if (m5 == 1668246642 && i35 == -1) {
                                                                    i13 = i8;
                                                                    if (i13 == -1) {
                                                                        int m9 = sr4Var2.m();
                                                                        if (m9 == 1852009592 || m9 == 1852009571) {
                                                                            int H7 = sr4Var2.H();
                                                                            int H8 = sr4Var2.H();
                                                                            sr4Var2.O(2);
                                                                            boolean z10 = m4 == 19 && (sr4Var2.A() & ConnectionsManager.RequestFlagNeedQuickAck) != 0;
                                                                            int f9 = xv0.f(H7);
                                                                            int i108 = z10 ? 1 : 2;
                                                                            i8 = xv0.g(H8);
                                                                            i34 = i108;
                                                                            str14 = str7;
                                                                            i35 = f9;
                                                                        } else {
                                                                            ak7.f("BoxParsers", "Unsupported color type: ".concat(cx3.a(m9)));
                                                                        }
                                                                    }
                                                                } else {
                                                                    i13 = i8;
                                                                }
                                                                i8 = i13;
                                                            }
                                                        }
                                                        i34 = i83;
                                                        str14 = str7;
                                                    }
                                                }
                                                i12 = 8;
                                            }
                                            i34 = i83;
                                            str14 = str7;
                                        }
                                        i34 = i83;
                                        i12 = 8;
                                    }
                                }
                                ir5Var = ir5Var2;
                            }
                        }
                        i5 = i41 + m4;
                        i27 = i12;
                        m2 = i42;
                        ir5Var2 = ir5Var;
                        i33 = i8;
                        str11 = str6;
                        i30 = i9;
                        i = i11;
                        i31 = i10;
                        str12 = null;
                    }
                    i7 = m2;
                    int i109 = i33;
                    int i110 = i30;
                    int i111 = i34;
                    String str21 = str14;
                    int i112 = i31;
                    if (i01Var == null) {
                        str4 = i01Var.a;
                        str5 = "video/dolby-vision";
                    } else {
                        str4 = str13;
                        str5 = str21;
                    }
                    if (str5 != null) {
                        x30Var2 = x30Var;
                        str10 = str;
                    } else {
                        s02 s02Var = new s02();
                        s02Var.a = Integer.toString(i4);
                        s02Var.s = ev3.n(str5);
                        s02Var.k = str4;
                        s02Var.z = H;
                        s02Var.A = H2;
                        s02Var.C = i39;
                        s02Var.D = i38;
                        s02Var.H = f;
                        x30Var2 = x30Var;
                        s02Var.F = x30Var2.c;
                        s02Var.G = x30Var2.d;
                        s02Var.I = bArr2;
                        s02Var.J = i32;
                        s02Var.v = list;
                        s02Var.u = i36;
                        s02Var.L = i37;
                        s02Var.w = bl1Var4;
                        str10 = str;
                        s02Var.d = str10;
                        s02Var.K = new xv0(i35, i111, i109, byteBuffer != null ? byteBuffer.array() : null, i110, i112);
                        r30 r30Var2 = r30Var;
                        if (r30Var2 != null) {
                            s02Var.i = wr8.d(r30Var2.a);
                            s02Var.j = wr8.d(r30Var2.b);
                        } else {
                            t30 t30Var2 = t30Var;
                            if (t30Var2 != null) {
                                s02Var.i = wr8.d(t30Var2.a);
                                s02Var.j = wr8.d(t30Var2.b);
                            }
                        }
                        v30Var.d = new t02(s02Var);
                    }
                }
                str3 = str2;
                bl1 bl1Var42 = bl1Var2;
                i3 = i25;
                i4 = i24;
                i5 = i29;
                i6 = m;
                ir5 ir5Var22 = null;
                List list2 = null;
                String str132 = null;
                byte[] bArr22 = null;
                ByteBuffer byteBuffer2 = null;
                i01Var = null;
                r30 r30Var3 = null;
                t30 t30Var3 = null;
                int i302 = 8;
                int i312 = 8;
                String str142 = str3;
                float f10 = 1.0f;
                int i322 = -1;
                int i332 = -1;
                int i342 = -1;
                int i352 = -1;
                boolean z32 = false;
                int i362 = -1;
                int i372 = -1;
                int i382 = -1;
                int i392 = -1;
                while (i5 - i2 < m2) {
                }
                i7 = m2;
                int i1092 = i332;
                int i1102 = i302;
                int i1112 = i342;
                String str212 = str142;
                int i1122 = i312;
                if (i01Var == null) {
                }
                if (str5 != null) {
                }
            } else {
                if (m3 == 1836069985 || m3 == 1701733217 || m3 == 1633889587 || m3 == 1700998451 || m3 == 1633889588 || m3 == 1835823201 || m3 == 1685353315 || m3 == 1685353317 || m3 == 1685353320 || m3 == 1685353324 || m3 == 1685353336 || m3 == 1935764850 || m3 == 1935767394 || m3 == 1819304813 || m3 == 1936684916 || m3 == 1953984371 || m3 == 778924082 || m3 == 778924083 || m3 == 1835557169 || m3 == 1835560241 || m3 == 1634492771 || m3 == 1634492791 || m3 == 1970037111 || m3 == 1332770163 || m3 == 1716281667 || m3 == 1767992678 || m3 == 1768973165 || m3 == 1718641517) {
                    sr4Var2 = sr4Var;
                    i26 = i26;
                    m2 = m2;
                    b(sr4Var2, m3, i26, m2, x30Var3.a, str10, z, bl1Var, v30Var, i25);
                    str10 = str;
                } else if (m3 == 1414810956 || m3 == 1954034535 || m3 == 2004251764 || m3 == 1937010800 || m3 == 1664495672 || m3 == 1836070003 || m3 == 1952807028) {
                    sr4Var2.N(i26 + 16);
                    String str22 = "application/ttml+xml";
                    long j = Long.MAX_VALUE;
                    if (m3 != 1414810956) {
                        if (m3 == 1954034535) {
                            int i113 = m2 - 16;
                            byte[] bArr10 = new byte[i113];
                            sr4Var2.k(0, i113, bArr10);
                            gb5Var = sj2.u(bArr10);
                            str22 = "application/x-quicktime-tx3g";
                            i22 = i26;
                            i23 = m2;
                        } else if (m3 == 2004251764) {
                            str22 = "application/x-mp4-vtt";
                        } else if (m3 == 1937010800) {
                            j = 0;
                        } else if (m3 == 1664495672) {
                            v30Var.b = true;
                            str22 = "application/x-mp4-cea-608";
                        } else if (m3 == 1836070003) {
                            int i114 = sr4Var2.b;
                            sr4Var2.O(4);
                            if (sr4Var2.m() == 1702061171) {
                                byte[] bArr11 = (byte[]) c(sr4Var2, i114).d;
                                if (bArr11 == null || bArr11.length != 64) {
                                    i22 = i26;
                                    i23 = m2;
                                    sr4Var2 = sr4Var;
                                    i3 = i25;
                                    x30Var2 = x30Var3;
                                    i4 = i24;
                                    i6 = m;
                                    i2 = i22;
                                    i7 = i23;
                                } else {
                                    int i115 = x30Var3.e;
                                    int i116 = x30Var3.f;
                                    wy8.p(bArr11.length == 64);
                                    ArrayList arrayList = new ArrayList(16);
                                    int i117 = 0;
                                    while (i117 < bArr11.length - 3) {
                                        byte[] bArr12 = bArr11;
                                        int c2 = wr8.c(bArr11[i117], bArr11[i117 + 1], bArr11[i117 + 2], bArr12[i117 + 3]);
                                        int i118 = (c2 >> 16) & 255;
                                        int i119 = ((c2 >> 8) & 255) - 128;
                                        int i120 = (c2 & 255) - 128;
                                        arrayList.add(String.format("%06x", Integer.valueOf((et6.i(of4.g(i119, 14075, 10000, i118), 0, 255) << 16) | (et6.i((i118 - ((i120 * 3455) / 10000)) - ((i119 * 7169) / 10000), 0, 255) << 8) | et6.i(of4.g(i120, 17790, 10000, i118), 0, 255))));
                                        i117 += 4;
                                        bArr11 = bArr12;
                                        i26 = i26;
                                        m2 = m2;
                                    }
                                    i22 = i26;
                                    i23 = m2;
                                    StringBuilder s2 = xu0.s("size: ", i115, "x", i116, "\npalette: ");
                                    s2.append(new gp2(", ", (byte) 0).d(arrayList));
                                    s2.append("\n");
                                    String sb = s2.toString();
                                    String str23 = et6.a;
                                    gb5Var = sj2.u(sb.getBytes(StandardCharsets.UTF_8));
                                    str9 = "application/vobsub";
                                }
                            } else {
                                i22 = i26;
                                i23 = m2;
                                str9 = null;
                                gb5Var = null;
                            }
                            str22 = str9;
                        } else {
                            i22 = i26;
                            i23 = m2;
                            if (m3 != 1952807028) {
                                le6.d();
                                return null;
                            }
                            str22 = "text/x-unknown";
                            gb5Var = null;
                        }
                        long j2 = j;
                        if (str22 != null) {
                            s02 s02Var2 = new s02();
                            s02Var2.a = Integer.toString(i24);
                            s02Var2.s = ev3.n(str22);
                            s02Var2.d = str10;
                            s02Var2.x = j2;
                            s02Var2.v = gb5Var;
                            v30Var.d = new t02(s02Var2);
                        }
                        sr4Var2 = sr4Var;
                        i3 = i25;
                        x30Var2 = x30Var3;
                        i4 = i24;
                        i6 = m;
                        i2 = i22;
                        i7 = i23;
                    }
                    i22 = i26;
                    i23 = m2;
                    gb5Var = null;
                    long j22 = j;
                    if (str22 != null) {
                    }
                    sr4Var2 = sr4Var;
                    i3 = i25;
                    x30Var2 = x30Var3;
                    i4 = i24;
                    i6 = m;
                    i2 = i22;
                    i7 = i23;
                } else if (m3 == 1835365492 || m3 == 1769222965) {
                    sr4Var2.N(i26 + 16);
                    if (m3 == 1835365492) {
                        sr4Var2.v();
                        String v = sr4Var2.v();
                        if (v != null) {
                            s02 s02Var3 = new s02();
                            s02Var3.a = Integer.toString(i24);
                            s02Var3.s = ev3.n(v);
                            v30Var.d = new t02(s02Var3);
                        }
                    } else if (m3 == 1769222965) {
                        int A17 = sr4Var2.A();
                        byte[] bArr13 = new byte[A17];
                        sr4Var2.k(0, A17, bArr13);
                        s02 s02Var4 = new s02();
                        s02Var4.a = Integer.toString(i24);
                        s02Var4.s = ev3.n("application/x-itut-t35");
                        s02Var4.v = sj2.u(bArr13);
                        v30Var.d = new t02(s02Var4);
                    }
                } else if (m3 == 1667329389) {
                    s02 s02Var5 = new s02();
                    s02Var5.a = Integer.toString(i24);
                    s02Var5.s = ev3.n("application/x-camera-motion");
                    v30Var.d = new t02(s02Var5);
                }
                i2 = i26;
                i7 = m2;
                i3 = i25;
                x30Var2 = x30Var3;
                i4 = i24;
                i6 = m;
            }
            sr4Var2.N(i2 + i7);
            i25 = i3 + 1;
            x30Var3 = x30Var2;
            i24 = i4;
            m = i6;
            z2 = false;
        }
        return v30Var;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    /* JADX WARN: Code restructure failed: missing block: B:357:0x00ea, code lost:

        if (r29 == 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x00ec, code lost:

        r29 = -9223372036854775807L;
     */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0219 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:506:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0868  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0880  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList j(ax3 ax3Var, r52 r52Var, long j, bl1 bl1Var, boolean z, boolean z2, f42 f42Var, boolean z3) {
        try {
        int i;
        long j2;
        long j3;
        long j4 = 0L;
        int i2 = 0;
        int i3;
        long j5 = 0L;
        long b0;
        long j6;
        int e;
        int i4 = 0;
        ArrayList arrayList;
        int i5;
        ArrayList arrayList2 = null;
        long j7;
        ArrayList arrayList3;
        int i6 = 0;
        int i7;
        String str;
        bx3 e2;
        int i8;
        long j8;
        ax3 ax3Var2 = null;
        long j9;
        int i9;
        String str2 = null;
        uj2 uj2Var;
        uj2 uj2Var2;
        t02 t02Var;
        xl6 xl6Var;
        f42 f42Var2 = null;
        ax3 d;
        Pair create;
        long[] jArr;
        int i10;
        long m;
        bx3 e3;
        int i11 = 0;
        int i12 = 0;
        u30 w30Var;
        boolean z4;
        int i13;
        sr4 sr4Var;
        int i14;
        int i15;
        boolean z5 = false;
        sr4 sr4Var2;
        u30 u30Var;
        long[] jArr2;
        int[] iArr;
        int[] iArr2;
        long[] jArr3;
        int i16;
        int i17;
        String str3;
        long[] jArr4;
        int i18;
        int[] iArr3 = null;
        long[] jArr5 = null;
        boolean z6;
        ArrayList arrayList4 = null;
        int[] iArr4;
        long j10 = 0L;
        int i19;
        int[] iArr5;
        long j11;
        int i20;
        long[] jArr6;
        long j12;
        uj2 uj2Var3;
        int i21;
        long j13;
        int i22;
        long[] jArr7;
        int[] iArr6;
        ArrayList arrayList5;
        int i23;
        int[] iArr7;
        gm6 gm6Var = null;
        long[] jArr8;
        long[] jArr9;
        int[] iArr8;
        boolean z7;
        uj2 uj2Var4;
        int i24;
        int i25;
        long b02;
        ArrayList arrayList6;
        gm6 gm6Var2;
        ax3 ax3Var3 = ax3Var;
        ArrayList arrayList7 = ax3Var3.e;
        ArrayList arrayList8 = new ArrayList();
        int i26 = 0;
        while (i26 < arrayList7.size()) {
            ax3 ax3Var4 = (ax3) arrayList7.get(i26);
            if (ax3Var4.b != 1953653099) {
                arrayList = arrayList7;
                arrayList6 = arrayList8;
                i = i26;
            } else {
                bx3 e4 = ax3Var3.e(1836476516);
                e4.getClass();
                ax3 d2 = ax3Var4.d(1835297121);
                d2.getClass();
                bx3 e5 = d2.e(1751411826);
                e5.getClass();
                sr4 sr4Var3 = e5.c;
                sr4Var3.N(16);
                int m2 = sr4Var3.m();
                int i27 = m2 == 1936684398 ? 1 : m2 == 1986618469 ? 2 : (m2 == 1952807028 || m2 == 1935832172 || m2 == 1937072756 || m2 == 1668047728 || m2 == 1937072752) ? 3 : m2 == 1835365473 ? 5 : -1;
                int i28 = 1;
                i = i26;
                if (i27 == -1) {
                    f42Var2 = f42Var;
                    arrayList = arrayList7;
                    arrayList3 = arrayList8;
                    ax3Var2 = ax3Var4;
                    str2 = "BoxParsers";
                    xl6Var = null;
                    j2 = 0;
                } else {
                    j2 = 0;
                    bx3 e6 = ax3Var4.e(1953196132);
                    e6.getClass();
                    sr4 sr4Var4 = e6.c;
                    sr4Var4.N(8);
                    int e7 = e(sr4Var4.m());
                    sr4Var4.O(e7 != 0 ? 16 : 8);
                    int m3 = sr4Var4.m();
                    sr4Var4.O(4);
                    int i29 = sr4Var4.b;
                    int i30 = e7 == 0 ? 4 : 8;
                    int i31 = 0;
                    while (true) {
                        j3 = -9223372036854775807L;
                        if (i31 >= i30) {
                            sr4Var4.O(i30);
                            break;
                        }
                        if (sr4Var4.a[i29 + i31] != -1) {
                            j4 = e7 == 0 ? sr4Var4.C() : sr4Var4.G();
                        } else {
                            i31++;
                        }
                    }
                    sr4Var4.O(10);
                    int H = sr4Var4.H();
                    sr4Var4.O(4);
                    int m4 = sr4Var4.m();
                    int m5 = sr4Var4.m();
                    sr4Var4.O(4);
                    int m6 = sr4Var4.m();
                    int m7 = sr4Var4.m();
                    if (m4 == 0 && m5 == 65536 && ((m6 == -65536 || m6 == 65536) && m7 == 0)) {
                        i2 = 90;
                    } else if (m4 == 0 && m5 == -65536 && ((m6 == 65536 || m6 == -65536) && m7 == 0)) {
                        i2 = 270;
                    } else if ((m4 == -65536 || m4 == 65536) && m5 == 0 && m6 == 0 && m7 == -65536) {
                        i2 = 180;
                    } else {
                        i3 = 0;
                        sr4Var4.O(16);
                        short x = sr4Var4.x();
                        sr4Var4.O(2);
                        x30 x30Var = new x30(m3, j4, H, i3, (((long) m4) * ((long) m7)) - (((long) m5) * ((long) m6)) >= 0, x, sr4Var4.x());
                        j5 = j != -9223372036854775807L ? j4 : j;
                        long j14 = g(e4.c).c;
                        if (j5 != -9223372036854775807L) {
                            j6 = j14;
                            b0 = -9223372036854775807L;
                        } else {
                            String str4 = et6.a;
                            b0 = et6.b0(j5, 1000000L, j14, RoundingMode.DOWN);
                            j6 = j14;
                        }
                        ax3 d3 = d2.d(1835626086);
                        d3.getClass();
                        ax3 d4 = d3.d(1937007212);
                        d4.getClass();
                        bx3 e8 = d2.e(1835296868);
                        e8.getClass();
                        sr4 sr4Var5 = e8.c;
                        sr4Var5.N(8);
                        e = e(sr4Var5.m());
                        sr4Var5.O(e != 0 ? 8 : 16);
                        long C = sr4Var5.C();
                        int i32 = sr4Var5.b;
                        i4 = e != 0 ? 4 : 8;
                        arrayList = arrayList7;
                        i5 = 0;
                        while (true) {
                            if (i5 < i4) {
                                arrayList2 = arrayList8;
                                j7 = C;
                                sr4Var5.O(i4);
                                break;
                            }
                            i11 = i5;
                            i12 = e;
                            if (sr4Var5.a[i32 + i11] != -1) {
                                long C2 = i12 == 0 ? sr4Var5.C() : sr4Var5.G();
                                if (C2 != 0) {
                                    String str5 = et6.a;
                                    j3 = et6.b0(C2, 1000000L, C, RoundingMode.DOWN);
                                }
                                arrayList2 = arrayList8;
                                j7 = C;
                            } else {
                                arrayList8 = arrayList8;
                                i5 = i11 + 1;
                                e = i12;
                            }
                        }
                        long j15 = j3;
                        int H2 = sr4Var5.H();
                        char c = (char) (((H2 >> 10) & 31) + 96);
                        char c2 = (char) (((H2 >> 5) & 31) + 96);
                        char c3 = (char) ((H2 & 31) + 96);
                        arrayList3 = arrayList2;
                        char[] cArr = {c, c2, c3};
                        i7 = 0;
                        for (i6 = 3; i7 < i6; i6 = 3) {
                            char c4 = cArr[i7];
                            int i33 = i7;
                            if (c4 < 'a' || c4 > 'z') {
                                str = null;
                                break;
                            }
                            i7 = i33 + 1;
                        }
                        str = new String(cArr);
                        e2 = d4.e(1937011556);
                        if (e2 != null) {
                            ak7.f("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                            f42Var2 = f42Var;
                            ax3Var2 = ax3Var4;
                            str2 = "BoxParsers";
                        } else {
                            v30 i34 = i(e2.c, x30Var, str, bl1Var, z2);
                            ax3 d5 = ax3Var4.d(1953654118);
                            if (d5 != null && (e3 = d5.e(1667785072)) != null) {
                                sr4 sr4Var6 = e3.c;
                                sr4Var6.N(8);
                                if (sr4Var6.a() >= 4) {
                                    i8 = sr4Var6.m();
                                    if (!z || (d = ax3Var4.d(1701082227)) == null) {
                                        j8 = j15;
                                        ax3Var2 = ax3Var4;
                                        j9 = b0;
                                        i9 = i8;
                                        str2 = "BoxParsers";
                                    } else {
                                        bx3 e9 = d.e(1701606260);
                                        if (e9 == null) {
                                            j8 = j15;
                                            ax3Var2 = ax3Var4;
                                            j9 = b0;
                                            i9 = i8;
                                            str2 = "BoxParsers";
                                            create = null;
                                        } else {
                                            sr4 sr4Var7 = e9.c;
                                            sr4Var7.N(8);
                                            int e10 = e(sr4Var7.m());
                                            str2 = "BoxParsers";
                                            int E = sr4Var7.E();
                                            ax3Var2 = ax3Var4;
                                            i9 = i8;
                                            wy8.b(E, "Invalid initialCapacity: %s", E >= 0);
                                            long[] jArr10 = new long[E];
                                            wy8.b(E, "Invalid initialCapacity: %s", E >= 0);
                                            long[] jArr11 = new long[E];
                                            j9 = b0;
                                            int i35 = 0;
                                            long[] jArr12 = jArr10;
                                            j8 = j15;
                                            int i36 = 0;
                                            int i37 = 0;
                                            while (i36 < E) {
                                                long G = e10 == i28 ? sr4Var7.G() : sr4Var7.C();
                                                int i38 = i37 + 1;
                                                int i39 = i36;
                                                if (i38 > jArr12.length) {
                                                    int length = jArr12.length;
                                                    if (i38 < 0) {
                                                        gk3.d("cannot store more than MAX_VALUE elements");
                                                        return null;
                                                    }
                                                    int i40 = length + (length >> 1) + 1;
                                                    if (i40 < i38) {
                                                        i40 = Integer.highestOneBit(i37) << 1;
                                                    }
                                                    if (i40 < 0) {
                                                        i40 = Integer.MAX_VALUE;
                                                    }
                                                    jArr12 = Arrays.copyOf(jArr12, i40);
                                                }
                                                long[] jArr13 = jArr12;
                                                jArr12[i37] = G;
                                                int i41 = i37 + 1;
                                                if (e10 == 1) {
                                                    jArr = jArr13;
                                                    i10 = i41;
                                                    m = sr4Var7.u();
                                                } else {
                                                    jArr = jArr13;
                                                    i10 = i41;
                                                    m = sr4Var7.m();
                                                }
                                                int i42 = i35 + 1;
                                                long j16 = m;
                                                if (i42 > jArr11.length) {
                                                    int length2 = jArr11.length;
                                                    if (i42 < 0) {
                                                        gk3.d("cannot store more than MAX_VALUE elements");
                                                        return null;
                                                    }
                                                    int i43 = length2 + (length2 >> 1) + 1;
                                                    if (i43 < i42) {
                                                        i43 = Integer.highestOneBit(i35) << 1;
                                                    }
                                                    if (i43 < 0) {
                                                        i43 = Integer.MAX_VALUE;
                                                    }
                                                    jArr11 = Arrays.copyOf(jArr11, i43);
                                                }
                                                long[] jArr14 = jArr11;
                                                jArr11[i35] = j16;
                                                i35++;
                                                if (sr4Var7.x() != 1) {
                                                    bq2.j("Unsupported media rate.");
                                                    return null;
                                                }
                                                sr4Var7.O(2);
                                                jArr11 = jArr14;
                                                i36 = i39 + 1;
                                                jArr12 = jArr;
                                                i37 = i10;
                                                i28 = 1;
                                            }
                                            uj2 uj2Var5 = uj2.c;
                                            uj2 uj2Var6 = i37 == 0 ? uj2Var5 : new uj2(i37, jArr12);
                                            if (i35 != 0) {
                                                uj2Var5 = new uj2(i35, jArr11);
                                            }
                                            create = Pair.create(uj2Var6, uj2Var5);
                                        }
                                        if (create != null) {
                                            uj2Var2 = (uj2) create.first;
                                            uj2Var = (uj2) create.second;
                                            t02Var = (t02) i34.d;
                                            if (t02Var == null) {
                                                f42Var2 = f42Var;
                                            } else {
                                                int i44 = x30Var.b;
                                                if (i44 != 0) {
                                                    zw3 zw3Var = new zw3(i44);
                                                    s02 a2 = t02Var.a();
                                                    tu3 tu3Var = ((t02) i34.d).m;
                                                    a2.l = tu3Var != null ? tu3Var.a(zw3Var) : new tu3(zw3Var);
                                                    t02Var = new t02(a2);
                                                }
                                                boolean z8 = !Objects.equals(t02Var.t, "text/x-unknown");
                                                wl6 wl6Var = new wl6();
                                                wl6Var.m = true;
                                                wl6Var.n = -1;
                                                wl6Var.a = x30Var.a;
                                                wl6Var.b = i27;
                                                wl6Var.c = j7;
                                                wl6Var.d = j6;
                                                wl6Var.e = j9;
                                                wl6Var.f = j8;
                                                wl6Var.g = t02Var;
                                                wl6Var.h = i34.b;
                                                wl6Var.i = (zl6[]) ((zl6[]) i34.c).clone();
                                                wl6Var.j = i34.a;
                                                wl6Var.k = uj2Var2;
                                                wl6Var.l = uj2Var;
                                                wl6Var.m = z8;
                                                wl6Var.n = i9;
                                                wl6Var.g.getClass();
                                                xl6Var = new xl6(wl6Var);
                                                f42Var2 = f42Var;
                                            }
                                        }
                                    }
                                    uj2Var = null;
                                    uj2Var2 = null;
                                    t02Var = (t02) i34.d;
                                    if (t02Var == null) {
                                    }
                                }
                            }
                            i8 = -1;
                            if (z) {
                            }
                            j8 = j15;
                            ax3Var2 = ax3Var4;
                            j9 = b0;
                            i9 = i8;
                            str2 = "BoxParsers";
                            uj2Var = null;
                            uj2Var2 = null;
                            t02Var = (t02) i34.d;
                            if (t02Var == null) {
                            }
                        }
                        xl6Var = null;
                    }
                    i3 = i2;
                    sr4Var4.O(16);
                    short x2 = sr4Var4.x();
                    sr4Var4.O(2);
                    x30 x30Var2 = new x30(m3, j4, H, i3, (((long) m4) * ((long) m7)) - (((long) m5) * ((long) m6)) >= 0, x2, sr4Var4.x());
                    if (j != -9223372036854775807L) {
                    }
                    long j142 = g(e4.c).c;
                    if (j5 != -9223372036854775807L) {
                    }
                    ax3 d32 = d2.d(1835626086);
                    d32.getClass();
                    ax3 d42 = d32.d(1937007212);
                    d42.getClass();
                    bx3 e82 = d2.e(1835296868);
                    e82.getClass();
                    sr4 sr4Var52 = e82.c;
                    sr4Var52.N(8);
                    e = e(sr4Var52.m());
                    sr4Var52.O(e != 0 ? 8 : 16);
                    long C3 = sr4Var52.C();
                    int i322 = sr4Var52.b;
                    if (e != 0) {
                    }
                    arrayList = arrayList7;
                    i5 = 0;
                    while (true) {
                        if (i5 >= i4) {
                            break;
                        }
                        arrayList8 = arrayList8;
                        i5 = i11 + 1;
                        e = i12;
                    }
                    long j152 = j3;
                    int H22 = sr4Var52.H();
                    char c5 = (char) (((H22 >> 10) & 31) + 96);
                    char c22 = (char) (((H22 >> 5) & 31) + 96);
                    char c32 = (char) ((H22 & 31) + 96);
                    arrayList3 = arrayList2;
                    char[] cArr2 = {c5, c22, c32};
                    i7 = 0;
                    while (i7 < i6) {
                    }
                    str = new String(cArr2);
                    e2 = d42.e(1937011556);
                    if (e2 != null) {
                    }
                    xl6Var = null;
                }
                xl6 xl6Var2 = (xl6) f42Var2.apply(xl6Var);
                if (xl6Var2 == null) {
                    arrayList6 = arrayList3;
                } else {
                    t02 t02Var2 = xl6Var2.g;
                    ax3 d6 = ax3Var2.d(1835297121);
                    d6.getClass();
                    ax3 d7 = d6.d(1835626086);
                    d7.getClass();
                    ax3 d8 = d7.d(1937007212);
                    d8.getClass();
                    bx3 e11 = d8.e(1937011578);
                    if (e11 != null) {
                        w30Var = new tx(e11, t02Var2);
                    } else {
                        bx3 e12 = d8.e(1937013298);
                        if (e12 == null) {
                            throw wr4.a("Track has no sample table size information", null);
                        }
                        w30Var = new w30(e12);
                    }
                    int b = w30Var.b();
                    if (b == 0) {
                        gm6Var2 = new gm6(xl6Var2, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
                        arrayList6 = arrayList3;
                    } else {
                        if (xl6Var2.b == 2) {
                            long j17 = xl6Var2.f;
                            if (j17 > j2) {
                                s02 a3 = t02Var2.a();
                                a3.a(b / (j17 / 1000000.0f));
                                t02 t02Var3 = new t02(a3);
                                wl6 a4 = xl6Var2.a();
                                a4.g = t02Var3;
                                xl6Var2 = new xl6(a4);
                            }
                        }
                        t02 t02Var4 = xl6Var2.g;
                        bx3 e13 = d8.e(1937007471);
                        if (e13 == null) {
                            e13 = d8.e(1668232756);
                            e13.getClass();
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        sr4 sr4Var8 = e13.c;
                        bx3 e14 = d8.e(1937011555);
                        e14.getClass();
                        sr4 sr4Var9 = e14.c;
                        bx3 e15 = d8.e(1937011827);
                        e15.getClass();
                        sr4 sr4Var10 = e15.c;
                        bx3 e16 = d8.e(1937011571);
                        sr4 sr4Var11 = e16 != null ? e16.c : null;
                        bx3 e17 = d8.e(1668576371);
                        sr4 sr4Var12 = e17 != null ? e17.c : null;
                        s30 s30Var = new s30(sr4Var9, sr4Var8, z4);
                        sr4Var10.N(12);
                        int E2 = sr4Var10.E() - 1;
                        int E3 = sr4Var10.E();
                        int E4 = sr4Var10.E();
                        if (sr4Var12 != null) {
                            sr4Var12.N(12);
                            i13 = sr4Var12.E();
                        } else {
                            i13 = 0;
                        }
                        if (sr4Var11 != null) {
                            sr4Var11.N(12);
                            i14 = sr4Var11.E();
                            if (i14 > 0) {
                                i15 = sr4Var11.E() - 1;
                                sr4Var = sr4Var11;
                                int a5 = w30Var.a();
                                String str6 = t02Var4.t;
                                z5 = a5 == -1 && ("audio/raw".equals(str6) || "audio/g711-mlaw".equals(str6) || "audio/g711-alaw".equals(str6)) && E2 == 0 && i13 == 0 && i14 == 0;
                                ArrayList arrayList9 = new ArrayList();
                                boolean z9 = sr4Var != null;
                                if (z5) {
                                    if (z3) {
                                        sr4Var2 = sr4Var12;
                                        iArr2 = new int[0];
                                        jArr3 = new long[0];
                                        u30Var = w30Var;
                                        jArr2 = new long[0];
                                        iArr = new int[0];
                                    } else {
                                        sr4Var2 = sr4Var12;
                                        u30Var = w30Var;
                                        jArr2 = new long[b];
                                        iArr = new int[b];
                                        iArr2 = new int[b];
                                        jArr3 = new long[b];
                                    }
                                    int i45 = i13;
                                    sr4 sr4Var13 = sr4Var;
                                    long j18 = j2;
                                    long j19 = j18;
                                    long j20 = j19;
                                    int i46 = 0;
                                    int i47 = 0;
                                    int i48 = 0;
                                    int i49 = 0;
                                    int i50 = 0;
                                    while (true) {
                                        if (i46 >= b) {
                                            i16 = E2;
                                            i17 = E3;
                                            str3 = str2;
                                            jArr4 = jArr3;
                                            i18 = i49;
                                            iArr3 = iArr;
                                            jArr5 = jArr2;
                                            break;
                                        }
                                        int i51 = i49;
                                        boolean z10 = true;
                                        while (i51 == 0) {
                                            z10 = s30Var.a();
                                            if (!z10) {
                                                break;
                                            }
                                            int i52 = E2;
                                            long j21 = s30Var.d;
                                            i51 = s30Var.c;
                                            j20 = j21;
                                            E2 = i52;
                                            E3 = E3;
                                            b = b;
                                        }
                                        int i53 = b;
                                        i16 = E2;
                                        i17 = E3;
                                        if (z10) {
                                            String str7 = str2;
                                            if (sr4Var2 != null) {
                                                int i54 = i47;
                                                int i55 = i45;
                                                while (i50 == 0 && i55 > 0) {
                                                    i50 = sr4Var2.E();
                                                    i54 = sr4Var2.m();
                                                    i55--;
                                                }
                                                i50--;
                                                i45 = i55;
                                                i47 = i54;
                                            }
                                            int c6 = u30Var.c();
                                            int[] iArr9 = iArr;
                                            s30 s30Var2 = s30Var;
                                            long j22 = c6;
                                            j19 += j22;
                                            if (c6 > i48) {
                                                i48 = c6;
                                            }
                                            if (z3) {
                                                jArr6 = jArr2;
                                            } else {
                                                jArr2[i46] = j20;
                                                iArr9[i46] = c6;
                                                jArr6 = jArr2;
                                                jArr3[i46] = j18 + i47;
                                                iArr2[i46] = sr4Var13 == null ? 1 : 0;
                                                if (i46 == i15) {
                                                    iArr2[i46] = 1;
                                                    arrayList9.add(Integer.valueOf(i46));
                                                }
                                            }
                                            if (sr4Var13 != null && i46 == i15 && i14 - 1 > 0) {
                                                i15 = sr4Var13.E() - 1;
                                            }
                                            j18 += E4;
                                            int i56 = i17 - 1;
                                            if (i56 == 0 && i16 > 0) {
                                                i56 = sr4Var10.E();
                                                i16--;
                                                E4 = sr4Var10.m();
                                            }
                                            j20 += j22;
                                            i49 = i51 - 1;
                                            i46++;
                                            s30Var = s30Var2;
                                            iArr = iArr9;
                                            jArr2 = jArr6;
                                            E3 = i56;
                                            str2 = str7;
                                            E2 = i16;
                                            b = i53;
                                        } else {
                                            str3 = str2;
                                            ak7.f(str3, "Unexpected end of chunk data");
                                            if (z3) {
                                                jArr4 = jArr3;
                                                jArr5 = jArr2;
                                                b = i46;
                                                iArr3 = iArr;
                                            } else {
                                                long[] copyOf = Arrays.copyOf(jArr2, i46);
                                                int[] copyOf2 = Arrays.copyOf(iArr, i46);
                                                long[] copyOf3 = Arrays.copyOf(jArr3, i46);
                                                iArr2 = Arrays.copyOf(iArr2, i46);
                                                jArr4 = copyOf3;
                                                jArr5 = copyOf;
                                                iArr3 = copyOf2;
                                                b = i46;
                                            }
                                            i18 = i51;
                                        }
                                    }
                                    long j23 = j18 + i47;
                                    if (sr4Var2 != null) {
                                        for (int i57 = i45; i57 > 0; i57--) {
                                            if (sr4Var2.E() != 0) {
                                                z6 = false;
                                                break;
                                            }
                                            sr4Var2.m();
                                        }
                                    }
                                    z6 = true;
                                    if (i14 == 0 && i17 == 0 && i18 == 0 && i16 == 0 && i50 == 0 && z6) {
                                        arrayList4 = arrayList9;
                                        iArr4 = iArr2;
                                    } else {
                                        StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                        arrayList4 = arrayList9;
                                        iArr4 = iArr2;
                                        xu0.w(sb, xl6Var2.a, ": remainingSynchronizationSamples ", i14, ", remainingSamplesAtTimestampDelta ");
                                        xu0.w(sb, i17, ", remainingSamplesInChunk ", i18, ", remainingTimestampDeltaChanges ");
                                        sb.append(i16);
                                        sb.append(", remainingSamplesAtTimestampOffset ");
                                        sb.append(i50);
                                        sb.append(!z6 ? ", ctts invalid" : "");
                                        ak7.f(str3, sb.toString());
                                    }
                                    j10 = j23;
                                    i19 = i48;
                                    iArr5 = iArr4;
                                    j11 = j19;
                                    i20 = b;
                                } else {
                                    int i58 = s30Var.a;
                                    long[] jArr15 = new long[i58];
                                    int[] iArr10 = new int[i58];
                                    while (s30Var.a()) {
                                        int i59 = s30Var.b;
                                        jArr15[i59] = s30Var.d;
                                        iArr10[i59] = s30Var.c;
                                    }
                                    long j24 = E4;
                                    int max = Math.max(1, 8192 / a5);
                                    i20 = 0;
                                    for (int i60 = 0; i60 < i58; i60++) {
                                        i20 += et6.g(iArr10[i60], max);
                                    }
                                    jArr5 = new long[i20];
                                    iArr3 = new int[i20];
                                    jArr4 = new long[i20];
                                    int[] iArr11 = new int[i20];
                                    int i61 = 0;
                                    int i62 = 0;
                                    int i63 = 0;
                                    int i64 = 0;
                                    int i65 = 0;
                                    while (i62 < i58) {
                                        int i66 = iArr10[i62];
                                        long j25 = jArr15[i62];
                                        int i67 = i65;
                                        int i68 = i58;
                                        int i69 = i64;
                                        int i70 = i67;
                                        int i71 = i61;
                                        int i72 = i66;
                                        while (i72 > 0) {
                                            int min = Math.min(max, i72);
                                            jArr5[i70] = j25;
                                            int i73 = i72;
                                            int i74 = a5 * min;
                                            iArr3[i70] = i74;
                                            i71 += i74;
                                            i69 = Math.max(i69, i74);
                                            long j26 = j24;
                                            jArr4[i70] = j26 * i63;
                                            iArr11[i70] = 1;
                                            j25 += iArr3[i70];
                                            i63 += min;
                                            i72 = i73 - min;
                                            i70++;
                                            iArr10 = iArr10;
                                            j24 = j26;
                                        }
                                        i62++;
                                        int i75 = i70;
                                        i64 = i69;
                                        i58 = i68;
                                        i65 = i75;
                                        i61 = i71;
                                    }
                                    long j27 = j24 * i63;
                                    j11 = i61;
                                    if (z3) {
                                        jArr5 = new long[0];
                                        iArr3 = new int[0];
                                        jArr4 = new long[0];
                                        iArr11 = new int[0];
                                    }
                                    j10 = j27;
                                    iArr5 = iArr11;
                                    i19 = i64;
                                    arrayList4 = arrayList9;
                                }
                                long[] jArr16 = jArr5;
                                int[] iArr12 = iArr3;
                                j12 = xl6Var2.f;
                                if (j12 > j2) {
                                    long b03 = et6.b0(j11 << 3, 1000000L, j12, RoundingMode.HALF_DOWN);
                                    if (b03 > j2 && b03 < 2147483647L) {
                                        s02 a6 = t02Var4.a();
                                        a6.i = (int) b03;
                                        t02 t02Var5 = new t02(a6);
                                        wl6 a7 = xl6Var2.a();
                                        a7.g = t02Var5;
                                        xl6Var2 = new xl6(a7);
                                    }
                                }
                                int i76 = xl6Var2.b;
                                long j28 = xl6Var2.c;
                                t02 t02Var6 = xl6Var2.g;
                                uj2 uj2Var7 = xl6Var2.j;
                                uj2Var3 = xl6Var2.i;
                                RoundingMode roundingMode = RoundingMode.DOWN;
                                long b04 = et6.b0(j10, 1000000L, j28, roundingMode);
                                int[] e18 = wr8.e(arrayList4);
                                if (uj2Var3 != null) {
                                    if (!z3) {
                                        et6.a0(jArr4, j28);
                                    }
                                    gm6Var = new gm6(xl6Var2, jArr16, iArr12, i19, jArr4, iArr5, e18, z9, b04, i20);
                                } else {
                                    long[] jArr17 = jArr4;
                                    int i77 = uj2Var3.b;
                                    if (z3) {
                                        uj2Var7.getClass();
                                        if (i77 == 1 && uj2Var3.a(0) == j2) {
                                            b02 = et6.b0(j10 - uj2Var7.a(0), 1000000L, xl6Var2.c, roundingMode);
                                        } else {
                                            long j29 = j2;
                                            for (int i78 = 0; i78 < i77; i78++) {
                                                if (uj2Var7.a(i78) != -1) {
                                                    j29 = uj2Var3.a(i78) + j29;
                                                }
                                            }
                                            b02 = et6.b0(j29, 1000000L, xl6Var2.d, RoundingMode.DOWN);
                                        }
                                        gm6Var = new gm6(xl6Var2, jArr16, iArr12, i19, jArr17, iArr5, e18, z9, b02, i20);
                                    } else {
                                        if (i77 == 1 && i76 == 1 && jArr17.length >= 2) {
                                            uj2Var7.getClass();
                                            long a8 = uj2Var7.a(0);
                                            j13 = -1;
                                            long b05 = a8 + et6.b0(uj2Var3.a(0), xl6Var2.c, xl6Var2.d, roundingMode);
                                            int length3 = jArr17.length - 1;
                                            int i79 = et6.i(4, 0, length3);
                                            int i80 = et6.i(jArr17.length - 4, 0, length3);
                                            if (jArr17[0] <= a8 && a8 < jArr17[i79] && jArr17[i80] < b05 && b05 <= j10 + 2) {
                                                long max2 = Math.max(j2, j10 - b05);
                                                long b06 = et6.b0(a8 - jArr17[0], t02Var6.P, xl6Var2.c, roundingMode);
                                                long b07 = et6.b0(max2, t02Var6.P, xl6Var2.c, roundingMode);
                                                if ((b06 != j2 || b07 != j2) && b06 <= 2147483647L && b07 <= 2147483647L) {
                                                    r52Var.a = (int) b06;
                                                    r52Var.b = (int) b07;
                                                    et6.a0(jArr17, j28);
                                                    gm6Var = new gm6(xl6Var2, jArr16, iArr12, i19, jArr17, iArr5, e18, z9, et6.b0(uj2Var3.a(0), 1000000L, xl6Var2.d, roundingMode), i20);
                                                }
                                            }
                                            i21 = i20;
                                            i22 = 1;
                                        } else {
                                            i21 = i20;
                                            j13 = -1;
                                            i22 = 1;
                                        }
                                        if (i77 == i22 && uj2Var3.a(0) == 0) {
                                            uj2Var7.getClass();
                                            long a9 = uj2Var7.a(0);
                                            for (int i81 = 0; i81 < jArr17.length; i81++) {
                                                jArr17[i81] = et6.b0(jArr17[i81] - a9, 1000000L, xl6Var2.c, RoundingMode.DOWN);
                                            }
                                            gm6Var = new gm6(xl6Var2, jArr16, iArr12, i19, jArr17, iArr5, e18, z9, et6.b0(j10 - a9, 1000000L, xl6Var2.c, RoundingMode.DOWN), i21);
                                        } else {
                                            long[] jArr18 = jArr17;
                                            long[] jArr19 = jArr16;
                                            int[] iArr13 = iArr5;
                                            int i82 = i21;
                                            boolean z11 = i76 == 1;
                                            int[] iArr14 = new int[i77];
                                            int[] iArr15 = new int[i77];
                                            uj2Var7.getClass();
                                            int i83 = 0;
                                            int i84 = 0;
                                            int i85 = 0;
                                            boolean z12 = false;
                                            while (i85 < i77) {
                                                int[] iArr16 = iArr13;
                                                long a10 = uj2Var7.a(i85);
                                                if (a10 != j13) {
                                                    i24 = i85;
                                                    boolean z13 = z12;
                                                    long b08 = et6.b0(uj2Var3.a(i85), xl6Var2.c, xl6Var2.d, RoundingMode.DOWN) + a10;
                                                    uj2Var4 = uj2Var3;
                                                    iArr14[i24] = et6.f(jArr18, a10, true);
                                                    int b2 = et6.b(jArr18, b08, z11);
                                                    z7 = z11;
                                                    int i86 = b2 - 1;
                                                    int i87 = 0;
                                                    for (int i88 = b2; i88 < jArr18.length; i88++) {
                                                        if (jArr18[i88] >= b08) {
                                                            i87++;
                                                            if (i87 > t02Var6.v) {
                                                                break;
                                                            }
                                                        } else {
                                                            i86 = i88;
                                                        }
                                                    }
                                                    iArr15[i24] = i86 + 1;
                                                    int i89 = iArr14[i24];
                                                    while (true) {
                                                        i25 = iArr14[i24];
                                                        if (i25 <= 0 || (iArr16[i25] & 1) != 0) {
                                                            break;
                                                        }
                                                        iArr14[i24] = i25 - 1;
                                                    }
                                                    if (i25 == 0 && (iArr16[0] & 1) == 0) {
                                                        iArr14[i24] = i89;
                                                        while (true) {
                                                            int i90 = iArr14[i24];
                                                            if (i90 >= iArr15[i24] || (iArr16[i90] & 1) != 0) {
                                                                break;
                                                            }
                                                            iArr14[i24] = i90 + 1;
                                                        }
                                                    }
                                                    int i91 = iArr15[i24];
                                                    int i92 = iArr14[i24];
                                                    int i93 = (i91 - i92) + i83;
                                                    z12 = z13 | (i84 != i92);
                                                    i84 = i91;
                                                    i83 = i93;
                                                } else {
                                                    z7 = z11;
                                                    uj2Var4 = uj2Var3;
                                                    i24 = i85;
                                                }
                                                i85 = i24 + 1;
                                                uj2Var3 = uj2Var4;
                                                z11 = z7;
                                                iArr13 = iArr16;
                                            }
                                            uj2 uj2Var8 = uj2Var3;
                                            int[] iArr17 = iArr13;
                                            boolean z14 = z12 | (i83 != i82);
                                            if (z14) {
                                                arrayList5 = new ArrayList();
                                                iArr7 = new int[i83];
                                                iArr6 = new int[i83];
                                                jArr7 = new long[i83];
                                                i23 = 0;
                                            } else {
                                                jArr7 = jArr19;
                                                iArr6 = iArr12;
                                                arrayList5 = arrayList4;
                                                i23 = i19;
                                                iArr7 = iArr17;
                                            }
                                            long[] jArr20 = new long[i83];
                                            int i94 = i23;
                                            int i95 = 0;
                                            boolean z15 = false;
                                            int i96 = 0;
                                            long j30 = 0;
                                            while (i95 < i77) {
                                                long a11 = uj2Var7.a(i95);
                                                int i97 = i77;
                                                int i98 = iArr14[i95];
                                                long[] jArr21 = jArr18;
                                                int i99 = iArr15[i95];
                                                if (z14) {
                                                    jArr9 = jArr20;
                                                    int i100 = i99 - i98;
                                                    System.arraycopy(jArr19, i98, jArr7, i96, i100);
                                                    System.arraycopy(iArr12, i98, iArr6, i96, i100);
                                                    jArr8 = jArr19;
                                                    iArr8 = iArr17;
                                                    System.arraycopy(iArr8, i98, iArr7, i96, i100);
                                                } else {
                                                    jArr8 = jArr19;
                                                    jArr9 = jArr20;
                                                    iArr8 = iArr17;
                                                }
                                                int i101 = i94;
                                                while (i98 < i99) {
                                                    int i102 = i98;
                                                    int[] iArr18 = iArr8;
                                                    long j31 = xl6Var2.d;
                                                    RoundingMode roundingMode2 = RoundingMode.DOWN;
                                                    long b09 = et6.b0(j30, 1000000L, j31, roundingMode2);
                                                    long b010 = et6.b0(jArr21[i102] - a11, 1000000L, xl6Var2.c, roundingMode2);
                                                    if (b010 < 0) {
                                                        z15 = true;
                                                    }
                                                    jArr9[i96] = b09 + b010;
                                                    if (z14 && iArr6[i96] > i101) {
                                                        i101 = iArr12[i102];
                                                    }
                                                    if (z14 && !z9 && (iArr7[i96] & 1) != 0) {
                                                        arrayList5.add(Integer.valueOf(i96));
                                                    }
                                                    i96++;
                                                    i98 = i102 + 1;
                                                    iArr8 = iArr18;
                                                }
                                                iArr17 = iArr8;
                                                uj2 uj2Var9 = uj2Var8;
                                                j30 = uj2Var9.a(i95) + j30;
                                                i95++;
                                                uj2Var8 = uj2Var9;
                                                i94 = i101;
                                                i77 = i97;
                                                jArr20 = jArr9;
                                                jArr19 = jArr8;
                                                jArr18 = jArr21;
                                            }
                                            long[] jArr22 = jArr20;
                                            long b011 = et6.b0(j30, 1000000L, xl6Var2.d, RoundingMode.DOWN);
                                            if (z15) {
                                                s02 a12 = t02Var6.a();
                                                a12.y = true;
                                                t02 t02Var7 = new t02(a12);
                                                wl6 a13 = xl6Var2.a();
                                                a13.g = t02Var7;
                                                xl6Var2 = new xl6(a13);
                                            }
                                            gm6Var = new gm6(xl6Var2, jArr7, iArr6, i94, jArr22, iArr7, wr8.e(arrayList5), z9, b011, jArr7.length);
                                        }
                                    }
                                }
                                arrayList6 = arrayList3;
                                gm6Var2 = gm6Var;
                            } else {
                                sr4Var = null;
                            }
                        } else {
                            sr4Var = sr4Var11;
                            i14 = 0;
                        }
                        i15 = -1;
                        int a52 = w30Var.a();
                        String str62 = t02Var4.t;
                        if (a52 == -1) {
                        }
                        ArrayList arrayList92 = new ArrayList();
                        if (sr4Var != null) {
                        }
                        if (z5) {
                        }
                        long[] jArr162 = jArr5;
                        int[] iArr122 = iArr3;
                        j12 = xl6Var2.f;
                        if (j12 > j2) {
                        }
                        int i762 = xl6Var2.b;
                        long j282 = xl6Var2.c;
                        t02 t02Var62 = xl6Var2.g;
                        uj2 uj2Var72 = xl6Var2.j;
                        uj2Var3 = xl6Var2.i;
                        RoundingMode roundingMode3 = RoundingMode.DOWN;
                        long b042 = et6.b0(j10, 1000000L, j282, roundingMode3);
                        int[] e182 = wr8.e(arrayList4);
                        if (uj2Var3 != null) {
                        }
                        arrayList6 = arrayList3;
                        gm6Var2 = gm6Var;
                    }
                    arrayList6.add(gm6Var2);
                }
            }
            i26 = i + 1;
            ax3Var3 = ax3Var;
            arrayList8 = arrayList6;
            arrayList7 = arrayList;
        }
        return arrayList8;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01af, code lost:

        if (r12 != 1684108385) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01b1, code lost:

        r8 = r10;
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b3, code lost:

        r1.O(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01a8, code lost:

        r3 = r1.w(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x019c, code lost:

        r0 = r1.w(r14 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01b9, code lost:

        if (r0 == null) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01bb, code lost:

        if (r3 == null) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01be, code lost:

        if (r8 == (-1)) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01c0, code lost:

        r1.N(r8);
        r1.O(16);
        r8 = new am2(r0, r3, r1.w(r9 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x020c, code lost:

        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0296, code lost:

        ak7.b("MetadataUtil", "Skipped unknown metadata entry: ".concat(cx3.a(r10)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02a1, code lost:

        r1.N(r13);
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01d6, code lost:

        r3 = 16777215 & r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01dd, code lost:

        if (r3 != 6516084) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01df, code lost:

        r0 = r1.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01e7, code lost:

        if (r1.m() != 1684108385) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01e9, code lost:

        r1.O(8);
        r0 = r1.w(r0 - 16);
        r8 = new hw0("und", r0, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01ff, code lost:

        ak7.f("MetadataUtil", "Failed to parse comment attribute: ".concat(cx3.a(r10)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0212, code lost:

        if (r3 == 7233901) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0217, code lost:

        if (r3 == 7631467) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x021c, code lost:

        if (r3 == 6516589) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0221, code lost:

        if (r3 == 7828084) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0226, code lost:

        if (r3 != 6578553) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0228, code lost:

        r8 = dw8.e(r10, r1, "TDRC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0233, code lost:

        if (r3 != 4280916) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0235, code lost:

        r8 = dw8.e(r10, r1, "TPE1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:

        r1.N(r7);
        r7 = r7 + r13;
        r1.O(r0);
        r6 = new java.util.ArrayList();
        r11 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0240, code lost:

        if (r3 != 7630703) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0242, code lost:

        r8 = dw8.e(r10, r1, "TSSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x024d, code lost:

        if (r3 != 6384738) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x024f, code lost:

        r8 = dw8.e(r10, r1, "TALB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0259, code lost:

        if (r3 != 7108978) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x025b, code lost:

        r8 = dw8.e(r10, r1, "USLT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:

        r13 = r1.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0265, code lost:

        if (r3 != 6776174) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0267, code lost:

        r8 = dw8.e(r10, r1, "TCON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x026f, code lost:

        if (r3 != 6779504) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0271, code lost:

        r8 = dw8.e(r10, r1, "TIT1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x027b, code lost:

        if (r3 != 7173742) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x027d, code lost:

        r8 = dw8.e(r10, r1, "MVNM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0287, code lost:

        if (r3 != 7173737) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:

        if (r13 >= r7) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0289, code lost:

        r0 = dw8.d(r10, "MVIN", r1, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0291, code lost:

        r1.N(r13);
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02a6, code lost:

        r8 = dw8.e(r10, r1, "TCOM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02ad, code lost:

        r8 = dw8.e(r10, r1, "TIT2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02c1, code lost:

        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02c2, code lost:

        r1.N(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x02c5, code lost:

        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:

        r10 = r1.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02ca, code lost:

        if (r6.isEmpty() != false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02cc, code lost:

        r12 = new tu3(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:

        if (r10 >= r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:

        ak7.f("MetadataUtil", "Skipped empty metadata entry");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:

        r8 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x02b6, code lost:

        if (r8 == null) goto L249;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x02b8, code lost:

        r6.add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x02bb, code lost:

        r0 = 8;
        r11 = 1;
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:

        r13 = r13 + r10;
        r10 = r1.m();
        r8 = (r10 >> 24) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:

        if ((r13 - r1.b) >= r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0077, code lost:

        ak7.f("MetadataUtil", "Skipped empty metadata entry: ".concat(cx3.a(r10)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:

        r1.N(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008d, code lost:

        if (r8 == 169) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:

        if (r8 == 253) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0096, code lost:

        if (r10 != 1735291493) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0098, code lost:

        r3 = ni2.a(dw8.c(r1) - r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a1, code lost:

        if (r3 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a3, code lost:

        r8 = new ie6("TCON", r12, sj2.u(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x02b3, code lost:

        r1.N(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ae, code lost:

        ak7.f("MetadataUtil", "Failed to parse standard genre code");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f0, code lost:

        r8 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b7, code lost:

        if (r10 != 1684632427) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b9, code lost:

        r8 = dw8.b(r10, r1, "TPOS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c4, code lost:

        if (r10 != 1953655662) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c6, code lost:

        r8 = dw8.b(r10, r1, "TRCK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d1, code lost:

        if (r10 != 1953329263) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d3, code lost:

        r8 = dw8.d(r10, "TBPM", r1, r11, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00df, code lost:

        if (r10 != 1668311404) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e1, code lost:

        r8 = dw8.d(r10, "TCMP", r1, r11, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ec, code lost:

        if (r10 != 1668249202) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ee, code lost:

        if (r25 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f3, code lost:

        r8 = dw8.a(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00fd, code lost:

        if (r10 != 1631670868) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ff, code lost:

        r8 = dw8.e(r10, r1, "TPE2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x010a, code lost:

        if (r10 != 1936682605) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x010c, code lost:

        r8 = dw8.e(r10, r1, "TSOT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0117, code lost:

        if (r10 != 1936679276) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0119, code lost:

        r8 = dw8.e(r10, r1, "TSOA");
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0124, code lost:

        if (r10 != 1936679282) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0126, code lost:

        r8 = dw8.e(r10, r1, "TSOP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0131, code lost:

        if (r10 != 1936679265) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0133, code lost:

        r8 = dw8.e(r10, r1, "TSO2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x013e, code lost:

        if (r10 != 1936679791) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0140, code lost:

        r8 = dw8.e(r10, r1, "TSOC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014b, code lost:

        if (r10 != 1920233063) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014d, code lost:

        r8 = dw8.d(r10, "ITUNESADVISORY", r1, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0159, code lost:

        if (r10 != 1885823344) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x015b, code lost:

        r8 = dw8.d(r10, "ITUNESGAPLESS", r1, false, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0167, code lost:

        if (r10 != 1936683886) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0169, code lost:

        r8 = dw8.e(r10, r1, "TVSHOWSORT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0174, code lost:

        if (r10 != 1953919848) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0176, code lost:

        r8 = dw8.e(r10, r1, "TVSHOW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0181, code lost:

        if (r10 != 757935405) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0183, code lost:

        r0 = r12;
        r3 = r0;
        r8 = -1;
        r9 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0187, code lost:

        r10 = r1.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0189, code lost:

        if (r10 >= r13) goto L250;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x018b, code lost:

        r14 = r1.m();
        r12 = r1.m();
        r1.O(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x019a, code lost:

        if (r12 != 1835360622) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01a6, code lost:

        if (r12 != 1851878757) goto L252;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:212:0x036a  */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static tu3 k(bx3 bx3Var, boolean z) {
        int i;
        tu3 tu3Var;
        tu3 b = null;
        tu3 tu3Var2;
        tu3 tu3Var3;
        int i2;
        sr4 sr4Var = bx3Var.c;
        int i3 = 8;
        sr4Var.N(8);
        tu3 tu3Var4 = new tu3(new su3[0]);
        while (sr4Var.a() >= i3) {
            int i4 = sr4Var.b;
            int m = sr4Var.m();
            int m2 = sr4Var.m();
            boolean z2 = true;
            String str = null;
            if (m2 == 1835365473) {
                sr4Var.N(i4);
                int i5 = i4 + m;
                sr4Var.O(i3);
                a(sr4Var);
                while (true) {
                    int i6 = sr4Var.b;
                    if (i6 >= i5) {
                        break;
                    }
                    int m3 = sr4Var.m();
                    if (sr4Var.m() == 1768715124) {
                        break;
                    }
                    sr4Var.N(i6 + m3);
                    i3 = 8;
                    z2 = true;
                    str = null;
                }
                tu3 tu3Var5 = null;
                tu3Var4 = tu3Var4.b(tu3Var5);
                i = 8;
            } else {
                if (m2 == 1936553057) {
                    sr4Var.N(i4);
                    int i7 = i4 + m;
                    sr4Var.O(12);
                    while (true) {
                        int i8 = sr4Var.b;
                        if (i8 >= i7) {
                            i = 8;
                            break;
                        }
                        int m4 = sr4Var.m();
                        if (sr4Var.m() != 1935766900) {
                            sr4Var.N(i8 + m4);
                        } else if (m4 < 16) {
                            tu3Var3 = null;
                            i = 8;
                        } else {
                            sr4Var.O(4);
                            int i9 = -1;
                            int i10 = 0;
                            for (int i11 = 0; i11 < 2; i11++) {
                                int A = sr4Var.A();
                                int A2 = sr4Var.A();
                                if (A == 0) {
                                    i9 = A2;
                                } else if (A == 1) {
                                    i10 = A2;
                                }
                            }
                            if (i9 == 12) {
                                i2 = 240;
                            } else if (i9 == 13) {
                                i2 = 120;
                            } else if (i9 != 21) {
                                i2 = -2147483647;
                            } else {
                                i = 8;
                                if (sr4Var.a() >= 8 && sr4Var.b + 8 <= i7) {
                                    int m5 = sr4Var.m();
                                    int m6 = sr4Var.m();
                                    if (m5 >= 12 && m6 == 1936877170) {
                                        i2 = sr4Var.B();
                                        if (i2 != -2147483647) {
                                            tu3Var3 = new tu3(new pw5(i2, i10));
                                        }
                                    }
                                }
                                i2 = -2147483647;
                                if (i2 != -2147483647) {
                                }
                            }
                            i = 8;
                            if (i2 != -2147483647) {
                            }
                        }
                    }
                    tu3Var3 = null;
                    b = tu3Var4.b(tu3Var3);
                } else {
                    i = 8;
                    if (m2 == -1451722374) {
                        short x = sr4Var.x();
                        sr4Var.O(2);
                        String y = sr4Var.y(x, StandardCharsets.UTF_8);
                        int max = Math.max(y.lastIndexOf(43), y.lastIndexOf(45));
                        try {
                            tu3Var2 = new tu3(new gx3(Float.parseFloat(y.substring(0, max)), Float.parseFloat(y.substring(max, y.length() - 1))));
                        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                            tu3Var2 = null;
                        }
                        b = tu3Var4.b(tu3Var2);
                    } else if (m2 == 1667788908) {
                        try {
                            sr4Var.O(5);
                            int m7 = sr4Var.m();
                            ArrayList arrayList = new ArrayList();
                            for (int i12 = 0; i12 < m7; i12++) {
                                long u = sr4Var.u() / 10000;
                                if (u < 0) {
                                    u = -9223372036854775807L;
                                }
                                tu3Var = null;
                                try {
                                    arrayList.add(new xd0(u, -9223372036854775807L, false, new cr2(null, sr4Var.y(sr4Var.A(), StandardCharsets.UTF_8))));
                                } catch (IndexOutOfBoundsException unused2) {
                                }
                            }
                            tu3Var = null;
                            if (!arrayList.isEmpty()) {
                                tu3Var = new tu3(arrayList);
                            }
                        } catch (IndexOutOfBoundsException unused3) {
                            tu3Var = null;
                        }
                        b = tu3Var4.b(tu3Var);
                    }
                }
                tu3Var4 = b;
            }
            sr4Var.N(i4 + m);
            i3 = i;
        }
        return tu3Var4;
    }
}
