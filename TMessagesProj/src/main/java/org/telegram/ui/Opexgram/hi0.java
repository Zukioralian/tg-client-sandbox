package org.telegram.ui.Opexgram;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ChatActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class hi0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;
    public final /* synthetic */ TLGen_AttachMenuBot_attachMenuBot c;
    public final /* synthetic */ TLGen_User d;

    public /* synthetic */ hi0(ChatActivity chatActivity, TLGen_AttachMenuBot_attachMenuBot tL_attachMenuBot, TLGen_User user, byte b) {
        this.a = b;
        this.b = chatActivity;
        this.c = tL_attachMenuBot;
        this.d = user;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLGen_User user = this.d;
        TLGen_AttachMenuBot_attachMenuBot tL_attachMenuBot = this.c;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.opex_lambda$openAttachBotLayout$247(tL_attachMenuBot, user, tLObject, tL_error);
                break;
            default:
                chatActivity.opex_lambda$openAttachBotLayout$244(tL_attachMenuBot, user, tLObject, tL_error);
                break;
        }
    }
}
