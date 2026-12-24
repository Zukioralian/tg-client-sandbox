package org.telegram.ui.Opexgram;

import org.telegram.ui.LinkEditActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class tv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LinkEditActivity b;

    public /* synthetic */ tv2(LinkEditActivity linkEditActivity, byte b) {
        this.a = b;
        this.b = linkEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LinkEditActivity linkEditActivity = this.b;
        switch (b) {
            case 0:
                linkEditActivity.lambda$createView$8();
                break;
            case 1:
                linkEditActivity.lambda$createView$5();
                break;
            default:
                linkEditActivity.lambda$createView$6();
                break;
        }
    }
}
