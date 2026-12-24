package org.telegram.ui.Opexgram;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.Stars.StarGiftSheet;

/* loaded from: classes4.dex */
public final /* synthetic */ class j72 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ StarGiftSheet b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ j72(StarGiftSheet starGiftSheet, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = starGiftSheet;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        StarGiftSheet starGiftSheet = this.b;
        switch (b) {
            case 0:
                GiftSheet.lambda$new$8(starGiftSheet, tL_error);
                break;
            default:
                starGiftSheet.lambda$openTransfer$157(tL_error);
                break;
        }
    }
}
