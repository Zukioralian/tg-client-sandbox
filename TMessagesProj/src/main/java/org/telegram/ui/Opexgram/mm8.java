package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class mm8 extends fe8 implements Cloneable {
    public long a;
    public long b;
    public int c;
    public rm8[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String l;
    public String n;
    public long p;
    public byte[] r;
    public String s;
    public int[] t;
    public boolean v;

    @Override // fe8
    public final void a(j95 j95Var) {
        try {
        String str = this.s;
        String str2 = this.n;
        String str3 = this.l;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            j95Var.o(1, 0);
            j95Var.r(j);
        }
        rm8[] rm8VarArr = this.d;
        if (rm8VarArr != null && rm8VarArr.length > 0) {
            int i = 0;
            while (true) {
                rm8[] rm8VarArr2 = this.d;
                if (i >= rm8VarArr2.length) {
                    break;
                }
                rm8 rm8Var = rm8VarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = xn7.b;
        if (!Arrays.equals(bArr, bArr2)) {
            j95Var.i(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            j95Var.i(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            j95Var.h(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            j95Var.o(11, 0);
            if (i2 >= 0) {
                j95Var.m(i2);
            } else {
                j95Var.r(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            j95Var.h(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            j95Var.h(14, str2);
        }
        long j2 = this.p;
        if (j2 != 180000) {
            j95Var.o(15, 0);
            j95Var.r((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            j95Var.o(17, 0);
            j95Var.r(j3);
        }
        if (!Arrays.equals(this.r, bArr2)) {
            j95Var.i(18, this.r);
        }
        int[] iArr = this.t;
        if (iArr != null && iArr.length > 0) {
            int i3 = 0;
            while (true) {
                int[] iArr2 = this.t;
                if (i3 >= iArr2.length) {
                    break;
                }
                int i4 = iArr2[i3];
                j95Var.o(20, 0);
                if (i4 >= 0) {
                    j95Var.m(i4);
                } else {
                    j95Var.r(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            j95Var.h(24, str);
        }
        boolean z = this.v;
        if (z) {
            j95Var.o(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) j95Var.b;
            if (!byteBuffer.hasRemaining()) {
                throw new iv0(byteBuffer.position(), byteBuffer.limit());
            }
            byteBuffer.put(b);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final Object clone() {
        try { if (false) OpexgramThrow.declare(CloneNotSupportedException.class);
            mm8 mm8Var = (mm8) d();
            rm8[] rm8VarArr = this.d;
            if (rm8VarArr != null && rm8VarArr.length > 0) {
                mm8Var.d = new rm8[rm8VarArr.length];
                int i = 0;
                while (true) {
                    rm8[] rm8VarArr2 = this.d;
                    if (i >= rm8VarArr2.length) {
                        break;
                    }
                    rm8 rm8Var = rm8VarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.t;
            if (iArr != null && iArr.length > 0) {
                mm8Var.t = (int[]) iArr.clone();
            }
            return mm8Var;
        } catch (CloneNotSupportedException e) {
            gk3.d(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mm8)) {
            return false;
        }
        mm8 mm8Var = (mm8) obj;
        if (this.a != mm8Var.a || this.b != mm8Var.b || this.c != mm8Var.c) {
            return false;
        }
        rm8[] rm8VarArr = this.d;
        rm8[] rm8VarArr2 = mm8Var.d;
        Object obj2 = df8.a;
        int length = rm8VarArr == null ? 0 : rm8VarArr.length;
        int length2 = rm8VarArr2 == null ? 0 : rm8VarArr2.length;
        int i = 0;
        while (i < length) {
            rm8 rm8Var = rm8VarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            rm8 rm8Var2 = rm8VarArr2[i2];
            i2++;
        }
        boolean z = i >= length;
        boolean z2 = i2 >= length2;
        if (!z || !z2) {
            if (z != z2) {
                return false;
            }
            rm8 rm8Var3 = rm8VarArr[i];
            rm8 rm8Var4 = rm8VarArr2[i2];
            throw null;
        }
        if (!Arrays.equals(this.e, mm8Var.e) || !Arrays.equals(this.f, mm8Var.f)) {
            return false;
        }
        String str = this.h;
        String str2 = mm8Var.h;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.l;
        String str4 = mm8Var.l;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.n;
        String str6 = mm8Var.n;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.p != mm8Var.p || !Arrays.equals(this.r, mm8Var.r)) {
            return false;
        }
        String str7 = this.s;
        String str8 = mm8Var.s;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        int[] iArr = this.t;
        int[] iArr2 = mm8Var.t;
        return ((iArr == null || iArr.length == 0) ? iArr2 == null || iArr2.length == 0 : Arrays.equals(iArr, iArr2)) && this.v == mm8Var.v;
    }

    public final int hashCode() {
        int hashCode = (mm8.class.getName().hashCode() + 527) * 31;
        long j = this.a;
        int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.b;
        int i2 = ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        rm8[] rm8VarArr = this.d;
        Object obj = df8.a;
        int i3 = 0;
        int length = rm8VarArr == null ? 0 : rm8VarArr.length;
        for (int i4 = 0; i4 < length; i4++) {
            rm8 rm8Var = rm8VarArr[i4];
        }
        int hashCode2 = (Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + (i2 * 961)) * 961)) * 31;
        String str = this.h;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.l;
        int hashCode4 = (hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 961;
        String str3 = this.n;
        int hashCode5 = str3 == null ? 0 : str3.hashCode();
        long j3 = this.p;
        int hashCode6 = (Arrays.hashCode(this.r) + ((((hashCode4 + hashCode5) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 961)) * 31;
        String str4 = this.s;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 961;
        int[] iArr = this.t;
        if (iArr != null && iArr.length != 0) {
            i3 = Arrays.hashCode(iArr);
        }
        return (((hashCode7 + i3) * 29791) + (this.v ? 1231 : 1237)) * 31;
    }
}
