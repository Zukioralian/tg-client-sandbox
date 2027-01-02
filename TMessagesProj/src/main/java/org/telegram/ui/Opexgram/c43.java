package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;

public final class c43 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final int g;
    public final boolean h;
    public final boolean i;

    public c43(String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z, boolean z2) {
        this.a = str == null ? "" : str;
        this.b = str2 == null ? "" : str2;
        this.c = str3 == null ? "" : str3;
        this.d = str4 == null ? "" : str4;
        this.e = str5 == null ? "" : str5;
        this.f = str6 == null ? "" : str6;
        this.g = i;
        this.h = z;
        this.i = z2;
    }

    public final b43 a() {
        long[] copyOf;
        int i;
        long[] copyOf2 = null;
        int i2;
        long[] copyOf3 = null;
        if (this.h) {
            return null;
        }
        ArrayList a = hu8.a(this.a);
        if (a == null) {
            if (TextUtils.isEmpty(this.c)) {
                return null;
            }
            return new b43(null, this.c, this.d, this.e, this.f, this.g);
        }
        int i3 = 0;
        if (!a.isEmpty()) {
            String str = this.b;
            if (!TextUtils.isEmpty(str)) {
                if (str.indexOf("lines:") < 0) {
                    copyOf = null;
                } else {
                    String[] split = str.split("\\r?\\n");
                    int i4 = 0;
                    int i5 = 0;
                    int i6 = 0;
                    long j = -1;
                    long[] jArr = null;
                    long j2 = -1;
                    while (i4 < split.length) {
                        String str2 = split[i4];
                        if (!str2.isEmpty()) {
                            if (str2.charAt(i3) != ' ' && str2.charAt(i3) != '-') {
                                if (i5 != 0) {
                                    break;
                                }
                                i5 = (!str2.startsWith("lines:") || str2.indexOf(91) >= 0) ? i3 : 1;
                            } else if (i5 != 0) {
                                if (str2.charAt(i3) == '-') {
                                    if (j >= 0 && j2 > j && (i2 = i6 + 2) <= 4000) {
                                        if (jArr == null) {
                                            copyOf3 = new long[32];
                                        } else {
                                            if (i2 > jArr.length) {
                                                copyOf3 = Arrays.copyOf(jArr, jArr.length << 1);
                                            }
                                            jArr[i6] = j;
                                            jArr[i6 + 1] = j2;
                                            i6 = i2;
                                        }
                                        jArr = copyOf3;
                                        jArr[i6] = j;
                                        jArr[i6 + 1] = j2;
                                        i6 = i2;
                                    }
                                    j = -1;
                                    j2 = -1;
                                }
                                int i7 = 0;
                                while (i7 < str2.length() && (str2.charAt(i7) == ' ' || str2.charAt(i7) == '-')) {
                                    i7++;
                                }
                                if (i7 >= str2.length()) {
                                    i7 = -1;
                                }
                                if (i7 >= 0) {
                                    if (str2.startsWith("start_ms:", i7)) {
                                        j = mu8.a("start_ms:".length() + i7, str2);
                                    } else if (str2.startsWith("end_ms:", i7)) {
                                        j2 = mu8.a("end_ms:".length() + i7, str2);
                                    }
                                }
                            }
                        }
                        i4++;
                        i3 = 0;
                    }
                    if (i5 != 0 && j >= 0 && j2 > j && (i = i6 + 2) <= 4000) {
                        if (jArr == null) {
                            copyOf2 = new long[32];
                        } else {
                            if (i > jArr.length) {
                                copyOf2 = Arrays.copyOf(jArr, jArr.length << 1);
                            }
                            jArr[i6] = j;
                            jArr[i6 + 1] = j2;
                            i6 = i;
                        }
                        jArr = copyOf2;
                        jArr[i6] = j;
                        jArr[i6 + 1] = j2;
                        i6 = i;
                    }
                    copyOf = jArr == null ? null : i6 == jArr.length ? jArr : Arrays.copyOf(jArr, i6);
                }
                if (copyOf != null) {
                    int i8 = 0;
                    for (int i9 = 0; i9 < a.size(); i9++) {
                        a43 a43Var = (a43) a.get(i9);
                        while (i8 < copyOf.length && copyOf[i8] < a43Var.a - 20) {
                            i8 += 2;
                        }
                        if (i8 < copyOf.length) {
                            long j3 = copyOf[i8];
                            long j4 = a43Var.a;
                            if (j3 <= 20 + j4) {
                                long j5 = copyOf[i8 + 1];
                                if (j5 > j4) {
                                    a.set(i9, new a43(j4, a43Var.c, a43Var.d, j5));
                                }
                            }
                        }
                    }
                }
            }
        }
        int[] iArr = b43.g;
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < a.size(); i10++) {
            String str3 = ((a43) a.get(i10)).c;
            if (!str3.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(str3);
            }
        }
        return new b43(new ArrayList(a), sb.toString(), this.d, this.e, this.f, this.g);
    }
}
