package org.telegram.ui.Opexgram;

import org.telegram.ui.ChatActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class cf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ cf0(ChatActivity chatActivity, boolean z, byte b) {
        this.a = b;
        this.b = chatActivity;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.lambda$updateMessagesVisiblePart$183(z);
                break;
            case 1:
                chatActivity.lambda$createView$83(z);
                break;
            case 2:
                chatActivity.lambda$showPremiumFloodWaitBulletin$453(z);
                break;
            case 3:
                chatActivity.lambda$showChannelMembershipMenu$184(z);
                break;
            default:
                chatActivity.lambda$showChannelMembershipMenu$187(z);
                break;
        }
    }
}
