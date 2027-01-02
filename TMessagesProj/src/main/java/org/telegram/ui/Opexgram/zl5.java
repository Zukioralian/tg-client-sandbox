package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.SecretChatHelper;

/* loaded from: classes.dex */
public final /* synthetic */ class zl5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SecretChatHelper b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ zl5(SecretChatHelper secretChatHelper, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = secretChatHelper;
        this.c = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        SecretChatHelper secretChatHelper = this.b;
        switch (b) {
            case 0:
                secretChatHelper.opex_lambda$processPendingEncMessages$0(arrayList);
                break;
            default:
                secretChatHelper.opex_lambda$resendMessages$14(arrayList);
                break;
        }
    }
}
