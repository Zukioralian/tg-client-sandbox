package org.telegram.ui.Opexgram;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.net.Uri;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.Objects;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;

public final class kf9 implements jy0, k98, wm6, h87, g44, l21, z83, j35, v41, xr4, lm1, OnFailureListener {
    public static kf9 b;
    public static final kf9 c = new kf9((byte) 1);
    public static final kf9 d = new kf9((byte) 2);
    public static final /* synthetic */ kf9 e = new kf9((byte) 3);
    public static final /* synthetic */ kf9 f = new kf9((byte) 4);
    public static final kf9 h = new kf9((byte) 5);
    public static final kf9 l = new kf9((byte) 6);
    public static final kf9 n = new kf9((byte) 7);
    public static final kf9 p = new kf9((byte) 8);
    public static final kf9 r = new kf9((byte) 9);
    public static final kf9 s = new kf9((byte) 10);
    public static final kf9 t = new kf9((byte) 11);
    public static final /* synthetic */ kf9 v = new kf9((byte) 12);
    public static kf9 w;
    public final /* synthetic */ byte a;

    public /* synthetic */ kf9(byte b2) {
        this.a = b2;
    }

    public static ky2 l(jy2 jy2Var, i8 i8Var) {
        IOException iOException = (IOException) i8Var.c;
        if (!(iOException instanceof dh2)) {
            return null;
        }
        int i = ((dh2) iOException).c;
        if (i != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503) {
            return null;
        }
        if (jy2Var.e) {
            if (jy2Var.a(2)) {
                return new ky2(2, 60000L);
            }
            if (jy2Var.a(1)) {
                return new ky2(1, 300000L);
            }
            return null;
        }
        if (jy2Var.a(1)) {
            return new ky2(1, 300000L);
        }
        if (jy2Var.a(2)) {
            return new ky2(2, 60000L);
        }
        return null;
    }

    public static long n(i8 i8Var) {
        for (Throwable th = (IOException) i8Var.c; th != null; th = th.getCause()) {
            if ((th instanceof wr4) || (th instanceof FileNotFoundException) || (th instanceof ah2) || (th instanceof sy2)) {
                return -9223372036854775807L;
            }
            if ((th instanceof v81) && ((v81) th).a == 2008) {
                return -9223372036854775807L;
            }
        }
        return Math.min((i8Var.b - 1) * 1000, 5000);
    }

