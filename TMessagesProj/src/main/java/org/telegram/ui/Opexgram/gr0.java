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
                ChatRightsEditActivity.l(chatRightsEditActivity, alertDialog, i);
                break;
            case 1:
                ChatRightsEditActivity.o(chatRightsEditActivity, alertDialog, i);
                break;
            case 2:
            case 3:
            default:
                ChatRightsEditActivity.i(chatRightsEditActivity, alertDialog, i);
                break;
            case 4:
                ChatRightsEditActivity.n(chatRightsEditActivity, alertDialog, i);
                break;
            case 5:
                ChatRightsEditActivity.H(chatRightsEditActivity, alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.messenger.MessagesController.ErrorDelegate
    public final boolean run(TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 2:
                return ChatRightsEditActivity.j(this.b, tL_error);
            case 3:
                return ChatRightsEditActivity.h(this.b, tL_error);
            default:
                return ChatRightsEditActivity.f(this.b, tL_error);
        }
    }

    @Override // org.telegram.messenger.MessagesStorage.LongCallback
    public final void run(long j) {
        ChatRightsEditActivity.z(this.b, j);
    }
}
