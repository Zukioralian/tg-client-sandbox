package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.CallLogActivity;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.ChatEditTypeActivity;
import org.telegram.ui.Components.PermanentLinkBottomSheet;
import org.telegram.ui.GroupInviteActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.PhotoPickerActivity;
import org.telegram.ui.TwoStepVerificationSetupActivity;
import org.telegram.ui.WallpapersListActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class s70 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s70(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((CallLogActivity) obj).opex_lambda$deleteAllMessages$11(z, tLObject, tL_error);
                break;
            case 1:
                ((ChatEditActivity) obj).opex_lambda$createView$18(z, tLObject, tL_error);
                break;
            case 2:
                ((ChatEditTypeActivity) obj).opex_lambda$generateLink$26(z, tLObject, tL_error);
                break;
            case 3:
                ((GroupInviteActivity) obj).opex_lambda$generateLink$3(z, tLObject, tL_error);
                break;
            case 4:
                ((MessagesController) obj).opex_lambda$updateTimerProc$167(z, tLObject, tL_error);
                break;
            case 5:
                ((PaymentFormActivity) obj).opex_lambda$sendSavePassword$44(z, tLObject, tL_error);
                break;
            case 6:
                ((PermanentLinkBottomSheet) obj).opex_lambda$generateLink$4(z, tLObject, tL_error);
                break;
            case 7:
                ((PhotoPickerActivity) obj).opex_lambda$searchBotUser$11(z, tLObject, tL_error);
                break;
            case 8:
                ((TwoStepVerificationSetupActivity) obj).opex_lambda$setNewPassword$46(z, tLObject, tL_error);
                break;
            case 9:
                ((VoIPService) obj).opex_lambda$acknowledgeCall$13(z, tLObject, tL_error);
                break;
            default:
                ((WallpapersListActivity) obj).opex_lambda$loadWallpapers$7(z, tLObject, tL_error);
                break;
        }
    }
}
