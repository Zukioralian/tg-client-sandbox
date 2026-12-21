package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessageObject;

public final class n94 {
    public final int a;
    public final long b;
    public final int c;
    public final MessageObject d;
    public final boolean e;
    public final long f = System.currentTimeMillis();
    public String g;

    public n94(int i, MessageObject messageObject, boolean z) {
        this.a = i;
        this.d = messageObject;
        this.e = z;
        this.b = messageObject.getDialogId();
        this.c = messageObject.getId();
    }
}
