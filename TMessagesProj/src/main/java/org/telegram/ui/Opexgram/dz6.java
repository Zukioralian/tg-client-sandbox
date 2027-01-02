package org.telegram.ui.Opexgram;

import org.telegram.messenger.voip.VoIPService;

/* loaded from: classes2.dex */
public final /* synthetic */ class dz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;

    public /* synthetic */ dz6(VoIPService voIPService, byte b) {
        this.a = b;
        this.b = voIPService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.destroyConverting();
                break;
            case 1:
                voIPService.opex_lambda$updateConnectionState$79();
                break;
            case 2:
                voIPService.opex_lambda$updateConnectionState$80();
                break;
            case 3:
                voIPService.opex_lambda$playConnectedSound$85();
                break;
            case 4:
                voIPService.opex_lambda$onConnectionStateChanged$114();
                break;
            default:
                voIPService.opex_lambda$onConnectionStateChanged$115();
                break;
        }
    }
}
