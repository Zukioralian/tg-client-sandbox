package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public abstract class ay8 {
    public static final Charset a = Charset.forName("UTF-8");
    public static final byte[] b;

    static {
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
        int length = bArr.length;
        try {
            if (length < 0) {
                throw az8.b();
            }
            if (length > Integer.MAX_VALUE) {
                throw az8.a();
            }
        } catch (az8 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static hx8 b(Object obj, Object obj2) {
        hx8 hx8Var = (hx8) ((jn8) obj);
        dx8 dx8Var = (dx8) hx8Var.d(5);
        dx8Var.a(hx8Var);
        jn8 jn8Var = (jn8) obj2;
        if (dx8Var.a.getClass().isInstance(jn8Var)) {
            dx8Var.a((hx8) jn8Var);
            return dx8Var.e();
        }
        bq2.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }
}
