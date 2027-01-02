package org.telegram.ui.Opexgram;
import org.telegram.messenger.FingerprintController;
import org.telegram.messenger.LiteMode;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Dictation.DictationAsr;

public final /* synthetic */ class ti1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ ti1(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.b;
        switch (b) {
            case 0:
                DictationAsr.l(z);
                break;
            case 1:
                FingerprintController.generateNewKey(z);
                break;
            case 2:
                FingerprintController.opex_lambda$generateNewKey$0(z);
                break;
            case 3:
                LiteMode.b(z);
                break;
            case 4:
                lb4.f(z);
                break;
            case 5:
                OpusDred.i(z);
                break;
            default:
                Theme.h(z);
                break;
        }
    }
}
