package org.telegram.ui.Opexgram;

import org.telegram.ui.LoginActivity;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes3.dex */
public final /* synthetic */ class l23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity.LoginActivitySmsView b;

    public /* synthetic */ l23(LoginActivity.LoginActivitySmsView loginActivitySmsView, byte b) {
        this.a = b;
        this.b = loginActivitySmsView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        LoginActivity.LoginActivitySmsView loginActivitySmsView = this.b;
        switch (b) {
            case 0:
                loginActivitySmsView.opex_lambda$onShow$44();
                break;
            case 1:
                loginActivitySmsView.opex_lambda$tryHideProgress$19();
                break;
            case 2:
                loginActivitySmsView.opex_lambda$new$0();
                break;
            case 3:
                loginActivitySmsView.opex_lambda$tryShowProgress$15();
                break;
            case 4:
                loginActivitySmsView.opex_lambda$tryShowProgress$14();
                break;
            case 5:
                loginActivitySmsView.opex_lambda$onNextPressed$23();
                break;
            case 6:
                loginActivitySmsView.opex_lambda$tryHideProgress$18();
                break;
            case 7:
                loginActivitySmsView.opex_lambda$shakeWrongCode$41();
                break;
            case 8:
                loginActivitySmsView.opex_lambda$tryHideProgress$17();
                break;
            case 9:
                loginActivitySmsView.opex_lambda$shakeWrongCode$40();
                break;
            default:
                loginActivitySmsView.opex_lambda$tryHideProgress$16();
                break;
        }
    }
}
