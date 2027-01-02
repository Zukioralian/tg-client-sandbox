package org.telegram.ui.Opexgram;
import android.media.MediaDrmException;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class wf8 implements jy0, wm6, g44, fr1, q81, h87, ei8, zo9, pb5 {
    public static final wf8 b = new wf8((byte) 1);
    public static final wf8 c = new wf8((byte) 2);
    public static final /* synthetic */ wf8 d = new wf8((byte) 3);
    public static final /* synthetic */ wf8 e = new wf8((byte) 4);
    public static final wf8 f = new wf8((byte) 5);
    public static final wf8 h = new wf8((byte) 6);
    public static final wf8 l = new wf8((byte) 7);
    public static final /* synthetic */ wf8 n = new wf8((byte) 8);
    public static final wf8 p = new wf8((byte) 9);
    public static final wf8 r = new wf8((byte) 10);
    public static final wf8 s = new wf8((byte) 11);
    public static final wf8 t = new wf8((byte) 12);
    public static wf8 v;
    public final /* synthetic */ byte a;

    public /* synthetic */ wf8(byte b2) {
        this.a = b2;
    }

    public static rx p(byte[][] bArr, int i) {
        int i2 = i << 1;
        rx rxVar = new rx(bArr[0].length + i2, bArr.length + i2);
        int[] iArr = rxVar.d;
        int length = iArr.length;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = 0;
        }
        int i4 = (rxVar.b - i) - 1;
        int i5 = 0;
        while (i5 < bArr.length) {
            byte[] bArr2 = bArr[i5];
            for (int i6 = 0; i6 < bArr[0].length; i6++) {
                if (bArr2[i6] == 1) {
                    rxVar.c(i6 + i, i4);
                }
            }
            i5++;
            i4--;
        }
        return rxVar;
    }

    public static byte[][] q(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i = 0; i < bArr.length; i++) {
            int length = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    @Override // g44
    public final Object J() {
        return new LinkedHashMap();
    }

    @Override // fr1
    public final Map a(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        try {
        fm8 fm8Var = (fm8) ((ar9) obj).k();
        o88 o88Var = new o88((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = xq7.a;
        obtain.writeStrongBinder(o88Var);
        Parcel obtain2 = Parcel.obtain();
        try {
            fm8Var.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // wm6
    public final Object apply(Object obj) {
        ud9 ud9Var = (ud9) obj;
        try { if (false) OpexgramThrow.declare(IOException.class);
            int i = ud9Var.i();
            byte[] bArr = new byte[i];
            go9 go9Var = new go9(bArr, i);
            uq9 a = rq9.c.a(ud9.class);
            vn5 vn5Var = go9Var.a;
            if (vn5Var == null) {
                vn5Var = new vn5(go9Var);
            }
            a.g(ud9Var, vn5Var);
            if (i - go9Var.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e2) {
            le6.g(x93.j("Serializing ", ud9Var.getClass().getName(), " to a byte array threw an IOException (should never happen)."), e2);
            return null;
        }
    }

    @Override // jy0
    public final Object b(ir5 ir5Var) {
        switch (this.a) {
            case 3:
                return new e38((ov3) ir5Var.a(ov3.class));
            case 8:
                return new zw7((d38) ir5Var.a(d38.class), (tq1) ir5Var.a(tq1.class));
            default:
                ut0 ut0Var = new ut0();
                d80 d80Var = new d80((byte) 4);
                ReferenceQueue referenceQueue = ut0Var.a;
                Set set = ut0Var.b;
                set.add(new yw7(ut0Var, referenceQueue, set, d80Var));
                Thread thread = new Thread(new gv7(referenceQueue, set, (byte) 17), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return ut0Var;
        }
    }

    @Override // fr1
    public final er1 c() {
        throw new IllegalStateException();
    }

    @Override // q81
    public final s81 createDataSource() {
        return new du1(false);
    }

    @Override // fr1
    public final p32 e(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // fr1
    public final byte[] f() {
        try {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0259 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rx g(String str, eu euVar, EnumMap enumMap) {
        try {
        int i = 0;
        gp1 gp1Var;
        pm1 pm1Var;
        boolean z;
        char c2;
        char c3;
        boolean z2;
        int i2;
        int i3;
        int[][] iArr;
        int i4;
        boolean z3;
        boolean z4;
        int i5;
        int i6;
        int i7;
        byte[] bytes = null;
        char charAt;
        int i8;
        char charAt2;
        byte b2 = this.a;
        gp1 gp1Var2 = gp1.c;
        gp1 gp1Var3 = gp1.a;
        switch (b2) {
            case 20:
                if (euVar == eu.c) {
                    gp1 gp1Var4 = gp1.d;
                    boolean parseBoolean = enumMap.containsKey(gp1Var4) ? Boolean.parseBoolean(enumMap.get(gp1Var4).toString()) : false;
                    gp1 gp1Var5 = gp1.e;
                    if (enumMap.containsKey(gp1Var5)) {
                        String obj = enumMap.get(gp1Var5).toString();
                        if (obj == null) {
                            f67.j("Name is null");
                        } else if (!obj.equals("AUTO")) {
                            if (obj.equals("TEXT")) {
                                i = 2;
                            } else if (obj.equals("BYTE")) {
                                i = 3;
                            } else if (obj.equals("NUMERIC")) {
                                i = 4;
                            } else {
                                bq2.j("No enum constant com.google.zxing.pdf417.encoder.Compaction.".concat(obj));
                            }
                            gp1Var = gp1.f;
                            if (enumMap.containsKey(gp1Var)) {
                                enumMap.get(gp1Var).getClass();
                                be4.c();
                            } else {
                                int parseInt = enumMap.containsKey(gp1Var2) ? Integer.parseInt(enumMap.get(gp1Var2).toString()) : 30;
                                int parseInt2 = enumMap.containsKey(gp1Var3) ? Integer.parseInt(enumMap.get(gp1Var3).toString()) : 2;
                                gp1 gp1Var6 = gp1.b;
                                Charset forName = enumMap.containsKey(gp1Var6) ? Charset.forName(enumMap.get(gp1Var6).toString()) : null;
                                gp1 gp1Var7 = gp1.h;
                                boolean z5 = enumMap.containsKey(gp1Var7) && Boolean.parseBoolean(enumMap.get(gp1Var7).toString());
                                if (parseInt2 < 0 || parseInt2 > 8) {
                                    bq2.j("Error correction level must be between 0 and 8!");
                                } else {
                                    int i9 = 1 << (parseInt2 + 1);
                                    byte[] bArr = gq4.a;
                                    if (str.isEmpty()) {
                                        throw new wo("Empty message not allowed");
                                    }
                                    if (2 == i) {
                                        gq4.a(127, str, "Consider specifying Compaction.AUTO instead of Compaction.TEXT");
                                    }
                                    if (forName == null && !z5) {
                                        gq4.a(255, str, "Consider specifying EncodeHintType.PDF417_AUTO_ECI and/or EncodeTypeHint.CHARACTER_SET");
                                    }
                                    StringBuilder sb = new StringBuilder(str.length());
                                    if (z5) {
                                        pm1Var = new y90(str, forName);
                                    } else {
                                        gp2 gp2Var = new gp2();
                                        gp2Var.b = str;
                                        Charset charset = gq4.e;
                                        if (forName == null) {
                                            forName = charset;
                                            pm1Var = gp2Var;
                                        } else {
                                            pm1Var = gp2Var;
                                            if (!charset.equals(forName)) {
                                                ke0 a = ke0.a(forName);
                                                pm1Var = gp2Var;
                                                if (a != null) {
                                                    gq4.f(a.a[0], sb);
                                                    pm1Var = gp2Var;
                                                }
                                            }
                                        }
                                    }
                                    int length = pm1Var.length();
                                    int E = yz4.E(i);
                                    if (E == 1) {
                                        z = parseBoolean;
                                        gq4.e(0, length, 0, pm1Var, sb);
                                    } else if (E == 2) {
                                        z = parseBoolean;
                                        if (z5) {
                                            gq4.c(0, pm1Var.length(), 0, pm1Var, sb);
                                        } else {
                                            byte[] bytes2 = pm1Var.toString().getBytes(forName);
                                            gq4.b(bytes2.length, 1, sb, bytes2);
                                        }
                                    } else if (E != 3) {
                                        int i10 = 0;
                                        int i11 = 0;
                                        int i12 = 0;
                                        while (i10 < length) {
                                            while (i10 < length) {
                                                if (pm1Var.b(i10)) {
                                                    gq4.f(pm1Var.a(i10), sb);
                                                    i10++;
                                                } else {
                                                    int length2 = pm1Var.length();
                                                    char c4 = '0';
                                                    if (i10 < length2) {
                                                        int i13 = i10;
                                                        int i14 = 0;
                                                        while (i13 < length2 && !pm1Var.b(i13)) {
                                                            char charAt3 = pm1Var.charAt(i13);
                                                            if (charAt3 >= c4 && charAt3 <= '9') {
                                                                i14++;
                                                                i13++;
                                                                c4 = '0';
                                                            }
                                                        }
                                                        i4 = i14;
                                                    } else {
                                                        i4 = 0;
                                                    }
                                                    int i15 = 13;
                                                    if (i4 >= 13) {
                                                        sb.append((char) 902);
                                                        gq4.d(pm1Var, i10, i4, sb);
                                                        i10 += i4;
                                                        z3 = parseBoolean;
                                                        z4 = z5;
                                                        i11 = 2;
                                                        i12 = 0;
                                                    } else {
                                                        int length3 = pm1Var.length();
                                                        int i16 = i10;
                                                        while (true) {
                                                            z3 = parseBoolean;
                                                            if (i16 < length3) {
                                                                int i17 = 0;
                                                                while (i17 < i15 && i16 < length3 && !pm1Var.b(i16)) {
                                                                    char charAt4 = pm1Var.charAt(i16);
                                                                    z4 = z5;
                                                                    if (charAt4 < '0' || charAt4 > '9') {
                                                                        i8 = 13;
                                                                        if (i17 < i8) {
                                                                            i5 = (i16 - i10) - i17;
                                                                        } else {
                                                                            if (i17 <= 0) {
                                                                                if (!pm1Var.b(i16) && ((charAt2 = pm1Var.charAt(i16)) == '\t' || charAt2 == '\n' || charAt2 == '\r' || (charAt2 >= ' ' && charAt2 <= '~'))) {
                                                                                    i16++;
                                                                                }
                                                                            }
                                                                            parseBoolean = z3;
                                                                            z5 = z4;
                                                                            i15 = 13;
                                                                        }
                                                                    } else {
                                                                        i17++;
                                                                        i16++;
                                                                        z5 = z4;
                                                                        i15 = 13;
                                                                    }
                                                                }
                                                                z4 = z5;
                                                                i8 = i15;
                                                                if (i17 < i8) {
                                                                    break;
                                                                }
                                                            } else {
                                                                z4 = z5;
                                                                break;
                                                            }
                                                        }
                                                        i5 = i16 - i10;
                                                        if (i5 >= 5 || i4 == length) {
                                                            if (i11 != 0) {
                                                                sb.append((char) 900);
                                                                i6 = 0;
                                                                i11 = 0;
                                                            } else {
                                                                i6 = i12;
                                                            }
                                                            int e2 = gq4.e(i10, i5, i6, pm1Var, sb);
                                                            i10 += i5;
                                                            i12 = e2;
                                                        } else {
                                                            Charset charset2 = z4 ? null : forName;
                                                            CharsetEncoder newEncoder = charset2 == null ? null : charset2.newEncoder();
                                                            int length4 = pm1Var.length();
                                                            int i18 = i10;
                                                            for (; i18 < length4; i18++) {
                                                                int i19 = i18;
                                                                int i20 = 0;
                                                                while (i20 < 13 && !pm1Var.b(i19) && (charAt = pm1Var.charAt(i19)) >= '0' && charAt <= '9' && (i19 = i18 + (i20 = i20 + 1)) < length4) {
                                                                }
                                                                if (i20 >= 13) {
                                                                    i7 = i18 - i10;
                                                                    if (i7 == 0) {
                                                                        i7 = 1;
                                                                    }
                                                                    bytes = !z4 ? null : pm1Var.subSequence(i10, i10 + i7).toString().getBytes(forName);
                                                                    if (bytes == null ? bytes.length == 1 : i7 == 1) {
                                                                        if (i11 == 0) {
                                                                            if (z4) {
                                                                                gq4.c(i10, 1, 0, pm1Var, sb);
                                                                            } else {
                                                                                gq4.b(1, 0, sb, bytes);
                                                                            }
                                                                            i10 += i7;
                                                                        }
                                                                    }
                                                                    if (z4) {
                                                                        gq4.c(i10, i10 + i7, i11, pm1Var, sb);
                                                                    } else {
                                                                        gq4.b(bytes.length, i11, sb, bytes);
                                                                    }
                                                                    i11 = 1;
                                                                    i12 = 0;
                                                                    i10 += i7;
                                                                } else {
                                                                    if (newEncoder != null && !newEncoder.canEncode(pm1Var.charAt(i18))) {
                                                                        char charAt5 = pm1Var.charAt(i18);
                                                                        throw new wo("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                                                    }
                                                                }
                                                            }
                                                            i7 = i18 - i10;
                                                            if (i7 == 0) {
                                                            }
                                                            if (!z4) {
                                                            }
                                                            if (bytes == null) {
                                                                if (i11 == 0) {
                                                                }
                                                                if (z4) {
                                                                }
                                                                i11 = 1;
                                                                i12 = 0;
                                                            } else {
                                                                if (i11 == 0) {
                                                                }
                                                                if (z4) {
                                                                }
                                                                i11 = 1;
                                                                i12 = 0;
                                                            }
                                                            i10 += i7;
                                                        }
                                                    }
                                                    parseBoolean = z3;
                                                    z5 = z4;
                                                }
                                            }
                                            z = parseBoolean;
                                        }
                                        z = parseBoolean;
                                    } else {
                                        z = parseBoolean;
                                        sb.append((char) 902);
                                        gq4.d(pm1Var, 0, length, sb);
                                    }
                                    String sb2 = sb.toString();
                                    int length5 = sb2.length();
                                    float f2 = 0.0f;
                                    int i21 = 2;
                                    int[] iArr2 = null;
                                    int i22 = 2;
                                    while (true) {
                                        if (i21 <= 30) {
                                            int i23 = length5 + 1 + i9;
                                            int i24 = i23 / i21;
                                            int i25 = i24 + 1;
                                            if (i21 * i25 < i23 + i21) {
                                                i24 = i25;
                                            }
                                            if (i24 >= 2) {
                                                if (i24 <= 30) {
                                                    float f3 = (((i21 * 17) + 69) * 0.357f) / (i24 * 2.0f);
                                                    if (iArr2 == null || Math.abs(f3 - 3.0f) <= Math.abs(f2 - 3.0f)) {
                                                        iArr2 = new int[]{i21, i24};
                                                        f2 = f3;
                                                    }
                                                }
                                                i22 = i21;
                                                i21++;
                                            } else {
                                                break;
                                            }
                                        } else {
                                            i21 = i22;
                                            break;
                                        }
                                    }
                                    if (iArr2 == null) {
                                        int i26 = length5 + 1 + i9;
                                        int i27 = i26 / i21;
                                        int i28 = i27 + 1;
                                        if (i21 * i28 < i26 + i21) {
                                            i27 = i28;
                                        }
                                        if (i27 < 2) {
                                            c2 = 0;
                                            c3 = 1;
                                            iArr2 = new int[]{2, 2};
                                            if (iArr2 != null) {
                                                throw new wo("Unable to fit message in columns");
                                            }
                                            int i29 = iArr2[c2];
                                            int i30 = iArr2[c3];
                                            int i31 = (i29 * i30) - i9 > length5 + 1 ? (((i29 * i30) - i9) - length5) - 1 : 0;
                                            if (length5 + i9 + 1 > 929) {
                                                throw new wo("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                                            }
                                            int i32 = length5 + i31 + 1;
                                            StringBuilder sb3 = new StringBuilder(i32);
                                            sb3.append((char) i32);
                                            sb3.append(sb2);
                                            for (int i33 = 0; i33 < i31; i33++) {
                                                sb3.append((char) 900);
                                            }
                                            String sb4 = sb3.toString();
                                            if (parseInt2 >= 0 && parseInt2 <= 8) {
                                                char[] cArr = new char[i9];
                                                int length6 = sb4.length();
                                                for (int i34 = 0; i34 < length6; i34++) {
                                                    int i35 = i9 - 1;
                                                    int charAt6 = (sb4.charAt(i34) + cArr[i35]) % 929;
                                                    while (true) {
                                                        iArr = pl7.a;
                                                        if (i35 >= 1) {
                                                            cArr[i35] = (char) ((cArr[i35 - 1] + (929 - ((iArr[parseInt2][i35] * charAt6) % 929))) % 929);
                                                            i35--;
                                                        } else {
                                                            break;
                                                        }
                                                    }
                                                    cArr[0] = (char) ((929 - ((charAt6 * iArr[parseInt2][0]) % 929)) % 929);
                                                }
                                                StringBuilder sb5 = new StringBuilder(i9);
                                                for (int i36 = i9 - 1; i36 >= 0; i36--) {
                                                    char c5 = cArr[i36];
                                                    if (c5 != 0) {
                                                        cArr[i36] = (char) (929 - c5);
                                                    }
                                                    sb5.append(cArr[i36]);
                                                }
                                                String sb6 = sb5.toString();
                                                fu fuVar = new fu((byte) 0);
                                                fuVar.d = new i8[i30];
                                                for (int i37 = 0; i37 < i30; i37++) {
                                                    ((i8[]) fuVar.d)[i37] = new i8(((i29 + 4) * 17) + 1, (byte) 1);
                                                }
                                                fuVar.c = i29 * 17;
                                                fuVar.b = i30;
                                                fuVar.a = -1;
                                                String concat = sb4.concat(sb6);
                                                int i38 = 0;
                                                int i39 = 0;
                                                while (i38 < i30) {
                                                    int i40 = i38 % 3;
                                                    fuVar.a++;
                                                    ml7.a(130728, 17, fuVar.c());
                                                    if (i40 == 0) {
                                                        int i41 = (i38 / 3) * 30;
                                                        i2 = yz4.g(i30, 1, 3, i41);
                                                        i3 = (i29 - 1) + i41;
                                                    } else if (i40 == 1) {
                                                        int i42 = (i38 / 3) * 30;
                                                        int i43 = i30 - 1;
                                                        int i44 = (parseInt2 * 3) + i42 + (i43 % 3);
                                                        int i45 = i42 + (i43 / 3);
                                                        i2 = i44;
                                                        i3 = i45;
                                                    } else {
                                                        int i46 = (i38 / 3) * 30;
                                                        i2 = (i29 - 1) + i46;
                                                        i3 = (parseInt2 * 3) + i46 + ((i30 - 1) % 3);
                                                    }
                                                    int[][] iArr3 = ml7.a;
                                                    ml7.a(iArr3[i40][i2], 17, fuVar.c());
                                                    int i47 = i39;
                                                    for (int i48 = 0; i48 < i29; i48++) {
                                                        ml7.a(iArr3[i40][concat.charAt(i47)], 17, fuVar.c());
                                                        i47++;
                                                    }
                                                    if (z) {
                                                        ml7.a(260649, 1, fuVar.c());
                                                    } else {
                                                        ml7.a(iArr3[i40][i3], 17, fuVar.c());
                                                        ml7.a(260649, 18, fuVar.c());
                                                    }
                                                    i38++;
                                                    i39 = i47;
                                                }
                                                byte[][] e3 = fuVar.e(1, 4);
                                                if (e3[0].length < e3.length) {
                                                    e3 = q(e3);
                                                    z2 = true;
                                                } else {
                                                    z2 = false;
                                                }
                                                int min = Math.min(0 / e3[0].length, 0 / e3.length);
                                                if (min <= 1) {
                                                    return p(e3, parseInt);
                                                }
                                                byte[][] e4 = fuVar.e(min, min << 2);
                                                if (z2) {
                                                    e4 = q(e4);
                                                }
                                                return p(e4, parseInt);
                                            }
                                            bq2.j("Error correction level must be between 0 and 8!");
                                        }
                                    }
                                    c2 = 0;
                                    c3 = 1;
                                    if (iArr2 != null) {
                                    }
                                }
                            }
                        }
                        i = 0;
                        gp1Var = gp1.f;
                        if (enumMap.containsKey(gp1Var)) {
                        }
                    }
                    i = 1;
                    gp1Var = gp1.f;
                    if (enumMap.containsKey(gp1Var)) {
                    }
                } else {
                    h12.m(euVar, "Can only encode PDF_417, but got ");
                }
                return null;
            default:
                if (str.isEmpty()) {
                    bq2.j("Found empty contents");
                } else if (euVar == eu.d) {
                    xp1 valueOf = enumMap.containsKey(gp1Var3) ? xp1.valueOf(enumMap.get(gp1Var3).toString()) : xp1.L;
                    int parseInt3 = enumMap.containsKey(gp1Var2) ? Integer.parseInt(enumMap.get(gp1Var2).toString()) : 4;
                    m60 m60Var = (m60) ip1.b(str, valueOf, enumMap).f;
                    if (m60Var != null) {
                        int i49 = m60Var.b;
                        int i50 = m60Var.c;
                        int i51 = parseInt3 << 1;
                        int i52 = i49 + i51;
                        int i53 = i51 + i50;
                        int max = Math.max(0, i52);
                        int max2 = Math.max(0, i53);
                        int min2 = Math.min(max / i52, max2 / i53);
                        int i54 = (max - (i49 * min2)) / 2;
                        int i55 = (max2 - (i50 * min2)) / 2;
                        rx rxVar = new rx(max, max2);
                        int i56 = 0;
                        while (i56 < i50) {
                            int i57 = i54;
                            int i58 = 0;
                            while (i58 < i49) {
                                if (m60Var.a(i58, i56) == 1) {
                                    rxVar.d(i57, i55, min2, min2);
                                }
                                i58++;
                                i57 += min2;
                            }
                            i56++;
                            i55 += min2;
                        }
                        return rxVar;
                    }
                    le6.d();
                } else {
                    h12.m(euVar, "Can only encode QR_CODE, but got ");
                }
                return null;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // fr1
    public final void h(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // fr1
    public final byte[] j(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // fr1
    public final void k(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // fr1
    public final dr1 l(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // fr1
    public final int m() {
        return 1;
    }

    @Override // fr1
    public final void n(byte[] bArr, ey4 ey4Var) {
    }

    @Override // fr1
    public final boolean o(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // ei8
    public final ok8 zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // ei8
    public final boolean zzc(Class cls) {
        return false;
    }

    public /* synthetic */ wf8(Object obj, byte b2) {
        this.a = b2;
    }

    @Override // fr1
    public final void release() {
    }

    @Override // fr1
    public final void d(j53 j53Var) {
    }

    @Override // fr1
    public final void i(byte[] bArr) {
    }
}
