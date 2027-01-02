package org.telegram.ui.Opexgram;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.LoginActivity;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes3.dex */
public final /* synthetic */ class g13 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LoginActivity b;
    public final /* synthetic */ TLGen_auth_SentCode c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ g13(byte b, Bundle bundle, TLGen_auth_SentCode auth_sentcode, LoginActivity loginActivity, boolean z) {
        this.a = b;
        this.b = loginActivity;
        this.c = auth_sentcode;
        this.d = bundle;
        this.e = z;
    }

    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                this.b.opex_lambda$fillNextCodeParams$28(this.c, this.d, this.e, tLObject, tL_error);
                break;
            default:
                this.b.opex_lambda$fillNextCodeParams$24(this.c, this.d, this.e, tLObject, tL_error);
                break;
        }
    }
}
