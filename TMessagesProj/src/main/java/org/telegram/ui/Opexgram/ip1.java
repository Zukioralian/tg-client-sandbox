package org.telegram.ui.Opexgram;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

public abstract class ip1 {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};
    public static final Charset b = StandardCharsets.ISO_8859_1;

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d A[LOOP:0: B:13:0x0022->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(String str, uv3 uv3Var, qx qxVar, Charset charset) {
        try {
        int i;
        int ordinal = uv3Var.ordinal();
        int i2 = 0;
        if (ordinal == 1) {
            int length = str.length();
            while (i2 < length) {
                int charAt = str.charAt(i2) - '0';
                int i3 = i2 + 2;
                if (i3 < length) {
                    qxVar.b(((str.charAt(i2 + 1) - '0') * 10) + (charAt * 100) + (str.charAt(i3) - '0'), 10);
                    i2 += 3;
                } else {
                    i2++;
                    if (i2 < length) {
                        qxVar.b((charAt * 10) + (str.charAt(i2) - '0'), 7);
                        i2 = i3;
                    } else {
                        qxVar.b(charAt, 4);
                    }
                }
            }
            return;
        }
        if (ordinal == 2) {
            int length2 = str.length();
            while (i2 < length2) {
                char charAt2 = str.charAt(i2);
                int[] iArr = a;
                int i4 = charAt2 < '`' ? iArr[charAt2] : -1;
                if (i4 == -1) {
                    throw new wo();
                }
                int i5 = i2 + 1;
                if (i5 < length2) {
                    char charAt3 = str.charAt(i5);
                    int i6 = charAt3 < '`' ? iArr[charAt3] : -1;
                    if (i6 == -1) {
                        throw new wo();
                    }
                    qxVar.b((i4 * 45) + i6, 11);
                    i2 += 2;
                } else {
                    qxVar.b(i4, 6);
                    i2 = i5;
                }
            }
            return;
        }
        if (ordinal == 4) {
            byte[] bytes = str.getBytes(charset);
            int length3 = bytes.length;
            while (i2 < length3) {
                qxVar.b(bytes[i2], 8);
                i2++;
            }
            return;
        }
        if (ordinal != 6) {
            throw new wo("Invalid mode: " + uv3Var);
        }
        Charset charset2 = i96.b;
        if (charset2 == null) {
            throw new wo("SJIS Charset not supported on this platform");
        }
        byte[] bytes2 = str.getBytes(charset2);
        if (bytes2.length % 2 != 0) {
            throw new wo("Kanji byte size not even");
        }
        int length4 = bytes2.length - 1;
        while (i2 < length4) {
            int i7 = ((bytes2[i2] & 255) << 8) | (bytes2[i2 + 1] & 255);
            int i8 = 33088;
            if (i7 < 33088 || i7 > 40956) {
                if (i7 < 57408 || i7 > 60351) {
                    i = -1;
                    if (i != -1) {
                        throw new wo("Invalid byte sequence");
                    }
                    qxVar.b(((i >> 8) * 192) + (i & 255), 13);
                    i2 += 2;
                } else {
                    i8 = 49472;
                }
            }
            i = i7 - i8;
            if (i != -1) {
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x0475, code lost:

        if (r9 < 8) goto L217;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0252 A[LOOP:27: B:359:0x0250->B:360:0x0252, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02a1 A[LOOP:2: B:57:0x029f->B:58:0x02a1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static lm6 b(String str, xp1 xp1Var, Map map) {
        try {
        boolean z;
        boolean z2;
        boolean z3 = false;
        Charset forName = null;
        int i = 0;
        int i2;
        uv3 uv3Var;
        int i3;
        gu6 gu6Var;
        int i4;
        int i5 = 0;
        int e = 0;
        int i6;
        gu6 gu6Var2 = null;
        qx qxVar = null;
        ke0 a2;
        int length;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        byte[][] bArr;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 1;
        if (map != null) {
            gp1 gp1Var = gp1.s;
            if (map.containsKey(gp1Var) && Boolean.parseBoolean(map.get(gp1Var).toString())) {
                z = true;
                if (map != null) {
                    gp1 gp1Var2 = gp1.r;
                    if (map.containsKey(gp1Var2) && Boolean.parseBoolean(map.get(gp1Var2).toString())) {
                        z2 = true;
                        gp1 gp1Var3 = gp1.b;
                        z3 = map == null && map.containsKey(gp1Var3);
                        Charset charset = b;
                        if (z3) {
                            try {
                                forName = Charset.forName(map.get(gp1Var3).toString());
                            } catch (UnsupportedCharsetException unused) {
                            }
                            uv3 uv3Var2 = uv3.h;
                            int i21 = 8;
                            int i22 = 4;
                            if (z2) {
                                i = 0;
                                i2 = 1;
                                Charset charset2 = i96.b;
                                if (charset2 != null && charset2.equals(forName) && c(str)) {
                                    uv3Var = uv3.n;
                                } else {
                                    boolean z4 = false;
                                    boolean z5 = false;
                                    int i23 = 0;
                                    while (true) {
                                        if (i23 < str.length()) {
                                            char charAt = str.charAt(i23);
                                            if (charAt < '0' || charAt > '9') {
                                                if ((charAt < '`' ? a[charAt] : -1) == -1) {
                                                    break;
                                                }
                                                z4 = true;
                                            } else {
                                                z5 = true;
                                            }
                                            i23++;
                                        } else if (z4) {
                                            uv3Var = uv3.e;
                                        } else if (z5) {
                                            uv3Var = uv3.d;
                                        }
                                    }
                                    uv3Var = uv3Var2;
                                }
                                qx qxVar2 = new qx();
                                if (uv3Var == uv3Var2 && z3 && (a2 = ke0.a(forName)) != null) {
                                    i3 = 4;
                                    qxVar2.b(7, 4);
                                    qxVar2.b(a2.a[0], 8);
                                } else {
                                    i3 = 4;
                                }
                                if (z) {
                                    qxVar2.b(5, i3);
                                }
                                qxVar2.b(uv3Var.b, i3);
                                qx qxVar3 = new qx();
                                a(str, uv3Var, qxVar3, forName);
                                if (map != null) {
                                    gp1 gp1Var4 = gp1.n;
                                    if (map.containsKey(gp1Var4)) {
                                        gu6Var = gu6.c(Integer.parseInt(map.get(gp1Var4).toString()));
                                        if (!d(uv3Var.a(gu6Var) + qxVar2.b + qxVar3.b, gu6Var, xp1Var)) {
                                            throw new wo("Data too big for requested version");
                                        }
                                        qx qxVar4 = new qx();
                                        i4 = qxVar2.b;
                                        qxVar4.c(i4);
                                        for (i5 = i; i5 < i4; i5++) {
                                            qxVar4.a(qxVar2.d(i5));
                                        }
                                        e = uv3Var != uv3Var2 ? qxVar3.e() : str.length();
                                        int a3 = uv3Var.a(gu6Var);
                                        i6 = 1 << a3;
                                        if (e < i6) {
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(e);
                                            sb.append(" is bigger than ");
                                            sb.append(i6 - 1);
                                            throw new wo(sb.toString());
                                        }
                                        qxVar4.b(e, a3);
                                        int i24 = qxVar3.b;
                                        qxVar4.c(qxVar4.b + i24);
                                        for (int i25 = i; i25 < i24; i25++) {
                                            qxVar4.a(qxVar3.d(i25));
                                        }
                                        uv3Var2 = uv3Var;
                                        gu6Var2 = gu6Var;
                                        qxVar = qxVar4;
                                    }
                                }
                                int a4 = uv3Var.a(gu6.c(1)) + qxVar2.b + qxVar3.b;
                                int i26 = 1;
                                while (i26 <= 40) {
                                    gu6 c = gu6.c(i26);
                                    if (d(a4, c, xp1Var)) {
                                        int a5 = uv3Var.a(c) + qxVar2.b + qxVar3.b;
                                        int i27 = 1;
                                        while (i27 <= 40) {
                                            gu6 c2 = gu6.c(i27);
                                            if (d(a5, c2, xp1Var)) {
                                                gu6Var = c2;
                                                qx qxVar42 = new qx();
                                                i4 = qxVar2.b;
                                                qxVar42.c(i4);
                                                while (i5 < i4) {
                                                }
                                                if (uv3Var != uv3Var2) {
                                                }
                                                int a32 = uv3Var.a(gu6Var);
                                                i6 = 1 << a32;
                                                if (e < i6) {
                                                }
                                            } else {
                                                i27++;
                                                i21 = 8;
                                                i = 0;
                                            }
                                        }
                                        throw new wo("Data too big");
                                    }
                                    i26++;
                                    i21 = 8;
                                    i = 0;
                                }
                                throw new wo("Data too big");
                            }
                            if (forName.equals(charset)) {
                                forName = null;
                            }
                            ax1 ax1Var = new ax1(str, forName, z, xp1Var);
                            xp1 xp1Var2 = (xp1) ax1Var.d;
                            gu6[] gu6VarArr = {ax1.q(1), ax1.q(2), ax1.q(3)};
                            di[] diVarArr = {ax1Var.l(gu6VarArr[0]), ax1Var.l(gu6VarArr[1]), ax1Var.l(gu6VarArr[2])};
                            int i28 = 0;
                            int i29 = -1;
                            int i30 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                            for (int i31 = 3; i28 < i31; i31 = 3) {
                                di diVar = diVarArr[i28];
                                int i32 = i20;
                                int F = diVar.F((gu6) diVar.c);
                                if (d(F, gu6VarArr[i28], xp1Var2) && F < i30) {
                                    i30 = F;
                                    i29 = i28;
                                }
                                i28++;
                                i20 = i32;
                            }
                            i2 = i20;
                            if (i29 < 0) {
                                throw new wo("Data too big for any version");
                            }
                            di diVar2 = diVarArr[i29];
                            qx qxVar5 = new qx();
                            ArrayList arrayList = (ArrayList) diVar2.b;
                            int size = arrayList.size();
                            int i33 = 0;
                            while (i33 < size) {
                                Object obj = arrayList.get(i33);
                                i33++;
                                mv3 mv3Var = (mv3) obj;
                                int i34 = mv3Var.c;
                                di diVar3 = mv3Var.e;
                                int i35 = i19;
                                ax1 ax1Var2 = (ax1) diVar3.d;
                                uv3 uv3Var3 = mv3Var.a;
                                qxVar5.b(uv3Var3.b, i22);
                                int i36 = mv3Var.d;
                                if (i36 > 0) {
                                    qxVar5.b(mv3Var.a(), uv3Var3.a((gu6) diVar3.c));
                                }
                                if (uv3Var3 == uv3.l) {
                                    qxVar5.b(ke0.a(((om1) ax1Var2.c).a[i34].charset()).a[i35], 8);
                                } else if (i36 > 0) {
                                    String str2 = (String) ax1Var2.b;
                                    int i37 = mv3Var.b;
                                    a(str2.substring(i37, i36 + i37), uv3Var3, qxVar5, ((om1) ax1Var2.c).a[i34].charset());
                                }
                                i19 = i35;
                                i22 = 4;
                            }
                            i = i19;
                            gu6Var2 = (gu6) diVar2.c;
                            qxVar = qxVar5;
                            ap7 ap7Var = gu6Var2.c[xp1Var.ordinal()];
                            int i38 = gu6Var2.d;
                            int i39 = ap7Var.a;
                            fu6[] fu6VarArr = (fu6[]) ap7Var.b;
                            length = fu6VarArr.length;
                            i7 = i;
                            int i40 = i7;
                            while (i7 < length) {
                                i40 += fu6VarArr[i7].a;
                                i7++;
                            }
                            int i41 = i38 - (i40 * i39);
                            i8 = i41 << 3;
                            if (qxVar.b <= i8) {
                                throw new wo("data bits cannot fit in the QR Code" + qxVar.b + " > " + i8);
                            }
                            for (int i42 = i; i42 < 4 && qxVar.b < i8; i42++) {
                                qxVar.a(i != 0);
                            }
                            boolean z6 = i != 0;
                            int i43 = qxVar.b & 7;
                            if (i43 > 0) {
                                while (i43 < i21) {
                                    qxVar.a(z6);
                                    i43++;
                                    z6 = false;
                                }
                            }
                            int e2 = i41 - qxVar.e();
                            for (int i44 = 0; i44 < e2; i44++) {
                                qxVar.b((i44 & 1) == 0 ? 236 : 17, i21);
                            }
                            if (qxVar.b != i8) {
                                throw new wo("Bits size does not equal capacity");
                            }
                            int i45 = 0;
                            for (fu6 fu6Var : fu6VarArr) {
                                i45 += fu6Var.a;
                            }
                            if (qxVar.e() != i41) {
                                throw new wo("Number of bits and data bytes does not match");
                            }
                            ArrayList arrayList2 = new ArrayList(i45);
                            int i46 = 0;
                            int i47 = 0;
                            int i48 = 0;
                            int i49 = 0;
                            while (i46 < i45) {
                                int i50 = i2;
                                int[] iArr = new int[i50];
                                int[] iArr2 = new int[i50];
                                if (i46 >= i45) {
                                    throw new wo("Block ID too large");
                                }
                                int i51 = i38 % i45;
                                int i52 = i45 - i51;
                                int i53 = i38 / i45;
                                int i54 = i41 / i45;
                                int i55 = i54 + 1;
                                int i56 = i53 - i54;
                                int i57 = (i53 + 1) - i55;
                                if (i56 != i57) {
                                    throw new wo("EC bytes mismatch");
                                }
                                if (i45 != i52 + i51) {
                                    throw new wo("RS blocks mismatch");
                                }
                                if (i38 != ((i55 + i57) * i51) + ((i54 + i56) * i52)) {
                                    throw new wo("Total bytes mismatch");
                                }
                                if (i46 < i52) {
                                    iArr[0] = i54;
                                    iArr2[0] = i56;
                                } else {
                                    iArr[0] = i55;
                                    iArr2[0] = i57;
                                }
                                int i58 = iArr[0];
                                byte[] bArr2 = new byte[i58];
                                int i59 = i47 << 3;
                                int i60 = i46;
                                int i61 = 0;
                                while (i61 < i58) {
                                    int i62 = i61;
                                    int i63 = i45;
                                    int i64 = 0;
                                    for (int i65 = 0; i65 < 8; i65++) {
                                        if (qxVar.d(i59)) {
                                            i64 |= 1 << (7 - i65);
                                        }
                                        i59++;
                                    }
                                    bArr2[i62] = (byte) i64;
                                    i61 = i62 + 1;
                                    i45 = i63;
                                }
                                int i66 = i45;
                                int i67 = iArr2[0];
                                int[] iArr3 = new int[i58 + i67];
                                for (int i68 = 0; i68 < i58; i68++) {
                                    iArr3[i68] = bArr2[i68] & 255;
                                }
                                new pr1(x52.l).E(i67, iArr3);
                                byte[] bArr3 = new byte[i67];
                                int i69 = 0;
                                while (i69 < i67) {
                                    int[] iArr4 = iArr3;
                                    bArr3[i69] = (byte) iArr4[i58 + i69];
                                    i69++;
                                    iArr3 = iArr4;
                                }
                                arrayList2.add(new ay(bArr2, bArr3));
                                i48 = Math.max(i48, i58);
                                i49 = Math.max(i49, i67);
                                i47 += iArr[0];
                                i46 = i60 + 1;
                                i45 = i66;
                                i2 = 1;
                            }
                            if (i41 != i47) {
                                throw new wo("Data bytes does not match offset");
                            }
                            qx qxVar6 = new qx();
                            for (int i70 = 0; i70 < i48; i70++) {
                                int size2 = arrayList2.size();
                                int i71 = 0;
                                while (i71 < size2) {
                                    Object obj2 = arrayList2.get(i71);
                                    i71++;
                                    byte[] bArr4 = ((ay) obj2).a;
                                    if (i70 < bArr4.length) {
                                        qxVar6.b(bArr4[i70], 8);
                                    }
                                }
                            }
                            for (int i72 = 0; i72 < i49; i72++) {
                                int size3 = arrayList2.size();
                                int i73 = 0;
                                while (i73 < size3) {
                                    Object obj3 = arrayList2.get(i73);
                                    i73++;
                                    byte[] bArr5 = ((ay) obj3).b;
                                    if (i72 < bArr5.length) {
                                        qxVar6.b(bArr5[i72], 8);
                                    }
                                }
                            }
                            if (i38 != qxVar6.e()) {
                                StringBuilder r = rq5.r(i38, "Interleaving error: ", " and ");
                                r.append(qxVar6.e());
                                r.append(" differ.");
                                throw new wo(r.toString());
                            }
                            lm6 lm6Var = new lm6();
                            lm6Var.b = -1;
                            lm6Var.d = xp1Var;
                            lm6Var.c = uv3Var2;
                            lm6Var.e = gu6Var2;
                            int i74 = (gu6Var2.a << 2) + 17;
                            m60 m60Var = new m60(i74, i74);
                            if (map != null) {
                                gp1 gp1Var5 = gp1.p;
                                if (map.containsKey(gp1Var5)) {
                                    i10 = Integer.parseInt(map.get(gp1Var5).toString());
                                    i9 = 8;
                                    if (i10 >= 0) {
                                    }
                                    i10 = -1;
                                    if (i10 == -1) {
                                        int i75 = -1;
                                        int i76 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                        int i77 = 0;
                                        while (i77 < i9) {
                                            ik7.a(qxVar6, xp1Var, gu6Var2, i77, m60Var);
                                            int i78 = 0;
                                            int a6 = av8.a(m60Var, false) + av8.a(m60Var, true);
                                            int i79 = 0;
                                            int i80 = 0;
                                            while (true) {
                                                i11 = m60Var.c;
                                                int i81 = i11 - 1;
                                                bArr = m60Var.a;
                                                i12 = m60Var.b;
                                                if (i79 >= i81) {
                                                    break;
                                                }
                                                byte[] bArr6 = bArr[i79];
                                                int i82 = i78;
                                                while (i82 < i12 - 1) {
                                                    byte b2 = bArr6[i82];
                                                    int i83 = i82 + 1;
                                                    int i84 = i79;
                                                    if (b2 == bArr6[i83]) {
                                                        byte[] bArr7 = bArr[i84 + 1];
                                                        if (b2 == bArr7[i82] && b2 == bArr7[i83]) {
                                                            i80++;
                                                        }
                                                    }
                                                    i82 = i83;
                                                    i79 = i84;
                                                }
                                                i79++;
                                                i78 = 0;
                                            }
                                            int i85 = (i80 * 3) + a6;
                                            int i86 = 0;
                                            int i87 = 0;
                                            while (i86 < i11) {
                                                int i88 = 0;
                                                while (i88 < i12) {
                                                    byte[] bArr8 = bArr[i86];
                                                    int i89 = i87;
                                                    int i90 = i88 + 6;
                                                    if (i90 < i12) {
                                                        i14 = i85;
                                                        if (bArr8[i88] == 1 && bArr8[i88 + 1] == 0 && bArr8[i88 + 2] == 1 && bArr8[i88 + 3] == 1 && bArr8[i88 + 4] == 1 && bArr8[i88 + 5] == 0 && bArr8[i90] == 1) {
                                                            int i91 = i88 - 4;
                                                            if (i91 >= 0 && bArr8.length >= i88) {
                                                                while (i91 < i88) {
                                                                    int i92 = i91;
                                                                    if (bArr8[i91] != 1) {
                                                                        i91 = i92 + 1;
                                                                    }
                                                                }
                                                                i15 = i89 + 1;
                                                                i16 = i86 + 6;
                                                                if (i16 < i11) {
                                                                    i18 = i15;
                                                                    byte b3 = 1;
                                                                    if (bArr[i86][i88] == 1 && bArr[i86 + 1][i88] == 0 && bArr[i86 + 2][i88] == 1 && bArr[i86 + 3][i88] == 1 && bArr[i86 + 4][i88] == 1 && bArr[i86 + 5][i88] == 0 && bArr[i16][i88] == 1) {
                                                                        int i93 = i86 - 4;
                                                                        if (i93 >= 0 && bArr.length >= i86) {
                                                                            while (i93 < i86) {
                                                                                if (bArr[i93][i88] != b3) {
                                                                                    i93++;
                                                                                    b3 = 1;
                                                                                }
                                                                            }
                                                                            i17 = i86;
                                                                            i87 = i18 + 1;
                                                                            i88++;
                                                                            i85 = i14;
                                                                            i86 = i17;
                                                                        }
                                                                        int i94 = i86 + 7;
                                                                        int i95 = i86 + 11;
                                                                        if (i94 >= 0 && bArr.length >= i95) {
                                                                            while (i94 < i95) {
                                                                                i17 = i86;
                                                                                if (bArr[i94][i88] != 1) {
                                                                                    i94++;
                                                                                    i86 = i17;
                                                                                }
                                                                            }
                                                                            i17 = i86;
                                                                            i87 = i18 + 1;
                                                                            i88++;
                                                                            i85 = i14;
                                                                            i86 = i17;
                                                                        }
                                                                    }
                                                                    i17 = i86;
                                                                } else {
                                                                    i17 = i86;
                                                                    i18 = i15;
                                                                }
                                                                i87 = i18;
                                                                i88++;
                                                                i85 = i14;
                                                                i86 = i17;
                                                            }
                                                            int i96 = i88 + 7;
                                                            int i97 = i88 + 11;
                                                            if (i96 >= 0 && bArr8.length >= i97) {
                                                                int i98 = i96;
                                                                while (i98 < i97) {
                                                                    int i99 = i98;
                                                                    int i100 = i97;
                                                                    if (bArr8[i99] != 1) {
                                                                        i98 = i99 + 1;
                                                                        i97 = i100;
                                                                    }
                                                                }
                                                                i15 = i89 + 1;
                                                                i16 = i86 + 6;
                                                                if (i16 < i11) {
                                                                }
                                                                i87 = i18;
                                                                i88++;
                                                                i85 = i14;
                                                                i86 = i17;
                                                            }
                                                        }
                                                    } else {
                                                        i14 = i85;
                                                    }
                                                    i15 = i89;
                                                    i16 = i86 + 6;
                                                    if (i16 < i11) {
                                                    }
                                                    i87 = i18;
                                                    i88++;
                                                    i85 = i14;
                                                    i86 = i17;
                                                }
                                                i86++;
                                            }
                                            int i101 = (i87 * 40) + i85;
                                            int i102 = 0;
                                            int i103 = 0;
                                            while (i102 < i11) {
                                                byte[] bArr9 = bArr[i102];
                                                int i104 = 0;
                                                while (true) {
                                                    i13 = i102;
                                                    if (i104 < i12) {
                                                        int i105 = i101;
                                                        if (bArr9[i104] == 1) {
                                                            i103++;
                                                        }
                                                        i104++;
                                                        i101 = i105;
                                                        i102 = i13;
                                                    } else {
                                                        break;
                                                    }
                                                }
                                                i102 = i13 + 1;
                                            }
                                            int i106 = i11 * i12;
                                            int abs = (((Math.abs((i103 << 1) - i106) * 10) / i106) * 10) + i101;
                                            if (abs < i76) {
                                                i76 = abs;
                                                i75 = i77;
                                            }
                                            i77++;
                                            i9 = 8;
                                        }
                                        i10 = i75;
                                    }
                                    lm6Var.b = i10;
                                    ik7.a(qxVar6, xp1Var, gu6Var2, i10, m60Var);
                                    lm6Var.f = m60Var;
                                    return lm6Var;
                                }
                            }
                            i9 = 8;
                            i10 = -1;
                            if (i10 == -1) {
                            }
                            lm6Var.b = i10;
                            ik7.a(qxVar6, xp1Var, gu6Var2, i10, m60Var);
                            lm6Var.f = m60Var;
                            return lm6Var;
                        }
                        forName = charset;
                        uv3 uv3Var22 = uv3.h;
                        int i212 = 8;
                        int i222 = 4;
                        if (z2) {
                        }
                        ap7 ap7Var2 = gu6Var2.c[xp1Var.ordinal()];
                        int i382 = gu6Var2.d;
                        int i392 = ap7Var2.a;
                        fu6[] fu6VarArr2 = (fu6[]) ap7Var2.b;
                        length = fu6VarArr2.length;
                        i7 = i;
                        int i402 = i7;
                        while (i7 < length) {
                        }
                        int i412 = i382 - (i402 * i392);
                        i8 = i412 << 3;
                        if (qxVar.b <= i8) {
                        }
                    }
                }
                z2 = false;
                gp1 gp1Var32 = gp1.b;
                if (map == null) {
                }
                Charset charset3 = b;
                if (z3) {
                }
                forName = charset3;
                uv3 uv3Var222 = uv3.h;
                int i2122 = 8;
                int i2222 = 4;
                if (z2) {
                }
                ap7 ap7Var22 = gu6Var2.c[xp1Var.ordinal()];
                int i3822 = gu6Var2.d;
                int i3922 = ap7Var22.a;
                fu6[] fu6VarArr22 = (fu6[]) ap7Var22.b;
                length = fu6VarArr22.length;
                i7 = i;
                int i4022 = i7;
                while (i7 < length) {
                }
                int i4122 = i3822 - (i4022 * i3922);
                i8 = i4122 << 3;
                if (qxVar.b <= i8) {
                }
            }
        }
        z = false;
        if (map != null) {
        }
        z2 = false;
        gp1 gp1Var322 = gp1.b;
        if (map == null) {
        }
        Charset charset32 = b;
        if (z3) {
        }
        forName = charset32;
        uv3 uv3Var2222 = uv3.h;
        int i21222 = 8;
        int i22222 = 4;
        if (z2) {
        }
        ap7 ap7Var222 = gu6Var2.c[xp1Var.ordinal()];
        int i38222 = gu6Var2.d;
        int i39222 = ap7Var222.a;
        fu6[] fu6VarArr222 = (fu6[]) ap7Var222.b;
        length = fu6VarArr222.length;
        i7 = i;
        int i40222 = i7;
        while (i7 < length) {
        }
        int i41222 = i38222 - (i40222 * i39222);
        i8 = i41222 << 3;
        if (qxVar.b <= i8) {
        }


        return null;
        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static boolean c(String str) {
        byte[] bytes = str.getBytes(i96.b);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i = 0; i < length; i += 2) {
            int i2 = bytes[i] & 255;
            if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(int i, gu6 gu6Var, xp1 xp1Var) {
        int i2 = gu6Var.d;
        ap7 ap7Var = gu6Var.c[xp1Var.ordinal()];
        byte b2 = ap7Var.a;
        int i3 = 0;
        for (fu6 fu6Var : (fu6[]) ap7Var.b) {
            i3 += fu6Var.a;
        }
        return i2 - (i3 * b2) >= (i + 7) / 8;
    }
}
