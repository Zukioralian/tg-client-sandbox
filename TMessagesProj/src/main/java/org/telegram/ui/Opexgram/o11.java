package org.telegram.ui.Opexgram;

import java.util.HashMap;
import org.telegram.messenger.ContactsController;

/* loaded from: classes.dex */
public final /* synthetic */ class o11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsController b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ HashMap d;

    public /* synthetic */ o11(ContactsController contactsController, HashMap hashMap, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = contactsController;
        this.c = hashMap;
        this.d = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.d;
        HashMap hashMap2 = this.c;
        ContactsController contactsController = this.b;
        switch (b) {
            case 0:
                contactsController.lambda$processLoadedContacts$36(hashMap2, hashMap);
                break;
            default:
                contactsController.lambda$processLoadedContacts$35(hashMap2, hashMap);
                break;
        }
    }
}
