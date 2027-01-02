package org.telegram.ui.Opexgram;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* loaded from: classes2.dex */
public final /* synthetic */ class py6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ py6(VoIPService voIPService, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.opex_lambda$startGroupCall$31(tL_error);
                break;
            case 1:
                voIPService.opex_lambda$startScreenCapture$62(tL_error);
                break;
            default:
                voIPService.opex_lambda$startGroupCall$25(tL_error);
                break;
        }
    }
}
