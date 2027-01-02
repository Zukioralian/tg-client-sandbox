package org.telegram.ui.Opexgram;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.GroupCallActivity;

public final /* synthetic */ class ec2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ec2(LocaleController localeController, boolean z, int i) {
        this.a = (byte) 1;
        this.d = localeController;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        boolean z = this.b;
        int i = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                GroupCallActivity.s1((GroupCallActivity) obj, i, z, tLObject, tL_error);
                break;
            case 1:
                LocaleController.j((LocaleController) obj, z, i, tLObject, tL_error);
                break;
            case 2:
                AndroidUtilities.runOnUIThread(new rk0((x46) obj, this.c, tLObject, this.b, (byte) 11));
                break;
            default:
                ((VoIPService) obj).opex_lambda$startGroupCall$32(i, z, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ ec2(Object obj, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = z;
    }
}
