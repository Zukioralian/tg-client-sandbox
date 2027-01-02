package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesController;

/* loaded from: classes.dex */
public final /* synthetic */ class ir3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n01 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ir3(n01 n01Var, int i, byte b) {
        this.a = b;
        this.b = n01Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                MessagesController.opex_lambda$getNextReactionMentionInternal$1(this.b, this.c);
                break;
            default:
                MessagesController.opex_lambda$getNextReactionMentionInternal$2(this.b, this.c);
                break;
        }
    }
}
