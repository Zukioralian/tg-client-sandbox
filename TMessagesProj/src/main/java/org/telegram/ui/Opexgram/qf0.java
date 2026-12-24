package org.telegram.ui.Opexgram;

import org.telegram.ui.ChatActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class qf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;
    public final /* synthetic */ int c;

    public /* synthetic */ qf0(ChatActivity chatActivity, int i, byte b) {
        this.a = b;
        this.b = chatActivity;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.lambda$didReceivedNotification3$208(i);
                break;
            case 1:
                chatActivity.lambda$didReceivedNotification7$223(i);
                break;
            case 2:
                chatActivity.lambda$didPressPhoneNumber$513(i);
                break;
            case 3:
                chatActivity.lambda$processNewMessages$237(i);
                break;
            case 4:
                chatActivity.lambda$didLongPressCard$479(i);
                break;
            case 5:
                chatActivity.lambda$showInfoHint$240(i);
                break;
            case 6:
                chatActivity.lambda$createView$24(i);
                break;
            case 7:
                chatActivity.lambda$createView$23(i);
                break;
            case 8:
                chatActivity.lambda$didLongPressUsername$490(i);
                break;
            case 9:
                chatActivity.lambda$showSidebarMenu$106(i);
                break;
            default:
                chatActivity.lambda$didLongPressUsername$487(i);
                break;
        }
    }
}
