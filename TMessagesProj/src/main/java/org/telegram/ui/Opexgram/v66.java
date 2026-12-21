package org.telegram.ui.Opexgram;
import org.telegram.ui.Components.StickersAlert;

public final /* synthetic */ class v66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ StickersAlert b;

    public /* synthetic */ v66(StickersAlert stickersAlert, byte b) {
        this.a = b;
        this.b = stickersAlert;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        StickersAlert stickersAlert = this.b;
        switch (b) {
            case 0:
                stickersAlert.lambda$disableEditMode$52();
                break;
            case 1:
                stickersAlert.dismiss();
                break;
            case 2:
                stickersAlert.lambda$enableEditMode$50();
                break;
            case 3:
                stickersAlert.lambda$onSubItemClick$25();
                break;
            case 4:
                stickersAlert.lambda$checkOptions$20();
                break;
            default:
                stickersAlert.lambda$checkOptions$18();
                break;
        }
    }
}
