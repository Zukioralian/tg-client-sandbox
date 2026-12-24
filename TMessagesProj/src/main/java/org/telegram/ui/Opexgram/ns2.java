package org.telegram.ui.Opexgram;

import android.content.DialogInterface;
import org.telegram.ui.LaunchActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class ns2 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;

    public /* synthetic */ ns2(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                launchActivity.lambda$checkFreeDiscSpace$173(dialogInterface);
                break;
            case 1:
                launchActivity.lambda$didReceivedNotification$169(dialogInterface);
                break;
            default:
                launchActivity.lambda$didReceivedNotification$171(dialogInterface);
                break;
        }
    }
}
