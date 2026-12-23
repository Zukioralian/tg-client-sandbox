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

    public static byte[] a(byte[] bArr) throws wo {
        i8 i8Var = new i8(bArr.length + 1, (byte) 3);
        i8Var.o(bArr);
        int[] iArr = new int[1];
        boolean last;
        boolean emptyStored;
        int end;
        do {
            last = i8Var.j(iArr[0]);
            int bit = iArr[0]++;
            if (last) {
                int index = bit / 8;
                ((ByteBuffer) i8Var.c).put(index, (byte) (i8Var.g(index) & ~(1 << (bit % 8))));
            }
            int type = i8Var.p(2, iArr);
            emptyStored = false;
            if (type == 0) {
                int index = ((iArr[0] + 7) & -8) / 8;
                int length = (i8Var.g(index) & 255) + ((i8Var.g(index + 1) & 255) << 8);
                iArr[0] = (index + 4 + length) << 3;
                emptyStored = length == 0;
            } else if (type == 1) {
                int symbol;
                while ((symbol = dy1.e.j(i8Var, iArr)) != 256) {
                    if (symbol < 0 || symbol > 255) {
                        we1.i(i8Var, iArr, symbol);
                        we1.g(i8Var, iArr, zx1.e);
                    }
                }
            } else if (type == 2) {
                eh[] tables = new eh[2];
                we1.h(i8Var, iArr, tables);
                int symbol;
                while ((symbol = tables[0].j(i8Var, iArr)) != 256) {
                    if (symbol < 0 || symbol > 255) {
                        we1.i(i8Var, iArr, symbol);
                        we1.g(i8Var, iArr, tables[1]);
                    }
                }
            } else {
                throw new wo(String.format("[%s] Bad compression type '11' at the bit index '%d'.", ru4.class.getSimpleName(), iArr[0]));
            }
            end = iArr[0];
            if (i8Var.b <= end / 8) {
                last = true;
            }
        } while (!last);
        if (emptyStored) {
            return i8Var.s(0, yz4.g(end, 1, 8, -3));
        }
        int remainder = end % 8;
        if (remainder == 0 || remainder == 6 || remainder == 7) {
            i8Var.n(0);
        }
        int bit = iArr[0];
        iArr[0] = bit + 3;
        return i8Var.s(0, ((bit + 2) / 8) + 1);
    }

    public final byte[] b(byte[] bArr) throws t47 {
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
        } catch (Exception e2) {
            throw new t47(43, yz4.j("Failed to decompress the message: ", e2.getMessage()), e2);
        }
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
    }
}
