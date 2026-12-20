package org.telegram.ui.Opexgram;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.messenger.MessageObject;
import org.telegram.tgnet.TLRPC;

public final class d75 {
    public final ArrayList a = new ArrayList();
    public final LongSparseArray b = new LongSparseArray();

    public final MessageObject.GroupedMessages a(MessageObject messageObject) {
        long groupId = messageObject.getGroupId();
        if (groupId == 0) {
            return null;
        }
        return (MessageObject.GroupedMessages) this.b.get(groupId);
    }

    public final boolean b(int i, int i2) {
        if (i < 0 || i2 < 0) {
            return false;
        }
        ArrayList arrayList = this.a;
        if (i >= arrayList.size() || i2 >= arrayList.size()) {
            return false;
        }
        MessageObject messageObject = (MessageObject) arrayList.get(i);
        MessageObject messageObject2 = (MessageObject) arrayList.get(i2);
        return messageObject.contentType == 0 && messageObject2.contentType == 0 && !(messageObject.messageOwner.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && messageObject.isOutOwner() == messageObject2.isOutOwner() && Math.abs(messageObject.messageOwner.date - messageObject2.messageOwner.date) <= 300 && messageObject.getFromChatId() == messageObject2.getFromChatId();
    }
}
