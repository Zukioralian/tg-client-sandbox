package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;

public final class ao1 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final ir5 b;
    public volatile byte c = 0;

    public ao1(ir5 ir5Var, int i) {
        this.b = ir5Var;
        this.a = i;
    }

    public final int a(int i) {
        wu3 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = b.b;
        int i2 = a + b.a;
        return byteBuffer.getInt(byteBuffer.getInt(i2) + i2 + 4 + (i << 2));
    }

    public final wu3 b() {
        ThreadLocal threadLocal = d;
        wu3 wu3Var = (wu3) threadLocal.get();
        if (wu3Var == null) {
            wu3Var = new wu3();
            threadLocal.set(wu3Var);
        }
        xu3 xu3Var = (xu3) this.b.b;
        int a = xu3Var.a(6);
        if (a != 0) {
            int i = a + xu3Var.a;
            int i2 = xu3Var.b.getInt(i) + i + 4 + (this.a << 2);
            int i3 = xu3Var.b.getInt(i2) + i2;
            ByteBuffer byteBuffer = xu3Var.b;
            wu3Var.b = byteBuffer;
            if (byteBuffer != null) {
                wu3Var.a = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                wu3Var.c = i4;
                wu3Var.d = wu3Var.b.getShort(i4);
                return wu3Var;
            }
            wu3Var.a = 0;
            wu3Var.c = 0;
            wu3Var.d = 0;
        }
        return wu3Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        wu3 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? b.b.getInt(a + b.a) : 0));
        sb.append(", codepoints:");
        wu3 b2 = b();
        int a2 = b2.a(16);
        if (a2 != 0) {
            int i2 = a2 + b2.a;
            i = b2.b.getInt(b2.b.getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
