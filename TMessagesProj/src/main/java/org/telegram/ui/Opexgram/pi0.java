package org.telegram.ui.Opexgram;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ChatActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class pi0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ ChatActivity b;
    public final /* synthetic */ TLGen_AttachMenuBot_attachMenuBot c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLGen_User e;

    public /* synthetic */ pi0(ChatActivity chatActivity, TLGen_AttachMenuBot_attachMenuBot tL_attachMenuBot, TLRPC.TL_error tL_error, TLGen_User user) {
        this.b = chatActivity;
        this.c = tL_attachMenuBot;
        this.d = tL_error;
        this.e = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLGen_User user = this.e;
        TLRPC.TL_error tL_error = this.d;
        TLGen_AttachMenuBot_attachMenuBot tL_attachMenuBot = this.c;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.opex_lambda$openAttachBotLayout$246(tL_error, tL_attachMenuBot, user);
                break;
            default:
                chatActivity.opex_lambda$openAttachBotLayout$243(tL_attachMenuBot, tL_error, user);
                break;
        }
    }

    public /* synthetic */ pi0(ChatActivity chatActivity, TLRPC.TL_error tL_error, TLGen_AttachMenuBot_attachMenuBot tL_attachMenuBot, TLGen_User user) {
        this.b = chatActivity;
        this.d = tL_error;
        this.c = tL_attachMenuBot;
        this.e = user;
    }
}
