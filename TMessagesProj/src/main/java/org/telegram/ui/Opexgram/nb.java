package org.telegram.ui.Opexgram;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.Stories.recorder.HintView2;

/* loaded from: classes4.dex */
public final /* synthetic */ class nb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ HintView2 b;

    public /* synthetic */ nb(HintView2 hintView2, byte b) {
        this.a = b;
        this.b = hintView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HintView2 hintView2 = this.b;
        switch (b) {
            case 0:
                AndroidUtilities.removeFromParent(hintView2);
                break;
            case 1:
                AndroidUtilities.removeFromParent(hintView2);
                break;
            case 2:
                AndroidUtilities.removeFromParent(hintView2);
                break;
            case 3:
                AndroidUtilities.removeFromParent(hintView2);
                break;
            case 4:
            case 6:
                hintView2.hide();
                break;
            case 5:
                hintView2.updatePosition();
                break;
            case 7:
                AndroidUtilities.removeFromParent(hintView2);
                break;
            case 8:
                AndroidUtilities.removeFromParent(hintView2);
                break;
            default:
                AndroidUtilities.removeFromParent(hintView2);
                break;
        }
    }
}
