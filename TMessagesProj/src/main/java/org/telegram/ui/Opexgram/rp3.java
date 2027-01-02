package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.PaymentFormActivity;

/* loaded from: classes.dex */
public final /* synthetic */ class rp3 implements RequestDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ rp3(byte b) {
        this.a = b;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                return;
            case 1:
                return;
            case 2:
                return;
            case 3:
                return;
            case 4:
                return;
            case 5:
                return;
            case 6:
                return;
            case 7:
                return;
            case 8:
                return;
            case 9:
                return;
            case 10:
                return;
            case 11:
                MessagesController.C5(tLObject, tL_error);
                return;
            case 12:
                return;
            case 13:
                return;
            case 14:
                return;
            case 15:
                return;
            case 16:
                return;
            case 17:
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                PassportActivity.G(tLObject, tL_error);
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return;
            case 20:
                return;
            case 21:
                PaymentFormActivity.opex_lambda$sendForm$52(tLObject, tL_error);
                return;
            case 22:
                return;
            case 23:
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return;
            default:
                return;
        }
    }
}
