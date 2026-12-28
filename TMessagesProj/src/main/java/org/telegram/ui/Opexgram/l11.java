package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.ContactsController;

/* loaded from: classes.dex */
public final /* synthetic */ class l11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsController b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ l11(ContactsController contactsController, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = contactsController;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ContactsController contactsController = this.b;
        switch (b) {
            case 0:
                ContactsController.b0(contactsController, arrayList);
                break;
            case 1:
                ContactsController.c0(contactsController, arrayList);
                break;
            default:
                ContactsController.y(contactsController, arrayList);
                break;
        }
    }
}
