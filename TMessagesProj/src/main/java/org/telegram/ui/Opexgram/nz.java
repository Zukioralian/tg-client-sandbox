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
        Collator collator = this.b;
        switch (this.a) {
            case 0:
                return collator.compare((String) obj, (String) obj2);
            case 1:
                return ContactsController.g0(collator, (String) obj, (String) obj2);
            case 2:
                return ContactsController.i0(collator, (ContactsController.Contact) obj, (ContactsController.Contact) obj2);
            case 3:
                return ContactsController.R(collator, obj, obj2);
            case 4:
                return ContactsController.G(collator, (String) obj, (String) obj2);
            case 5:
                return ContactsController.e0(collator, (String) obj, (String) obj2);
            default:
                return ContactsController.o(collator, (String) obj, (String) obj2);
        }
    }
}
