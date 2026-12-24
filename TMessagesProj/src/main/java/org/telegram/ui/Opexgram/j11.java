package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ContactsController;

/* loaded from: classes.dex */
public final /* synthetic */ class j11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ContactsController b;
    public final /* synthetic */ HashMap c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ HashMap e;

    public /* synthetic */ j11(ArrayList arrayList, HashMap hashMap, HashMap hashMap2, ContactsController contactsController) {
        this.a = (byte) 4;
        this.b = contactsController;
        this.d = arrayList;
        this.c = hashMap;
        this.e = hashMap2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.e;
        HashMap hashMap2 = this.c;
        ArrayList arrayList = this.d;
        ContactsController contactsController = this.b;
        switch (b) {
            case 0:
                contactsController.lambda$performSyncPhoneBook$15(hashMap2, arrayList, hashMap);
                break;
            case 1:
                contactsController.lambda$performSyncPhoneBook$21(hashMap2, arrayList, hashMap);
                break;
            case 2:
                contactsController.lambda$performSyncPhoneBook$23(hashMap2, arrayList, hashMap);
                break;
            case 3:
                contactsController.lambda$performSyncPhoneBook$17(hashMap2, arrayList, hashMap);
                break;
            default:
                contactsController.lambda$mergePhonebookAndTelegramContacts$41(arrayList, hashMap2, hashMap);
                break;
        }
    }

    public /* synthetic */ j11(ContactsController contactsController, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = contactsController;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
