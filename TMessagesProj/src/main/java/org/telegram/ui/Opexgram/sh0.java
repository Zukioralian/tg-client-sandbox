package org.telegram.ui.Opexgram;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ChatActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class sh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;
    public final /* synthetic */ TLRPC.User c;

    public /* synthetic */ sh0(ChatActivity chatActivity, TLRPC.User user, byte b) {
        this.a = b;
        this.b = chatActivity;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.opex_lambda$didPressPhoneNumber$502(user);
                break;
            default:
                chatActivity.opex_lambda$openSearchWithUser$415(user);
                break;
        }
    }
}
