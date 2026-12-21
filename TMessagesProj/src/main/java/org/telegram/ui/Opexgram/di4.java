package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.SystemClock;
import android.view.KeyEvent;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ActionBar.DrawerLayoutContainer;
import org.telegram.ui.Components.PasscodeView;
import org.telegram.ui.LaunchActivity;

public final class di4 extends PasscodeView {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ di4(KeyEvent.Callback callback, Context context, String str, byte b) {
        super(context, str, (String) null);
        this.a = b;
        this.b = callback;
    }

    public final void checkFingerprint() {
        if (SharedConfig.appLocked || SharedConfig.isWaitingForPasscodeEnter) {
            return;
        }
        super.checkFingerprint();
    }

    public final boolean isAppLock() {
        return false;
    }

    public final void onAnimationUpdate(float f) {
        DrawerLayoutContainer drawerLayoutContainer;
        switch (this.a) {
            case 1:
                LaunchActivity launchActivity = LaunchActivity.instance;
                if (launchActivity != null && (drawerLayoutContainer = launchActivity.drawerLayoutContainer) != null) {
                    drawerLayoutContainer.setScaleX(AndroidUtilities.lerp(1.0f, 1.25f, f));
                    drawerLayoutContainer.setScaleY(AndroidUtilities.lerp(1.0f, 1.25f, f));
                    break;
                }
                break;
            default:
                super.onAnimationUpdate(f);
                break;
        }
    }

    public final void onHidden() {
        DrawerLayoutContainer drawerLayoutContainer;
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                AndroidUtilities.runOnUIThread(new ci4((ei4) callback, (byte) 2));
                break;
            default:
                kk4 kk4Var = (kk4) callback;
                LaunchActivity launchActivity = LaunchActivity.instance;
                if (launchActivity != null && (drawerLayoutContainer = launchActivity.drawerLayoutContainer) != null) {
                    drawerLayoutContainer.setScaleX(AndroidUtilities.lerp(1.0f, 1.25f, 0.0f));
                    drawerLayoutContainer.setScaleY(AndroidUtilities.lerp(1.0f, 1.25f, 0.0f));
                }
                super/*android.app.Dialog*/.dismiss();
                if (!kk4Var.e) {
                    kk4Var.e = true;
                    kk4.f = false;
                    yh4 yh4Var = kk4Var.c;
                    boolean z = kk4Var.d;
                    Runnable runnable = yh4Var.a;
                    if (z) {
                        zh4.b = SystemClock.elapsedRealtime();
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
