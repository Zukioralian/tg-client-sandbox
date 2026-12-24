package org.telegram.ui.Opexgram;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public abstract class wl7 {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(wf1[] wf1VarArr, byte[] bArr) {
        int i = 0;
        for (wf1 wf1Var : wf1VarArr) {
            i += ((((wf1Var.g << 1) + 7) & (-8)) / 8) + b(wf1Var.a, wf1Var.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + (wf1Var.e << 1) + wf1Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        if (Arrays.equals(bArr, yl7.c)) {
            for (wf1 wf1Var2 : wf1VarArr) {
                j(byteArrayOutputStream, wf1Var2, b(wf1Var2.a, wf1Var2.b, bArr));
                l(byteArrayOutputStream, wf1Var2);
                int[] iArr = wf1Var2.h;
                int length = iArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = iArr[i2];
                    gm8.f(byteArrayOutputStream, i4 - i3);
                    i2++;
                    i3 = i4;
                }
                k(byteArrayOutputStream, wf1Var2);
            }
        } else {
            for (wf1 wf1Var3 : wf1VarArr) {
                j(byteArrayOutputStream, wf1Var3, b(wf1Var3.a, wf1Var3.b, bArr));
            }
            for (wf1 wf1Var4 : wf1VarArr) {
                l(byteArrayOutputStream, wf1Var4);
                int[] iArr2 = wf1Var4.h;
                int length2 = iArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length2) {
                    int i7 = iArr2[i5];
                    gm8.f(byteArrayOutputStream, i7 - i6);
                    i5++;
                    i6 = i7;
                }
                k(byteArrayOutputStream, wf1Var4);
            }
        }
        if (byteArrayOutputStream.size() == i) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i);
    }

    public static String b(String str, String str2, byte[] bArr) {
        byte[] bArr2 = yl7.e;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = yl7.d;
        String str3 = (equals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return w80.m(new StringBuilder(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int[] c(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) gm8.d(byteArrayInputStream, 2);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static wf1[] d(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, wf1[] wf1VarArr) {
        byte[] bArr3 = yl7.f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, yl7.g)) {
                le6.f("Unsupported meta version");
                return null;
            }
            int d = (int) gm8.d(fileInputStream, 2);
            byte[] c = gm8.c(fileInputStream, (int) gm8.d(fileInputStream, 4), (int) gm8.d(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                le6.f("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
            try {
                wf1[] f = f(byteArrayInputStream, bArr2, d, wf1VarArr);
                byteArrayInputStream.close();
                return f;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(yl7.a, bArr2)) {
            le6.f("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            le6.f("Unsupported meta version");
            return null;
        }
        int d2 = (int) gm8.d(fileInputStream, 1);
        byte[] c2 = gm8.c(fileInputStream, (int) gm8.d(fileInputStream, 4), (int) gm8.d(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            le6.f("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(c2);
        try {
            wf1[] e = e(byteArrayInputStream2, d2, wf1VarArr);
            byteArrayInputStream2.close();
            return e;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static wf1[] e(ByteArrayInputStream byteArrayInputStream, int i, wf1[] wf1VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new wf1[0];
        }
        if (i != wf1VarArr.length) {
            le6.f("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int d = (int) gm8.d(byteArrayInputStream, 2);
            iArr[i2] = (int) gm8.d(byteArrayInputStream, 2);
            strArr[i2] = new String(gm8.b(byteArrayInputStream, d), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            wf1 wf1Var = wf1VarArr[i3];
            if (!wf1Var.b.equals(strArr[i3])) {
                le6.f("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            wf1Var.e = i4;
            wf1Var.h = c(byteArrayInputStream, i4);
        }
        return wf1VarArr;
    }

    public static wf1[] f(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, wf1[] wf1VarArr) {
        wf1 wf1Var;
        if (byteArrayInputStream.available() == 0) {
            return new wf1[0];
        }
        if (i != wf1VarArr.length) {
            le6.f("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            gm8.d(byteArrayInputStream, 2);
            String str = new String(gm8.b(byteArrayInputStream, (int) gm8.d(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long d = gm8.d(byteArrayInputStream, 4);
            int d2 = (int) gm8.d(byteArrayInputStream, 2);
            if (wf1VarArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                for (int i3 = 0; i3 < wf1VarArr.length; i3++) {
                    if (wf1VarArr[i3].b.equals(substring)) {
                        wf1Var = wf1VarArr[i3];
                        break;
                    }
                }
            }
            wf1Var = null;
            if (wf1Var == null) {
                le6.f("Missing profile key: ".concat(str));
                return null;
            }
            wf1Var.d = d;
            int[] c = c(byteArrayInputStream, d2);
            if (Arrays.equals(bArr, yl7.e)) {
                wf1Var.e = d2;
                wf1Var.h = c;
            }
        }
        return wf1VarArr;
    }

    public static wf1[] g(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, yl7.b)) {
            le6.f("Unsupported version");
            return null;
        }
        int d = (int) gm8.d(fileInputStream, 1);
        byte[] c = gm8.c(fileInputStream, (int) gm8.d(fileInputStream, 4), (int) gm8.d(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            le6.f("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
        try {
            wf1[] h = h(byteArrayInputStream, str, d);
            byteArrayInputStream.close();
            return h;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static wf1[] h(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new wf1[0];
        }
        wf1[] wf1VarArr = new wf1[i];
        for (int i3 = 0; i3 < i; i3++) {
            int d = (int) gm8.d(byteArrayInputStream, 2);
            int d2 = (int) gm8.d(byteArrayInputStream, 2);
            wf1VarArr[i3] = new wf1(str, new String(gm8.b(byteArrayInputStream, d), StandardCharsets.UTF_8), gm8.d(byteArrayInputStream, 4), d2, (int) gm8.d(byteArrayInputStream, 4), (int) gm8.d(byteArrayInputStream, 4), new int[d2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            wf1 wf1Var = wf1VarArr[i4];
            int available = byteArrayInputStream.available();
            int i5 = wf1Var.f;
            int i6 = wf1Var.g;
            TreeMap treeMap = wf1Var.i;
            int i7 = available - i5;
            int i8 = i2;
            while (byteArrayInputStream.available() > i7) {
                i8 += (int) gm8.d(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i8), 1);
                int d3 = (int) gm8.d(byteArrayInputStream, 2);
                while (d3 > 0) {
                    gm8.d(byteArrayInputStream, 2);
                    int d4 = (int) gm8.d(byteArrayInputStream, 1);
                    if (d4 != 6 && d4 != 7) {
                        while (d4 > 0) {
                            gm8.d(byteArrayInputStream, 1);
                            int i9 = i2;
                            int i10 = i4;
                            for (int d5 = (int) gm8.d(byteArrayInputStream, 1); d5 > 0; d5--) {
                                gm8.d(byteArrayInputStream, 2);
                            }
                            d4--;
                            i2 = i9;
                            i4 = i10;
                        }
                    }
                    d3--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i11 = i2;
            int i12 = i4;
            if (byteArrayInputStream.available() != i7) {
                le6.f("Read too much data during profile line parse");
                return null;
            }
            wf1Var.h = c(byteArrayInputStream, wf1Var.e);
            BitSet valueOf = BitSet.valueOf(gm8.b(byteArrayInputStream, (((i6 << 1) + 7) & (-8)) / 8));
            for (int i13 = i11; i13 < i6; i13++) {
                int i14 = valueOf.get(i13) ? 2 : i11;
                if (valueOf.get(i13 + i6)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (num == null) {
                        num = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(num.intValue() | i14));
                }
            }
            i4 = i12 + 1;
            i2 = i11;
        }
        return wf1VarArr;
    }

    public static boolean i(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, wf1[] wf1VarArr) {
        int i;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = yl7.a;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = yl7.b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] a2 = a(wf1VarArr, bArr3);
                gm8.e(byteArrayOutputStream, wf1VarArr.length, 1);
                gm8.e(byteArrayOutputStream, a2.length, 4);
                byte[] a3 = gm8.a(a2);
                gm8.e(byteArrayOutputStream, a3.length, 4);
                byteArrayOutputStream.write(a3);
                return true;
            }
            byte[] bArr4 = yl7.d;
            if (Arrays.equals(bArr, bArr4)) {
                gm8.e(byteArrayOutputStream, wf1VarArr.length, 1);
                for (wf1 wf1Var : wf1VarArr) {
                    int size = wf1Var.i.size() << 2;
                    String b2 = b(wf1Var.a, wf1Var.b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    gm8.f(byteArrayOutputStream, b2.getBytes(charset).length);
                    gm8.f(byteArrayOutputStream, wf1Var.h.length);
                    gm8.e(byteArrayOutputStream, size, 4);
                    gm8.e(byteArrayOutputStream, wf1Var.c, 4);
                    byteArrayOutputStream.write(b2.getBytes(charset));
                    Iterator it = wf1Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        gm8.f(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        gm8.f(byteArrayOutputStream, 0);
                    }
                    for (int i3 : wf1Var.h) {
                        gm8.f(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr5 = yl7.c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] a4 = a(wf1VarArr, bArr5);
                gm8.e(byteArrayOutputStream, wf1VarArr.length, 1);
                gm8.e(byteArrayOutputStream, a4.length, 4);
                byte[] a5 = gm8.a(a4);
                gm8.e(byteArrayOutputStream, a5.length, 4);
                byteArrayOutputStream.write(a5);
                return true;
            }
            byte[] bArr6 = yl7.e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            gm8.f(byteArrayOutputStream, wf1VarArr.length);
            for (wf1 wf1Var2 : wf1VarArr) {
                String str = wf1Var2.a;
                TreeMap treeMap = wf1Var2.i;
                String b3 = b(str, wf1Var2.b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                gm8.f(byteArrayOutputStream, b3.getBytes(charset2).length);
                gm8.f(byteArrayOutputStream, treeMap.size());
                gm8.f(byteArrayOutputStream, wf1Var2.h.length);
                gm8.e(byteArrayOutputStream, wf1Var2.c, 4);
                byteArrayOutputStream.write(b3.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    gm8.f(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : wf1Var2.h) {
                    gm8.f(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            gm8.f(byteArrayOutputStream2, wf1VarArr.length);
            int i5 = 2;
            for (wf1 wf1Var3 : wf1VarArr) {
                gm8.e(byteArrayOutputStream2, wf1Var3.c, 4);
                gm8.e(byteArrayOutputStream2, wf1Var3.d, 4);
                gm8.e(byteArrayOutputStream2, wf1Var3.g, 4);
                String b4 = b(wf1Var3.a, wf1Var3.b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = b4.getBytes(charset3).length;
                gm8.f(byteArrayOutputStream2, length2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(b4.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            g87 g87Var = new g87(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(g87Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            int i7 = 0;
            while (i6 < wf1VarArr.length) {
                try {
                    wf1 wf1Var4 = wf1VarArr[i6];
                    gm8.f(byteArrayOutputStream3, i6);
                    gm8.f(byteArrayOutputStream3, wf1Var4.e);
                    i7 = i7 + 4 + (wf1Var4.e << 1);
                    int[] iArr = wf1Var4.h;
                    int length3 = iArr.length;
                    int i8 = i2;
                    while (i2 < length3) {
                        int i9 = iArr[i2];
                        gm8.f(byteArrayOutputStream3, i9 - i8);
                        i2++;
                        i8 = i9;
                    }
                    i6++;
                    i2 = 0;
                } finally {
                }
            }
            int i10 = 2;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            g87 g87Var2 = new g87(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(g87Var2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i11 = 0;
            int i12 = 0;
            while (i11 < wf1VarArr.length) {
                try {
                    wf1 wf1Var5 = wf1VarArr[i11];
                    Iterator it3 = wf1Var5.i.entrySet().iterator();
                    int i13 = 0;
                    while (it3.hasNext()) {
                        i13 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        k(byteArrayOutputStream4, wf1Var5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            l(byteArrayOutputStream4, wf1Var5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            gm8.f(byteArrayOutputStream3, i11);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i14 = i12 + 6;
                            ArrayList arrayList4 = arrayList3;
                            gm8.e(byteArrayOutputStream3, length4, 4);
                            gm8.f(byteArrayOutputStream3, i13);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i12 = i14 + length4;
                            i11++;
                            arrayList3 = arrayList4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i12 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i12 + ", does not match actual size " + byteArray5.length);
            }
            g87 g87Var3 = new g87(4, true, byteArray5);
            byteArrayOutputStream3.close();
            arrayList2.add(g87Var3);
            long size2 = 12 + (arrayList2.size() << 4);
            gm8.e(byteArrayOutputStream, arrayList2.size(), 4);
            int i15 = 0;
            while (i15 < arrayList2.size()) {
                g87 g87Var4 = (g87) arrayList2.get(i15);
                int i16 = g87Var4.a;
                byte[] bArr7 = g87Var4.b;
                if (i16 == 1) {
                    i = 0;
                } else if (i16 == i10) {
                    i = 1;
                } else if (i16 == 3) {
                    i = 2;
                } else if (i16 == 4) {
                    i = 3;
                } else {
                    if (i16 != 5) {
                        throw null;
                    }
                    i = 4;
                }
                gm8.e(byteArrayOutputStream, i, 4);
                gm8.e(byteArrayOutputStream, size2, 4);
                if (g87Var4.c) {
                    long length5 = bArr7.length;
                    byte[] a6 = gm8.a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(a6);
                    gm8.e(byteArrayOutputStream, a6.length, 4);
                    gm8.e(byteArrayOutputStream, length5, 4);
                    length = a6.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    gm8.e(byteArrayOutputStream, bArr7.length, 4);
                    gm8.e(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i15++;
                arrayList5 = arrayList;
                i10 = 2;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i17));
            }
            return true;
        } finally {
            try {
                byteArrayOutputStream2.close();
                throw th;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
    }

    public static void j(ByteArrayOutputStream byteArrayOutputStream, wf1 wf1Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        gm8.f(byteArrayOutputStream, str.getBytes(charset).length);
        gm8.f(byteArrayOutputStream, wf1Var.e);
        gm8.e(byteArrayOutputStream, wf1Var.f, 4);
        gm8.e(byteArrayOutputStream, wf1Var.c, 4);
        gm8.e(byteArrayOutputStream, wf1Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, wf1 wf1Var) {
        byte[] bArr = new byte[(((wf1Var.g << 1) + 7) & (-8)) / 8];
        for (Map.Entry entry : ((Map<?, ?>) wf1Var.i).entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i = intValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i2 = intValue + wf1Var.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) (bArr[i3] | (1 << (i2 % 8)));
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, wf1 wf1Var) {
        int i = 0;
        for (Map.Entry entry : ((Map<?, ?>) wf1Var.i).entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                gm8.f(byteArrayOutputStream, intValue - i);
                gm8.f(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }
}
