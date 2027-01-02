package org.telegram.ui.Opexgram;

import org.telegram.messenger.voip.VoIPService;

/* loaded from: classes2.dex */
public final /* synthetic */ class ny6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ int c;

    public /* synthetic */ ny6(VoIPService voIPService, int i, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.opex_lambda$startGroupCall$28(i);
                break;
            case 1:
                voIPService.opex_lambda$onSignalBarCountChanged$119(i);
                break;
            case 2:
                voIPService.opex_lambda$onConnectionStateChanged$116(i);
                break;
            case 3:
                voIPService.opex_lambda$startConferenceGroupCall$39(i);
                break;
            case 4:
                voIPService.opex_lambda$startScreenCapture$60(i);
                break;
            default:
                voIPService.opex_lambda$updateConnectionState$78(i);
                break;
        }
    }
}
