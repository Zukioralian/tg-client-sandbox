package org.telegram.ui.Opexgram;
import org.telegram.ui.PhotoViewer;

public final /* synthetic */ class aw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ aw4(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.updatePlayerCaptionsVideo();
                break;
            case 1:
                photoViewer.onLongPress();
                break;
            case 2:
                photoViewer.opex_lambda$new$172();
                break;
            case 3:
                photoViewer.opex_lambda$openPhoto$148();
                break;
            case 4:
                photoViewer.opex_lambda$showCaptionLimitBulletin$86();
                break;
            case 5:
                photoViewer.opex_lambda$showCaptionLimitBulletin$87();
                break;
            case 6:
                photoViewer.opex_lambda$sendPressed$92();
                break;
            case 7:
                photoViewer.updateQualityItems();
                break;
            default:
                photoViewer.updateCaptionTranslated();
                break;
        }
    }
}