    public static void o(JsonReader jsonReader, pj2 pj2Var) {
        try {
        jsonReader.beginArray();
        boolean z = false;
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                jsonReader.beginObject();
                String str = null;
                String str2 = null;
                b66 b66Var = null;
                while (jsonReader.hasNext()) {
                    String nextName = jsonReader.nextName();
                    if (nextName.equals("BASE-ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        str = jsonReader.nextString();
                    } else if (nextName.equals("ID") && jsonReader.peek().equals(JsonToken.STRING)) {
                        str2 = jsonReader.nextString();
                    } else if (nextName.equals("URI-REPLACEMENT") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                        jsonReader.beginObject();
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        HashMap hashMap3 = new HashMap();
                        String str3 = null;
                        while (jsonReader.hasNext()) {
                            String nextName2 = jsonReader.nextName();
                            if (nextName2.equals("HOST") && jsonReader.peek().equals(JsonToken.STRING)) {
                                str3 = jsonReader.nextString();
                                if (str3.isEmpty()) {
                                    throw wr4.c("The HOST string is present but empty");
                                }
                            } else if (nextName2.equals("PARAMS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName3 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap.put(nextName3, jsonReader.nextString());
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (nextName2.equals("PER-VARIANT-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName4 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap2.put(nextName4, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else if (nextName2.equals("PER-RENDITION-URIS") && jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    if (jsonReader.peek().equals(JsonToken.STRING)) {
                                        hashMap3.put(nextName5, Uri.parse(jsonReader.nextString()));
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        b66Var = new b66(str3, hashMap, hashMap2, hashMap3);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (str == null) {
                    throw wr4.c("BASE-ID field is missing in a PATHWAY-CLONE object");
                }
                if (str2 == null) {
                    throw wr4.c("ID field is missing in a PATHWAY-CLONE object");
                }
                if (b66Var == null) {
                    throw wr4.c("URI-REPLACEMENT field is missing in a PATHWAY-CLONE object");
                }
                pj2Var.c(new a66(str, str2, b66Var));
                z = true;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (!z) {
            throw wr4.c("The PATHWAY-CLONES array is present but empty");
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static void p(JsonReader jsonReader, pj2 pj2Var) {
        try {
        HashSet hashSet = new HashSet();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            if (jsonReader.peek().equals(JsonToken.STRING)) {
                String nextString = jsonReader.nextString();
                if (!hashSet.add(nextString)) {
                    throw wr4.c("The pathway ID (" + nextString + ") appears more than once in the PATHWAY-PRIORITY array");
                }
                pj2Var.c(nextString);
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endArray();
        if (hashSet.isEmpty()) {
            throw wr4.c("The PATHWAY-PRIORITY array is present but empty");
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public static synchronized void q() {
        synchronized (kf9.class) {
            if (b == null) {
                b = new kf9((byte) 0);
            }
        }
    }

    public static final CharSequence s(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // g44
    public final Object J() {
        return new LinkedHashSet();
    }

    @Override // z83
    public final MediaCodecInfo a(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    @Override // wm6
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // jy0
    public final Object b(ir5 ir5Var) {
        switch (this.a) {
            case 1:
                Object e2 = ir5Var.e(new p65(fy.class, Executor.class));
                e2.getClass();
                return new sq1((Executor) e2);
            case 3:
                return new tq7((e38) ir5Var.a(e38.class), (tq1) ir5Var.a(tq1.class));
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return new ld7();
            default:
                return new ub5(ir5Var.c(wf8.class));
        }
    }

    @Override // lm1
    public final int c(Context context, String str, boolean z) {
        return mm1.d(context, str, z);
    }

    @Override // lm1
    public final int d(Context context, String str) {
        return mm1.a(context, str);
    }

    @Override // z83
    public final boolean e(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return "secure-playback".equals(str) && "video/avc".equals(str2);
    }

    @Override // z83
    public final boolean f(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v25, types: [g56] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5, types: [qx] */
    /* JADX WARN: Type inference failed for: r9v7 */
    public final rx g(String str, eu euVar, EnumMap enumMap) {
        int i = 0;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        qx qxVar;
        boolean z;
        int i7;
        qx b2;
        int i8;
        int i9;
        int length;
        tv5 tv5Var;
        gp1 gp1Var = gp1.b;
        qx rxVar = null;
        Charset forName = enumMap.containsKey(gp1Var) ? Charset.forName(enumMap.get(gp1Var).toString()) : null;
        gp1 gp1Var2 = gp1.a;
        int parseInt = enumMap.containsKey(gp1Var2) ? Integer.parseInt(enumMap.get(gp1Var2).toString()) : 33;
        gp1 gp1Var3 = gp1.l;
        byte b3 = 0;
        int parseInt2 = enumMap.containsKey(gp1Var3) ? Integer.parseInt(enumMap.get(gp1Var3).toString()) : 0;
        if (euVar != eu.a) {
            h12.m(euVar, "Can only encode AZTEC, but got ");
            return null;
        }
        byte[] bytes = str.getBytes(forName != null ? forName : StandardCharsets.ISO_8859_1);
        g56 g56Var = g56.f;
        int i10 = 4;
        int i11 = 2;
        byte b4 = 46;
        int i12 = 3;
        if (forName != null) {
            ke0 a = ke0.a(forName);
            if (a == null) {
                h12.m(forName, "No ECI code for character set ");
                return null;
            }
            int i13 = a.a[0];
            jh6 jh6Var = g56Var.e(4, 0).b;
            if (i13 < 0) {
                jh6Var.getClass();
                tv5Var = new tv5(jh6Var, 0, 3);
                length = 3;
            } else {
                if (i13 > 999999) {
                    bq2.j("ECI code must be between 0 and 999999");
                    return null;
                }
                byte[] bytes2 = Integer.toString(i13).getBytes(StandardCharsets.ISO_8859_1);
                int length2 = bytes2.length;
                jh6Var.getClass();
                tv5 tv5Var2 = new tv5(jh6Var, length2, 3);
                int length3 = bytes2.length;
                int i14 = 0;
                while (i14 < length3) {
                    tv5 tv5Var3 = new tv5(tv5Var2, bytes2[i14] - 46, 4);
                    i14++;
                    tv5Var2 = tv5Var3;
                }
                length = (bytes2.length << 2) + 3;
                tv5Var = tv5Var2;
            }
            g56Var = new g56(tv5Var, g56Var.a, 0, g56Var.d + length);
        }
        List<g56> singletonList = Collections.singletonList(g56Var);
        int i15 = 0;
        while (true) {
            boolean z2 = true;
            if (i15 >= bytes.length) {
                break;
            }
            int i16 = i15 + 1;
            qx rxVar2 = rxVar;
            byte b5 = i16 < bytes.length ? bytes[i16] : b3;
            byte b6 = bytes[i15];
            if (b6 == 13) {
                if (b5 == 10) {
                    i9 = i11;
                }
                i9 = 0;
            } else if (b6 == 44) {
                if (b5 == 32) {
                    i9 = i10;
                }
                i9 = 0;
            } else if (b6 != b4) {
                if (b6 == 58 && b5 == 32) {
                    i9 = 5;
                }
                i9 = 0;
            } else {
                if (b5 == 32) {
                    i9 = 3;
                }
                i9 = 0;
            }
            if (i9 > 0) {
                LinkedList linkedList = new LinkedList();
                for (g56 g56Var2 : singletonList) {
                    g56 b7 = g56Var2.b(i15);
                    linkedList.add(b7.d(i10, i9));
                    if (g56Var2.a != i10) {
                        linkedList.add(b7.e(i10, i9));
                    }
                    if (i9 == 3 || i9 == i10) {
                        linkedList.add(b7.d(i11, 16 - i9).d(i11, 1));
                    }
                    if (g56Var2.c > 0) {
                        linkedList.add(g56Var2.a(i15).a(i16));
                    }
                }
                singletonList = bf2.a(linkedList);
                i15 = i16;
            } else {
                LinkedList linkedList2 = new LinkedList();
                for (g56 g56Var3 : singletonList) {
                    char c2 = (char) (bytes[i15] & 255);
                    int[][] iArr = bf2.c;
                    int i17 = g56Var3.a;
                    boolean z3 = iArr[i17][c2] > 0 ? z2 : false;
                    Object obj = rxVar2;
                    int i18 = 0;
                    while (i18 <= i10) {
                        boolean z4 = z2;
                        int i19 = iArr[i18][c2];
                        Object obj2 = obj;
                        if (i19 > 0) {
                            if (obj == null) {
                                obj2 = g56Var3.b(i15);
                            }
                            g56 r6 = (g56) obj2;
                            if (!z3 || i18 == i17 || i18 == i11) {
                                linkedList2.add(r6.d(i18, i19));
                            }
                            if (!z3 && bf2.d[i17][i18] >= 0) {
                                linkedList2.add(r6.e(i18, i19));
                            }
                            obj = r6;
                        }
                        i18++;
                        z2 = z4;
                        i10 = 4;
                        i11 = 2;
                        obj = obj;
                    }
                    boolean z5 = z2;
                    if (g56Var3.c > 0 || iArr[i17][c2] == 0) {
                        linkedList2.add(g56Var3.a(i15));
                    }
                    z2 = z5;
                    i10 = 4;
                    i11 = 2;
                }
                singletonList = bf2.a(linkedList2);
            }
            i15++;
            i10 = 4;
            b3 = 0;
            i11 = 2;
            b4 = 46;
            rxVar = rxVar2;
        }
        qx rxVar3 = rxVar;
        g56 g56Var4 = (g56) Collections.min(singletonList, new hf3((byte) 7));
        g56Var4.getClass();
        ArrayList arrayList = new ArrayList();
        for (jh6 jh6Var2 = g56Var4.b(bytes.length).b; jh6Var2 != null; jh6Var2 = jh6Var2.a) {
            arrayList.add(jh6Var2);
        }
        qx qxVar2 = new qx();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((jh6) arrayList.get(size)).a(qxVar2, bytes);
        }
        int i20 = qxVar2.b;
        int i21 = 11;
        int g = of4.g(i20, parseInt, 100, 11);
        int i22 = i20 + g;
        int[] iArr2 = gj7.a;
        if (parseInt2 == 0) {
            qx r9 = rxVar3;
            int i23 = 0;
            int i24 = 0;
            while (i23 <= i) {
                boolean z6 = i23 <= i12;
                if (z6) {
                    i2 = i23 + 1;
                    i3 = 88;
                } else {
                    i2 = i23;
                    i3 = 112;
                }
                i4 = (i3 + (i2 << 4)) * i2;
                if (i22 > i4) {
                    i5 = i24;
                } else {
                    if (r9 == null || i24 != iArr2[i2]) {
                        i5 = iArr2[i2];
                        r9 = gj7.c(qxVar2, i5);
                    } else {
                        i5 = i24;
                        r9 = r9;
                    }
                    int i25 = i4 - (i4 % i5);
                    if ((!z6 || r9.b <= (i5 << 6)) && r9.b + g <= i25) {
                        i6 = i5;
                        qxVar = r9;
                        z = z6;
                        i7 = i2;
                    }
                }
                i23++;
                i12 = 3;
                i = 32;
                i24 = i5;
                r9 = r9;
            }
            bq2.j("Data too large for an Aztec code");
            return null;
        }
        z = parseInt2 < 0;
        i7 = Math.abs(parseInt2);
        if (i7 > (z ? 4 : 32)) {
            bq2.j(nv1.j(parseInt2, "Illegal value ", " for layers"));
            return null;
        }
        i4 = ((z ? 88 : 112) + (i7 << 4)) * i7;
        i6 = iArr2[i7];
        int i26 = i4 - (i4 % i6);
        qxVar = gj7.c(qxVar2, i6);
        int i27 = qxVar.b;
        if (g + i27 > i26) {
            bq2.j("Data to large for user specified layer");
            return null;
        }
        if (z && i27 > (i6 << 6)) {
            bq2.j("Data to large for user specified layer");
            return null;
        }
        qx b8 = gj7.b(qxVar, i4, i6);
        int i28 = qxVar.b / i6;
        qx qxVar3 = new qx();
        if (z) {
            qxVar3.b(i7 - 1, 2);
            qxVar3.b(i28 - 1, 6);
            b2 = gj7.b(qxVar3, 28, 4);
        } else {
            qxVar3.b(i7 - 1, 5);
            qxVar3.b(i28 - 1, 11);
            b2 = gj7.b(qxVar3, 40, 4);
            i21 = 14;
        }
        int i29 = i21 + (i7 << 2);
        int[] iArr3 = new int[i29];
        if (z) {
            for (int i30 = 0; i30 < i29; i30++) {
                iArr3[i30] = i30;
            }
            i8 = i29;
        } else {
            int i31 = i29 / 2;
            i8 = i29 + 1 + (((i31 - 1) / 15) << 1);
            int i32 = i8 / 2;
            for (int i33 = 0; i33 < i31; i33++) {
                iArr3[(i31 - i33) - 1] = (i32 - i33) - 1;
                iArr3[i31 + i33] = (i33 / 15) + i33 + i32 + 1;
            }
        }
        rx rxVar4 = new rx(i8, i8);
        int i34 = 0;
        for (int i35 = 0; i35 < i7; i35++) {
            int i36 = ((i7 - i35) << 2) + (z ? 9 : 12);
            for (int i37 = 0; i37 < i36; i37++) {
                int i38 = i37 << 1;
                for (int i39 = 0; i39 < 2; i39++) {
                    if (b8.d(i34 + i38 + i39)) {
                        int i40 = i35 << 1;
                        rxVar4.c(iArr3[i40 + i39], iArr3[i40 + i37]);
                    }
                    if (b8.d((i36 << 1) + i34 + i38 + i39)) {
                        int i41 = i35 << 1;
                        rxVar4.c(iArr3[i41 + i37], iArr3[((i29 - 1) - i41) - i39]);
                    }
                    if (b8.d((i36 << 2) + i34 + i38 + i39)) {
                        int i42 = (i29 - 1) - (i35 << 1);
                        rxVar4.c(iArr3[i42 - i39], iArr3[i42 - i37]);
                    }
                    if (b8.d((i36 * 6) + i34 + i38 + i39)) {
                        int i43 = i35 << 1;
                        rxVar4.c(iArr3[((i29 - 1) - i43) - i37], iArr3[i43 + i39]);
                    }
                }
            }
            i34 += i36 << 3;
        }
        int i44 = i8 / 2;
        int i45 = 0;
        if (z) {
            while (i45 < 7) {
                int i46 = (i44 - 3) + i45;
                if (b2.d(i45)) {
                    rxVar4.c(i46, i44 - 5);
                }
                if (b2.d(i45 + 7)) {
                    rxVar4.c(i44 + 5, i46);
                }
                if (b2.d(20 - i45)) {
                    rxVar4.c(i46, i44 + 5);
                }
                if (b2.d(27 - i45)) {
                    rxVar4.c(i44 - 5, i46);
                }
                i45++;
            }
        } else {
            while (i45 < 10) {
                int i47 = (i45 / 5) + (i44 - 5) + i45;
                if (b2.d(i45)) {
                    rxVar4.c(i47, i44 - 7);
                }
                if (b2.d(i45 + 10)) {
                    rxVar4.c(i44 + 7, i47);
                }
                if (b2.d(29 - i45)) {
                    rxVar4.c(i47, i44 + 7);
                }
                if (b2.d(39 - i45)) {
                    rxVar4.c(i44 - 7, i47);
                }
                i45++;
            }
        }
        if (z) {
            gj7.a(rxVar4, i44, 5);
        } else {
            gj7.a(rxVar4, i44, 7);
            int i48 = 0;
            int i49 = 0;
            while (i48 < (i29 / 2) - 1) {
                for (int i50 = i44 & 1; i50 < i8; i50 += 2) {
                    int i51 = i44 - i49;
                    rxVar4.c(i51, i50);
                    int i52 = i44 + i49;
                    rxVar4.c(i52, i50);
                    rxVar4.c(i50, i51);
                    rxVar4.c(i50, i52);
                }
                i48 += 15;
                i49 += 16;
            }
        }
        int i53 = rxVar4.a;
        int i54 = rxVar4.b;
        int max = Math.max(0, i53);
        int max2 = Math.max(0, i54);
        int min = Math.min(max / i53, max2 / i54);
        int i55 = (max - (i53 * min)) / 2;
        int i56 = (max2 - (i54 * min)) / 2;
        rx rxVar5 = new rx(max, max2);
        int i57 = 0;
        while (i57 < i54) {
            int i58 = i55;
            int i59 = 0;
            while (i59 < i53) {
                if (rxVar4.b(i59, i57)) {
                    rxVar5.d(i58, i56, min, min);
                }
                i59++;
                i58 += min;
            }
            i57++;
            i56 += min;
        }
        return rxVar5;
    }

    @Override // z83
    public final int i() {
        return MediaCodecList.getCodecCount();
    }

    @Override // xr4
    public final Object j(Uri uri, w81 w81Var) {
        try {
        JsonReader jsonReader = new JsonReader(new InputStreamReader(w81Var));
        try {
            if (!jsonReader.peek().equals(JsonToken.BEGIN_OBJECT)) {
                throw wr4.c("Steering manifest JSON should be an object at root");
            }
            pj2 pj2Var = new pj2(4);
            pj2 pj2Var2 = new pj2(4);
            jsonReader.beginObject();
            Uri uri2 = null;
            int i = 1;
            long j = -9223372036854775807L;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                if (nextName.equals("VERSION") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    i = jsonReader.nextInt();
                } else if (nextName.equals("TTL") && jsonReader.peek().equals(JsonToken.NUMBER)) {
                    j = jsonReader.nextInt() * 1000;
                } else if (nextName.equals("RELOAD-URI") && jsonReader.peek().equals(JsonToken.STRING)) {
                    uri2 = Uri.parse(jsonReader.nextString());
                } else if (nextName.equals("PATHWAY-PRIORITY") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    p(jsonReader, pj2Var);
                } else if (nextName.equals("PATHWAY-CLONES") && jsonReader.peek().equals(JsonToken.BEGIN_ARRAY)) {
                    o(jsonReader, pj2Var2);
                } else {
                    jsonReader.skipValue();
                }
            }
            jsonReader.endObject();
            gb5 f2 = pj2Var.f();
            if (f2.isEmpty()) {
                throw wr4.c("PATHWAY-PRIORITY field is missing");
            }
            c66 c66Var = new c66(i, j, uri2, f2, pj2Var2.f());
            jsonReader.close();
            return c66Var;
        } catch (Throwable th) {
            try {
                jsonReader.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // z83
    public final boolean k() {
        return false;
    }

    public final int m(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }

    @Override // k98
    public final Object zza() {
        throw new IllegalStateException();
    }

    @Override // j35
    public final void r() {
    }

    @Override // j35
    public final void h(int i, Serializable serializable) {
    }
}
