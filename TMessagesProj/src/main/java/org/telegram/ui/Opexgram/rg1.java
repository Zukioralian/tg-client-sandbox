package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesStorage;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.TopicsFragment;

/* loaded from: classes.dex */
public final /* synthetic */ class rg1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rg1(MessagesStorage messagesStorage, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = messagesStorage;
        this.b = j;
        this.c = z;
        this.f = inputPeer;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ((DialogsActivity) obj2).lambda$didSelectResult$144(this.b, this.d, this.c, (TopicsFragment) obj);
                break;
            case 1:
                long j = this.d;
                ((MessagesStorage) obj2).lambda$loadPendingTasks$21(this.b, this.c, (TLRPC.InputPeer) obj, j);
                break;
            default:
                ((StarsController) obj2).lambda$stopPaidMessages$149((TLObject) obj, this.b, this.d, this.c);
                break;
        }
    }

    public /* synthetic */ rg1(DialogsActivity dialogsActivity, long j, long j2, boolean z, TopicsFragment topicsFragment) {
        this.e = dialogsActivity;
        this.b = j;
        this.d = j2;
        this.c = z;
        this.f = topicsFragment;
    }

    public /* synthetic */ rg1(StarsController starsController, TLObject tLObject, long j, long j2, boolean z) {
        this.e = starsController;
        this.f = tLObject;
        this.b = j;
        this.d = j2;
        this.c = z;
    }
}
