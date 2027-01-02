package org.telegram.ui.Opexgram;

import java.util.ArrayList;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* loaded from: classes.dex */
public final /* synthetic */ class lc3 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaDataController b;
    public final /* synthetic */ TLRPC.StickerSet c;

    public /* synthetic */ lc3(MediaDataController mediaDataController, TLRPC.StickerSet stickerSet, byte b) {
        this.a = b;
        this.b = mediaDataController;
        this.c = stickerSet;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        TLRPC.StickerSet stickerSet = this.c;
        MediaDataController mediaDataController = this.b;
        ArrayList arrayList = (ArrayList) obj;
        switch (b) {
            case 0:
                mediaDataController.opex_lambda$toggleStickerSetInternal$112(stickerSet, arrayList);
                break;
            default:
                mediaDataController.opex_lambda$toggleStickerSetInternal$115(stickerSet, arrayList);
                break;
        }
    }
}
