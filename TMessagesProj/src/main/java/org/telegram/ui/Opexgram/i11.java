package org.telegram.ui.Opexgram;
import org.telegram.messenger.ContactsController;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public final /* synthetic */ class i11 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsController b;

    public /* synthetic */ i11(ContactsController contactsController, byte b) {
        this.a = b;
        this.b = contactsController;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ContactsController contactsController = this.b;
        switch (b) {
            case 0:
                contactsController.opex_lambda$checkInviteText$3(tLObject, tL_error);
                break;
            case 1:
                contactsController.opex_lambda$loadPrivacySettings$64(tLObject, tL_error);
                break;
            default:
                contactsController.opex_lambda$loadGlobalPrivacySetting$62(tLObject, tL_error);
                break;
        }
    }
}
