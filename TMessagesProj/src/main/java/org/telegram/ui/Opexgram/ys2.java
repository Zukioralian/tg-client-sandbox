package org.telegram.ui.Opexgram;

import org.telegram.tlgen.*;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Stars.StarsIntroActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class ys2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLGen_Chat d;

    public /* synthetic */ ys2(ChatActivity chatActivity, long j, TLGen_Chat chat, byte b) {
        this.a = b;
        this.b = chatActivity;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLGen_Chat chat = this.d;
        long j = this.c;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                LaunchActivity.opex_lambda$runLinkRequest$88(chatActivity, j, chat);
                break;
            default:
                StarsIntroActivity.opex_lambda$showSubscriptionSheet$80(chatActivity, j, chat);
                break;
        }
    }
}
