package org.telegram.ui.Opexgram;

import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* loaded from: classes3.dex */
public final /* synthetic */ class wr0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ResultCallback b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ wr0(ResultCallback resultCallback, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = resultCallback;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        ResultCallback resultCallback = this.b;
        switch (b) {
            case 0:
                resultCallback.onError(tL_error);
                break;
            default:
                resultCallback.onError(tL_error);
                break;
        }
    }
}
