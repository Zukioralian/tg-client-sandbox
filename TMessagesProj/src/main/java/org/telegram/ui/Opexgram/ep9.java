package org.telegram.ui.Opexgram;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public abstract class ep9 {
    public static final Charset a;
    public static final byte[] b;

    static {
        Charset.forName("US-ASCII");
        a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        b = bArr;
        ByteBuffer.wrap(bArr);
    }
}
