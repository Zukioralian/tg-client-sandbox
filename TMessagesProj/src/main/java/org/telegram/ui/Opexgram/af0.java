package org.telegram.ui.Opexgram;

import org.telegram.ui.ChatActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class af0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;
    public final /* synthetic */ String c;

    public /* synthetic */ af0(ChatActivity chatActivity, String str, byte b) {
        this.a = b;
        this.b = chatActivity;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.opex_lambda$createView$79(str);
                break;
            case 1:
                chatActivity.opex_lambda$openSearchWithText$413(str);
                break;
            case 2:
                chatActivity.opex_lambda$didLongPressLink$462(str);
                break;
            case 3:
                chatActivity.opex_lambda$openHashtagSearch$414(str);
                break;
            case 4:
                chatActivity.opex_lambda$didPressTonAddress$468(str);
                break;
            case 5:
                chatActivity.opex_lambda$didPressTonAddress$470(str);
                break;
            case 6:
                chatActivity.opex_lambda$didPressPhoneNumber$505(str);
                break;
            case 7:
                chatActivity.opex_lambda$didPressPhoneNumber$506(str);
                break;
            case 8:
                chatActivity.opex_lambda$didPressPhoneNumber$499(str);
                break;
            case 9:
                chatActivity.opex_lambda$didPressPhoneNumber$500(str);
                break;
            case 10:
                chatActivity.opex_lambda$didPressPhoneNumber$501(str);
                break;
            default:
                chatActivity.opex_lambda$didLongPressUsername$482(str);
                break;
        }
    }
}
