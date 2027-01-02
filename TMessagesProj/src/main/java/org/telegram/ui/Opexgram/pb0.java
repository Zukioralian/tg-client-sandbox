package org.telegram.ui.Opexgram;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ChannelAdminLogActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class pb0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChannelAdminLogActivity b;

    public /* synthetic */ pb0(ChannelAdminLogActivity channelAdminLogActivity, byte b) {
        this.a = b;
        this.b = channelAdminLogActivity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ChannelAdminLogActivity channelAdminLogActivity = this.b;
        switch (b) {
            case 0:
                channelAdminLogActivity.opex_lambda$reloadLastMessages$1(tLObject, tL_error);
                break;
            case 1:
                channelAdminLogActivity.opex_lambda$loadAntispamUser$23(tLObject, tL_error);
                break;
            case 2:
                channelAdminLogActivity.opex_lambda$processSelectedOption$18(tLObject, tL_error);
                break;
            case 3:
                channelAdminLogActivity.opex_lambda$loadMessages$4(tLObject, tL_error);
                break;
            default:
                channelAdminLogActivity.opex_lambda$loadAdmins$22(tLObject, tL_error);
                break;
        }
    }
}
