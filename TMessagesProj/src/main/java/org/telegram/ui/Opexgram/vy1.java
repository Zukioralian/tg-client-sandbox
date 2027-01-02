package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.FloatingDebug.FloatingDebugController;
import org.telegram.ui.LaunchActivity;

/* loaded from: classes2.dex */
public final /* synthetic */ class vy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;

    public /* synthetic */ vy1(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                FloatingDebugController.opex_lambda$setActive$0(launchActivity);
                break;
            case 1:
                launchActivity.opex_lambda$didReceivedNotification$170();
                break;
            case 2:
                launchActivity.opex_lambda$openEmailSettings$28();
                break;
            case 3:
                launchActivity.opex_lambda$checkFreeDiscSpace$174();
                break;
            case 4:
                launchActivity.opex_lambda$handleIntent$18();
                break;
            case 5:
                launchActivity.opex_lambda$onActivityResult$150();
                break;
            case 6:
                launchActivity.opex_lambda$onConfigurationChanged$153();
                break;
            case 7:
                launchActivity.opex_lambda$didReceivedNotification$162();
                break;
            case 8:
                launchActivity.opex_lambda$updateCurrentConnectionState$183();
                break;
            case 9:
                launchActivity.opex_lambda$onPowerSaver$149();
                break;
            case 10:
                launchActivity.opex_lambda$onCreate$1();
                break;
            case 11:
                launchActivity.opex_lambda$didReceivedNotification$168();
                break;
            default:
                launchActivity.opex_lambda$didReceivedNotification$165();
                break;
        }
    }
}
