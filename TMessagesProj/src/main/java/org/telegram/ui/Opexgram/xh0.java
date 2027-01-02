package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.ui.QrShare.QrShareView;

/* loaded from: classes3.dex */
public final /* synthetic */ class xh0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback b;
    public final /* synthetic */ String c;

    public /* synthetic */ xh0(String str, Utilities.Callback callback) {
        this.a = (byte) 6;
        this.c = str;
        this.b = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.run(this.c);
                break;
            case 1:
                this.b.run(this.c);
                break;
            case 2:
                this.b.run(this.c);
                break;
            case 3:
                this.b.run(this.c);
                break;
            case 4:
                this.b.run(this.c);
                break;
            case 5:
                this.b.run(this.c);
                break;
            case 6:
                QrShareView.opex_lambda$buildCode$3(this.c, this.b);
                break;
            default:
                this.b.run(this.c);
                break;
        }
    }

    public /* synthetic */ xh0(Utilities.Callback callback, String str, byte b) {
        this.a = b;
        this.b = callback;
        this.c = str;
    }
}
