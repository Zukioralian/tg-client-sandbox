package org.telegram.ui.Opexgram;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.SeekBarView;

public final class zl4 implements SeekBarView.SeekBarViewDelegate {
    public final /* synthetic */ gm4 a;

    public zl4(gm4 gm4Var) {
        this.a = gm4Var;
    }

    public final CharSequence getContentDescription() {
        return ((Object) this.a.t) + ", " + ((Object) gm4.j());
    }

    public final int getStepsCount() {
        return Math.max(1, this.a.w);
    }

    public final boolean needVisuallyDivideSteps() {
        return false;
    }

    public final void onSeekBarDrag(boolean z, float f) {
        gm4 gm4Var = this.a;
        int round = Math.round((Utilities.clamp01(f) * gm4Var.w) + 0.0f);
        int i = gm4Var.x;
        if (round != i) {
            for (int i2 = 0; i2 < xl4.a.length; i2++) {
                int n = xl4.n(i2);
                if ((i < n && n <= round) || (round <= n && n < i)) {
                    AndroidUtilities.vibrateCursor(gm4Var.n);
                    break;
                }
            }
            gm4Var.x = round;
            gm4Var.g(round);
        }
        if (z) {
            gm4Var.y = false;
            int max = Math.max(1, Math.round(gm4Var.w * 0.02f));
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i4 = -1;
            for (int i5 = 0; i5 < xl4.a.length; i5++) {
                int n2 = xl4.n(i5);
                int abs = Math.abs(n2 - gm4Var.x);
                if (abs <= max && abs < i3) {
                    i4 = n2;
                    i3 = abs;
                }
            }
            if (i4 >= 0 && i4 != gm4Var.x) {
                gm4Var.e(i4, -1);
                return;
            }
            cm4 cm4Var = gm4Var.v;
            if (cm4Var != null) {
                cm4Var.c.run();
            }
        }
    }

    public final void onSeekBarPressed(boolean z) {
    }
}
