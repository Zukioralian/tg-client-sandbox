package org.telegram.ui.Opexgram;

import org.telegram.ui.Gifts.ProfileGiftsContainer;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes4.dex */
public final /* synthetic */ class w25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ProfileGiftsContainer b;

    public /* synthetic */ w25(ProfileGiftsContainer profileGiftsContainer, byte b) {
        this.a = b;
        this.b = profileGiftsContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ProfileGiftsContainer profileGiftsContainer = this.b;
        switch (b) {
            case 0:
                profileGiftsContainer.opex_lambda$new$12();
                break;
            case 1:
                profileGiftsContainer.opex_lambda$new$5();
                break;
            case 2:
                profileGiftsContainer.addGifts();
                break;
            default:
                profileGiftsContainer.updateTabsY();
                break;
        }
    }
}
