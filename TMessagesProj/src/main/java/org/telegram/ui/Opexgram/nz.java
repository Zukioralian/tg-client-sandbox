package org.telegram.ui.Opexgram;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.messenger.ContactsController;

/* loaded from: classes.dex */
public final /* synthetic */ class nz implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Collator b;

    public /* synthetic */ nz(Collator collator, byte b) {
        this.a = b;
        this.b = collator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int lambda$buildContactsSectionsArrays$45;
        int lambda$updateUnregisteredContacts$43;
        int lambda$mergePhonebookAndTelegramContacts$39;
        int lambda$mergePhonebookAndTelegramContacts$40;
        int lambda$processLoadedContacts$32;
        int lambda$processLoadedContacts$33;
        byte b = this.a;
        Collator collator = this.b;
        switch (b) {
            case 0:
                return collator.compare((String) obj, (String) obj2);
            case 1:
                lambda$buildContactsSectionsArrays$45 = ContactsController.lambda$buildContactsSectionsArrays$45(collator, (String) obj, (String) obj2);
                return lambda$buildContactsSectionsArrays$45;
            case 2:
                lambda$updateUnregisteredContacts$43 = ContactsController.lambda$updateUnregisteredContacts$43(collator, (ContactsController.Contact) obj, (ContactsController.Contact) obj2);
                return lambda$updateUnregisteredContacts$43;
            case 3:
                lambda$mergePhonebookAndTelegramContacts$39 = ContactsController.lambda$mergePhonebookAndTelegramContacts$39(collator, obj, obj2);
                return lambda$mergePhonebookAndTelegramContacts$39;
            case 4:
                lambda$mergePhonebookAndTelegramContacts$40 = ContactsController.lambda$mergePhonebookAndTelegramContacts$40(collator, (String) obj, (String) obj2);
                return lambda$mergePhonebookAndTelegramContacts$40;
            case 5:
                lambda$processLoadedContacts$32 = ContactsController.lambda$processLoadedContacts$32(collator, (String) obj, (String) obj2);
                return lambda$processLoadedContacts$32;
            default:
                lambda$processLoadedContacts$33 = ContactsController.lambda$processLoadedContacts$33(collator, (String) obj, (String) obj2);
                return lambda$processLoadedContacts$33;
        }
    }
}
