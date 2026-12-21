package org.telegram.ui.Opexgram;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.AnimatedTextView;
import org.telegram.ui.Components.SeekBarView;

public final class ao4 implements SeekBarView.SeekBarViewDelegate {
    public final /* synthetic */ do4 a;

    public ao4(do4 do4Var) {
        this.a = do4Var;
    }

    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        do4 do4Var = this.a;
        sb.append((Object) do4Var.b.getText());
        sb.append(", ");
        sb.append((Object) do4Var.c.getText());
        return sb.toString();
    }

    public final int getStepsCount() {
        do4 do4Var = this.a;
        return Math.max(1, (do4Var.f - do4Var.e) / do4Var.h);
    }

    public final boolean needVisuallyDivideSteps() {
        return false;
    }

    public final void onSeekBarDrag(boolean z, float f) {
        do4 do4Var = this.a;
        int i = do4Var.e;
        int round = Math.round(Utilities.clamp01(f) * Math.max(1, (do4Var.f - i) / do4Var.h));
        int i2 = do4Var.h;
        int i3 = (round * i2) + i;
        if (i3 != do4Var.l) {
            do4Var.l = i3;
            if (i2 == 1) {
                AndroidUtilities.vibrateCursor(do4Var.d);
            }
            AnimatedTextView animatedTextView = do4Var.c;
            animatedTextView.cancelAnimation();
            Utilities.CallbackReturn callbackReturn = do4Var.p;
            int i4 = do4Var.l;
            animatedTextView.setText(callbackReturn == null ? String.valueOf(i4) : (CharSequence) callbackReturn.run(Integer.valueOf(i4)), true);
            Utilities.Callback callback = do4Var.r;
            if (callback != null) {
                callback.run(Integer.valueOf(do4Var.l));
            }
        }
        if (z) {
            do4Var.v = false;
            Runnable runnable = do4Var.s;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void onSeekBarPressed(boolean z) {
    }
}
