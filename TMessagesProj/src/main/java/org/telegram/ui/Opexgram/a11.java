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
                contactsController.opex_lambda$forceImportContacts$6();
                break;
            case 1:
                contactsController.opex_lambda$checkAppAccount$4();
                break;
            case 2:
                contactsController.opex_lambda$applyContactsUpdates$48();
                break;
            case 3:
                contactsController.opex_lambda$checkContacts$5();
                break;
            case 4:
                contactsController.opex_lambda$cleanup$1();
                break;
            case 5:
                contactsController.opex_lambda$readContacts$11();
                break;
            case 6:
                contactsController.opex_lambda$loadContacts$27();
                break;
            case 7:
                contactsController.opex_lambda$new$0();
                break;
            case 8:
                contactsController.opex_lambda$loadContacts$28();
                break;
            case 9:
                contactsController.opex_lambda$performSyncPhoneBook$18();
                break;
            default:
                contactsController.opex_lambda$processLoadedContacts$30();
                break;
        }
    }
}
