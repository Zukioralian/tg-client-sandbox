package org.telegram.ui.Opexgram;

import org.telegram.messenger.ProxyRotationController;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ProxyListActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class f55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SharedConfig.ProxyInfo b;
    public final /* synthetic */ long c;

    public /* synthetic */ f55(SharedConfig.ProxyInfo proxyInfo, long j, byte b) {
        this.a = b;
        this.b = proxyInfo;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ProxyListActivity.opex_lambda$checkProxyList$4(this.b, this.c);
                break;
            default:
                ProxyRotationController.opex_lambda$new$0(this.b, this.c);
                break;
        }
    }
}
