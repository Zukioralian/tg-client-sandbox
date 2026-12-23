package org.telegram.ui.Opexgram;

import java.nio.ByteBuffer;

public final class SimpleDecoderOutputBuffer extends na1 {
    public final rr1 a;
    public ByteBuffer b;

    public SimpleDecoderOutputBuffer(rr1 owner) {
        this.a = owner;
    }

    @Override
    public final void clear() {
        super.clear();
        if (this.b != null) {
            this.b.clear();
        }
    }

    @Override
    public final void release() {
        this.a.b(this);
    }
}
