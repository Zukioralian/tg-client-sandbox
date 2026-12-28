package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesStorage;

/* loaded from: classes2.dex */
public final /* synthetic */ class ga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MessagesStorage.BooleanCallback b;

    public /* synthetic */ ga(MessagesStorage.BooleanCallback booleanCallback, byte b) {
        this.a = b;
        this.b = booleanCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != null) {
            this.b.run(this.a != 0 && this.a != 1);
        }
    }
}
