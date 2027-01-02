package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.MessagesStorage;

/* loaded from: classes.dex */
public final /* synthetic */ class tt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MessagesStorage b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ tt3(int i, ArrayList arrayList, MessagesStorage messagesStorage) {
        this.a = (byte) 3;
        this.b = messagesStorage;
        this.d = arrayList;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        int i = this.c;
        MessagesStorage messagesStorage = this.b;
        switch (b) {
            case 0:
                messagesStorage.opex_lambda$putWallpapers$95(i, arrayList);
                break;
            case 1:
                messagesStorage.opex_lambda$getDownloadQueue$206(i, arrayList);
                break;
            case 2:
                messagesStorage.opex_lambda$putWidgetDialogs$187(i, arrayList);
                break;
            case 3:
                messagesStorage.opex_lambda$unpinAllDialogsExceptNew$270(arrayList, i);
                break;
            default:
                messagesStorage.opex_lambda$saveDialogFilterCache$262(i, arrayList);
                break;
        }
    }

    public /* synthetic */ tt3(MessagesStorage messagesStorage, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = messagesStorage;
        this.c = i;
        this.d = arrayList;
    }
}
