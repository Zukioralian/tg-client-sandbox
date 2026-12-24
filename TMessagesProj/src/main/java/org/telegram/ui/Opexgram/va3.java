package org.telegram.ui.Opexgram;

import org.telegram.messenger.MediaDataController;

/* loaded from: classes.dex */
public final /* synthetic */ class va3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaDataController b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int[] e;

    public /* synthetic */ va3(MediaDataController mediaDataController, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = mediaDataController;
        this.c = j;
        this.d = j2;
        this.e = iArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.lambda$getMediaCounts$127(this.c, this.d, this.e);
                break;
            case 1:
                this.b.lambda$getMediaCounts$130(this.c, this.d, this.e);
                break;
            default:
                this.b.lambda$getMediaCounts$128(this.c, this.d, this.e);
                break;
        }
    }
}
