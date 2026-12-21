package org.telegram.ui.Opexgram;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class ia4 {
    public static final aa4 a = new aa4((byte) 5);

    public static int a(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            return c((TLRPC.User) tLObject);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return b((TLRPC.Chat) tLObject);
        }
        if (!(tLObject instanceof TLRPC.ChatInvite)) {
            return 0;
        }
        TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) tLObject;
        TLRPC.Chat chat = chatInvite.chat;
        return chat != null ? b(chat) : (!chatInvite.channel || chatInvite.megagroup) ? 2 : 3;
    }

    public static int b(TLRPC.Chat chat) {
        if (chat == null) {
            return 2;
        }
        if (ChatObject.isMonoForum(chat)) {
            return 3;
        }
        if (ChatObject.isForum(chat)) {
            return 4;
        }
        return ChatObject.isChannelAndNotMegaGroup(chat) ? 3 : 2;
    }

    public static int c(TLRPC.User user) {
        return (user == null || !user.bot) ? 0 : 1;
    }

    public static int d(int i, long j) {
        return j >= 0 ? c(MessagesController.getInstance(i).getUser(Long.valueOf(j))) : b(MessagesController.getInstance(i).getChat(Long.valueOf(-j)));
    }
}
