package org.telegram.ui.Opexgram;
import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;

public abstract class jv8 {
    public static void a(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    public static void b(MediaFormat mediaFormat, List list) {
        for (int i = 0; i < list.size(); i++) {
            mediaFormat.setByteBuffer(rq5.o(i, "csd-"), ByteBuffer.wrap((byte[]) list.get(i)));
        }
    }
}
