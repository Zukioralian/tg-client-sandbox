package org.telegram.ui.Opexgram;

import org.telegram.ui.Stories.recorder.PaintView;

/* loaded from: classes2.dex */
public final /* synthetic */ class uq4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PaintView b;

    public /* synthetic */ uq4(PaintView paintView, byte b) {
        this.a = b;
        this.b = paintView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PaintView paintView = this.b;
        switch (b) {
            case 0:
                paintView.opex_lambda$new$0();
                break;
            case 1:
                paintView.opex_lambda$createText$17();
                break;
            case 2:
                paintView.opex_lambda$openStickersView$28();
                break;
            case 3:
                paintView.opex_lambda$detectFaces$34();
                break;
            case 4:
                paintView.opex_lambda$openStickersView$23();
                break;
            case 5:
                paintView.opex_lambda$createCaptions$16();
                break;
            case 6:
                paintView.opex_lambda$showAudioAlert$33();
                break;
            default:
                paintView.opex_lambda$onAddButtonPressed$46();
                break;
        }
    }
}
