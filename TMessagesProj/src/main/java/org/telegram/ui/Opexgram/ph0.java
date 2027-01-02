package org.telegram.ui.Opexgram;

import org.telegram.messenger.Utilities;
import org.telegram.tlgen.*;

/* loaded from: classes2.dex */
public final /* synthetic */ class ph0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Utilities.Callback b;
    public final /* synthetic */ TLGen_User c;

    public /* synthetic */ ph0(Utilities.Callback callback, TLGen_User user, byte b) {
        this.a = b;
        this.b = callback;
        this.c = user;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLGen_User user = this.c;
        Utilities.Callback callback = this.b;
        switch (b) {
            case 0:
                callback.run(user);
                break;
            case 1:
                callback.run(user);
                break;
            case 2:
                callback.run(user);
                break;
            case 3:
                callback.run(user);
                break;
            default:
                callback.run(user);
                break;
        }
    }
}
