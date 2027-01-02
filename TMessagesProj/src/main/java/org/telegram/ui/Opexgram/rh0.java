package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Gifts.ResaleGiftsFragment;

/* loaded from: classes4.dex */
public final /* synthetic */ class rh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ItemOptions b;

    public /* synthetic */ rh0(ItemOptions itemOptions, byte b) {
        this.a = b;
        this.b = itemOptions;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ItemOptions itemOptions = this.b;
        switch (b) {
            case 0:
                itemOptions.closeSwipeback();
                break;
            case 1:
                itemOptions.closeSwipeback();
                break;
            case 2:
                itemOptions.opex_lambda$showInMenuOverlay$20();
                break;
            case 3:
                itemOptions.closeSwipeback();
                break;
            case 4:
                ResaleGiftsFragment.opex_lambda$createView$22(itemOptions);
                break;
            case 5:
                ResaleGiftsFragment.opex_lambda$createView$16(itemOptions);
                break;
            case 6:
                ResaleGiftsFragment.opex_lambda$showCollectionsMenu$35(itemOptions);
                break;
            case 7:
                ResaleGiftsFragment.opex_lambda$createView$28(itemOptions);
                break;
            case 8:
                ResaleGiftsFragment.SelectGiftSheet.opex_lambda$new$10(itemOptions);
                break;
            case 9:
                ResaleGiftsFragment.SelectGiftSheet.opex_lambda$new$16(itemOptions);
                break;
            case 10:
                ResaleGiftsFragment.SelectGiftSheet.opex_lambda$new$4(itemOptions);
                break;
            case 11:
                itemOptions.closeSwipeback();
                break;
            default:
                itemOptions.dismiss();
                break;
        }
    }
}
