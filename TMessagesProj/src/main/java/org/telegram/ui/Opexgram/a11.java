package org.telegram.ui.Opexgram;

import org.telegram.messenger.ContactsController;

/* loaded from: classes.dex */
public final /* synthetic */ class a11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsController b;

    public /* synthetic */ a11(ContactsController contactsController, byte b) {
        this.a = b;
        this.b = contactsController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ContactsController contactsController = this.b;
        switch (b) {
            case 0:
                contactsController.lambda$forceImportContacts$6();
                break;
            case 1:
                contactsController.lambda$checkAppAccount$4();
                break;
            case 2:
                contactsController.lambda$applyContactsUpdates$48();
                break;
            case 3:
                contactsController.lambda$checkContacts$5();
                break;
            case 4:
                contactsController.lambda$cleanup$1();
                break;
            case 5:
                contactsController.lambda$readContacts$11();
                break;
            case 6:
                contactsController.lambda$loadContacts$27();
                break;
            case 7:
                contactsController.lambda$new$0();
                break;
            case 8:
                contactsController.lambda$loadContacts$28();
                break;
            case 9:
                contactsController.lambda$performSyncPhoneBook$18();
                break;
            default:
                contactsController.lambda$processLoadedContacts$30();
                break;
        }
    }
}
