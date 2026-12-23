package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public interface fo {
    public static final ByteBuffer a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    ByteBuffer a();

    void b(co coVar);

    void c(ByteBuffer byteBuffer);

    ao d(ao aoVar) throws eo;

    void e();

    long f(long j);

    boolean isActive();

    boolean isEnded();

    void reset();
}
