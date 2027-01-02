package org.telegram.ui.Opexgram;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.SavedMessagesController;
import org.telegram.messenger.SecretChatHelper;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.TopicsController;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LocationActivity;
import org.telegram.ui.Stories.StoriesController;

public final /* synthetic */ class k11 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k11(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((ContactsController) obj).opex_lambda$loadContacts$29(j, tLObject, tL_error);
                break;
            case 1:
                LocationActivity.U((LocationActivity) obj, j, tLObject, tL_error);
                break;
            case 2:
                ((LocationController) obj).opex_lambda$loadLiveLocations$26(j, tLObject, tL_error);
                break;
            case 3:
                od4 od4Var = (od4) obj;
                od4Var.getClass();
                AndroidUtilities.runOnUIThread(new g40((Object) od4Var, (Object) tL_error, (Object) tLObject, this.b, (byte) 24));
                break;
            case 4:
                ((SavedMessagesController) obj).opex_lambda$hasSavedMessages$15(j, tLObject, tL_error);
                break;
            case 5:
                ((SecretChatHelper) obj).opex_lambda$declineSecretChat$20(j, tLObject, tL_error);
                break;
            case 6:
                ((SendMessagesHelper) obj).opex_lambda$sendGame$50(j, tLObject, tL_error);
                break;
            case 7:
                StoriesController.j((StoriesController) obj, j, tLObject, tL_error);
                break;
            default:
                ((TopicsController) obj).opex_lambda$loadTopIcons$20(j, tLObject, tL_error);
                break;
        }
    }
}
