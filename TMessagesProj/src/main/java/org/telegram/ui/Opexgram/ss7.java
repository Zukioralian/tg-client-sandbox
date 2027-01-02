package org.telegram.ui.Opexgram;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public abstract class ss7 {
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
                throw new ju7("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if ((0 - 0) + length > Integer.MAX_VALUE) {
                throw ju7.a();
            }
        } catch (ju7 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static js7 a(Object obj, Object obj2) {
        js7 js7Var = (js7) ((vi7) obj);
        hs7 hs7Var = (hs7) js7Var.a(5);
        hs7Var.a(js7Var);
        vi7 vi7Var = (vi7) obj2;
        if (hs7Var.a.getClass().isInstance(vi7Var)) {
            hs7Var.a((js7) vi7Var);
            return hs7Var.c();
        }
        bq2.j("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    public static int b(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
