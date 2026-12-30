package org.telegram.ui.Opexgram;
import java.util.Arrays;

public final class xn8 extends mp8 {
    public final jk8 a;

    public xn8(jk8 jk8Var) {
        this.a = jk8Var;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        mp8 mp8Var = (mp8) obj;
        int zza = mp8Var.zza();
        int c = mp8.c((byte) 64);
        if (c != zza) {
            return c - mp8Var.zza();
        }
        jk8 jk8Var = ((xn8) mp8Var).a;
        jk8 jk8Var2 = this.a;
        byte[] bArr = jk8Var2.b;
        int length = bArr.length;
        byte[] bArr2 = jk8Var.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        byte[] left = jk8Var2.p();
        byte[] right = jk8Var.p();
        for (int i = 0; i < left.length; i++) {
            int comparison = (left[i] & 255) - (right[i] & 255);
            if (comparison != 0) {
                return comparison;
            }
        }
        return left.length - right.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xn8.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((xn8) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mp8.c((byte) 64)), this.a});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        ig8 ig8Var;
        int i;
        boolean z;
        og8 og8Var = fh8.d;
        fh8 fh8Var = og8Var.c;
        if (fh8Var == null) {
            ig8 ig8Var2 = og8Var.a;
            char[] cArr = ig8Var2.b;
            int i2 = 0;
            while (true) {
                if (i2 >= cArr.length) {
                    ig8Var = ig8Var2;
                    break;
                }
                char c = cArr[i2];
                if (c < 'a' || c > 'z') {
                    i2++;
                } else {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= cArr.length) {
                            z = false;
                            break;
                        }
                        char c2 = cArr[i3];
                        if (c2 >= 'A' && c2 <= 'Z') {
                            z = true;
                            break;
                        }
                        i3++;
                    }
                    if (z) {
                        le6.f("Cannot call upperCase() on a mixed-case alphabet");
                        return null;
                    }
                    char[] cArr2 = new char[cArr.length];
                    for (int i4 = 0; i4 < cArr.length; i4++) {
                        char c3 = cArr[i4];
                        if (c3 >= 97 && c3 <= 122) {
                            c3 ^= 32;
                        }
                        cArr2[i4] = (char) c3;
                    }
                    ig8Var = new ig8(ig8Var2.a.concat(".upperCase()"), cArr2);
                    byte[] bArr = ig8Var.g;
                    if (ig8Var2.h && !ig8Var.h) {
                        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                        for (i = 65; i <= 90; i++) {
                            int i5 = i | 32;
                            byte b = bArr[i];
                            byte b2 = bArr[i5];
                            if (b == -1) {
                                copyOf[i] = b2;
                            } else {
                                char c4 = (char) i;
                                char c5 = (char) i5;
                                if (b2 != -1) {
                                    le6.f(e59.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                    return null;
                                }
                                copyOf[i5] = b;
                            }
                        }
                        ig8Var = new ig8(ig8Var.a.concat(".ignoreCase()"), ig8Var.b, copyOf, true);
                    }
                }
            }
            fh8Var = ig8Var == ig8Var2 ? og8Var : new og8(ig8Var);
            og8Var.c = fh8Var;
        }
        byte[] p = this.a.p();
        return x93.j("h'", fh8Var.c(p.length, p), "'");
    }

    @Override // mp8
    public final int zza() {
        return mp8.c((byte) 64);
    }
}
