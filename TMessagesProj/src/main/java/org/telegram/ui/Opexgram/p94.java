package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessageObject;

public final class p94 {
    public final int a;
    public final long b;
    public final int c;
    public final MessageObject d;
    public final String e;
    public final long f = System.currentTimeMillis();

    public p94(MessageObject messageObject, String str) {
        this.a = messageObject.currentAccount;
        this.b = messageObject.getDialogId();
        this.c = messageObject.getId();
        this.d = messageObject;
        this.e = str;
    }
}
