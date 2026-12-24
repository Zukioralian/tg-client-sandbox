package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ChatRightsEditActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class gr0 implements AlertDialog.OnButtonClickListener, MessagesController.ErrorDelegate, MessagesStorage.LongCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatRightsEditActivity b;

    public /* synthetic */ gr0(ChatRightsEditActivity chatRightsEditActivity, byte b) {
        this.a = b;
        this.b = chatRightsEditActivity;
    }

    @Override // org.telegram.ui.ActionBar.AlertDialog.OnButtonClickListener
    public final void onClick(AlertDialog alertDialog, int i) {
        byte b = this.a;
        ChatRightsEditActivity chatRightsEditActivity = this.b;
        switch (b) {
            case 0:
                chatRightsEditActivity.lambda$checkDiscard$29(alertDialog, i);
                break;
            case 1:
                chatRightsEditActivity.lambda$onDonePressed$28(alertDialog, i);
                break;
            case 2:
            case 3:
            default:
                chatRightsEditActivity.lambda$initTransfer$16(alertDialog, i);
                break;
            case 4:
                chatRightsEditActivity.lambda$checkDiscard$30(alertDialog, i);
                break;
            case 5:
                chatRightsEditActivity.lambda$initTransfer$15(alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.messenger.MessagesController.ErrorDelegate
    public final boolean run(TLRPC.TL_error tL_error) {
        boolean lambda$onDonePressed$26;
        boolean lambda$onDonePressed$27;
        boolean lambda$onDonePressed$24;
        byte b = this.a;
        ChatRightsEditActivity chatRightsEditActivity = this.b;
        switch (b) {
            case 2:
                lambda$onDonePressed$26 = chatRightsEditActivity.lambda$onDonePressed$26(tL_error);
                return lambda$onDonePressed$26;
            case 3:
                lambda$onDonePressed$27 = chatRightsEditActivity.lambda$onDonePressed$27(tL_error);
                return lambda$onDonePressed$27;
            default:
                lambda$onDonePressed$24 = chatRightsEditActivity.lambda$onDonePressed$24(tL_error);
                return lambda$onDonePressed$24;
        }
    }

    @Override // org.telegram.messenger.MessagesStorage.LongCallback
    public final void run(long j) {
        this.b.lambda$onDonePressed$21(j);
    }
}
