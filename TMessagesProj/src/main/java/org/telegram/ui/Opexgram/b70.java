package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.Utilities;
import org.telegram.ui.CacheControlActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Stars.StarsController;

/* loaded from: classes4.dex */
public final /* synthetic */ class b70 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback2 b;

    public /* synthetic */ b70(Utilities.Callback2 callback2, byte b) {
        this.a = b;
        this.b = callback2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Utilities.Callback2 callback2 = this.b;
        switch (b) {
            case 0:
                CacheControlActivity.lambda$getDeviceTotalSize$3(callback2);
                break;
            case 1:
                ChatActivity.lambda$requestLinkPreview$165(callback2);
                break;
            case 2:
                callback2.run(null, "CANCELLED");
                break;
            case 3:
                callback2.run(null, "EMPTY");
                break;
            case 4:
                StarsController.lambda$buyGiveaway$58(callback2);
                break;
            case 5:
                StarsController.lambda$buy$33(callback2);
                break;
            case 6:
                StarsController.lambda$buyGift$40(callback2);
                break;
            case 7:
                StarsController.lambda$buyGift$41(callback2);
                break;
            case 8:
                StarsController.lambda$buyGiveaway$53(callback2);
                break;
            case 9:
                StarsController.lambda$buyGiveaway$54(callback2);
                break;
            case 10:
                StarsController.lambda$buyGift$45(callback2);
                break;
            case 11:
                StarsController.lambda$buyGift$44(callback2);
                break;
            case 12:
                StarsController.lambda$buyGiveaway$57(callback2);
                break;
            case 13:
                StarsController.lambda$buy$29(callback2);
                break;
            case 14:
                StarsController.lambda$buy$30(callback2);
                break;
            case 15:
                StarsController.lambda$buy$34(callback2);
                break;
            case 16:
                callback2.run(null, "Wallet engine is closed");
                break;
            case 17:
                callback2.run(null, "NO_WALLET_ENGINE");
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                callback2.run(null, "NO_WALLET_ENGINE");
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                callback2.run(null, "Recovery phrase is required");
                break;
            case 20:
                callback2.run(null, "Transaction hash is required");
                break;
            case 21:
                callback2.run(null, "NO_WALLET_ENGINE");
                break;
            case 22:
                callback2.run(null, "NO_WALLET_ENGINE");
                break;
            default:
                callback2.run(null, "NO_WALLET_ENGINE");
                break;
        }
    }
}
