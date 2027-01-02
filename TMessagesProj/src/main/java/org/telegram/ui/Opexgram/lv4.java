package org.telegram.ui.Opexgram;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.PhotoViewer;

public final /* synthetic */ class lv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PhotoViewer b;

    public /* synthetic */ lv4(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                photoViewer.opex_lambda$closePaintMode$128();
                break;
            case 1:
                photoViewer.opex_lambda$setParentActivity$79();
                break;
            case 2:
                photoViewer.opex_lambda$setParentActivity$76();
                break;
            case 3:
                photoViewer.opex_lambda$setParentActivity$63();
                break;
            case 4:
                photoViewer.opex_lambda$setParentActivity$64();
                break;
            case 5:
                photoViewer.replacePressed();
                break;
            case 6:
                photoViewer.showScheduleDatePickerDialog();
                break;
            case 7:
                photoViewer.opex_lambda$setParentActivity$65();
                break;
            case 8:
                photoViewer.opex_lambda$setParentActivity$66();
                break;
            case 9:
                photoViewer.opex_lambda$setImageIndex$141();
                break;
            case 10:
                photoViewer.opex_lambda$setParentActivity$31();
                break;
            case 11:
                photoViewer.opex_lambda$setParentActivity$32();
                break;
            case 12:
                photoViewer.applyCurrentEditMode();
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                photoViewer.opex_lambda$onDraw$160();
                break;
            case 14:
                photoViewer.opex_lambda$onDraw$161();
                break;
            case 15:
                photoViewer.opex_lambda$setParentActivity$53();
                break;
            case 16:
                photoViewer.opex_lambda$setParentActivity$23();
                break;
            case 17:
                photoViewer.pipInvalidateAvailability();
                break;
            case 18:
                photoViewer.opex_lambda$createPaintView$124();
                break;
            case 19:
                photoViewer.opex_lambda$createPaintView$125();
                break;
            case 20:
                photoViewer.opex_lambda$completePipExpand$175();
                break;
            case 21:
                photoViewer.opex_lambda$setParentActivity$24();
                break;
            case 22:
                photoViewer.opex_lambda$setParentActivity$25();
                break;
            case 23:
                photoViewer.opex_lambda$completePipExpand$176();
                break;
            case 24:
                photoViewer.applyCaption();
                break;
            case 25:
                photoViewer.updateActionBarTitlePadding();
                break;
            case 26:
                photoViewer.opex_lambda$new$0();
                break;
            case 27:
                photoViewer.onUserLeaveHint();
                break;
            case 28:
                photoViewer.opex_lambda$new$5();
                break;
            default:
                photoViewer.invalidateBlur();
                break;
        }
    }
}
