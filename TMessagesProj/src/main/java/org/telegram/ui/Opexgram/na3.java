package org.telegram.ui.Opexgram;

import org.telegram.messenger.MediaDataController;

/* loaded from: classes.dex */
public final /* synthetic */ class na3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaDataController b;

    public /* synthetic */ na3(MediaDataController mediaDataController, byte b) {
        this.a = b;
        this.b = mediaDataController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        MediaDataController mediaDataController = this.b;
        switch (b) {
            case 0:
                MediaDataController.j(mediaDataController);
                break;
            case 1:
                MediaDataController.v0(mediaDataController);
                break;
            case 2:
                MediaDataController.B(mediaDataController);
                break;
            case 3:
                MediaDataController.Y(mediaDataController);
                break;
            case 4:
                MediaDataController.k3(mediaDataController);
                break;
            case 5:
                MediaDataController.J0(mediaDataController);
                break;
            case 6:
                MediaDataController.Q(mediaDataController);
                break;
            case 7:
                MediaDataController.w1(mediaDataController);
                break;
            case 8:
                MediaDataController.q(mediaDataController);
                break;
            case 9:
                MediaDataController.K0(mediaDataController);
                break;
            case 10:
                MediaDataController.d1(mediaDataController);
                break;
            case 11:
                MediaDataController.o0(mediaDataController);
                break;
            case 12:
                MediaDataController.L3(mediaDataController);
                break;
            case 13:
                MediaDataController.w0(mediaDataController);
                break;
            case 14:
                MediaDataController.c2(mediaDataController);
                break;
            case 15:
                MediaDataController.t1(mediaDataController);
                break;
            case 16:
                MediaDataController.e1(mediaDataController);
                break;
            case 17:
                MediaDataController.W1(mediaDataController);
                break;
            default:
                MediaDataController.F3(mediaDataController);
                break;
        }
    }
}
