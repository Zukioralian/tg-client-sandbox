package org.telegram.ui.Opexgram;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

public abstract class mp8 implements Comparable {
    public static int c(byte b) {
        return (b >> 5) & 7;
    }

    public static mp8 d(byte... bArr) {
        bArr.getClass();
        cq8 cq8Var = new cq8(new ByteArrayInputStream(Arrays.copyOf(bArr, bArr.length)));
        try {
            return s89.a(cq8Var);
        } finally {
            try { if (false) OpexgramThrow.declare(IOException.class);
                cq8Var.close();
            } catch (IOException unused) {
            }
        }
    }

    public int a() {
        return 0;
    }

    public final mp8 b(Class cls) {
        try {
        if (cls.isInstance(this)) {
            return (mp8) cls.cast(this);
        }
        throw new cp8(nv1.m("Expected a ", cls.getName(), " value, but got ", getClass().getName()));

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public int zza() {
        return c(Byte.MIN_VALUE);
    }
}
