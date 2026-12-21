package org.telegram.ui.Opexgram;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;

public abstract class c71 {
    public static final byte[] a = {-75, 0, 60, 0, 1, 4};

    public static void a(ByteBuffer byteBuffer, boolean z) {
        ArrayList b = sx8.b(byteBuffer.asReadOnlyBuffer());
        int size = b.size();
        int i = 0;
        while (i < size) {
            Object obj = b.get(i);
            i++;
            s44 s44Var = (s44) obj;
            byte b2 = s44Var.a;
            ByteBuffer byteBuffer2 = s44Var.b;
            if (b2 == 5) {
                try {
                    wy8.g(b2 == 5);
                    ByteBuffer asReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
                    if (sx8.a(asReadOnlyBuffer) == 4) {
                        if (z && asReadOnlyBuffer.remaining() >= 6) {
                            int position = asReadOnlyBuffer.position();
                            for (int i2 = 0; i2 < 6; i2++) {
                                if (asReadOnlyBuffer.get(position + i2) == a[i2]) {
                                }
                            }
                        }
                        byteBuffer.put(byteBuffer2.position(), (byte) 31);
                        break;
                    }
                } catch (BufferUnderflowException unused) {
                }
            }
        }
    }
}
