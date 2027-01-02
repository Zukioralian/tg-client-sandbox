package org.telegram.ui.Opexgram;
import android.util.Pair;
import android.util.SparseArray;
import androidx.car.app.navigation.model.Maneuver;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.telegram.tgnet.ConnectionsManager;

public final class xb1 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final mt6 c = new mt6();
    public zd7 d;
    public byte e;
    public int f;
    public long g;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x063d, code lost:

        if (r4 == 0) goto L432;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x0672, code lost:

        r23 = r0;
        r17 = r3;
        r5 = r4;
        r18 = r6;
        r21 = r11;
        r40 = r12;
        r3 = -1;
        r4 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:465:0x0670, code lost:

        if (r4 != 0) goto L401;
     */
    /* JADX WARN: Code restructure failed: missing block: B:617:0x0a4b, code lost:

        if (r3.u() == r6.getLeastSignificantBits()) goto L544;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0aa2  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0ac4  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0ad8  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0cc5  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0cd9  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0cdc  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0ae8  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0ac7  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0ab8  */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r5v126, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v129 */
    /* JADX WARN: Type inference failed for: r5v130, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r5v131 */
    /* JADX WARN: Type inference failed for: r5v144 */
    /* JADX WARN: Type inference failed for: r5v145, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r6v120 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(ys1 ys1Var) throws IOException {
        int i;
        boolean z;
        int i2;
        String str;
        int i3;
        int a;
        String str2;
        char c;
        int i4;
        SparseArray sparseArray;
        String str3;
        f73 f73Var;
        List singletonList;
        int i5;
        int r5 = 0;
        String str4;
        int i6;
        String str5;
        String str6;
        int i7;
        long r;
        Pair pair;
        String str7;
        String str8;
        String str9;
        int i8;
        int i9;
        List list;
        int i10;
        int i11;
        int i12;
        String str10;
        int i13;
        int i14;
        int i15;
        List u;
        int C;
        int F;
        int i16 = 0;
        String str11;
        s02 s02Var;
        int i17;
        int i18;
        byte[] bArr;
        int i19 = 0;
        int i20;
        String str12;
        int i21;
        this.d.getClass();
        while (true) {
            ArrayDeque arrayDeque = this.b;
            wb1 wb1Var = (wb1) arrayDeque.peek();
            int i22 = 0;
            if (wb1Var != null) {
                i = 8;
                if (ys1Var.getPosition() >= wb1Var.b) {
                    zd7 zd7Var = this.d;
                    int i23 = ((wb1) arrayDeque.pop()).a;
                    f73 f73Var2 = (f73) zd7Var.a;
                    Map map = f73.w0;
                    SparseArray sparseArray2 = f73Var2.F;
                    SparseArray sparseArray3 = f73Var2.c;
                    f73Var2.q0.getClass();
                    if (i23 == 128) {
                        b73 b73Var = f73Var2.A;
                        b73Var.getClass();
                        if (b73Var.f != null || (str2 = b73Var.h) == null) {
                            return true;
                        }
                        b73Var.f = str2;
                        String str13 = b73Var.i;
                        if (str13 == null) {
                            return true;
                        }
                        b73Var.g = str13;
                        return true;
                    }
                    if (i23 == 160) {
                        if (f73Var2.V != 2) {
                            return true;
                        }
                        e73 e73Var = (e73) sparseArray3.get(f73Var2.b0);
                        e73Var.d0.getClass();
                        if (f73Var2.g0 > 0 && "A_OPUS".equals(e73Var.c)) {
                            sr4 sr4Var = f73Var2.r;
                            byte[] array = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(f73Var2.g0).array();
                            sr4Var.getClass();
                            sr4Var.L(array.length, array);
                        }
                        int i24 = 0;
                        for (int i25 = 0; i25 < f73Var2.Z; i25++) {
                            i24 += f73Var2.a0[i25];
                        }
                        int i26 = 0;
                        while (i26 < f73Var2.Z) {
                            long j = f73Var2.W + ((e73Var.g * i26) / 1000);
                            int i27 = f73Var2.d0;
                            if (i26 == 0 && !f73Var2.f0) {
                                i27 |= 1;
                            }
                            int i28 = f73Var2.a0[i26];
                            int i29 = i24 - i28;
                            f73Var2.c(e73Var, j, i27, i28, i29);
                            i26++;
                            i24 = i29;
                        }
                        f73Var2.V = (byte) 0;
                        return true;
                    }
                    if (i23 != 174) {
                        if (i23 == 17849) {
                            while (i22 < sparseArray3.size()) {
                                f73Var2.k((e73) sparseArray3.valueAt(i22));
                                i22++;
                            }
                        } else {
                            if (i23 == 19899) {
                                int i30 = f73Var2.D;
                                if (i30 != -1) {
                                    long j2 = f73Var2.E;
                                    if (j2 != -1) {
                                        if (i30 == 475249515) {
                                            f73Var2.N = j2;
                                            return true;
                                        }
                                        if (i30 == 374648427) {
                                            f73Var2.P = j2;
                                            return true;
                                        }
                                    }
                                }
                                throw wr4.a("Mandatory element SeekID or SeekPosition not found", null);
                            }
                            if (i23 == 25152) {
                                f73Var2.b(i23);
                                e73 e73Var2 = f73Var2.B;
                                if (e73Var2.j) {
                                    em6 em6Var = e73Var2.l;
                                    if (em6Var == null) {
                                        throw wr4.a("Encrypted Track found but ContentEncKeyID was not found", null);
                                    }
                                    e73Var2.n = new bl1(null, true, new al1(u60.b, null, "video/webm", em6Var.b));
                                    return true;
                                }
                            } else if (i23 == 28032) {
                                f73Var2.b(i23);
                                e73 e73Var3 = f73Var2.B;
                                if (e73Var3.j && e73Var3.k != null) {
                                    throw wr4.a("Combining encryption and compression is not supported", null);
                                }
                            } else if (i23 == 357149030) {
                                if (f73Var2.v == -9223372036854775807L) {
                                    f73Var2.v = 1000000L;
                                }
                                long j3 = f73Var2.w;
                                if (j3 != -9223372036854775807L) {
                                    f73Var2.x = f73Var2.j(j3);
                                    return true;
                                }
                            } else if (i23 == 374648427) {
                                if (sparseArray3.size() == 0) {
                                    throw wr4.a("No valid tracks were found", null);
                                }
                                boolean r1 = !f73Var2.e || f73Var2.N == -1 || f73Var2.C;
                                int i31 = -1;
                                int i32 = -1;
                                int i33 = -1;
                                int i34 = -1;
                                for (int i35 = 0; i35 < sparseArray3.size(); i35++) {
                                    e73 e73Var4 = (e73) sparseArray3.valueAt(i35);
                                    int i36 = e73Var4.f;
                                    if (i36 == 2) {
                                        if (e73Var4.b0) {
                                            i31 = e73Var4.d;
                                        }
                                        if (i32 == -1) {
                                            i32 = e73Var4.d;
                                        }
                                    } else if (i36 == 1) {
                                        if (e73Var4.b0) {
                                            i33 = e73Var4.d;
                                        }
                                        if (i34 == -1) {
                                            i34 = e73Var4.d;
                                        }
                                    }
                                    if (r1 != false && !e73Var4.X) {
                                        f73Var2.k(e73Var4);
                                        e73Var4.d0.getClass();
                                        fm6 fm6Var = e73Var4.d0;
                                        t02 t02Var = e73Var4.e0;
                                        t02Var.getClass();
                                        fm6Var.format(t02Var);
                                    }
                                }
                                if (i31 != -1) {
                                    f73Var2.L = i31;
                                } else if (i32 != -1) {
                                    f73Var2.L = i32;
                                } else if (i33 != -1) {
                                    f73Var2.L = i33;
                                } else if (i34 != -1) {
                                    f73Var2.L = i34;
                                } else {
                                    f73Var2.L = sparseArray3.size() > 0 ? ((e73) sparseArray3.valueAt(0)).d : -1;
                                }
                                f73Var2.S = true;
                                if (f73Var2.R != -1) {
                                    f73Var2.g();
                                }
                                if (r1 != false) {
                                    f73Var2.f();
                                    return true;
                                }
                            } else if (i23 != 475249515) {
                                if (i23 == 182) {
                                    b73 b73Var2 = f73Var2.A;
                                    b73Var2.getClass();
                                    long j4 = b73Var2.a;
                                    if (j4 != 0) {
                                        f73Var2.d.put(j4, b73Var2);
                                    }
                                    f73Var2.A = null;
                                    return true;
                                }
                                if (i23 == 183 && !f73Var2.C) {
                                    f73Var2.a(i23);
                                    if (f73Var2.H != -9223372036854775807L && (i21 = f73Var2.I) != -1 && f73Var2.J != -1) {
                                        List list2 = (List) sparseArray2.get(i21);
                                        if (list2 == null) {
                                            list2 = new ArrayList();
                                            sparseArray2.put(f73Var2.I, list2);
                                        }
                                        list2.add(new c73(f73Var2.H, f73Var2.u + f73Var2.J, f73Var2.K));
                                        return true;
                                    }
                                }
                            } else if (!f73Var2.C) {
                                int i37 = 0;
                                while (true) {
                                    if (i37 < sparseArray2.size()) {
                                        if (((List) sparseArray2.valueAt(i37)).isEmpty()) {
                                            i37++;
                                        } else if (f73Var2.x != -9223372036854775807L) {
                                            for (int i38 = 0; i38 < sparseArray2.size(); i38++) {
                                                Collections.sort((List) sparseArray2.valueAt(i38));
                                            }
                                            f73Var2.q0.seekMap(new d73(sparseArray2, f73Var2.x, f73Var2.L, f73Var2.u, f73Var2.t));
                                            break;
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                    }
                                }
                                f73Var2.q0.seekMap(new ks(f73Var2.x));
                                f73Var2.C = true;
                                f73Var2.G = false;
                                while (i22 < sparseArray3.size()) {
                                    e73 e73Var5 = (e73) sparseArray3.valueAt(i22);
                                    if (!e73Var5.X) {
                                        f73Var2.k(e73Var5);
                                        e73Var5.d0.getClass();
                                        fm6 fm6Var2 = e73Var5.d0;
                                        t02 t02Var2 = e73Var5.e0;
                                        t02Var2.getClass();
                                        fm6Var2.format(t02Var2);
                                    }
                                    i22++;
                                }
                                f73Var2.f();
                                return true;
                            }
                        }
                        return true;
                    }
                    e73 e73Var6 = f73Var2.B;
                    e73Var6.getClass();
                    String str14 = e73Var6.c;
                    if (str14 == null) {
                        throw wr4.a("CodecId is missing in TrackEntry element", null);
                    }
                    switch (str14) {
                        case "V_MPEG4/ISO/AP":
                        case "V_MPEG4/ISO/SP":
                        case "A_MS/ACM":
                        case "A_TRUEHD":
                        case "A_VORBIS":
                        case "A_MPEG/L2":
                        case "A_MPEG/L3":
                        case "V_MS/VFW/FOURCC":
                        case "S_DVBSUB":
                        case "V_MPEG4/ISO/ASP":
                        case "V_MPEG4/ISO/AVC":
                        case "S_VOBSUB":
                        case "A_DTS/LOSSLESS":
                        case "A_AAC":
                        case "A_AC3":
                        case "A_DTS":
                        case "V_AV1":
                        case "V_VP8":
                        case "V_VP9":
                        case "S_HDMV/PGS":
                        case "V_THEORA":
                        case "A_DTS/EXPRESS":
                        case "A_PCM/FLOAT/IEEE":
                        case "A_PCM/INT/BIG":
                        case "A_PCM/INT/LIT":
                        case "S_TEXT/ASS":
                        case "S_TEXT/SSA":
                        case "V_MPEGH/ISO/HEVC":
                        case "S_TEXT/WEBVTT":
                        case "S_TEXT/UTF8":
                        case "V_MPEG2":
                        case "A_ALAC":
                        case "A_EAC3":
                        case "A_FLAC":
                        case "A_OPUS":
                            int i39 = e73Var6.d;
                            switch (str14.hashCode()) {
                                case -2095576542:
                                    if (str14.equals("V_MPEG4/ISO/AP")) {
                                        c = 0;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -2095575984:
                                    if (str14.equals("V_MPEG4/ISO/SP")) {
                                        c = 1;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -1985379776:
                                    if (str14.equals("A_MS/ACM")) {
                                        c = 2;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -1784763192:
                                    if (str14.equals("A_TRUEHD")) {
                                        c = 3;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -1730367663:
                                    if (str14.equals("A_VORBIS")) {
                                        c = 4;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -1482641358:
                                    if (str14.equals("A_MPEG/L2")) {
                                        c = 5;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -1482641357:
                                    if (str14.equals("A_MPEG/L3")) {
                                        c = 6;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -1373388978:
                                    if (str14.equals("V_MS/VFW/FOURCC")) {
                                        c = 7;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -933872740:
                                    if (str14.equals("S_DVBSUB")) {
                                        c = '\b';
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -538363189:
                                    if (str14.equals("V_MPEG4/ISO/ASP")) {
                                        c = '\t';
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -538363109:
                                    if (str14.equals("V_MPEG4/ISO/AVC")) {
                                        c = '\n';
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -425012669:
                                    if (str14.equals("S_VOBSUB")) {
                                        c = 11;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case -356037306:
                                    if (str14.equals("A_DTS/LOSSLESS")) {
                                        c = '\f';
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 62923557:
                                    if (str14.equals("A_AAC")) {
                                        c = '\r';
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 62923603:
                                    if (str14.equals("A_AC3")) {
                                        c = 14;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 62927045:
                                    if (str14.equals("A_DTS")) {
                                        c = 15;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 82318131:
                                    if (str14.equals("V_AV1")) {
                                        c = 16;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 82338133:
                                    if (str14.equals("V_VP8")) {
                                        c = 17;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 82338134:
                                    if (str14.equals("V_VP9")) {
                                        c = 18;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 99146302:
                                    if (str14.equals("S_HDMV/PGS")) {
                                        c = 19;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 444813526:
                                    if (str14.equals("V_THEORA")) {
                                        c = 20;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 542569478:
                                    if (str14.equals("A_DTS/EXPRESS")) {
                                        c = 21;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 635596514:
                                    if (str14.equals("A_PCM/FLOAT/IEEE")) {
                                        c = 22;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 725948237:
                                    if (str14.equals("A_PCM/INT/BIG")) {
                                        c = 23;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 725957860:
                                    if (str14.equals("A_PCM/INT/LIT")) {
                                        c = 24;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 738597099:
                                    if (str14.equals("S_TEXT/ASS")) {
                                        c = 25;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 738614379:
                                    if (str14.equals("S_TEXT/SSA")) {
                                        c = 26;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 855502857:
                                    if (str14.equals("V_MPEGH/ISO/HEVC")) {
                                        c = 27;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 1045209816:
                                    if (str14.equals("S_TEXT/WEBVTT")) {
                                        c = 28;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 1422270023:
                                    if (str14.equals("S_TEXT/UTF8")) {
                                        c = 29;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 1809237540:
                                    if (str14.equals("V_MPEG2")) {
                                        c = 30;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 1950640843:
                                    if (str14.equals("A_ALAC")) {
                                        c = 31;
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 1950749482:
                                    if (str14.equals("A_EAC3")) {
                                        c = ' ';
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 1950789798:
                                    if (str14.equals("A_FLAC")) {
                                        c = '!';
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                case 1951062397:
                                    if (str14.equals("A_OPUS")) {
                                        c = '\"';
                                        break;
                                    }
                                    c = 65535;
                                    break;
                                default:
                                    c = 65535;
                                    break;
                            }
                            String str15 = "video/x-unknown";
                            char c2 = c;
                            String r52 = "MatroskaExtractor";
                            switch (c2) {
                                case 0:
                                case 1:
                                case '\t':
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str3 = "video/webm";
                                    byte[] bArr2 = e73Var6.m;
                                    str15 = "video/mp4v-es";
                                    f73Var = f73Var2;
                                    singletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                                    str6 = str15;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    if (e73Var6.P == null) {
                                        i16 = i6;
                                        i01 a2 = i01.a(new sr4(e73Var6.P));
                                        if (a2 != null) {
                                            str11 = "video/dolby-vision";
                                            str8 = a2.a;
                                            int i40 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                            s02Var = new s02();
                                            if (ev3.i(str11)) {
                                                s02Var.M = e73Var6.Q;
                                                s02Var.N = e73Var6.S;
                                                s02Var.O = e73Var6.T;
                                                s02Var.P = i5;
                                            } else if (ev3.m(str11)) {
                                                if (e73Var6.t == 0) {
                                                    int i41 = e73Var6.r;
                                                    i17 = -1;
                                                    if (i41 == -1) {
                                                        i41 = e73Var6.o;
                                                    }
                                                    e73Var6.r = i41;
                                                    int i42 = e73Var6.s;
                                                    if (i42 == -1) {
                                                        i42 = e73Var6.p;
                                                    }
                                                    e73Var6.s = i42;
                                                } else {
                                                    i17 = -1;
                                                }
                                                float f = (e73Var6.r == i17 || (i20 = e73Var6.s) == i17) ? -1.0f : (e73Var6.p * r5) / (e73Var6.o * i20);
                                                if (i13 == -1 && i9 == -1) {
                                                    if (i14 == -1 || e73Var6.C != -1) {
                                                        i13 = e73Var6.A;
                                                        i9 = e73Var6.B;
                                                        i14 = e73Var6.C;
                                                    } else {
                                                        i13 = e73Var6.A;
                                                        i9 = e73Var6.B;
                                                    }
                                                }
                                                int i43 = i13;
                                                int i44 = i14;
                                                int i45 = i9;
                                                int i46 = (i7 == -1 && (i7 = e73Var6.q) == -1) ? 8 : i7;
                                                if (i15 != -1) {
                                                    i18 = i15;
                                                } else {
                                                    int i47 = e73Var6.q;
                                                    i18 = i47 != -1 ? i47 : 8;
                                                }
                                                if (e73Var6.F == -1.0f || e73Var6.G == -1.0f || e73Var6.H == -1.0f || e73Var6.I == -1.0f || e73Var6.J == -1.0f || e73Var6.K == -1.0f || e73Var6.L == -1.0f || e73Var6.M == -1.0f || e73Var6.N == -1.0f || e73Var6.O == -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    byte[] bArr3 = new byte[25];
                                                    ByteBuffer order = ByteBuffer.wrap(bArr3).order(ByteOrder.LITTLE_ENDIAN);
                                                    order.put((byte) 0);
                                                    order.putShort((short) ((e73Var6.F * 50000.0f) + 0.5f));
                                                    order.putShort((short) ((e73Var6.G * 50000.0f) + 0.5f));
                                                    order.putShort((short) ((e73Var6.H * 50000.0f) + 0.5f));
                                                    order.putShort((short) ((e73Var6.I * 50000.0f) + 0.5f));
                                                    order.putShort((short) ((e73Var6.J * 50000.0f) + 0.5f));
                                                    order.putShort((short) ((e73Var6.K * 50000.0f) + 0.5f));
                                                    order.putShort((short) ((e73Var6.L * 50000.0f) + 0.5f));
                                                    order.putShort((short) ((e73Var6.M * 50000.0f) + 0.5f));
                                                    order.putShort((short) (e73Var6.N + 0.5f));
                                                    order.putShort((short) (e73Var6.O + 0.5f));
                                                    order.putShort((short) e73Var6.D);
                                                    order.putShort((short) e73Var6.E);
                                                    bArr = bArr3;
                                                }
                                                xv0 xv0Var = new xv0(i43, i44, i45, bArr, i46, i18);
                                                String str16 = e73Var6.b;
                                                int intValue = (str16 == null || !map.containsKey(str16)) ? -1 : ((Integer) map.get(e73Var6.b)).intValue();
                                                if (e73Var6.u == 0 && Float.compare(e73Var6.v, 0.0f) == 0 && Float.compare(e73Var6.w, 0.0f) == 0) {
                                                    if (Float.compare(e73Var6.x, 0.0f) == 0) {
                                                        i19 = 0;
                                                    } else if (Float.compare(e73Var6.x, 90.0f) == 0) {
                                                        i19 = 90;
                                                    } else if (Float.compare(e73Var6.x, -180.0f) == 0 || Float.compare(e73Var6.x, 180.0f) == 0) {
                                                        i19 = 180;
                                                    } else if (Float.compare(e73Var6.x, -90.0f) == 0) {
                                                        i19 = 270;
                                                    }
                                                    s02Var.z = e73Var6.o;
                                                    s02Var.A = e73Var6.p;
                                                    s02Var.H = f;
                                                    s02Var.F = i19;
                                                    s02Var.I = e73Var6.y;
                                                    s02Var.J = e73Var6.z;
                                                    s02Var.K = xv0Var;
                                                }
                                                i19 = intValue;
                                                s02Var.z = e73Var6.o;
                                                s02Var.A = e73Var6.p;
                                                s02Var.H = f;
                                                s02Var.F = i19;
                                                s02Var.I = e73Var6.y;
                                                s02Var.J = e73Var6.z;
                                                s02Var.K = xv0Var;
                                            } else if (!"application/x-subrip".equals(str11) && !"text/x-ssa".equals(str11) && !"text/vtt".equals(str11) && !"application/vobsub".equals(str11) && !"application/pgs".equals(str11) && !"application/dvbsubs".equals(str11)) {
                                                throw wr4.a("Unexpected MIME type.", null);
                                            }
                                            str12 = e73Var6.b;
                                            if (str12 != null && !map.containsKey(str12)) {
                                                s02Var.b = e73Var6.b;
                                            }
                                            s02Var.a = Integer.toString(i4);
                                            s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                            s02Var.s = ev3.n(str11);
                                            s02Var.t = i16;
                                            s02Var.d = e73Var6.c0;
                                            s02Var.e = i40;
                                            s02Var.v = singletonList;
                                            s02Var.k = str8;
                                            s02Var.w = e73Var6.n;
                                            e73Var6.e0 = new t02(s02Var);
                                            f73Var2 = f73Var;
                                            e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                            sparseArray.put(e73Var6.d, e73Var6);
                                            break;
                                        }
                                    } else {
                                        i16 = i6;
                                    }
                                    str11 = str6;
                                    int i402 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                        s02Var.b = e73Var6.b;
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i402;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case 2:
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str3 = "video/webm";
                                    sr4 sr4Var2 = new sr4(e73Var6.a(e73Var6.c));
                                    try {
                                        int t = sr4Var2.t();
                                        if (t != 1) {
                                            if (t == 65534) {
                                                sr4Var2.N(20);
                                                int s = sr4Var2.s();
                                                if ((s >> 18) == 0 && (s == 0 || Integer.bitCount(s) == e73Var6.Q)) {
                                                    e73Var6.S = s == 0 ? -1 : s << 2;
                                                }
                                                long u2 = sr4Var2.u();
                                                UUID uuid = f73.v0;
                                                if (u2 == uuid.getMostSignificantBits()) {
                                                    break;
                                                }
                                            }
                                            ak7.f("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                            f73Var = f73Var2;
                                            str6 = "audio/x-unknown";
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i15 = -1;
                                            i9 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (e73Var6.P == null) {
                                            }
                                            str11 = str6;
                                            int i4022 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                            s02Var = new s02();
                                            if (ev3.i(str11)) {
                                            }
                                            str12 = e73Var6.b;
                                            if (str12 != null) {
                                            }
                                            s02Var.a = Integer.toString(i4);
                                            s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                            s02Var.s = ev3.n(str11);
                                            s02Var.t = i16;
                                            s02Var.d = e73Var6.c0;
                                            s02Var.e = i4022;
                                            s02Var.v = singletonList;
                                            s02Var.k = str8;
                                            s02Var.w = e73Var6.n;
                                            e73Var6.e0 = new t02(s02Var);
                                            f73Var2 = f73Var;
                                            e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                            sparseArray.put(e73Var6.d, e73Var6);
                                            break;
                                        }
                                        int i48 = e73Var6.R;
                                        String str17 = et6.a;
                                        int F2 = et6.F(i48, ByteOrder.LITTLE_ENDIAN);
                                        if (F2 == 0) {
                                            ak7.f("MatroskaExtractor", "Unsupported PCM bit depth: " + e73Var6.R + ". Setting mimeType to audio/x-unknown");
                                            f73Var = f73Var2;
                                            str6 = "audio/x-unknown";
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i15 = -1;
                                            i9 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (e73Var6.P == null) {
                                            }
                                            str11 = str6;
                                            int i40222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                            s02Var = new s02();
                                            if (ev3.i(str11)) {
                                            }
                                            str12 = e73Var6.b;
                                            if (str12 != null) {
                                            }
                                            s02Var.a = Integer.toString(i4);
                                            s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                            s02Var.s = ev3.n(str11);
                                            s02Var.t = i16;
                                            s02Var.d = e73Var6.c0;
                                            s02Var.e = i40222;
                                            s02Var.v = singletonList;
                                            s02Var.k = str8;
                                            s02Var.w = e73Var6.n;
                                            e73Var6.e0 = new t02(s02Var);
                                            f73Var2 = f73Var;
                                            e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                            sparseArray.put(e73Var6.d, e73Var6);
                                        } else {
                                            f73Var = f73Var2;
                                            i5 = F2;
                                            str6 = "audio/raw";
                                            i7 = -1;
                                            i6 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i15 = -1;
                                            i9 = -1;
                                            str8 = null;
                                            singletonList = null;
                                            if (e73Var6.P == null) {
                                            }
                                            str11 = str6;
                                            int i402222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                            s02Var = new s02();
                                            if (ev3.i(str11)) {
                                            }
                                            str12 = e73Var6.b;
                                            if (str12 != null) {
                                            }
                                            s02Var.a = Integer.toString(i4);
                                            s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                            s02Var.s = ev3.n(str11);
                                            s02Var.t = i16;
                                            s02Var.d = e73Var6.c0;
                                            s02Var.e = i402222;
                                            s02Var.v = singletonList;
                                            s02Var.k = str8;
                                            s02Var.w = e73Var6.n;
                                            e73Var6.e0 = new t02(s02Var);
                                            f73Var2 = f73Var;
                                            e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                            sparseArray.put(e73Var6.d, e73Var6);
                                        }
                                    } catch (ArrayIndexOutOfBoundsException unused) {
                                        throw wr4.a("Error parsing MS/ACM codec private", null);
                                    }
                                    break;
                                case 3:
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str3 = "video/webm";
                                    e73Var6.W = new wn6();
                                    str15 = "audio/true-hd";
                                    f73Var = f73Var2;
                                    str6 = str15;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i4022222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i4022222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case 4:
                                    str3 = "video/webm";
                                    byte[] a3 = e73Var6.a(str14);
                                    try {
                                        r5 = a3[0];
                                    } catch (ArrayIndexOutOfBoundsException unused2) {
                                        r5 = 0;
                                    }
                                    try {
                                        if (r5 != 2) {
                                            throw wr4.a("Error parsing vorbis codec private", null);
                                        }
                                        int i49 = 1;
                                        int i50 = 0;
                                        while (true) {
                                            int i51 = i49;
                                            int i52 = a3[i49] & 255;
                                            if (i52 != 255) {
                                                int i53 = i51 + 1;
                                                int i54 = i50 + i52;
                                                i4 = i39;
                                                int i55 = 0;
                                                while (true) {
                                                    int i56 = a3[i53] & 255;
                                                    if (i56 != 255) {
                                                        int i57 = i53 + 1;
                                                        int i58 = i55 + i56;
                                                        if (a3[i57] != 1) {
                                                            throw wr4.a("Error parsing vorbis codec private", null);
                                                        }
                                                        byte[] bArr4 = new byte[i54];
                                                        System.arraycopy(a3, i57, bArr4, 0, i54);
                                                        int i59 = i57 + i54;
                                                        if (a3[i59] != 3) {
                                                            throw wr4.a("Error parsing vorbis codec private", null);
                                                        }
                                                        int i60 = i59 + i58;
                                                        if (a3[i60] != 5) {
                                                            throw wr4.a("Error parsing vorbis codec private", null);
                                                        }
                                                        byte[] bArr5 = new byte[a3.length - i60];
                                                        sparseArray = sparseArray3;
                                                        System.arraycopy(a3, i60, bArr5, 0, a3.length - i60);
                                                        ArrayList arrayList = new ArrayList(2);
                                                        arrayList.add(bArr4);
                                                        arrayList.add(bArr5);
                                                        str4 = "audio/vorbis";
                                                        i6 = 8192;
                                                        f73Var = f73Var2;
                                                        singletonList = arrayList;
                                                        str6 = str4;
                                                        i7 = -1;
                                                        i5 = -1;
                                                        i13 = -1;
                                                        i14 = -1;
                                                        i15 = -1;
                                                        i9 = -1;
                                                        str8 = null;
                                                        if (e73Var6.P == null) {
                                                        }
                                                        str11 = str6;
                                                        int i40222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                                        s02Var = new s02();
                                                        if (ev3.i(str11)) {
                                                        }
                                                        str12 = e73Var6.b;
                                                        if (str12 != null) {
                                                        }
                                                        s02Var.a = Integer.toString(i4);
                                                        s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                                        s02Var.s = ev3.n(str11);
                                                        s02Var.t = i16;
                                                        s02Var.d = e73Var6.c0;
                                                        s02Var.e = i40222222;
                                                        s02Var.v = singletonList;
                                                        s02Var.k = str8;
                                                        s02Var.w = e73Var6.n;
                                                        e73Var6.e0 = new t02(s02Var);
                                                        f73Var2 = f73Var;
                                                        e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                                        sparseArray.put(e73Var6.d, e73Var6);
                                                        break;
                                                    } else {
                                                        i55 += 255;
                                                        i53++;
                                                    }
                                                }
                                            } else {
                                                i50 += 255;
                                                i49 = i51 + 1;
                                            }
                                        }
                                    } catch (ArrayIndexOutOfBoundsException unused3) {
                                        throw wr4.a("Error parsing vorbis codec private", null);
                                    }
                                case 5:
                                    str3 = "video/webm";
                                    str5 = "audio/mpeg-L2";
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = str5;
                                    i7 = -1;
                                    i6 = 4096;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i402222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i402222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case 6:
                                    str3 = "video/webm";
                                    str5 = "audio/mpeg";
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = str5;
                                    i7 = -1;
                                    i6 = 4096;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i4022222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i4022222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case 7:
                                    str3 = "video/webm";
                                    sr4 sr4Var3 = new sr4(e73Var6.a(e73Var6.c));
                                    try {
                                        sr4Var3.O(16);
                                        r = sr4Var3.r();
                                    } catch (ArrayIndexOutOfBoundsException unused4) {
                                        throw wr4.a("Error parsing FourCC private data", null);
                                    }
                                    try {
                                        if (r == 1482049860) {
                                            pair = new Pair("video/divx", null);
                                        } else if (r == 859189832) {
                                            pair = new Pair("video/3gpp", null);
                                        } else {
                                            if (r == 826496599) {
                                                byte[] bArr6 = sr4Var3.a;
                                                for (int i61 = sr4Var3.b + 20; i61 < bArr6.length - 4; i61++) {
                                                    if (bArr6[i61] == 0 && bArr6[i61 + 1] == 0 && bArr6[i61 + 2] == 1 && bArr6[i61 + 3] == 15) {
                                                        pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr6, i61, bArr6.length)));
                                                    }
                                                }
                                                throw wr4.a("Failed to find FourCC VC1 initialization data", null);
                                            }
                                            ak7.f("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                            str7 = null;
                                            pair = new Pair("video/x-unknown", null);
                                            f73Var = f73Var2;
                                            str8 = str7;
                                            i4 = i39;
                                            sparseArray = sparseArray3;
                                            str6 = (String) pair.first;
                                            singletonList = (List) pair.second;
                                            i7 = -1;
                                            i6 = -1;
                                            i5 = -1;
                                            i13 = -1;
                                            i14 = -1;
                                            i15 = -1;
                                            i9 = -1;
                                            if (e73Var6.P == null) {
                                            }
                                            str11 = str6;
                                            int i40222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                            s02Var = new s02();
                                            if (ev3.i(str11)) {
                                            }
                                            str12 = e73Var6.b;
                                            if (str12 != null) {
                                            }
                                            s02Var.a = Integer.toString(i4);
                                            s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                            s02Var.s = ev3.n(str11);
                                            s02Var.t = i16;
                                            s02Var.d = e73Var6.c0;
                                            s02Var.e = i40222222222;
                                            s02Var.v = singletonList;
                                            s02Var.k = str8;
                                            s02Var.w = e73Var6.n;
                                            e73Var6.e0 = new t02(s02Var);
                                            f73Var2 = f73Var;
                                            e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                            sparseArray.put(e73Var6.d, e73Var6);
                                            break;
                                        }
                                        str7 = null;
                                        f73Var = f73Var2;
                                        str8 = str7;
                                        i4 = i39;
                                        sparseArray = sparseArray3;
                                        str6 = (String) pair.first;
                                        singletonList = (List) pair.second;
                                        i7 = -1;
                                        i6 = -1;
                                        i5 = -1;
                                        i13 = -1;
                                        i14 = -1;
                                        i15 = -1;
                                        i9 = -1;
                                        if (e73Var6.P == null) {
                                        }
                                        str11 = str6;
                                        int i402222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                        s02Var = new s02();
                                        if (ev3.i(str11)) {
                                        }
                                        str12 = e73Var6.b;
                                        if (str12 != null) {
                                        }
                                        s02Var.a = Integer.toString(i4);
                                        s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                        s02Var.s = ev3.n(str11);
                                        s02Var.t = i16;
                                        s02Var.d = e73Var6.c0;
                                        s02Var.e = i402222222222;
                                        s02Var.v = singletonList;
                                        s02Var.k = str8;
                                        s02Var.w = e73Var6.n;
                                        e73Var6.e0 = new t02(s02Var);
                                        f73Var2 = f73Var;
                                        e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                        sparseArray.put(e73Var6.d, e73Var6);
                                    } catch (ArrayIndexOutOfBoundsException unused5) {
                                        throw wr4.a("Error parsing FourCC private data", null);
                                    }
                                    break;
                                case '\b':
                                    str3 = "video/webm";
                                    byte[] bArr7 = new byte[4];
                                    System.arraycopy(e73Var6.a(str14), 0, bArr7, 0, 4);
                                    f73Var = f73Var2;
                                    singletonList = sj2.u(bArr7);
                                    i4 = i39;
                                    str6 = "application/dvbsubs";
                                    sparseArray = sparseArray3;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i4022222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i4022222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case '\n':
                                    str3 = "video/webm";
                                    gs a4 = gs.a(new sr4(e73Var6.a(e73Var6.c)));
                                    ArrayList arrayList2 = a4.a;
                                    e73Var6.f0 = a4.b;
                                    str9 = a4.l;
                                    i8 = a4.g;
                                    i9 = a4.i;
                                    list = arrayList2;
                                    i10 = a4.h;
                                    i11 = a4.e;
                                    i12 = a4.f;
                                    str10 = "video/avc";
                                    f73Var = f73Var2;
                                    sparseArray = sparseArray3;
                                    i14 = i10;
                                    str6 = str10;
                                    i4 = i39;
                                    i13 = i8;
                                    singletonList = list;
                                    i15 = i12;
                                    i7 = i11;
                                    str8 = str9;
                                    i6 = -1;
                                    i5 = -1;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i40222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i40222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case 11:
                                    str3 = "video/webm";
                                    f73Var = f73Var2;
                                    singletonList = sj2.u(e73Var6.a(str14));
                                    i4 = i39;
                                    str6 = "application/vobsub";
                                    sparseArray = sparseArray3;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i402222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i402222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case '\f':
                                    str3 = "video/webm";
                                    str15 = "audio/vnd.dts.hd";
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = str15;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i4022222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i4022222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case '\r':
                                    str3 = "video/webm";
                                    List singletonList2 = Collections.singletonList(e73Var6.a(str14));
                                    byte[] bArr8 = e73Var6.m;
                                    n0 c3 = dt.c(new cb0(bArr8, bArr8.length), false);
                                    e73Var6.T = c3.a;
                                    e73Var6.Q = c3.b;
                                    f73Var = f73Var2;
                                    singletonList = singletonList2;
                                    str8 = c3.c;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = "audio/mp4a-latm";
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i40222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i40222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                                    str3 = "video/webm";
                                    str15 = "audio/ac3";
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = str15;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i402222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i402222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                                    str3 = "video/webm";
                                    e73Var6.X = true;
                                    str15 = "audio/vnd.dts";
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = str15;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i4022222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i4022222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case 16:
                                    str3 = "video/webm";
                                    byte[] bArr9 = e73Var6.m;
                                    str15 = "video/av01";
                                    if (bArr9 != null) {
                                        u = sj2.u(bArr9);
                                        cs b = cs.b(e73Var6.m);
                                        if (b != null) {
                                            int i62 = b.b;
                                            i9 = b.d;
                                            int i63 = b.c;
                                            i7 = b.a;
                                            singletonList = u;
                                            f73Var = f73Var2;
                                            i4 = i39;
                                            sparseArray = sparseArray3;
                                            str6 = "video/av01";
                                            i14 = i63;
                                            i15 = i7;
                                            str8 = b.e;
                                            i13 = i62;
                                            i6 = -1;
                                            i5 = -1;
                                            if (e73Var6.P == null) {
                                            }
                                            str11 = str6;
                                            int i40222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                            s02Var = new s02();
                                            if (ev3.i(str11)) {
                                            }
                                            str12 = e73Var6.b;
                                            if (str12 != null) {
                                            }
                                            s02Var.a = Integer.toString(i4);
                                            s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                            s02Var.s = ev3.n(str11);
                                            s02Var.t = i16;
                                            s02Var.d = e73Var6.c0;
                                            s02Var.e = i40222222222222222222;
                                            s02Var.v = singletonList;
                                            s02Var.k = str8;
                                            s02Var.w = e73Var6.n;
                                            e73Var6.e0 = new t02(s02Var);
                                            f73Var2 = f73Var;
                                            e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                            sparseArray.put(e73Var6.d, e73Var6);
                                            break;
                                        }
                                        f73Var = f73Var2;
                                        singletonList = u;
                                        i4 = i39;
                                        sparseArray = sparseArray3;
                                        str6 = str15;
                                        i7 = -1;
                                        i6 = -1;
                                        i5 = -1;
                                        i13 = -1;
                                        i14 = -1;
                                        i15 = -1;
                                        i9 = -1;
                                        str8 = null;
                                        if (e73Var6.P == null) {
                                        }
                                        str11 = str6;
                                        int i402222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                        s02Var = new s02();
                                        if (ev3.i(str11)) {
                                        }
                                        str12 = e73Var6.b;
                                        if (str12 != null) {
                                        }
                                        s02Var.a = Integer.toString(i4);
                                        s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                        s02Var.s = ev3.n(str11);
                                        s02Var.t = i16;
                                        s02Var.d = e73Var6.c0;
                                        s02Var.e = i402222222222222222222;
                                        s02Var.v = singletonList;
                                        s02Var.k = str8;
                                        s02Var.w = e73Var6.n;
                                        e73Var6.e0 = new t02(s02Var);
                                        f73Var2 = f73Var;
                                        e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                        sparseArray.put(e73Var6.d, e73Var6);
                                    }
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = str15;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i4022222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i4022222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                                    str3 = "video/webm";
                                    str15 = "video/x-vnd.on2.vp8";
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = str15;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i40222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i40222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                                    str3 = "video/webm";
                                    byte[] bArr10 = e73Var6.m;
                                    u = bArr10 == null ? null : sj2.u(bArr10);
                                    str15 = "video/x-vnd.on2.vp9";
                                    f73Var = f73Var2;
                                    singletonList = u;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = str15;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i402222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i402222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                                    str3 = "video/webm";
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    str6 = "application/pgs";
                                    sparseArray = sparseArray3;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i4022222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i4022222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case 20:
                                    str3 = "video/webm";
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = str15;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i40222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i40222222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case 21:
                                    str3 = "video/webm";
                                    str15 = "audio/vnd.dts.hd;profile=lbr";
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = str15;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i402222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i402222222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case 22:
                                    str3 = "video/webm";
                                    int i64 = e73Var6.R;
                                    String str18 = et6.a;
                                    C = et6.C(i64, ByteOrder.LITTLE_ENDIAN);
                                    if (C == 0) {
                                        ak7.f("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + e73Var6.R + ". Setting mimeType to audio/x-unknown");
                                        f73Var = f73Var2;
                                        i4 = i39;
                                        sparseArray = sparseArray3;
                                        str6 = "audio/x-unknown";
                                        i7 = -1;
                                        i6 = -1;
                                        i5 = -1;
                                        i13 = -1;
                                        i14 = -1;
                                        i15 = -1;
                                        i9 = -1;
                                        str8 = null;
                                        singletonList = null;
                                        if (e73Var6.P == null) {
                                        }
                                        str11 = str6;
                                        int i4022222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                        s02Var = new s02();
                                        if (ev3.i(str11)) {
                                        }
                                        str12 = e73Var6.b;
                                        if (str12 != null) {
                                        }
                                        s02Var.a = Integer.toString(i4);
                                        s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                        s02Var.s = ev3.n(str11);
                                        s02Var.t = i16;
                                        s02Var.d = e73Var6.c0;
                                        s02Var.e = i4022222222222222222222222222;
                                        s02Var.v = singletonList;
                                        s02Var.k = str8;
                                        s02Var.w = e73Var6.n;
                                        e73Var6.e0 = new t02(s02Var);
                                        f73Var2 = f73Var;
                                        e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                        sparseArray.put(e73Var6.d, e73Var6);
                                        break;
                                    }
                                    f73Var = f73Var2;
                                    i5 = C;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = "audio/raw";
                                    i7 = -1;
                                    i6 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i40222222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i40222222222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case 23:
                                    str3 = "video/webm";
                                    C = et6.F(e73Var6.R, ByteOrder.BIG_ENDIAN);
                                    if (C == 0) {
                                        ak7.f("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + e73Var6.R + ". Setting mimeType to audio/x-unknown");
                                        f73Var = f73Var2;
                                        i4 = i39;
                                        sparseArray = sparseArray3;
                                        str6 = "audio/x-unknown";
                                        i7 = -1;
                                        i6 = -1;
                                        i5 = -1;
                                        i13 = -1;
                                        i14 = -1;
                                        i15 = -1;
                                        i9 = -1;
                                        str8 = null;
                                        singletonList = null;
                                        if (e73Var6.P == null) {
                                        }
                                        str11 = str6;
                                        int i402222222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                        s02Var = new s02();
                                        if (ev3.i(str11)) {
                                        }
                                        str12 = e73Var6.b;
                                        if (str12 != null) {
                                        }
                                        s02Var.a = Integer.toString(i4);
                                        s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                        s02Var.s = ev3.n(str11);
                                        s02Var.t = i16;
                                        s02Var.d = e73Var6.c0;
                                        s02Var.e = i402222222222222222222222222222;
                                        s02Var.v = singletonList;
                                        s02Var.k = str8;
                                        s02Var.w = e73Var6.n;
                                        e73Var6.e0 = new t02(s02Var);
                                        f73Var2 = f73Var;
                                        e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                        sparseArray.put(e73Var6.d, e73Var6);
                                        break;
                                    }
                                    f73Var = f73Var2;
                                    i5 = C;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = "audio/raw";
                                    i7 = -1;
                                    i6 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i4022222222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i4022222222222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                                    str3 = "video/webm";
                                    int i65 = e73Var6.R;
                                    String str19 = et6.a;
                                    C = et6.F(i65, ByteOrder.LITTLE_ENDIAN);
                                    if (C == 0) {
                                        ak7.f("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + e73Var6.R + ". Setting mimeType to audio/x-unknown");
                                        f73Var = f73Var2;
                                        i4 = i39;
                                        sparseArray = sparseArray3;
                                        str6 = "audio/x-unknown";
                                        i7 = -1;
                                        i6 = -1;
                                        i5 = -1;
                                        i13 = -1;
                                        i14 = -1;
                                        i15 = -1;
                                        i9 = -1;
                                        str8 = null;
                                        singletonList = null;
                                        if (e73Var6.P == null) {
                                        }
                                        str11 = str6;
                                        int i40222222222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                        s02Var = new s02();
                                        if (ev3.i(str11)) {
                                        }
                                        str12 = e73Var6.b;
                                        if (str12 != null) {
                                        }
                                        s02Var.a = Integer.toString(i4);
                                        s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                        s02Var.s = ev3.n(str11);
                                        s02Var.t = i16;
                                        s02Var.d = e73Var6.c0;
                                        s02Var.e = i40222222222222222222222222222222;
                                        s02Var.v = singletonList;
                                        s02Var.k = str8;
                                        s02Var.w = e73Var6.n;
                                        e73Var6.e0 = new t02(s02Var);
                                        f73Var2 = f73Var;
                                        e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                        sparseArray.put(e73Var6.d, e73Var6);
                                        break;
                                    }
                                    f73Var = f73Var2;
                                    i5 = C;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = "audio/raw";
                                    i7 = -1;
                                    i6 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i402222222222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i402222222222222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                                    str3 = "video/webm";
                                    f73Var = f73Var2;
                                    singletonList = sj2.v(f73.s0, e73Var6.a(str14));
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = "text/x-ssa";
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i4022222222222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i4022222222222222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                                    str3 = "video/webm";
                                    ze2 a5 = ze2.a(new sr4(e73Var6.a(e73Var6.c)), false, null);
                                    List list3 = a5.a;
                                    e73Var6.f0 = a5.b;
                                    str9 = a5.n;
                                    i8 = a5.h;
                                    i9 = a5.j;
                                    list = list3;
                                    i10 = a5.i;
                                    i11 = a5.f;
                                    i12 = a5.g;
                                    str10 = "video/hevc";
                                    f73Var = f73Var2;
                                    sparseArray = sparseArray3;
                                    i14 = i10;
                                    str6 = str10;
                                    i4 = i39;
                                    i13 = i8;
                                    singletonList = list;
                                    i15 = i12;
                                    i7 = i11;
                                    str8 = str9;
                                    i6 = -1;
                                    i5 = -1;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i40222222222222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i40222222222222222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                                    str3 = "video/webm";
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = "text/vtt";
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i402222222222222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i402222222222222222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                                    str3 = "video/webm";
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    str6 = "application/x-subrip";
                                    sparseArray = sparseArray3;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i4022222222222222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i4022222222222222222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case 30:
                                    str3 = "video/webm";
                                    str15 = "video/mpeg2";
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = str15;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i40222222222222222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i40222222222222222222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case 31:
                                    str3 = "video/webm";
                                    u = Collections.singletonList(e73Var6.a(str14));
                                    int i66 = e73Var6.R;
                                    String str20 = et6.a;
                                    F = et6.F(i66, ByteOrder.LITTLE_ENDIAN);
                                    str15 = "audio/alac";
                                    break;
                                case ' ':
                                    str3 = "video/webm";
                                    str15 = "audio/eac3";
                                    f73Var = f73Var2;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = str15;
                                    i7 = -1;
                                    i6 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    singletonList = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i402222222222222222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i402222222222222222222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                                    str3 = "video/webm";
                                    u = Collections.singletonList(e73Var6.a(str14));
                                    int i67 = e73Var6.R;
                                    String str21 = et6.a;
                                    F = et6.F(i67, ByteOrder.LITTLE_ENDIAN);
                                    str15 = "audio/flac";
                                    break;
                                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                                    ArrayList arrayList3 = new ArrayList(3);
                                    arrayList3.add(e73Var6.a(e73Var6.c));
                                    ByteBuffer allocate = ByteBuffer.allocate(8);
                                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                    str3 = "video/webm";
                                    arrayList3.add(allocate.order(byteOrder).putLong(e73Var6.U).array());
                                    arrayList3.add(ByteBuffer.allocate(8).order(byteOrder).putLong(e73Var6.V).array());
                                    str4 = "audio/opus";
                                    i6 = 5760;
                                    f73Var = f73Var2;
                                    singletonList = arrayList3;
                                    i4 = i39;
                                    sparseArray = sparseArray3;
                                    str6 = str4;
                                    i7 = -1;
                                    i5 = -1;
                                    i13 = -1;
                                    i14 = -1;
                                    i15 = -1;
                                    i9 = -1;
                                    str8 = null;
                                    if (e73Var6.P == null) {
                                    }
                                    str11 = str6;
                                    int i4022222222222222222222222222222222222222 = (e73Var6.b0 ? 1 : 0) | (e73Var6.a0 ? 2 : 0);
                                    s02Var = new s02();
                                    if (ev3.i(str11)) {
                                    }
                                    str12 = e73Var6.b;
                                    if (str12 != null) {
                                    }
                                    s02Var.a = Integer.toString(i4);
                                    s02Var.r = ev3.n(e73Var6.a ? str3 : "video/x-matroska");
                                    s02Var.s = ev3.n(str11);
                                    s02Var.t = i16;
                                    s02Var.d = e73Var6.c0;
                                    s02Var.e = i4022222222222222222222222222222222222222;
                                    s02Var.v = singletonList;
                                    s02Var.k = str8;
                                    s02Var.w = e73Var6.n;
                                    e73Var6.e0 = new t02(s02Var);
                                    f73Var2 = f73Var;
                                    e73Var6.d0 = f73Var2.q0.track(e73Var6.d, e73Var6.f);
                                    sparseArray.put(e73Var6.d, e73Var6);
                                    break;
                                default:
                                    throw wr4.a("Unrecognized codec identifier.", null);
                            }
                    }
                    f73Var2.B = null;
                    return true;
                }
            } else {
                i = 8;
            }
            boolean z2 = true;
            byte b2 = this.e;
            mt6 mt6Var = this.c;
            if (b2 == 0) {
                int i68 = 4;
                int i69 = 0;
                long b3 = mt6Var.b(ys1Var, true, false, 4);
                if (b3 == -2) {
                    ys1Var.j();
                    while (true) {
                        byte[] bArr11 = this.a;
                        ys1Var.a(i69, i68, bArr11);
                        byte b4 = bArr11[i69];
                        int i70 = i;
                        i3 = 0;
                        while (true) {
                            if (i3 < i70) {
                                long j5 = mt6.d[i3] & b4;
                                i3++;
                                if (j5 == 0) {
                                    i70 = 8;
                                } else {
                                    break;
                                }
                            } else {
                                i3 = -1;
                                break;
                            }
                        }
                        if (i3 != -1 && i3 <= 4) {
                            a = (int) mt6.a(i3, false, bArr11);
                            Object obj = this.d.a;
                            if (a == 357149030 || a == 272869232 || a == 524531317 || a == 475249515 || a == 374648427) {
                                break;
                            }
                        }
                        ys1Var.k(1);
                        i68 = 4;
                        i69 = 0;
                        i = 8;
                    }
                    ys1Var.k(i3);
                    b3 = a;
                }
                z2 = true;
                z = false;
                if (b3 == -1) {
                    return false;
                }
                this.f = (int) b3;
                this.e = (byte) 1;
                b2 = 1;
            } else {
                z = false;
            }
            if (b2 == 1) {
                this.g = mt6Var.b(ys1Var, z, z2, 8);
                this.e = (byte) 2;
            }
            zd7 zd7Var2 = this.d;
            int i71 = this.f;
            Object obj2 = zd7Var2.a;
            switch (i71) {
                case ConnectionsManager.RequestFlagNeedQuickAck /* 128 */:
                case 143:
                case 160:
                case 166:
                case 174:
                case 182:
                case 183:
                case 187:
                case 224:
                case 225:
                case 16868:
                case 17849:
                case 18407:
                case 19899:
                case 20532:
                case 20533:
                case 21936:
                case 21968:
                case 25152:
                case 28032:
                case 30113:
                case 30320:
                case 272869232:
                case 290298740:
                case 357149030:
                case 374648427:
                case 408125543:
                case 440786851:
                case 475249515:
                case 524531317:
                    i2 = 1;
                    break;
                case 131:
                case 136:
                case 137:
                case 145:
                case 146:
                case 152:
                case 155:
                case 159:
                case 176:
                case 179:
                case 186:
                case 215:
                case 231:
                case 238:
                case 240:
                case 241:
                case 247:
                case 251:
                case 16871:
                case 16980:
                case 17029:
                case 17143:
                case 18401:
                case 18408:
                case 20529:
                case 20530:
                case 21420:
                case 21432:
                case 21680:
                case 21682:
                case 21690:
                case 21930:
                case 21938:
                case 21945:
                case 21946:
                case 21947:
                case 21948:
                case 21949:
                case 21998:
                case 22186:
                case 22203:
                case 25188:
                case 29636:
                case 29637:
                case 30114:
                case 30321:
                case 2352003:
                case 2807729:
                    i2 = 2;
                    break;
                case 133:
                case 134:
                case 17026:
                case 17276:
                case 21358:
                case 2274716:
                    i2 = 3;
                    break;
                case 161:
                case 163:
                case 165:
                case 16877:
                case 16981:
                case 18402:
                case 21419:
                case 25506:
                case 30322:
                    i2 = 4;
                    break;
                case 181:
                case 17545:
                case 21969:
                case 21970:
                case 21971:
                case 21972:
                case 21973:
                case 21974:
                case 21975:
                case 21976:
                case 21977:
                case 21978:
                case 30323:
                case 30324:
                case 30325:
                    i2 = 5;
                    break;
                default:
                    i2 = 0;
                    break;
            }
            if (i2 != 0) {
                if (i2 == 1) {
                    long position = ys1Var.getPosition();
                    arrayDeque.push(new wb1(this.f, this.g + position));
                    this.d.y(this.f, position, this.g);
                    this.e = (byte) 0;
                    return true;
                }
                if (i2 == 2) {
                    long j6 = this.g;
                    if (j6 <= 8) {
                        zd7Var2.r(i71, b(ys1Var, (int) j6));
                        this.e = (byte) 0;
                        return true;
                    }
                    throw wr4.a("Invalid integer size: " + this.g, null);
                }
                if (i2 == 3) {
                    byte b5 = 0;
                    long j7 = this.g;
                    if (j7 > 2147483647L) {
                        throw wr4.a("String element size: " + this.g, null);
                    }
                    int i72 = (int) j7;
                    if (i72 == 0) {
                        str = "";
                    } else {
                        byte[] bArr12 = new byte[i72];
                        ys1Var.readFully(bArr12, 0, i72);
                        while (i72 > 0 && bArr12[i72 - 1] == 0) {
                            i72--;
                        }
                        b5 = 0;
                        str = new String(bArr12, 0, i72);
                    }
                    zd7Var2.z(i71, str);
                    this.e = b5;
                    return true;
                }
                if (i2 == 4) {
                    zd7Var2.d(i71, (int) this.g, ys1Var);
                    this.e = (byte) 0;
                    return true;
                }
                if (i2 != 5) {
                    throw wr4.a("Invalid element type " + i2, null);
                }
                long j8 = this.g;
                if (j8 != 4 && j8 != 8) {
                    throw wr4.a("Invalid float size: " + this.g, null);
                }
                int i73 = (int) j8;
                double intBitsToFloat = i73 == 4 ? Float.intBitsToFloat((int) r5) : Double.longBitsToDouble(b(ys1Var, i73));
                f73 f73Var3 = (f73) zd7Var2.a;
                if (i71 == 181) {
                    f73Var3.b(i71);
                    f73Var3.B.T = (int) intBitsToFloat;
                } else if (i71 != 17545) {
                    switch (i71) {
                        case 21969:
                            f73Var3.b(i71);
                            f73Var3.B.F = (float) intBitsToFloat;
                            break;
                        case 21970:
                            f73Var3.b(i71);
                            f73Var3.B.G = (float) intBitsToFloat;
                            break;
                        case 21971:
                            f73Var3.b(i71);
                            f73Var3.B.H = (float) intBitsToFloat;
                            break;
                        case 21972:
                            f73Var3.b(i71);
                            f73Var3.B.I = (float) intBitsToFloat;
                            break;
                        case 21973:
                            f73Var3.b(i71);
                            f73Var3.B.J = (float) intBitsToFloat;
                            break;
                        case 21974:
                            f73Var3.b(i71);
                            f73Var3.B.K = (float) intBitsToFloat;
                            break;
                        case 21975:
                            f73Var3.b(i71);
                            f73Var3.B.L = (float) intBitsToFloat;
                            break;
                        case 21976:
                            f73Var3.b(i71);
                            f73Var3.B.M = (float) intBitsToFloat;
                            break;
                        case 21977:
                            f73Var3.b(i71);
                            f73Var3.B.N = (float) intBitsToFloat;
                            break;
                        case 21978:
                            f73Var3.b(i71);
                            f73Var3.B.O = (float) intBitsToFloat;
                            break;
                        default:
                            switch (i71) {
                                case 30323:
                                    f73Var3.b(i71);
                                    f73Var3.B.v = (float) intBitsToFloat;
                                    break;
                                case 30324:
                                    f73Var3.b(i71);
                                    f73Var3.B.w = (float) intBitsToFloat;
                                    break;
                                case 30325:
                                    f73Var3.b(i71);
                                    f73Var3.B.x = (float) intBitsToFloat;
                                    break;
                            }
                    }
                } else {
                    f73Var3.w = (long) intBitsToFloat;
                }
                this.e = (byte) 0;
                return true;
            }
            ys1Var.k((int) this.g);
            this.e = (byte) 0;
        }
    }

    public final long b(ys1 ys1Var, int i) {
        try {
        ys1Var.readFully(this.a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.a[i2] & 255);
        }
        return j;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
