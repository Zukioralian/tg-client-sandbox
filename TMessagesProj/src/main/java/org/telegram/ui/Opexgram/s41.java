package org.telegram.ui.Opexgram;

import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Stories.recorder.StoryPrivacyBottomSheet;

/* loaded from: classes4.dex */
public final /* synthetic */ class s41 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ButtonWithCounterView b;

    public /* synthetic */ s41(ButtonWithCounterView buttonWithCounterView, byte b) {
        this.a = b;
        this.b = buttonWithCounterView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ButtonWithCounterView buttonWithCounterView = this.b;
        switch (b) {
            case 0:
                buttonWithCounterView.setLoading(true);
                break;
            default:
                StoryPrivacyBottomSheet.lambda$done$4(buttonWithCounterView);
                break;
        }
    }
}
