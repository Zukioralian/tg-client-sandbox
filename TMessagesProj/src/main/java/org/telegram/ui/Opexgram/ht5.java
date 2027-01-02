package org.telegram.ui.Opexgram;

import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.SharedMediaLayout;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes2.dex */
public final /* synthetic */ class ht5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SharedMediaLayout b;

    public /* synthetic */ ht5(SharedMediaLayout sharedMediaLayout, byte b) {
        this.a = b;
        this.b = sharedMediaLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        SharedMediaLayout sharedMediaLayout = this.b;
        switch (b) {
            case 0:
                sharedMediaLayout.lambda$new$1();
                break;
            case 1:
                sharedMediaLayout.lambda$new$30();
                break;
            case 2:
                sharedMediaLayout.lambda$new$26();
                break;
            case 3:
                sharedMediaLayout.lambda$fillOptions$89();
                break;
            case 4:
                sharedMediaLayout.lambda$fillOptions$91();
                break;
            case 5:
                sharedMediaLayout.lambda$fillOptions$80();
                break;
            case 6:
                sharedMediaLayout.lambda$fillOptions$81();
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                sharedMediaLayout.lambda$fillOptions$82();
                break;
            case 8:
                sharedMediaLayout.lambda$fillOptions$83();
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                sharedMediaLayout.lambda$fillOptions$84();
                break;
            case 10:
                sharedMediaLayout.lambda$fillOptions$85();
                break;
            case 11:
                sharedMediaLayout.lambda$fillOptions$87();
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                sharedMediaLayout.lambda$fillGiftsOptions$103();
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                sharedMediaLayout.lambda$fillGiftsOptions$104();
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                sharedMediaLayout.lambda$updateAdapters$48();
                break;
            default:
                sharedMediaLayout.lambda$onActionBarItemClick$45();
                break;
        }
    }
}
