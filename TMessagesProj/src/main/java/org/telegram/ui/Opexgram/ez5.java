package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.ui.Stars.StarGiftSheet;

/* loaded from: classes4.dex */
public final /* synthetic */ class ez5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ StarGiftSheet b;

    public /* synthetic */ ez5(StarGiftSheet starGiftSheet, byte b) {
        this.a = b;
        this.b = starGiftSheet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        StarGiftSheet starGiftSheet = this.b;
        switch (b) {
            case 0:
                starGiftSheet.lambda$set$74();
                break;
            case 1:
                starGiftSheet.lambda$set$75();
                break;
            case 2:
                starGiftSheet.lambda$set$77();
                break;
            case 3:
                starGiftSheet.lambda$showOnchainOfferSheet$16();
                break;
            case 4:
                starGiftSheet.openUpgradePrices();
                break;
            case 5:
                starGiftSheet.lambda$showGiftOfferSheet$17();
                break;
            case 6:
                starGiftSheet.lambda$toggleWear$22();
                break;
            case 7:
                starGiftSheet.lambda$openOnchainUnlist$174();
                break;
            case 8:
                starGiftSheet.lambda$set$94();
                break;
            case 9:
                starGiftSheet.lambda$openOnchainChangePrice$171();
                break;
            case 10:
                starGiftSheet.lambda$doUpgrade$144();
                break;
            case 11:
                starGiftSheet.lambda$openOnchainSell$169();
                break;
            case 12:
                starGiftSheet.toggleShow();
                break;
            case 13:
                starGiftSheet.lambda$doUpgrade$139();
                break;
            case 14:
                starGiftSheet.convert();
                break;
            case 15:
                starGiftSheet.tickUpgradePrice();
                break;
            case 16:
                starGiftSheet.lambda$openCrafting$9();
                break;
            case 17:
                starGiftSheet.lambda$onMenuPressed$11();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                starGiftSheet.openWalletTransfer();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                starGiftSheet.openOnchainSell();
                break;
            case 20:
                starGiftSheet.openOnchainChangePrice();
                break;
            case 21:
                starGiftSheet.openOnchainUnlist();
                break;
            case 22:
                starGiftSheet.openInProfile();
                break;
            case 23:
                starGiftSheet.deleteGift();
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                starGiftSheet.lambda$onMenuPressed$12();
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                starGiftSheet.lambda$onMenuPressed$13();
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                starGiftSheet.lambda$onMenuPressed$15();
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                starGiftSheet.showOnchainOfferSheet();
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                starGiftSheet.showGiftOfferSheet();
                break;
            default:
                starGiftSheet.openSetAsTheme();
                break;
        }
    }
}
