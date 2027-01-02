package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.ui.Gifts.GiftSheet;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes4.dex */
public final /* synthetic */ class e72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ GiftSheet b;
    public final /* synthetic */ Utilities.Callback c;

    public /* synthetic */ e72(GiftSheet giftSheet, Utilities.Callback callback, byte b) {
        this.a = b;
        this.b = giftSheet;
        this.c = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Utilities.Callback callback = this.c;
        GiftSheet giftSheet = this.b;
        switch (b) {
            case 0:
                giftSheet.lambda$new$7(callback);
                break;
            case 1:
                giftSheet.lambda$new$13(callback);
                break;
            default:
                giftSheet.lambda$new$14(callback);
                break;
        }
    }
}
