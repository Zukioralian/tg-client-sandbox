package org.telegram.ui.Opexgram;
import org.telegram.ui.Stars.StarsIntroActivity;

public final /* synthetic */ class a36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ StarsIntroActivity b;

    public /* synthetic */ a36(StarsIntroActivity starsIntroActivity, byte b) {
        this.a = b;
        this.b = starsIntroActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        StarsIntroActivity starsIntroActivity = this.b;
        switch (b) {
            case 0:
                starsIntroActivity.lambda$new$0();
                break;
            default:
                starsIntroActivity.lambda$onFragmentCreate$1();
                break;
        }
    }
}
