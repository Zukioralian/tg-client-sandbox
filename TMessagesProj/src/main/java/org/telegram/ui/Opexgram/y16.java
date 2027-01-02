package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.ui.Stars.StarsController;

/* loaded from: classes4.dex */
public final /* synthetic */ class y16 implements n01 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw b;
    public final /* synthetic */ Utilities.Callback2 c;

    public /* synthetic */ y16(kw kwVar, Utilities.Callback2 callback2, byte b) {
        this.a = b;
        this.b = kwVar;
        this.c = callback2;
    }

    @Override // org.telegram.ui.Opexgram.n01
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                StarsController.opex_lambda$buyGift$43(this.b, this.c, (kw) obj);
                break;
            default:
                StarsController.opex_lambda$buyGiveaway$56(this.b, this.c, (kw) obj);
                break;
        }
    }
}
