package org.telegram.ui.Opexgram;

import java.text.Collator;
import java.util.Comparator;
import org.telegram.messenger.ContactsController;
import org.telegram.tgnet.TLRPC;

/* loaded from: classes.dex */
public final /* synthetic */ class h11 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Collator b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h11(Object obj, Collator collator, byte b) {
        this.a = b;
        this.c = obj;
        this.b = collator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int lambda$buildContactsSectionsArrays$44;
        int lambda$processLoadedContacts$31;
        byte b = this.a;
        Collator collator = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                lambda$buildContactsSectionsArrays$44 = ((ContactsController) obj3).lambda$buildContactsSectionsArrays$44(collator, (TLRPC.TL_contact) obj, (TLRPC.TL_contact) obj2);
                return lambda$buildContactsSectionsArrays$44;
            default:
                lambda$processLoadedContacts$31 = ContactsController.lambda$processLoadedContacts$31((m33) obj3, collator, (TLRPC.TL_contact) obj, (TLRPC.TL_contact) obj2);
                return lambda$processLoadedContacts$31;
        }
    }
}
