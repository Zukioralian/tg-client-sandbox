package org.telegram.ui.Opexgram;
import android.view.ViewGroup;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.INavigationLayout;

public final /* synthetic */ class ci4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ei4 b;

    public /* synthetic */ ci4(ei4 ei4Var, byte b) {
        this.a = b;
        this.b = ei4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ei4 ei4Var = this.b;
        switch (b) {
            case 0:
                AndroidUtilities.runOnUIThread(new ci4(ei4Var, (byte) 2));
                break;
            case 1:
                BaseFragment baseFragment = ei4Var.a;
                if (!ei4Var.l && ei4Var.isAttachedToWindow()) {
                    INavigationLayout parentLayout = baseFragment.getParentLayout();
                    if (!baseFragment.isInPreviewMode() && (parentLayout == null || !parentLayout.isTransitionAnimationInProgress())) {
                        ei4Var.c.onResume();
                        break;
                    } else {
                        ei4Var.postDelayed(ei4Var.e, 100L);
                        break;
                    }
                }
                break;
            default:
                if (ei4Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ei4Var.getParent()).removeView(ei4Var);
                    break;
                }
                break;
        }
    }
}
