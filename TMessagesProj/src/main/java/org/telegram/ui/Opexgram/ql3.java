package org.telegram.ui.Opexgram;

import org.telegram.ui.Delegates.MemberRequestsDelegate;

/* loaded from: classes4.dex */
public final /* synthetic */ class ql3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MemberRequestsDelegate b;

    public /* synthetic */ ql3(MemberRequestsDelegate memberRequestsDelegate, byte b) {
        this.a = b;
        this.b = memberRequestsDelegate;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        MemberRequestsDelegate memberRequestsDelegate = this.b;
        switch (b) {
            case 0:
                memberRequestsDelegate.opex_lambda$new$8();
                break;
            case 1:
                memberRequestsDelegate.opex_lambda$loadMembers$2();
                break;
            default:
                memberRequestsDelegate.opex_lambda$new$8();
                break;
        }
    }
}
