package org.telegram.ui.Opexgram;

import org.telegram.messenger.MediaDataController;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* loaded from: classes.dex */
public final /* synthetic */ class jb3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaDataController b;
    public final /* synthetic */ String c;

    public /* synthetic */ jb3(MediaDataController mediaDataController, String str, byte b) {
        this.a = b;
        this.b = mediaDataController;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        MediaDataController mediaDataController = this.b;
        switch (b) {
            case 0:
                mediaDataController.lambda$verifyAnimatedStickerMessageInternal$70(str, tLObject, tL_error);
                break;
            default:
                mediaDataController.lambda$fetchStickerSetInternal$42(str, tLObject, tL_error);
                break;
        }
    }
}
