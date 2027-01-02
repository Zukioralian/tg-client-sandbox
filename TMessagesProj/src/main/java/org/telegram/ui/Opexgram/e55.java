package org.telegram.ui.Opexgram;

import org.telegram.messenger.ProxyRotationController;
import org.telegram.messenger.SharedConfig;
import org.telegram.tgnet.RequestTimeDelegate;
import org.telegram.ui.ProxyListActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class e55 implements RequestTimeDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SharedConfig.ProxyInfo b;

    public /* synthetic */ e55(SharedConfig.ProxyInfo proxyInfo, byte b) {
        this.a = b;
        this.b = proxyInfo;
    }

    @Override // org.telegram.tgnet.RequestTimeDelegate
    public final void run(long j) {
        byte b = this.a;
        SharedConfig.ProxyInfo proxyInfo = this.b;
        switch (b) {
            case 0:
                ProxyListActivity.opex_lambda$checkProxyList$5(proxyInfo, j);
                break;
            default:
                ProxyRotationController.opex_lambda$new$1(proxyInfo, j);
                break;
        }
    }
}
