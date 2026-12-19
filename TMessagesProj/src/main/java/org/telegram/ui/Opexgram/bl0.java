package org.telegram.ui.Opexgram;
import java.lang.ref.WeakReference;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.MessageAuthorView;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.bots.ChatAttachAlertBotWebViewLayout;

public final /* synthetic */ class bl0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bl0(int i, String str) {
        this.a = (byte) 3;
        this.b = i;
        this.c = str;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ChatAttachAlertBotWebViewLayout.d((ChatAttachAlertBotWebViewLayout) obj, i, tLObject, tL_error);
                break;
            case 1:
                ContactsController.C(i, (ContactsController) obj, tLObject, tL_error);
                break;
            case 2:
                ((MessageAuthorView) obj).lambda$new$1(i, tLObject, tL_error);
                break;
            case 3:
                AndroidUtilities.runOnUIThread(new fy2(i, (String) obj, tLObject, tL_error));
                break;
            case 4:
                AndroidUtilities.runOnUIThread(new fy2((hc4) obj, this.b, tLObject, tL_error, (byte) 20));
                break;
            case 5:
                AndroidUtilities.runOnUIThread(new fy2((od4) obj, this.b, tLObject, tL_error, (byte) 22));
                break;
            case 6:
                AndroidUtilities.runOnUIThread(new ua3((WeakReference) obj, i, tLObject, (byte) 21));
                break;
            case 7:
                StarGiftSheet.O2((StarGiftSheet) obj, i, tLObject, tL_error);
                break;
            case 8:
                StarsController.b0((StarsController) obj, i, tLObject, tL_error);
                break;
            case 9:
                StoriesController.StoriesList.i((StoriesController.StoriesList) obj, i, tLObject, tL_error);
                break;
            default:
                VoIPService.G((VoIPService) obj, i, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ bl0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
