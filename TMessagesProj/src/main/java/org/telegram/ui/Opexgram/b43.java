package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class b43 {
    public static final int[] g;
    public final List a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final int f;

    static {
        g = new int[0];
    }

    public b43(ArrayList arrayList, String str, String str2, String str3, String str4, int i) {
        this.a = arrayList == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(arrayList);
        this.b = str == null ? "" : str;
        this.c = str2;
        this.d = str3 == null ? "" : str3;
        this.e = str4 == null ? "" : str4;
        this.f = i;
    }

    public static int[] c(String str) {
        int[] iArr = g;
        if (str != null && !str.isEmpty()) {
            int length = str.length();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            loop0: while (i2 < length) {
                while (i2 < length) {
                    if (Character.isWhitespace(str.charAt(i2))) {
                        i2++;
                    } else {
                        i3++;
                        while (i2 < length && !Character.isWhitespace(str.charAt(i2))) {
                            i2++;
                        }
                    }
                }
                break loop0;
            }
            if (i3 != 0) {
                iArr = new int[i3 << 1];
                int i4 = 0;
                loop3: while (i < length) {
                    while (i < length) {
                        if (Character.isWhitespace(str.charAt(i))) {
                            i++;
                        } else {
                            int i5 = i4 + 1;
                            iArr[i4] = i;
                            while (i < length && !Character.isWhitespace(str.charAt(i))) {
                                i++;
                            }
                            i4 += 2;
                            iArr[i5] = i;
                        }
                    }
                    break loop3;
                }
            } else {
                return iArr;
            }
        }
        return iArr;
    }

    public final boolean a() {
        return !this.a.isEmpty();
    }

    public final int b(int i, long j) {
        List list = this.a;
        if (list.isEmpty()) {
            return -1;
        }
        if (i < 0 || i >= list.size()) {
            i = 0;
        }
        if (((a43) list.get(i)).a > j) {
            while (i >= 0 && ((a43) list.get(i)).a > j) {
                i--;
            }
            return i;
        }
        while (true) {
            int i2 = i + 1;
            if (i2 >= list.size() || ((a43) list.get(i2)).a > j) {
                break;
            }
            i = i2;
        }
        return i;
    }
}
