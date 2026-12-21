package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;

public abstract class v09 {
    public final tu3 a(vu3 vu3Var) {
        ByteBuffer byteBuffer = vu3Var.c;
        byteBuffer.getClass();
        wy8.g(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(vu3Var, byteBuffer);
    }

    public abstract tu3 b(vu3 vu3Var, ByteBuffer byteBuffer);
}
