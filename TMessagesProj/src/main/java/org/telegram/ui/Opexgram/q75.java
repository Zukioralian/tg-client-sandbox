package org.telegram.ui.Opexgram;
import androidx.recyclerview.widget.RecyclerView;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.UserObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Cells.ChatActionCell;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.RecyclerListView;

public final class q75 extends RecyclerListView.SelectionAdapter {
    public final /* synthetic */ r75 a;

    public q75(r75 r75Var) {
        this.a = r75Var;
    }

    public final int getItemCount() {
        return this.a.d();
    }

    public final int getItemViewType(int i) {
        MessageObject f = this.a.f(i);
        return (f == null || f.contentType != 1) ? 0 : 1;
    }

    public final boolean isEnabled(RecyclerView.ViewHolder qVar) {
        return false;
    }

    public final void onBindViewHolder(RecyclerView.ViewHolder qVar, int i) {
        boolean b;
        boolean z;
        r75 r75Var = this.a;
        int e = r75Var.e(i);
        if (e >= 0) {
            android.view.View chatMessageCell = qVar.itemView;
            if (!(chatMessageCell instanceof ChatMessageCell)) {
                if (chatMessageCell instanceof ChatActionCell) {
                    ((ChatActionCell) chatMessageCell).setMessageObject((MessageObject) r75Var.t.a.get(e));
                    return;
                }
                return;
            }
            ChatMessageCell chatMessageCell2 = (ChatMessageCell) chatMessageCell;
            TLRPC.User user = r75Var.e;
            MessageObject messageObject = (MessageObject) r75Var.t.a.get(e);
            MessageObject.GroupedMessages a = r75Var.t.a(messageObject);
            ChatActivity chatActivity = r75Var.a;
            int chatMode = chatActivity.getChatMode();
            TLRPC.Chat chat = r75Var.d;
            chatMessageCell2.isChat = chat != null || UserObject.isUserSelf(user) || UserObject.isReplyUser(user);
            chatMessageCell2.isMegagroup = ChatObject.isChannel(chat) && chat.megagroup;
            chatMessageCell2.isForum = ChatObject.isForum(chat);
            chatMessageCell2.isMonoForum = ChatObject.isMonoForum(chat);
            chatMessageCell2.isBot = user != null && user.bot;
            chatMessageCell2.isBotForum = UserObject.isBotForum(user);
            chatMessageCell2.isSavedChat = chatMode == 3;
            chatMessageCell2.isRepliesChat = UserObject.isReplyUser(user);
            chatMessageCell2.isThreadChat = chatActivity.isThreadChat() && !chatMessageCell2.isMonoForum;
            chatMessageCell2.hasDiscussion = false;
            chatMessageCell2.isPinned = false;
            chatMessageCell2.opexgramHideStatus = (r75Var.w & 32) != 0;
            if (a != null) {
                MessageObject.GroupedMessagePosition position = a.getPosition(messageObject);
                int indexOf = r75Var.t.a.indexOf(a.messages.get(0));
                ArrayList arrayList = r75Var.t.a;
                ArrayList arrayList2 = a.messages;
                int indexOf2 = arrayList.indexOf(arrayList2.get(arrayList2.size() - 1));
                boolean z2 = position == null || (position.flags & 4) == 0 || r75Var.t.b(indexOf + (-1), indexOf);
                b = position == null || (position.flags & 8) == 0 || r75Var.t.b(indexOf2, indexOf2 + 1);
                z = z2;
            } else {
                boolean b2 = r75Var.t.b(e - 1, e);
                b = r75Var.t.b(e, e + 1);
                z = b2;
            }
            chatMessageCell2.setMessageObject(messageObject, a, b, z, false);
        }
    }

    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        r75 r75Var = this.a;
        if (i == 1) {
            return new RecyclerListView.Holder(new o75(r75Var.getContext(), false, r75Var.b));
        }
        ChatMessageCell p75Var = new p75(r75Var.getContext(), r75Var.c, false, r75Var.a.sharedResources, r75Var.b);
        p75Var.shouldCheckVisibleOnScreen = false;
        p75Var.setDelegate(r75Var.h);
        return new RecyclerListView.Holder(p75Var);
    }
}
