package org.telegram.ui.Opexgram;

import org.telegram.ui.PassportActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class qs4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ PassportActivity b;

    public /* synthetic */ qs4(PassportActivity passportActivity, byte b) {
        this.a = b;
        this.b = passportActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        PassportActivity passportActivity = this.b;
        switch (b) {
            case 0:
                passportActivity.opex_lambda$onResume$2();
                break;
            case 1:
                passportActivity.opex_lambda$onTransitionAnimationEnd$67();
                break;
            case 2:
                passportActivity.opex_lambda$checkNativeFields$58();
                break;
            case 3:
                passportActivity.opex_lambda$createPhoneInterface$27();
                break;
            case 4:
                passportActivity.needHideProgress();
                break;
            case 5:
                passportActivity.opex_lambda$createManageInterface$18();
                break;
            default:
                passportActivity.finishFragment();
                break;
        }
    }
}
