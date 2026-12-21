package org.telegram.ui.Opexgram;
import java.util.Locale;

public final class ia1 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public long k;
    public int l;

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int i4 = this.d;
        int i5 = this.e;
        int i6 = this.f;
        int i7 = this.g;
        int i8 = this.h;
        int i9 = this.i;
        int i10 = this.j;
        long j = this.k;
        int i11 = this.l;
        String str = et6.a;
        Locale locale = Locale.US;
        StringBuilder s = xu0.s("DecoderCounters {\n decoderInits=", i, ",\n decoderReleases=", i2, "\n queuedInputBuffers=");
        xu0.w(s, i3, "\n skippedInputBuffers=", i4, "\n renderedOutputBuffers=");
        xu0.w(s, i5, "\n skippedOutputBuffers=", i6, "\n droppedBuffers=");
        xu0.w(s, i7, "\n droppedInputBuffers=", i8, "\n maxConsecutiveDroppedBuffers=");
        xu0.w(s, i9, "\n droppedToKeyframeEvents=", i10, "\n totalVideoFrameProcessingOffsetUs=");
        s.append(j);
        s.append("\n videoFrameProcessingOffsetCount=");
        s.append(i11);
        s.append("\n}");
        return s.toString();
    }
}
