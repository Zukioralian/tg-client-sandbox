package org.telegram.ui.Opexgram;

import org.telegram.ui.CameraScanActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class m80 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ CameraScanActivity b;

    public /* synthetic */ m80(CameraScanActivity cameraScanActivity, byte b) {
        this.a = b;
        this.b = cameraScanActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        CameraScanActivity cameraScanActivity = this.b;
        switch (b) {
            case 0:
                cameraScanActivity.opex_lambda$processShot$13();
                break;
            case 1:
                cameraScanActivity.updateRecognized();
                break;
            case 2:
                cameraScanActivity.opex_lambda$processShot$16();
                break;
            case 3:
                cameraScanActivity.opex_lambda$processShot$17();
                break;
            case 4:
                cameraScanActivity.finishFragment();
                break;
            case 5:
                cameraScanActivity.opex_lambda$processShot$12();
                break;
            case 6:
                cameraScanActivity.initCameraView();
                break;
            case 7:
                cameraScanActivity.opex_lambda$new$0();
                break;
            default:
                cameraScanActivity.opex_lambda$onNoQrFound$10();
                break;
        }
    }
}
