package org.telegram.ui.Opexgram;

import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.LaunchActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class dt2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ dt2(int i, TLObject tLObject) {
        this.a = (byte) 2;
        this.c = i;
        this.b = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                LaunchActivity.lambda$runLinkRequest$72(this.b, this.c);
                break;
            case 1:
                LaunchActivity.lambda$runLinkRequest$69(this.b, this.c);
                break;
            default:
                Theme.lambda$loadRemoteThemes$8(this.c, this.b);
                break;
        }
    }

    public /* synthetic */ dt2(byte b, int i, TLObject tLObject) {
        this.a = b;
        this.b = tLObject;
        this.c = i;
    }
}
