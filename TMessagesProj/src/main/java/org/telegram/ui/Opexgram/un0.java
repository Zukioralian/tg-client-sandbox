package org.telegram.ui.Opexgram;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ChatEditActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class un0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatEditActivity b;

    public /* synthetic */ un0(ChatEditActivity chatEditActivity, byte b) {
        this.a = b;
        this.b = chatEditActivity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ChatEditActivity chatEditActivity = this.b;
        switch (b) {
            case 0:
                chatEditActivity.opex_lambda$loadLinksCount$1(tLObject, tL_error);
                break;
            case 1:
                chatEditActivity.opex_lambda$didUploadPhoto$58(tLObject, tL_error);
                break;
            default:
                chatEditActivity.opex_lambda$openSetPhotoAlert$54(tLObject, tL_error);
                break;
        }
    }
}
