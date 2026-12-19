package org.telegram.ui.Opexgram;
import org.telegram.ui.UserInfoActivity;

public final /* synthetic */ class ps6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ UserInfoActivity b;

    public /* synthetic */ ps6(UserInfoActivity userInfoActivity, byte b) {
        this.a = b;
        this.b = userInfoActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        UserInfoActivity userInfoActivity = this.b;
        switch (b) {
            case 0:
                userInfoActivity.lambda$createView$0();
                break;
            case 1:
                userInfoActivity.openBioSettings();
                break;
            case 2:
                userInfoActivity.lambda$onResume$5();
                break;
            default:
                userInfoActivity.lambda$fillItems$2();
                break;
        }
    }
}
