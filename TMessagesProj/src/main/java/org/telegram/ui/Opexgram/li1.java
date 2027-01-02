package org.telegram.ui.Opexgram;

import org.telegram.ui.Dictation.DictationAsr;

/* loaded from: classes4.dex */
public final /* synthetic */ class li1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ DictationAsr.FileListener c;

    public /* synthetic */ li1(boolean[] zArr, DictationAsr.FileListener fileListener, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = fileListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                DictationAsr.opex_lambda$transcribeFile$9(this.b, this.c);
                break;
            case 1:
                DictationAsr.opex_lambda$transcribeFile$11(this.b, this.c);
                break;
            case 2:
                DictationAsr.opex_lambda$transcribe$17(this.b, this.c);
                break;
            default:
                DictationAsr.opex_lambda$transcribe$21(this.b, this.c);
                break;
        }
    }
}
