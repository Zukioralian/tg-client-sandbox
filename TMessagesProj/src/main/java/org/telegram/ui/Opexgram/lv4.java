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
                photoViewer.lambda$closePaintMode$128();
                break;
            case 1:
                photoViewer.lambda$setParentActivity$79();
                break;
            case 2:
                photoViewer.lambda$setParentActivity$76();
                break;
            case 3:
                photoViewer.lambda$setParentActivity$63();
                break;
            case 4:
                photoViewer.lambda$setParentActivity$64();
                break;
            case 5:
                photoViewer.replacePressed();
                break;
            case 6:
                photoViewer.showScheduleDatePickerDialog();
                break;
            case 7:
                photoViewer.lambda$setParentActivity$65();
                break;
            case 8:
                photoViewer.lambda$setParentActivity$66();
                break;
            case 9:
                photoViewer.lambda$setImageIndex$141();
                break;
            case 10:
                photoViewer.lambda$setParentActivity$31();
                break;
            case 11:
                photoViewer.lambda$setParentActivity$32();
                break;
            case 12:
                photoViewer.applyCurrentEditMode();
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                photoViewer.lambda$onDraw$160();
                break;
            case 14:
                photoViewer.lambda$onDraw$161();
                break;
            case 15:
                photoViewer.lambda$setParentActivity$53();
                break;
            case 16:
                photoViewer.lambda$setParentActivity$23();
                break;
            case 17:
                photoViewer.pipInvalidateAvailability();
                break;
            case 18:
                photoViewer.lambda$createPaintView$124();
                break;
            case 19:
                photoViewer.lambda$createPaintView$125();
                break;
            case 20:
                photoViewer.lambda$completePipExpand$175();
                break;
            case 21:
                photoViewer.lambda$setParentActivity$24();
                break;
            case 22:
                photoViewer.lambda$setParentActivity$25();
                break;
            case 23:
                photoViewer.lambda$completePipExpand$176();
                break;
            case 24:
                photoViewer.applyCaption();
                break;
            case 25:
                photoViewer.updateActionBarTitlePadding();
                break;
            case 26:
                photoViewer.lambda$new$0();
                break;
            case 27:
                photoViewer.onUserLeaveHint();
                break;
            case 28:
                photoViewer.lambda$new$5();
                break;
            default:
                photoViewer.invalidateBlur();
                break;
        }
    }
}
