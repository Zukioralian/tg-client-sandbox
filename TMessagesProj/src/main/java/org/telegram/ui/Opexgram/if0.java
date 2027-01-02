package org.telegram.ui.Opexgram;

import android.view.View;
import org.telegram.ui.ChatActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class if0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;
    public final /* synthetic */ View c;

    public /* synthetic */ if0(ChatActivity chatActivity, View view, byte b) {
        this.a = b;
        this.b = chatActivity;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.c;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.opex_lambda$createView$70(view);
                break;
            case 1:
                chatActivity.opex_lambda$createView$73(view);
                break;
            default:
                chatActivity.opex_lambda$updateMessagesVisiblePart$180(view);
                break;
        }
    }
}
