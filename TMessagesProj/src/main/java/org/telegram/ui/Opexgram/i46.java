package org.telegram.ui.Opexgram;

import org.telegram.ui.Stars.StarsReactionsSheet;

/* loaded from: classes4.dex */
public final /* synthetic */ class i46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ StarsReactionsSheet b;

    public /* synthetic */ i46(StarsReactionsSheet starsReactionsSheet, byte b) {
        this.a = b;
        this.b = starsReactionsSheet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        StarsReactionsSheet starsReactionsSheet = this.b;
        switch (b) {
            case 0:
                starsReactionsSheet.opex_lambda$new$4();
                break;
            case 1:
                starsReactionsSheet.dismiss();
                break;
            default:
                starsReactionsSheet.opex_lambda$animate3dIcon$13();
                break;
        }
    }
}
