package org.telegram.ui.Opexgram;

import com.google.android.gms.tasks.OnFailureListener;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.WearAuthSheet;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes3.dex */
public final /* synthetic */ class n37 implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ButtonWithCounterView b;

    public /* synthetic */ n37(ButtonWithCounterView buttonWithCounterView, byte b) {
        this.a = b;
        this.b = buttonWithCounterView;
    }

    public final void onFailure(Exception exc) {
        byte b = this.a;
        ButtonWithCounterView buttonWithCounterView = this.b;
        switch (b) {
            case 0:
                WearAuthSheet.opex_lambda$show$4(buttonWithCounterView, exc);
                break;
            default:
                WearAuthSheet.opex_lambda$showEmojis$7(buttonWithCounterView, exc);
                break;
        }
    }
}
