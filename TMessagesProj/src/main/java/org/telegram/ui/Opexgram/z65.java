package org.telegram.ui.Opexgram;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.SendMessageChatArguments;

public final class z65 {
    public final int a;
    public final long b;
    public final MessageObject c;
    public final SendMessageChatArguments d;

    public z65(int i, long j, MessageObject messageObject, SendMessageChatArguments sendMessageChatArguments) {
        this.a = i;
        this.b = j;
        this.c = messageObject;
        this.d = sendMessageChatArguments == null ? SendMessageChatArguments.EMPTY : sendMessageChatArguments;
    }
}
