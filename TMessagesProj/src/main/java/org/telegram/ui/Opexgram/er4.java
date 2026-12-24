package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.Paint.Painting;
import org.telegram.ui.Components.Paint.Slice;

/* loaded from: classes2.dex */
public final /* synthetic */ class er4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Painting b;
    public final /* synthetic */ Slice c;

    public /* synthetic */ er4(Painting painting, Slice slice, byte b) {
        this.a = b;
        this.b = painting;
        this.c = slice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Slice slice = this.c;
        Painting painting = this.b;
        switch (b) {
            case 0:
                painting.lambda$restoreSlice$13(slice);
                break;
            default:
                painting.lambda$registerUndo$11(slice);
                break;
        }
    }
}
