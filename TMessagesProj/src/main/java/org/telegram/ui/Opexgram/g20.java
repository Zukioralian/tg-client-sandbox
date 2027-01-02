package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.EmojiThemes;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Gifts.OnchainGiftOffers;
import org.telegram.ui.TopicsFragment;
import org.telegram.ui.bots.BotVerifySheet;
import org.telegram.utils.wallpaper.WallpaperBitmapHolder;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes3.dex */
public final /* synthetic */ class g20 implements Utilities.Callback {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g20(int i, long j, TLRPC.WallPaper wallPaper, Utilities.Callback callback) {
        this.d = callback;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    public final void run(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                BotVerifySheet.lambda$openVerify$0((TopicsFragment) obj3, (DialogsActivity) obj2, this.c, this.b, (Boolean) obj);
                break;
            case 1:
                EmojiThemes.lambda$loadWallpaperImage$3((Utilities.Callback) obj3, (TLRPC.WallPaper) obj2, this.b, this.c, (WallpaperBitmapHolder) obj);
                break;
            default:
                OnchainGiftOffers.b((String) obj3, this.c, this.b, (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2, (Boolean) obj);
                break;
        }
    }

    public /* synthetic */ g20(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }

    public /* synthetic */ g20(TopicsFragment topicsFragment, DialogsActivity dialogsActivity, long j, int i) {
        this.d = topicsFragment;
        this.e = dialogsActivity;
        this.c = j;
        this.b = i;
    }
}
