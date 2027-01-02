package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public abstract class hu8 {
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0231, code lost:

        if (r11 != false) goto L108;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList a(String str) {
        long[] jArr;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        long j;
        int indexOf;
        int i5;
        long[] jArr2;
        int i6 = 0;
        ArrayList arrayList2;
        int[] iArr;
        int indexOf2;
        Long l = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\r?\\n");
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        long j2 = 0;
        long j3 = 0;
        int i7 = 0;
        while (i7 < split.length && arrayList3.size() < 2000) {
            String str2 = split[i7];
            if (str2 != null) {
                ArrayList arrayList5 = new ArrayList(2);
                int i8 = 0;
                while (true) {
                    i2 = i8;
                    while (i2 < str2.length() && str2.charAt(i2) == ' ') {
                        i2++;
                    }
                    if (i2 >= str2.length()) {
                        i3 = 0;
                        break;
                    }
                    i3 = 0;
                    if (str2.charAt(i2) != '[' || (indexOf2 = str2.indexOf(93, i2)) < 0) {
                        break;
                    }
                    String substring = str2.substring(i2 + 1, indexOf2);
                    long c2 = c(substring);
                    if (c2 >= j2) {
                        arrayList5.add(Long.valueOf(c2));
                    } else {
                        if (substring.length() >= 8 && "offset:".regionMatches(true, 0, substring, 0, 7)) {
                            try {
                                String trim = substring.substring(7).trim();
                                if (trim.startsWith("+")) {
                                    trim = trim.substring(1);
                                }
                                l = Long.valueOf(Long.parseLong(trim));
                            } catch (Throwable unused) {
                            }
                            if (l == null) {
                                j3 = l.longValue();
                            }
                        }
                        l = null;
                        if (l == null) {
                        }
                    }
                    i8 = indexOf2 + 1;
                }
                if (!arrayList5.isEmpty()) {
                    String trim2 = str2.substring(Math.min(i2, str2.length())).trim();
                    arrayList4.clear();
                    char c3 = '<';
                    if (trim2.indexOf(60) < 0) {
                        i4 = 1;
                        i = i7;
                    } else {
                        StringBuilder sb = new StringBuilder(trim2.length());
                        i4 = 1;
                        int i9 = i3;
                        while (i9 < trim2.length()) {
                            char charAt = trim2.charAt(i9);
                            if (charAt != c3 || (indexOf = trim2.indexOf(62, i9)) <= 0) {
                                j = j2;
                            } else {
                                j = j2;
                                long c4 = c(trim2.substring(i9 + 1, indexOf));
                                if (c4 >= j) {
                                    long[] jArr3 = new long[2];
                                    jArr3[i3] = sb.length();
                                    jArr3[1] = c4;
                                    arrayList4.add(jArr3);
                                    i9 = indexOf + 1;
                                    j2 = j;
                                    c3 = '<';
                                }
                            }
                            sb.append(charAt);
                            i9++;
                            j2 = j;
                            c3 = '<';
                        }
                        long j4 = j2;
                        String sb2 = sb.toString();
                        int length = sb2.length();
                        int i10 = i3;
                        while (true) {
                            if (i10 >= length) {
                                c = ' ';
                                break;
                            }
                            c = ' ';
                            if (sb2.charAt(i10) > ' ') {
                                break;
                            }
                            i10++;
                        }
                        while (length > i10 && sb2.charAt(length - 1) <= c) {
                            length--;
                        }
                        if (i10 > 0) {
                            int i11 = i3;
                            while (i11 < arrayList4.size()) {
                                long[] jArr4 = (long[]) arrayList4.get(i11);
                                jArr4[i3] = Math.max(j4, jArr4[i3] - i10);
                                i11++;
                                i7 = i7;
                                j4 = 0;
                            }
                        }
                        i = i7;
                        trim2 = sb2.substring(i10, length);
                    }
                    if (trim2.length() > 500) {
                        trim2 = trim2.substring(i3, 500);
                    }
                    if (arrayList5.size() == i4) {
                        if (!arrayList4.isEmpty()) {
                            int[] c5 = b43.c(trim2);
                            int length2 = c5.length / 2;
                            if (length2 != 0) {
                                jArr2 = new long[length2];
                                Arrays.fill(jArr2, -1L);
                                long j5 = Long.MIN_VALUE;
                                int i12 = 0;
                                int i13 = 0;
                                boolean z = false;
                                while (i12 < arrayList4.size() && i13 < length2) {
                                    long[] jArr5 = (long[]) arrayList4.get(i12);
                                    if (jArr5[1] > j5) {
                                        while (i13 < length2) {
                                            arrayList2 = arrayList4;
                                            iArr = c5;
                                            if (c5[i13 << 1] < jArr5[0]) {
                                                i13++;
                                                arrayList4 = arrayList2;
                                                c5 = iArr;
                                            } else if (jArr2[i13] < 0) {
                                                jArr2[i13] = jArr5[1];
                                                j5 = jArr5[1];
                                                z = true;
                                            }
                                        }
                                        break;
                                    }
                                    arrayList2 = arrayList4;
                                    iArr = c5;
                                    i12++;
                                    arrayList4 = arrayList2;
                                    c5 = iArr;
                                }
                                arrayList = arrayList4;
                                i5 = 0;
                            }
                        }
                        arrayList = arrayList4;
                        jArr2 = null;
                        i5 = 0;
                        for (i6 = i5; i6 < arrayList5.size() && arrayList3.size() < 2000; i6++) {
                            arrayList3.add(new a43(((Long) arrayList5.get(i6)).longValue(), trim2, jArr2));
                        }
                        i7 = i + 1;
                        arrayList4 = arrayList;
                        j2 = 0;
                    } else {
                        arrayList = arrayList4;
                        i5 = 0;
                    }
                    jArr2 = null;
                    while (i6 < arrayList5.size()) {
                        arrayList3.add(new a43(((Long) arrayList5.get(i6)).longValue(), trim2, jArr2));
                    }
                    i7 = i + 1;
                    arrayList4 = arrayList;
                    j2 = 0;
                }
            }
            arrayList = arrayList4;
            i = i7;
            i7 = i + 1;
            arrayList4 = arrayList;
            j2 = 0;
        }
        long j6 = -1;
        if (arrayList3.isEmpty()) {
            return null;
        }
        if (j3 != 0) {
            int i14 = 0;
            while (i14 < arrayList3.size()) {
                a43 a43Var = (a43) arrayList3.get(i14);
                long max = Math.max(0L, a43Var.a - j3);
                String str3 = a43Var.c;
                long[] jArr6 = a43Var.d;
                if (jArr6 == null) {
                    jArr = null;
                } else {
                    jArr = new long[jArr6.length];
                    int i15 = 0;
                    while (i15 < jArr6.length) {
                        long j7 = jArr6[i15];
                        if (j7 >= 0) {
                            j6 = Math.max(0L, j7 - j3);
                        }
                        jArr[i15] = j6;
                        i15++;
                        j6 = -1;
                    }
                }
                arrayList3.set(i14, new a43(max, str3, jArr));
                i14++;
                j6 = -1;
            }
        }
        Collections.sort(arrayList3, new hf3((byte) 9));
        for (int i16 = 0; i16 < arrayList3.size(); i16++) {
            if (!((a43) arrayList3.get(i16)).c.isEmpty()) {
                return arrayList3;
            }
        }
        return null;
    }

    public static int b(int i, int i2, String str) {
        if (i2 <= i || i2 - i > 9) {
            return -1;
        }
        int i3 = 0;
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt < '0' || charAt > '9') {
                return -1;
            }
            i3 = (i3 * 10) + (charAt - '0');
            i++;
        }
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:

        r1 = b(r1, r5, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:

        if (r1 < 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:

        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:

        if (r5 >= r12.length()) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:

        if (r12.charAt(r5) == '.') goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:

        if (r12.charAt(r5) != ':') goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:

        r0 = r5 + 1;
        r6 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:

        if (r6 >= r12.length()) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:

        r11 = r12.charAt(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:

        if (r11 < '0') goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0054, code lost:

        if (r11 > '9') goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:

        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:

        r7 = (r6 - r5) - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:

        if (r7 == 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:

        r2 = b(r0, r6, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0063, code lost:

        if (r2 < 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0065, code lost:

        if (r7 != 1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0067, code lost:

        r4 = r2;
        r7 = 100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006a, code lost:

        r9 = r4 * r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0084, code lost:

        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x006e, code lost:

        if (r7 != 2) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0070, code lost:

        r4 = r2;
        r7 = 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0075, code lost:

        if (r7 < 3) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0077, code lost:

        r9 = r2 / ((long) java.lang.Math.pow(10.0d, r5 - 4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:

        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0089, code lost:

        if (r5 == r12.length()) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0099, code lost:

        return ((r1 * 1000) + (r3 * 60000)) + r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:

        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:

        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long c(String str) {
        char charAt;
        int indexOf = str.indexOf(58);
        if (indexOf <= 0) {
            return -1L;
        }
        int i = 0;
        int b = b(0, indexOf, str);
        if (b < 0) {
            return -1L;
        }
        int i2 = indexOf + 1;
        int i3 = i2;
        while (i3 < str.length() && (charAt = str.charAt(i3)) >= '0' && charAt <= '9') {
            i3++;
        }
        return -1L;
    }
}
