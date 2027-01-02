package org.telegram.ui.Opexgram;

import org.telegram.messenger.LocationController;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* loaded from: classes.dex */
public final /* synthetic */ class yz2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LocationController b;

    public /* synthetic */ yz2(LocationController locationController, byte b) {
        this.a = b;
        this.b = locationController;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        LocationController locationController = this.b;
        switch (b) {
            case 0:
                locationController.opex_lambda$removeAllLocationSharings$22(tLObject, tL_error);
                break;
            case 1:
                locationController.opex_lambda$removeSharingLocation$19(tLObject, tL_error);
                break;
            default:
                locationController.opex_lambda$markLiveLoactionsAsRead$27(tLObject, tL_error);
                break;
        }
    }
}
