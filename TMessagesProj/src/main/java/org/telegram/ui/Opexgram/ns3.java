package org.telegram.ui.Opexgram;

import org.telegram.messenger.MessagesStorage;

/* loaded from: classes.dex */
public final /* synthetic */ class ns3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ MessagesStorage b;
    public final /* synthetic */ m33 c;

    public /* synthetic */ ns3(MessagesStorage messagesStorage, m33 m33Var, byte b) {
        this.a = b;
        this.b = messagesStorage;
        this.c = m33Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m33 m33Var = this.c;
        MessagesStorage messagesStorage = this.b;
        switch (b) {
            case 0:
                messagesStorage.opex_lambda$putWebPages$209(m33Var);
                break;
            case 1:
                messagesStorage.opex_lambda$deleteEphemeralMessages$226(m33Var);
                break;
            case 2:
                messagesStorage.opex_lambda$markMessagesAsDeletedInternal$246(m33Var);
                break;
            default:
                messagesStorage.opex_lambda$getDialogs$260(m33Var);
                break;
        }
    }
}
