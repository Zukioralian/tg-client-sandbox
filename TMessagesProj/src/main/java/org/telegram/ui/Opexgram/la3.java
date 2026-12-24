package org.telegram.ui.Opexgram;

import org.telegram.messenger.MediaDataController;
import org.telegram.tgnet.TLRPC;

/* loaded from: classes.dex */
public final /* synthetic */ class la3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaDataController b;
    public final /* synthetic */ TLRPC.TL_messages_stickerSet c;

    public /* synthetic */ la3(MediaDataController mediaDataController, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = mediaDataController;
        this.c = tL_messages_stickerSet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.c;
        MediaDataController mediaDataController = this.b;
        switch (b) {
            case 0:
                mediaDataController.lambda$loadGroupStickerSet$45(tL_messages_stickerSet);
                break;
            case 1:
                mediaDataController.lambda$loadGroupStickerSet$43(tL_messages_stickerSet);
                break;
            case 2:
                mediaDataController.lambda$replaceStickerSet$28(tL_messages_stickerSet);
                break;
            case 3:
                mediaDataController.lambda$putSetToCache$47(tL_messages_stickerSet);
                break;
            default:
                mediaDataController.lambda$saveStickerSetIntoCache$40(tL_messages_stickerSet);
                break;
        }
    }
}
