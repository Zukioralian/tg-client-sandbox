package org.telegram.ui.Opexgram;

import org.telegram.ui.LinkManager;

/* loaded from: classes3.dex */
public final /* synthetic */ class uv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LinkManager b;
    public final /* synthetic */ String c;

    public /* synthetic */ uv2(LinkManager linkManager, String str, byte b) {
        this.a = b;
        this.b = linkManager;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        LinkManager linkManager = this.b;
        switch (b) {
            case 0:
                linkManager.lambda$handleSettings$8(str);
                break;
            case 1:
                linkManager.lambda$handleTc$29(str);
                break;
            case 2:
                linkManager.lambda$handleSettings$9(str);
                break;
            default:
                linkManager.lambda$requestTonConnectTransaction$26(str);
                break;
        }
    }
}
