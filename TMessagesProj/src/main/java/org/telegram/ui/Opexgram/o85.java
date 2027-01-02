package org.telegram.ui.Opexgram;

import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ReactedUsersListView;

/* loaded from: classes2.dex */
public final /* synthetic */ class o85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ReactedUsersListView b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ o85(ReactedUsersListView reactedUsersListView, TLObject tLObject, byte b) {
        this.a = b;
        this.b = reactedUsersListView;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        ReactedUsersListView reactedUsersListView = this.b;
        switch (b) {
            case 0:
                reactedUsersListView.opex_lambda$load$6(tLObject);
                break;
            default:
                reactedUsersListView.opex_lambda$load$5(tLObject);
                break;
        }
    }
}
