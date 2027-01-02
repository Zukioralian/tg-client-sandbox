package org.telegram.ui.Opexgram;

import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.Premium.boosts.UserSelectorBottomSheet;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes2.dex */
public final /* synthetic */ class ss6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ UserSelectorBottomSheet b;

    public /* synthetic */ ss6(UserSelectorBottomSheet userSelectorBottomSheet, byte b) {
        this.a = b;
        this.b = userSelectorBottomSheet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        UserSelectorBottomSheet userSelectorBottomSheet = this.b;
        switch (b) {
            case 0:
                userSelectorBottomSheet.lambda$didReceivedNotification$24();
                break;
            case 1:
                userSelectorBottomSheet.lambda$new$6();
                break;
            case 2:
                userSelectorBottomSheet.lambda$new$7();
                break;
            case 3:
                userSelectorBottomSheet.lambda$checkEditTextHint$2();
                break;
            case 4:
                userSelectorBottomSheet.lambda$checkEditTextHint$3();
                break;
            case 5:
                userSelectorBottomSheet.lambda$updateItems$18();
                break;
            case 6:
                userSelectorBottomSheet.lambda$didReceivedNotification$25();
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                userSelectorBottomSheet.lambda$new$9();
                break;
            case 8:
                userSelectorBottomSheet.lambda$new$10();
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                userSelectorBottomSheet.lambda$openBirthdaySetup$30();
                break;
            case 10:
                userSelectorBottomSheet.lambda$preselectUsers$23();
                break;
            case 11:
                userSelectorBottomSheet.lambda$didReceivedNotification$26();
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                userSelectorBottomSheet.dismiss();
                break;
            default:
                userSelectorBottomSheet.lambda$new$12();
                break;
        }
    }
}
