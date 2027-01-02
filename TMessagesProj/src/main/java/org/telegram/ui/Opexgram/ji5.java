package org.telegram.ui.Opexgram;

import java.nio.ByteBuffer;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class ji5 extends lu {
    public int d;

    @Override // org.telegram.ui.Opexgram.lu
    public final void b(ByteBuffer byteBuffer) {
        this.d = cs8.a(byteBuffer.get());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ji5.class == obj.getClass() && this.d == ((ji5) obj).d;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        return "SLConfigDescriptor{predefined=" + this.d + '}';
    }
}
