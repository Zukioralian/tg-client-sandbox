package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;

public abstract class fe8 {
    public static final void b(fe8 fe8Var, byte[] bArr, int i) {
        try { if (false) OpexgramThrow.declare(IOException.class);
            j95 j95Var = new j95(bArr, i);
            fe8Var.a(j95Var);
            ByteBuffer byteBuffer = (ByteBuffer) j95Var.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            throw new IllegalStateException("Did not write as much data as expected, " + byteBuffer.remaining() + " bytes remaining.");
        } catch (IOException e) {
            le6.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(j95 j95Var);

    public final int c() {
        int[] iArr;
        mm8 mm8Var = (mm8) this;
        String str = mm8Var.s;
        String str2 = mm8Var.n;
        String str3 = mm8Var.l;
        String str4 = mm8Var.h;
        byte[] bArr = mm8Var.e;
        long j = mm8Var.a;
        int i = 0;
        int s = j != 0 ? j95.s(j) + j95.t(1) : 0;
        rm8[] rm8VarArr = mm8Var.d;
        if (rm8VarArr != null && rm8VarArr.length > 0) {
            int i2 = 0;
            while (true) {
                rm8[] rm8VarArr2 = mm8Var.d;
                if (i2 >= rm8VarArr2.length) {
                    break;
                }
                rm8 rm8Var = rm8VarArr2[i2];
                i2++;
            }
        }
        byte[] bArr2 = xn7.b;
        if (!Arrays.equals(bArr, bArr2)) {
            s += j95.w(bArr.length) + bArr.length + j95.t(4);
        }
        if (!Arrays.equals(mm8Var.f, bArr2)) {
            byte[] bArr3 = mm8Var.f;
            s += j95.w(bArr3.length) + bArr3.length + j95.t(6);
        }
        if (str4 != null && !str4.equals("")) {
            s += j95.n(8, str4);
        }
        int i3 = mm8Var.c;
        if (i3 != 0) {
            s += (i3 >= 0 ? j95.w(i3) : 10) + j95.t(11);
        }
        if (str3 != null && !str3.equals("")) {
            s += j95.n(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            s += j95.n(14, str2);
        }
        long j2 = mm8Var.p;
        if (j2 != 180000) {
            s += j95.s((j2 << 1) ^ (j2 >> 63)) + j95.t(15);
        }
        long j3 = mm8Var.b;
        if (j3 != 0) {
            s += j95.s(j3) + j95.t(17);
        }
        if (!Arrays.equals(mm8Var.r, bArr2)) {
            byte[] bArr4 = mm8Var.r;
            s += j95.w(bArr4.length) + bArr4.length + j95.t(18);
        }
        int[] iArr2 = mm8Var.t;
        if (iArr2 != null && iArr2.length > 0) {
            int i4 = 0;
            while (true) {
                iArr = mm8Var.t;
                if (i >= iArr.length) {
                    break;
                }
                int i5 = iArr[i];
                i4 += i5 >= 0 ? j95.w(i5) : 10;
                i++;
            }
            s = s + i4 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            s += j95.n(24, str);
        }
        return mm8Var.v ? j95.t(25) + 1 + s : s;
    }

    public final fe8 d() {
        try {
        fe8 fe8Var = (fe8) super.clone();
        Object obj = df8.a;
        return fe8Var;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try { if (false) OpexgramThrow.declare(InvocationTargetException.class); if (false) OpexgramThrow.declare(IllegalAccessException.class);
            g89.a(null, this, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e) {
            valueOf = String.valueOf(e.getMessage());
            if (valueOf.length() == 0) {
                return new String("Error printing proto: ");
            }
            return "Error printing proto: ".concat(valueOf);
        } catch (InvocationTargetException e2) {
            valueOf = String.valueOf(e2.getMessage());
            if (valueOf.length() == 0) {
                return new String("Error printing proto: ");
            }
            return "Error printing proto: ".concat(valueOf);
        }
    }
}
