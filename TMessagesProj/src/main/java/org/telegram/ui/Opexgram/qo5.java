package org.telegram.ui.Opexgram;

import org.telegram.messenger.SendMessagesHelper;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.BaseFragment;

/* loaded from: classes.dex */
public final /* synthetic */ class qo5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SendMessagesHelper b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ BaseFragment d;
    public final /* synthetic */ TLMethod_messages_editMessage e;

    public /* synthetic */ qo5(SendMessagesHelper sendMessagesHelper, TLRPC.TL_error tL_error, BaseFragment baseFragment, TLMethod_messages_editMessage tL_messages_editMessage, byte b) {
        this.a = b;
        this.b = sendMessagesHelper;
        this.c = tL_error;
        this.d = baseFragment;
        this.e = tL_messages_editMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLMethod_messages_editMessage tL_messages_editMessage = this.e;
        BaseFragment baseFragment = this.d;
        TLRPC.TL_error tL_error = this.c;
        SendMessagesHelper sendMessagesHelper = this.b;
        switch (b) {
            case 0:
                sendMessagesHelper.opex_lambda$editMessage$23(tL_error, baseFragment, tL_messages_editMessage);
                break;
            default:
                sendMessagesHelper.opex_lambda$sendEditRichMessageRequest$28(tL_error, baseFragment, tL_messages_editMessage);
                break;
        }
    }
}
