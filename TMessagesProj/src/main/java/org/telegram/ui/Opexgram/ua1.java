package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.Components.voip.VoIpSwitchLayout;
import org.telegram.ui.VoIPFragment;

public final /* synthetic */ class ua1 implements lx2, VoIpSwitchLayout.VoIpButtonView.OnBtnClickedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ua1(Object obj, Object obj2, int i, Object obj3) {
        this.b = obj;
        this.a = (byte) i;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // lx2
    public final void invoke(Object obj) {
        wc wcVar = (wc) this.b;
        yx4 yx4Var = (yx4) this.c;
        yx4 yx4Var2 = (yx4) this.d;
        xc xcVar = (xc) obj;
        xcVar.getClass();
        xcVar.onPositionDiscontinuity(wcVar, yx4Var, yx4Var2, this.a);
    }

    public final void onClicked(View view) {
        ((VoIPFragment) this.b).opex_lambda$setSpeakerPhoneAction$38(this.a, (VoIpSwitchLayout) this.c, (VoIPService) this.d, view);
    }
}
