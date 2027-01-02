package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.Premium.boosts.BoostViaGiftsBottomSheet;
import org.telegram.ui.Components.SlideChooseView;

/* loaded from: classes2.dex */
public final /* synthetic */ class zz implements AlertsCreator.ScheduleDatePickerDelegate, SlideChooseView.Callback {
    public final /* synthetic */ BoostViaGiftsBottomSheet a;

    public /* synthetic */ zz(BoostViaGiftsBottomSheet boostViaGiftsBottomSheet) {
        this.a = boostViaGiftsBottomSheet;
    }

    @Override // org.telegram.ui.Components.AlertsCreator.ScheduleDatePickerDelegate
    public final void didSelectDate(boolean z, int i, int i2) {
        this.a.opex_lambda$new$1(z, i, i2);
    }

    @Override // org.telegram.ui.Components.SlideChooseView.Callback
    public final void onOptionSelected(int i) {
        this.a.opex_lambda$new$3(i);
    }

    @Override // org.telegram.ui.Components.SlideChooseView.Callback
    public final void onTouchEnd() {
    }
}
