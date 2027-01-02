package org.telegram.ui.Opexgram;

import org.telegram.ui.LinkManager;

/* loaded from: classes3.dex */
public final /* synthetic */ class xv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LinkManager b;

    public /* synthetic */ xv2(LinkManager linkManager, byte b) {
        this.a = b;
        this.b = linkManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LinkManager linkManager = this.b;
        switch (b) {
            case 0:
                linkManager.cancel();
                break;
            default:
                linkManager.opex_lambda$handleInvoiceSlug$13();
                break;
        }
    }
}
