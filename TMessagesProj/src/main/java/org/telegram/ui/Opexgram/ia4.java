package org.telegram.ui.Opexgram;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLObject;
import org.telegram.tlgen.*;

public abstract class ia4 {
    public static final aa4 a = new aa4((byte) 5);

    public static int a(TLObject tLObject) {
        if (tLObject instanceof TLGen_User) {
            return c((TLGen_User) tLObject);
        }
        if (tLObject instanceof TLGen_Chat) {
            return b((TLGen_Chat) tLObject);
        }
        if (!(tLObject instanceof TLGen_ChatInvite)) {
            return 0;
        }
        TLGen_ChatInvite chatInvite = (TLGen_ChatInvite) tLObject;
        TLGen_Chat chat = chatInvite.chat;
        return chat != null ? b(chat) : (!chatInvite.channel || chatInvite.megagroup) ? 2 : 3;
    }

    public static int b(TLGen_Chat chat) {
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

    public static int c(TLGen_User user) {
        return (user == null || !user.bot) ? 0 : 1;
    }

    public static int d(int i, long j) {
        return j >= 0 ? c(MessagesController.getInstance(i).getUser(Long.valueOf(j))) : b(MessagesController.getInstance(i).getChat(Long.valueOf(-j)));
    }
}
