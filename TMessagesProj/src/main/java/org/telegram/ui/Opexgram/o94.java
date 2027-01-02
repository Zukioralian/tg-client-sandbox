package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

public abstract class o94 {
    public static final ArrayList a;
    public static boolean b;
    public static final m94 c;

    static {
        a = new ArrayList();
        c = new m94((byte) 0);
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String trim = str.trim();
        while (trim.startsWith("\"") && trim.endsWith("\"") && trim.length() > 2) {
            trim = trim.substring(1, trim.length() - 1).trim();
        }
        if (trim.startsWith("\u00ab") && trim.endsWith("\u00bb") && trim.length() > 2) {
            trim = trim.substring(1, trim.length() - 1).trim();
        }
        String lowerCase = trim.toLowerCase(Locale.ROOT);
        if (lowerCase.startsWith("transcription:") || lowerCase.startsWith("transcript:")) {
            trim = trim.substring(trim.indexOf(58) + 1).trim();
        }
        if (trim.length() < 2 || trim.equals("...") || trim.equals("\u2026")) {
            return null;
        }
        return trim;
    }

    public static void b(n94 n94Var) {
        f();
        MessageObject messageObject = n94Var.d;
        int i = n94Var.a;
        TLRPC.Message message = messageObject.messageOwner;
        ArrayList arrayList = a;
        if (message == null || message.send_state == 2) {
            arrayList.remove(n94Var);
            return;
        }
        if (messageObject.getId() <= 0) {
            return;
        }
        arrayList.remove(n94Var);
        try {
            if (n94Var.e) {
                String h = h(i, n94Var.g);
                SendMessagesHelper.getInstance(i).sendMessage(SendMessagesHelper.SendMessageParams.of(h, n94Var.b, messageObject, null, null, false, g(h), null, null, true, 0, 0, null, false));
            } else {
                String h2 = h(i, n94Var.g);
                messageObject.editingMessage = h2;
                messageObject.editingMessageEntities = g(h2);
                SendMessagesHelper.getInstance(i).editMessage(messageObject, null, null, null, null, null, null, false, false, null);
            }
        } catch (Throwable th) {
            FileLog.e(th, false);
        }
    }

    public static File c(MessageObject messageObject) {
        String str = messageObject.messageOwner.attachPath;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || file.length() <= 0) {
            return null;
        }
        return file;
    }

    public static String d(File file, boolean z) {
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(46);
        if (lastIndexOf <= 0 || lastIndexOf >= name.length() - 1) {
            return li7.a(z ? -30049611945512L : -30092561618472L);
        }
        return name;
    }

    public static void e(long j, ArrayList arrayList, boolean z, int i) {
        File c2;
        int i2 = 0;
        if (z || arrayList == null || arrayList.isEmpty() || !p74.L() || !p74.B() || DialogObject.isEncryptedDialog(j)) {
            return;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            MessageObject messageObject = (MessageObject) arrayList.get(i3);
            if (messageObject != null && messageObject.messageOwner != null && !messageObject.scheduled && messageObject.isOut() && messageObject.getId() < 0 && !messageObject.isForwarded() && messageObject.messageOwner.send_state == 1) {
                boolean isRoundVideo = messageObject.isRoundVideo();
                if ((messageObject.isVoice() || isRoundVideo) && ((!isRoundVideo || p74.h("voice_transcript_round")) && !messageObject.isVoiceOnce() && !messageObject.isRoundOnce())) {
                    TLRPC.Message message = messageObject.messageOwner;
                    if (message.ttl == 0 && TextUtils.isEmpty(message.message) && c(messageObject) != null && (c2 = c(messageObject)) != null) {
                        f();
                        ArrayList arrayList2 = a;
                        if (arrayList2.size() < 12) {
                            while (true) {
                                if (i2 < arrayList2.size()) {
                                    n94 n94Var = (n94) arrayList2.get(i2);
                                    i2 = (n94Var.a == i && n94Var.c == messageObject.getId() && n94Var.b == messageObject.getDialogId()) ? 0 : i2 + 1;
                                } else {
                                    boolean isRoundVideo2 = messageObject.isRoundVideo();
                                    n94 n94Var2 = new n94(i, messageObject, isRoundVideo2);
                                    arrayList2.add(n94Var2);
                                    try {
                                        o74.s(c2, d(c2, isRoundVideo2), isRoundVideo2 ? "video/mp4" : "audio/ogg", new xx3(n94Var2, (byte) 9));
                                    } catch (Throwable th) {
                                        arrayList2.remove(n94Var2);
                                        FileLog.e(th, false);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void f() {
        long currentTimeMillis = System.currentTimeMillis() - 600000;
        int i = 0;
        while (true) {
            ArrayList arrayList = a;
            if (i >= arrayList.size()) {
                return;
            }
            if (((n94) arrayList.get(i)).f < currentTimeMillis) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public static ArrayList g(String str) {
        ArrayList arrayList = new ArrayList();
        TLRPC.TL_messageEntityBlockquote tL_messageEntityBlockquote = new TLRPC.TL_messageEntityBlockquote();
        ((TLRPC.MessageEntity) tL_messageEntityBlockquote).offset = 0;
        ((TLRPC.MessageEntity) tL_messageEntityBlockquote).length = str.length();
        SharedPreferences sharedPreferences = p74.a;
        ((TLRPC.MessageEntity) tL_messageEntityBlockquote).collapsed = p74.h("voice_transcript_quote") || str.length() > 240;
        arrayList.add(tL_messageEntityBlockquote);
        return arrayList;
    }

    public static String h(int i, String str) {
        int i2;
        int i3 = ConnectionsManager.RequestFlagDoNotWaitFloodWait;
        try {
            MessagesController messagesController = MessagesController.getInstance(i);
            i2 = UserConfig.getInstance(i).isPremium() ? messagesController.config.captionLengthLimitPremium.get() : messagesController.config.captionLengthLimitDefault.get();
        } catch (Throwable unused) {
            i2 = 1024;
        }
        if (i2 > 0) {
            i3 = i2;
        }
        int max = Math.max(64, i3) - 1;
        if (str.length() <= max) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str.substring(0, max).trim());
        return x93.l(sb, -30135511291432L);
    }
}
