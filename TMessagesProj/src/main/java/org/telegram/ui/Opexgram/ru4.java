package org.telegram.ui.Opexgram;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

public final class ru4 extends u47 {
    public static final byte[] e = {0, 0, -1, -1};
    public int c;
    public i8 d;

    public ru4(String name) {
        super(name);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] a(byte[] bArr) {
        boolean j;
        boolean z;
        int i;
        int i2;
        i8 i8Var = new i8(bArr.length + 1, (byte) 3);
        i8Var.o(bArr);
        int[] iArr = new int[1];
        boolean[] zArr = new boolean[1];
        do {
            j = i8Var.j(iArr[0]);
            int i3 = iArr[0];
            iArr[0] = i3 + 1;
            if (j) {
                int i4 = i3 / 8;
                ((ByteBuffer) i8Var.c).put(i4, (byte) (i8Var.g(i4) & (~(1 << (i3 % 8)))));
            }
            int p = i8Var.p(2, iArr);
            if (p == 0) {
                int i5 = ((iArr[0] + 7) & (-8)) / 8;
                int g = (i8Var.g(i5) & 255) + ((i8Var.g(i5 + 1) & 255) << 8);
                iArr[0] = ((i5 + 4) + g) << 3;
                if (g == 0) {
                    z = true;
                    i = i8Var.b;
                    i2 = iArr[0];
                    if (i <= i2 / 8) {
                        j = true;
                    }
                    if (j && z) {
                        zArr[0] = true;
                    }
                }
            } else if (p == 1) {
                dy1 dy1Var = dy1.e;
                zx1 zx1Var = zx1.e;
                while (true) {
                    int j2 = dy1Var.j(i8Var, iArr);
                    if (j2 == 256) {
                        break;
                    }
                    if (j2 < 0 || j2 > 255) {
                        we1.i(i8Var, iArr, j2);
                        we1.g(i8Var, iArr, zx1Var);
                    }
                }
            } else {
                if (p != 2) {
                    throw new wo(String.format("[%s] Bad compression type '11' at the bit index '%d'.", ru4.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                eh[] ehVarArr = new eh[2];
                we1.h(i8Var, iArr, ehVarArr);
                eh ehVar = ehVarArr[0];
                eh ehVar2 = ehVarArr[1];
                while (true) {
                    int j3 = ehVar.j(i8Var, iArr);
                    if (j3 == 256) {
                        break;
                    }
                    if (j3 < 0 || j3 > 255) {
                        we1.i(i8Var, iArr, j3);
                        we1.g(i8Var, iArr, ehVar2);
                    }
                }
            }
            z = false;
            i = i8Var.b;
            i2 = iArr[0];
            if (i <= i2 / 8) {
            }
            if (j) {
                zArr[0] = true;
            }
        } while (!j);
        if (zArr[0]) {
            return i8Var.s(0, yz4.g(i2, 1, 8, -3));
        }
        int i6 = i2 % 8;
        if (i6 == 0 || i6 == 6 || i6 == 7) {
            i8Var.n(0);
        }
        int i7 = iArr[0];
        iArr[0] = i7 + 3;
        return i8Var.s(0, ((i7 + 2) / 8) + 1);
    }

    public final byte[] b(byte[] bArr) {
        int i = this.c;
        if (i != 32768 && bArr.length >= i) {
            return bArr;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Deflater deflater = new Deflater(-1, true);
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            deflaterOutputStream.write(bArr, 0, bArr.length);
            deflaterOutputStream.close();
            deflater.end();
            return a(byteArrayOutputStream.toByteArray());
        } catch (Exception e2) {
            throw new t47(42, yz4.j("Failed to compress the message: ", e2.getMessage()), e2);
        }
    }

    public final byte[] c(byte[] bArr) throws t47 {
        i8 i8Var = new i8(bArr.length + 4, (byte) 3);
        i8Var.o(bArr);
        i8Var.o(e);
        i8 i8Var2 = this.d;
        if (i8Var2 == null) {
            i8Var2 = new i8(0, (byte) 3);
            this.d = i8Var2;
        }
        int i = i8Var2.b;
        try {
            ve1.a(i8Var, i8Var2);
            i8 i8Var3 = this.d;
            byte[] s = i8Var3.s(i, i8Var3.b);
            i8 i8Var4 = this.d;
            if (((ByteBuffer) i8Var4.c).capacity() > 0) {
                int i2 = i8Var4.b;
                byte[] s2 = i8Var4.s(i2, i2);
                ByteBuffer wrap = ByteBuffer.wrap(s2);
                i8Var4.c = wrap;
                wrap.position(s2.length);
                i8Var4.b = s2.length;
            }
            return s;
        } catch (Exception e2) {
            throw new t47(43, yz4.j("Failed to decompress the message: ", e2.getMessage()), e2);
        }
    }
}
