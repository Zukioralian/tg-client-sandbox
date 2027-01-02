package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.UserObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;

public final class c94 {
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final ArrayList h = new ArrayList();
    public final ArrayList i = new ArrayList();

    public c94(int i, long j, ArrayList arrayList) {
        MessageObject messageObject;
        int i2;
        int i3;
        int i4;
        int i5;
        TLGen_MessageReactions_messageReactions tL_messageReactions;
        int i6;
        this.a = b(i, j);
        HashMap hashMap = new HashMap();
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i14 < size) {
            Object obj = arrayList.get(i14);
            i14++;
            MessageObject messageObject2 = (MessageObject) obj;
            if (messageObject2 != null) {
                int i15 = i8 + 1;
                TLRPC.Message message = messageObject2.messageOwner;
                int i16 = message == null ? i7 : message.date;
                if (i16 > 0) {
                    i12 = (i12 == 0 || i16 < i12) ? i16 : i12;
                    if (i16 > i13) {
                        i13 = i16;
                    }
                }
                if ((message != null && message.mentioned) || ((messageObject = messageObject2.replyMessageObject) != null && messageObject.isOut())) {
                    i9++;
                }
                if (!messageObject2.isPhoto() && !messageObject2.isVideo() && !messageObject2.isVoice() && !messageObject2.isRoundVideo() && !messageObject2.isMusic() && !messageObject2.isSticker() && !messageObject2.isAnimatedSticker() && !messageObject2.isGif()) {
                    messageObject2.isDocument();
                }
                TLRPC.Message message2 = messageObject2.messageOwner;
                int max = message2 == null ? i7 : Math.max(i7, message2.views);
                TLRPC.Message message3 = messageObject2.messageOwner;
                if (message3 == null || (tL_messageReactions = message3.reactions) == null) {
                    i2 = size;
                    i3 = 0;
                } else {
                    ArrayList arrayList2 = ((TLGen_MessageReactions) tL_messageReactions).results;
                    int size2 = arrayList2.size();
                    int i17 = i7;
                    while (i7 < size2) {
                        Object obj2 = arrayList2.get(i7);
                        int i18 = i7 + 1;
                        int i19 = size;
                        TLRPC.ReactionCount reactionCount = (TLRPC.ReactionCount) obj2;
                        if (reactionCount != null) {
                            i6 = i18;
                            i17 = Math.max(0, reactionCount.count) + i17;
                        } else {
                            i6 = i18;
                        }
                        size = i19;
                        i7 = i6;
                    }
                    i2 = size;
                    i3 = i17;
                }
                i10 += max;
                i11 += i3;
                if (this.a) {
                    ArrayList arrayList3 = this.i;
                    TLRPC.Message message4 = messageObject2.messageOwner;
                    String str = message4 == null ? null : message4.message;
                    if (a(str)) {
                        CharSequence charSequence = messageObject2.messageText;
                        str = charSequence == null ? null : charSequence.toString();
                    }
                    if (a(str)) {
                        i4 = i15;
                    } else {
                        i4 = i15;
                        String trim = str.replace('\n', ' ').trim();
                        if (trim.length() > 90) {
                            i5 = 0;
                            trim.substring(0, 90).concat("\u2026");
                            arrayList3.add(new b94(max, i3));
                            i7 = i5;
                        }
                    }
                    i5 = 0;
                    arrayList3.add(new b94(max, i3));
                    i7 = i5;
                } else {
                    i4 = i15;
                    i7 = 0;
                    long senderId = messageObject2.getSenderId();
                    a94 a94Var = (a94) hashMap.get(Long.valueOf(senderId));
                    if (a94Var == null) {
                        MessagesController messagesController = MessagesController.getInstance(i);
                        if (senderId > 0) {
                            TLGen_User user = messagesController.getUser(Long.valueOf(senderId));
                            String firstName = user == null ? null : UserObject.getFirstName(user);
                            if (a(firstName) && user != null) {
                                firstName = UserObject.getUserName(user);
                            }
                            if (a(firstName) && user != null) {
                                firstName = user.username;
                            }
                            a94Var = new a94(user, null, a(firstName) ? "?" : firstName.trim());
                        } else {
                            TLGen_Chat chat = messagesController.getChat(Long.valueOf(-senderId));
                            String str2 = chat == null ? null : chat.title;
                            a94Var = new a94(null, chat, a(str2) ? "?" : str2.trim());
                        }
                        hashMap.put(Long.valueOf(senderId), a94Var);
                        this.h.add(a94Var);
                    }
                    a94Var.d++;
                }
                size = i2;
                i8 = i4;
            }
        }
        this.b = i8;
        this.c = i9;
        this.d = i10;
        this.e = i11;
        this.f = i12;
        this.g = i13;
        Collections.sort(this.h, new oo3((byte) 15));
        Collections.sort(this.i, new oo3((byte) 16));
    }

    public static boolean a(String str) {
        return TextUtils.isEmpty(str) || TextUtils.isEmpty(str.trim());
    }

    public static boolean b(int i, long j) {
        TLGen_Chat chat;
        return j < 0 && (chat = MessagesController.getInstance(i).getChat(Long.valueOf(-j))) != null && ChatObject.isChannel(chat) && !chat.megagroup;
    }
}
