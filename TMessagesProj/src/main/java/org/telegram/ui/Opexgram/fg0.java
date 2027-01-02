package org.telegram.ui.Opexgram;

import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ScrimOptions;

/* loaded from: classes3.dex */
public final /* synthetic */ class fg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;
    public final /* synthetic */ ScrimOptions c;
    public final /* synthetic */ String d;

    public /* synthetic */ fg0(ChatActivity chatActivity, ScrimOptions scrimOptions, String str, byte b) {
        this.a = b;
        this.b = chatActivity;
        this.c = scrimOptions;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        ScrimOptions scrimOptions = this.c;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.opex_lambda$didLongPressFormattedDate$463(scrimOptions, str);
                break;
            case 1:
                chatActivity.opex_lambda$didPressTonAddress$469(scrimOptions, str);
                break;
            case 2:
                chatActivity.opex_lambda$didLongPressCard$475(scrimOptions, str);
                break;
            default:
                chatActivity.opex_lambda$didLongPressUsername$481(scrimOptions, str);
                break;
        }
    }
}
