package org.telegram.ui.Opexgram;
import java.nio.ByteBuffer;

public abstract class zc6 {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public zc6() {
        if (kf9.w == null) {
            kf9.w = new kf9((byte) 23);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}
