package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import org.telegram.tgnet.ConnectionsManager;

public abstract class ve1 {
    public static final j01 a = new j01("RESUME_TOKEN", (byte) 1);

    public static void a(i8 i8Var, i8 i8Var2) throws wo {
        boolean j;
        int[] iArr = {0};
        do {
            j = i8Var.j(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int p = i8Var.p(2, iArr);
            if (p == 0) {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int g = (i8Var.g(i) & 255) + ((i8Var.g(i + 1) & 255) << 8);
                int i2 = i + 4;
                i8Var2.getClass();
                byte[] array = ((ByteBuffer) i8Var.c).array();
                int capacity = ((ByteBuffer) i8Var2.c).capacity();
                int i3 = i8Var2.b + g;
                if (capacity < i3) {
                    i8Var2.f(i3 + ConnectionsManager.RequestFlagDoNotWaitFloodWait);
                }
                ((ByteBuffer) i8Var2.c).put(array, i2, g);
                i8Var2.b += g;
                iArr[0] = (i2 + g) << 3;
            } else if (p == 1) {
                b(i8Var, iArr, i8Var2, dy1.e, zx1.e);
            } else {
                if (p != 2) {
                    throw new wo(String.format("[%s] Bad compression type '11' at the bit index '%d'.", ve1.class.getSimpleName(), Integer.valueOf(iArr[0])));
                }
                eh[] ehVarArr = new eh[2];
                we1.h(i8Var, iArr, ehVarArr);
                b(i8Var, iArr, i8Var2, ehVarArr[0], ehVarArr[1]);
            }
            if (i8Var.b <= iArr[0] / 8) {
                j = true;
            }
        } while (!j);
    }

    public static void b(i8 i8Var, int[] iArr, i8 i8Var2, eh ehVar, eh ehVar2) throws wo {
        while (true) {
            int j = ehVar.j(i8Var, iArr);
            if (j == 256) {
                return;
            }
            if (j < 0 || j > 255) {
                int i = we1.i(i8Var, iArr, j);
                int g = we1.g(i8Var, iArr, ehVar2);
                int i2 = i8Var2.b;
                byte[] bArr = new byte[i];
                int i3 = i2 - g;
                int i4 = 0;
                int i5 = i3;
                while (i4 < i) {
                    if (i2 <= i5) {
                        i5 = i3;
                    }
                    bArr[i4] = i8Var2.g(i5);
                    i4++;
                    i5++;
                }
                i8Var2.o(bArr);
            } else {
                i8Var2.n(j);
            }
        }
    }
}
