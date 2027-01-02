package org.telegram.ui.Opexgram;

import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.voip.VoIPHelper;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NewsSettings;
import org.telegram.ui.bots.BotWebViewSheet;

/* loaded from: classes3.dex */
public final /* synthetic */ class f30 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;

    public /* synthetic */ f30(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                BotWebViewSheet.opex_lambda$deleteBot$46(i, tLObject, tL_error);
                break;
            case 1:
                LaunchActivity.opex_lambda$runLinkRequest$70(i, tLObject, tL_error);
                break;
            case 2:
                LaunchActivity.opex_lambda$runLinkRequest$73(i, tLObject, tL_error);
                break;
            case 3:
                NewsSettings.opex_lambda$load$1(i, tLObject, tL_error);
                break;
            case 4:
                NewsSettings.opex_lambda$setSelectedTab$6(i, tLObject, tL_error);
                break;
            case 5:
                OpusDred.opex_lambda$download$8(i, tLObject, tL_error);
                break;
            case 6:
                Theme.e(i, tLObject, tL_error);
                break;
            case 7:
                VoIPGroupNotification.opex_lambda$decline$3(i, tLObject, tL_error);
                break;
            case 8:
                VoIPHelper.opex_lambda$sendCallRating$10(i, tLObject, tL_error);
                break;
            default:
                VoIPPreNotificationService.opex_lambda$decline$4(i, tLObject, tL_error);
                break;
        }
    }
}
