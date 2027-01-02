package org.telegram.ui.Opexgram;

import org.telegram.ui.ChatEditActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class wn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatEditActivity b;

    public /* synthetic */ wn0(ChatEditActivity chatEditActivity, byte b) {
        this.a = b;
        this.b = chatEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ChatEditActivity chatEditActivity = this.b;
        switch (b) {
            case 0:
                chatEditActivity.opex_lambda$openSetPhotoAlert$55();
                break;
            case 1:
                chatEditActivity.opex_lambda$didUploadPhoto$57();
                break;
            case 2:
                chatEditActivity.opex_lambda$processDone$64();
                break;
            case 3:
                chatEditActivity.opex_lambda$createView$17();
                break;
            default:
                chatEditActivity.opex_lambda$openSetPhotoAlert$53();
                break;
        }
    }
}
