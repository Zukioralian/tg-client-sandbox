package org.telegram.ui.Opexgram;

import org.telegram.messenger.ContactsController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* loaded from: classes.dex */
public final /* synthetic */ class b11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsController b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ b11(ContactsController contactsController, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = contactsController;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        ContactsController contactsController = this.b;
        switch (b) {
            case 0:
                contactsController.lambda$loadPrivacySettings$63(tL_error, tLObject);
                break;
            default:
                contactsController.lambda$loadGlobalPrivacySetting$61(tL_error, tLObject);
                break;
        }
    }
}
