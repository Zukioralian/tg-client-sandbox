package org.telegram.ui.Opexgram;

import org.telegram.ui.Stars.BotStarsActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class o10 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ BotStarsActivity b;

    public /* synthetic */ o10(BotStarsActivity botStarsActivity, byte b) {
        this.a = b;
        this.b = botStarsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        BotStarsActivity botStarsActivity = this.b;
        switch (b) {
            case 0:
                botStarsActivity.opex_lambda$new$22();
                break;
            case 1:
                botStarsActivity.opex_lambda$withdraw$16();
                break;
            case 2:
                botStarsActivity.opex_lambda$new$0();
                break;
            case 3:
                botStarsActivity.opex_lambda$fillItems$19();
                break;
            case 4:
                botStarsActivity.opex_lambda$fillItems$21();
                break;
            default:
                botStarsActivity.opex_lambda$createView$4();
                break;
        }
    }
}
