package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ChatObject;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;




public final class lo4 implements NotificationCenter.NotificationCenterDelegate {
    public static final lo4[] c;
    public final int a;
    public final HashMap b = new HashMap();

    static {
        c = new lo4[5];
    }

    public lo4(int i) {
        this.a = i;
        AndroidUtilities.runOnUIThread(new v92(this, i, (byte) 19));
    }

    public static lo4 d(int i) {
        lo4 lo4Var;
        lo4[] lo4VarArr = c;
        lo4 lo4Var2 = lo4VarArr[i];
        if (lo4Var2 != null) {
            return lo4Var2;
        }
        synchronized (lo4.class) {
            lo4Var = lo4VarArr[i];
            if (lo4Var == null) {
                lo4Var = new lo4(i);
                lo4VarArr[i] = lo4Var;
            }
        }
        return lo4Var;
    }

    public final void a(ko4 ko4Var) {
        synchronized (this) {
            io4 io4Var = ko4Var.e;
            if (io4Var != null) {
                AndroidUtilities.cancelRunOnUIThread(io4Var);
                ko4Var.e = null;
            }
            if (ko4Var.c != null) {
                return;
            }
            if (ko4Var.b.isEmpty()) {
                if (ko4Var.d <= ConnectionsManager.getInstance(this.a).getCurrentTime() && this.b.get(Long.valueOf(ko4Var.a)) == ko4Var) {
                    this.b.remove(Long.valueOf(ko4Var.a));
                }
            } else {
                long g = g(ko4Var);
                long j = g > 0 ? 700 + g : 0L;
                io4 io4Var2 = new io4(this, ko4Var, (byte) 1);
                ko4Var.e = io4Var2;
                AndroidUtilities.runOnUIThread(io4Var2, j);
            }
        }
    }

    public final boolean b(TLObject tLObject, List list, boolean z, Runnable runnable) {
        if (!z && list != null && !list.isEmpty() && (((tLObject instanceof TLRPC.TL_messages_sendMessage) || (tLObject instanceof TLRPC.TL_messages_sendMedia) || (tLObject instanceof TLMethod_messages_sendMultiMedia) || (tLObject instanceof TLMethod_messages_sendInlineBotResult) || (tLObject instanceof TLMethod_messages_forwardMessages)) && uf4.P())) {
            long dialogId = ((MessageObject) list.get(0)).getDialogId();
            if (f(dialogId)) {
                synchronized (this) {
                    ko4 ko4Var = (ko4) this.b.get(Long.valueOf(dialogId));
                    if (ko4Var == null) {
                        HashMap hashMap = this.b;
                        Long valueOf = Long.valueOf(dialogId);
                        ko4 ko4Var2 = new ko4(dialogId);
                        hashMap.put(valueOf, ko4Var2);
                        ko4Var = ko4Var2;
                    }
                    jo4 jo4Var = ko4Var.c;
                    if (jo4Var != null && jo4Var.a(list)) {
                        return true;
                    }
                    Iterator it = ko4Var.b.iterator();
                    while (it.hasNext()) {
                        jo4 jo4Var2 = (jo4) it.next();
                        if (jo4Var2.a(list)) {
                            jo4Var2.b = runnable;
                            return false;
                        }
                    }
                    jo4 jo4Var3 = new jo4(list, runnable);
                    if (ko4Var.c == null && ko4Var.b.isEmpty() && g(ko4Var) <= 0) {
                        ko4Var.c = jo4Var3;
                        return true;
                    }
                    ko4Var.b.addLast(jo4Var3);
                    AndroidUtilities.runOnUIThread(new io4(this, ko4Var, (byte) 0));
                    return false;
                }
            }
        }
        return true;
    }

