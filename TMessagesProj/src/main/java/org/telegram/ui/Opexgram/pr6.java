package org.telegram.ui.Opexgram;

import java.nio.ByteBuffer;
import java.util.logging.Logger;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class pr6 extends lu {
    public ByteBuffer d;

    static {
        Logger.getLogger(pr6.class.getName());
    }

    @Override // org.telegram.ui.Opexgram.lu
    public final void b(ByteBuffer byteBuffer) {
        this.d = (ByteBuffer) byteBuffer.slice().limit(this.b);
    }

    public final String toString() {
        return "UnknownDescriptor{tag=" + this.a + ", sizeOfInstance=" + this.b + ", data=" + this.d + '}';
    }
}
