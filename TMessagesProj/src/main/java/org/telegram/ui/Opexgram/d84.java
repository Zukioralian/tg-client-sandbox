package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC$TL_messages_getHistory;
import org.telegram.tgnet.TLRPC$TL_messages_getReplies;

public abstract class d84 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(final int i, final int i2, final int i3, int i4, final long j, final yb ybVar, final b84 b84Var, final c84 c84Var, final ArrayList arrayList, final TLRPC.InputPeer inputPeer) {
        TLRPC$TL_messages_getHistory tLRPC$TL_messages_getHistory;
        if (c84Var.c) {
            arrayList.clear();
            return;
        }
        final int min = Math.min(100, Math.max(1, i3 - arrayList.size()));
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
        if (j != 0) {
            TLRPC$TL_messages_getReplies tLRPC$TL_messages_getReplies = new TLRPC$TL_messages_getReplies();
            tLRPC$TL_messages_getReplies.peer = inputPeer;
            tLRPC$TL_messages_getReplies.msg_id = (int) j;
            tLRPC$TL_messages_getReplies.offset_id = i4;
            tLRPC$TL_messages_getReplies.limit = min;
            tLRPC$TL_messages_getHistory = tLRPC$TL_messages_getReplies;
        } else {
            TLRPC$TL_messages_getHistory tLRPC$TL_messages_getHistory2 = new TLRPC$TL_messages_getHistory();
            tLRPC$TL_messages_getHistory2.peer = inputPeer;
            tLRPC$TL_messages_getHistory2.offset_id = i4;
            tLRPC$TL_messages_getHistory2.limit = min;
            tLRPC$TL_messages_getHistory = tLRPC$TL_messages_getHistory2;
        }
        connectionsManager.sendRequest(tLRPC$TL_messages_getHistory, new RequestDelegate() { // from class: z74
            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                final c84 c84Var2 = c84Var;
                final ArrayList arrayList2 = arrayList;
                final b84 b84Var2 = b84Var;
                final int i5 = i;
                final int i6 = i2;
                final int i7 = i3;
                final yb ybVar2 = ybVar;
                final int i8 = min;
                final TLRPC.InputPeer inputPeer2 = inputPeer;
                final long j2 = j;
                AndroidUtilities.runOnUIThread(new Runnable() { // from class: a84
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i9;
                        String a;
                        c84 c84Var3 = c84.this;
                        ArrayList arrayList3 = arrayList2;
                        TLRPC.messages_Messages messages_messages = tLObject;
                        b84 b84Var3 = b84Var2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        int i10 = i5;
                        int i11 = i6;
                        int i12 = i7;
                        yb ybVar3 = ybVar2;
                        int i13 = i8;
                        TLRPC.InputPeer inputPeer3 = inputPeer2;
                        long j3 = j2;
                        if (c84Var3.c) {
                            arrayList3.clear();
                            return;
                        }
                        if (!(messages_messages instanceof TLRPC.messages_Messages)) {
                            if (arrayList3.isEmpty()) {
                                arrayList3 = null;
                            } else {
                                Collections.reverse(arrayList3);
                            }
                            if (tL_error2 == null || (a = tL_error2.text) == null) {
                                a = "history unavailable";
                            }
                            b84Var3.a(a, arrayList3);
                            return;
                        }
                        TLRPC.messages_Messages messages_messages2 = messages_messages;
                        MessagesController messagesController = MessagesController.getInstance(i10);
                        boolean z = false;
                        messagesController.putUsers(messages_messages2.users, false);
                        messagesController.putChats(messages_messages2.chats, false);
                        ArrayList arrayList4 = messages_messages2.messages;
                        int size = arrayList4.size();
                        int i14 = 0;
                        int i15 = 0;
                        while (i14 < size) {
                            Object obj = arrayList4.get(i14);
                            i14++;
                            TLRPC.Message message = (TLRPC.Message) obj;
                            ArrayList arrayList5 = arrayList4;
                            if (i11 <= 0 || message.id >= i11) {
                                i15 = message.id;
                                int i16 = size;
                                MessageObject messageObject = new MessageObject(i10, message, false, false);
                                if (messageObject.contentType == 0 && !messageObject.isDateObject) {
                                    arrayList3.add(messageObject);
                                    String f = d94.f(messageObject);
                                    if (f != null) {
                                        c84Var3.b = f.length() + 1 + c84Var3.b;
                                    }
                                }
                                if (arrayList3.size() < i12 && ((i9 = c84Var3.a) <= 0 || c84Var3.b < i9)) {
                                    z = false;
                                    arrayList4 = arrayList5;
                                    size = i16;
                                }
                            }
                            z = true;
                            break;
                        }
                        if (ybVar3 != null) {
                            ((m84) ybVar3.c).onLoading(arrayList3.size(), ybVar3.b);
                        }
                        if (!z && i15 > 0 && messages_messages2.messages.size() >= i13) {
                            d84.a(i10, i11, i12, i15, j3, ybVar3, b84Var3, c84Var3, arrayList3, inputPeer3);
                        } else {
                            Collections.reverse(arrayList3);
                            b84Var3.a(null, arrayList3);
                        }
                    }
                });
            }
        });
    }
}
