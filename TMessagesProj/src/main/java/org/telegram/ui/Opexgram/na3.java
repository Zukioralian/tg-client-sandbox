package org.telegram.ui.Opexgram;

import org.telegram.messenger.MediaDataController;

/* loaded from: classes.dex */
public final /* synthetic */ class na3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MediaDataController b;

    public /* synthetic */ na3(MediaDataController mediaDataController, byte b) {
        this.a = b;
        this.b = mediaDataController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        MediaDataController mediaDataController = this.b;
        switch (b) {
            case 0:
                mediaDataController.lambda$fetchEmojiStatuses$232();
                break;
            case 1:
                mediaDataController.lambda$processLoadedMenuBots$5();
                break;
            case 2:
                mediaDataController.lambda$fetchEmojiStatuses$234();
                break;
            case 3:
                mediaDataController.lambda$processLoadedPremiumPromo$9();
                break;
            case 4:
                mediaDataController.lambda$cleanupStickerSetCache$39();
                break;
            case 5:
                mediaDataController.lambda$cleanup$2();
                break;
            case 6:
                mediaDataController.lambda$loadHints$146();
                break;
            case 7:
                mediaDataController.lambda$addRecentSticker$20();
                break;
            case 8:
                mediaDataController.lambda$processLoadedReactions$15();
                break;
            case 9:
                mediaDataController.lambda$clearRecentEmojiStatuses$231();
                break;
            case 10:
                mediaDataController.lambda$fetchNewEmojiKeywords$212();
                break;
            case 11:
                mediaDataController.lambda$loadDraftsIfNeed$187();
                break;
            case 12:
                mediaDataController.lambda$loadDraftsIfNeed$188();
                break;
            case 13:
                mediaDataController.lambda$clearRecentStickers$17();
                break;
            case 14:
                mediaDataController.lambda$loadHints$145();
                break;
            case 15:
                mediaDataController.lambda$loadReactions$12();
                break;
            case 16:
                mediaDataController.lambda$loadAttachMenuBots$3();
                break;
            case 17:
                mediaDataController.lambda$clearTopPeers$149();
                break;
            default:
                mediaDataController.lambda$loadPremiumPromo$7();
                break;
        }
    }
}
