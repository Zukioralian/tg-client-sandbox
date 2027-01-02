package org.telegram.ui.Opexgram;

import org.telegram.ui.StickersActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class p66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ StickersActivity b;

    public /* synthetic */ p66(StickersActivity stickersActivity, byte b) {
        this.a = b;
        this.b = stickersActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        StickersActivity stickersActivity = this.b;
        switch (b) {
            case 0:
                stickersActivity.opex_lambda$new$4();
                break;
            default:
                stickersActivity.opex_lambda$sendReorder$5();
                break;
        }
    }
}