    public final void c(int i, boolean z) {
        ko4 ko4Var;
        boolean z2;
        TLGen_ChatFull chatFull;
        synchronized (this) {
            Iterator it = this.b.values().iterator();
            while (true) {
                ko4Var = null;
                if (!it.hasNext()) {
                    break;
                }
                ko4 ko4Var2 = (ko4) it.next();
                jo4 jo4Var = ko4Var2.c;
                if (jo4Var != null) {
                    int[] iArr = jo4Var.a;
                    int length = iArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            z2 = false;
                            break;
                        } else {
                            if (iArr[i2] == i) {
                                z2 = true;
                                break;
                            }
                            i2++;
                        }
                    }
                    if (z2) {
                        if (z && (chatFull = MessagesController.getInstance(this.a).getChatFull(-ko4Var2.a)) != null && chatFull.slowmode_seconds > 0) {
                            ko4Var2.d = Math.max(ko4Var2.d, ConnectionsManager.getInstance(this.a).getCurrentTime() + chatFull.slowmode_seconds);
                        }
                        ko4Var2.c = null;
                        ko4Var = ko4Var2;
                    }
                }
            }
        }
        if (ko4Var != null) {
            AndroidUtilities.runOnUIThread(new io4(this, ko4Var, (byte) 0));
        }
    }

    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        boolean z;
        if (i == NotificationCenter.messageReceivedByServer) {
            if (objArr.length <= 6 || !Boolean.TRUE.equals(objArr[6])) {
                c(((Integer) objArr[0]).intValue(), true);
                return;
            }
            return;
        }
        if (i == NotificationCenter.messageSendError) {
            c(((Integer) objArr[0]).intValue(), false);
            return;
        }
        if (i == NotificationCenter.sendingMessagesChanged) {
            synchronized (this) {
                arrayList = null;
                for (Object value : this.b.values()) {
                    ko4 ko4Var = (ko4) value;
                    jo4 jo4Var = ko4Var.c;
                    if (jo4Var != null) {
                        SendMessagesHelper sendMessagesHelper = SendMessagesHelper.getInstance(this.a);
                        int[] iArr = jo4Var.a;
                        int length = iArr.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                z = false;
                                break;
                            } else {
                                if (sendMessagesHelper.isSendingMessage(iArr[i3])) {
                                    z = true;
                                    break;
                                }
                                i3++;
                            }
                        }
                        if (!z) {
                            ko4Var.c = null;
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(ko4Var);
                        }
                    }
                }
            }
            if (arrayList != null) {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    AndroidUtilities.runOnUIThread(new io4(this, (ko4) arrayList.get(i4), (byte) 0));
                }
            }
        }
    }

    public final boolean e(List list, TLRPC.TL_error tL_error) {
        jo4 jo4Var;
        String str = tL_error.text;
        if (str == null || !str.startsWith("SLOWMODE_WAIT_") || list == null || list.isEmpty()) {
            return false;
        }
        int max = Math.max(1, Utilities.parseInt(tL_error.text.substring("SLOWMODE_WAIT_".length())).intValue());
        synchronized (this) {
            ko4 ko4Var = (ko4) this.b.get(Long.valueOf(((MessageObject) list.get(0)).getDialogId()));
            if (ko4Var == null || (jo4Var = ko4Var.c) == null || !jo4Var.a(list)) {
                return false;
            }
            ko4Var.b.addFirst(ko4Var.c);
            ko4Var.c = null;
            ko4Var.d = Math.max(ko4Var.d, ConnectionsManager.getInstance(this.a).getCurrentTime() + max);
            AndroidUtilities.runOnUIThread(new io4(this, ko4Var, (byte) 0));
            return true;
        }
    }

    public final boolean f(long j) {
        MessagesController messagesController;
        TLGen_Chat chat;
        if (DialogObject.isChatDialog(j) && (chat = (messagesController = MessagesController.getInstance(this.a)).getChat(Long.valueOf(-j))) != null && chat.slowmode_enabled && !ChatObject.hasAdminRights(chat)) {
            return !ChatObject.isIgnoredChatRestrictionsForBoosters(messagesController.getChatFull(chat.id));
        }
        return false;
    }

    public final long g(ko4 ko4Var) {
        if (!f(ko4Var.a)) {
            return 0L;
        }
        int i = ko4Var.d;
        int i2 = this.a;
        TLGen_ChatFull chatFull = MessagesController.getInstance(i2).getChatFull(-ko4Var.a);
        if (chatFull != null && chatFull.slowmode_seconds > 0) {
            i = Math.max(i, chatFull.slowmode_next_send_date);
        }
        return (i * 1000) - ConnectionsManager.getInstance(i2).getCurrentTimeMillis();
    }
}
