package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.Premium.boosts.SelectorBottomSheet;

/* loaded from: classes2.dex */
public final /* synthetic */ class xn5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SelectorBottomSheet b;

    public /* synthetic */ xn5(SelectorBottomSheet selectorBottomSheet, byte b) {
        this.a = b;
        this.b = selectorBottomSheet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        SelectorBottomSheet selectorBottomSheet = this.b;
        switch (b) {
            case 0:
                selectorBottomSheet.opex_lambda$hasChanges$10();
                break;
            case 1:
                selectorBottomSheet.opex_lambda$new$1();
                break;
            case 2:
                selectorBottomSheet.clearSearchAfterSelectChannel();
                break;
            case 3:
                selectorBottomSheet.opex_lambda$new$4();
                break;
            case 4:
                selectorBottomSheet.opex_lambda$new$2();
                break;
            case 5:
                selectorBottomSheet.opex_lambda$prepare$12();
                break;
            case 6:
                selectorBottomSheet.opex_lambda$hasChanges$11();
                break;
            default:
                selectorBottomSheet.opex_lambda$new$0();
                break;
        }
    }
}
