package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.BulletinFactory;

public abstract class q94 {
    public static final ArrayList a = new ArrayList();
    public static final boolean[] b = new boolean[5];
    public static final m94 c = new m94((byte) 1);

    public static boolean a(MessageObject messageObject) {
        SharedPreferences sharedPreferences = p74.a;
        if (!p74.h("voice_transcript_incoming") || !p74.B() || messageObject == null || messageObject.messageOwner == null || messageObject.scheduled || messageObject.isQuickReply() || messageObject.isRepostPreview || messageObject.getId() <= 0 || !messageObject.isSent()) {
            return false;
        }
        if ((!messageObject.isVoice() && !messageObject.isRoundVideo()) || messageObject.isVoiceOnce() || messageObject.isRoundOnce()) {
            return false;
        }
        TLRPC.Message message = messageObject.messageOwner;
        if (message.ttl != 0) {
            return false;
        }
        TLRPC.MessageMedia messageMedia = message.media;
        return ((messageMedia != null && messageMedia.ttl_seconds != 0) || DialogObject.isEncryptedDialog(messageObject.getDialogId()) || messageObject.getDocument() == null) ? false : true;
    }

    public static void b(p94 p94Var, String str) {
        a.remove(p94Var);
        NotificationCenter.getInstance(p94Var.a).postNotificationName(NotificationCenter.voiceTranscriptionUpdate, new Object[]{p94Var.d});
        String string = LocaleController.getString(R.string.OpexgramAiVoiceFailed);
        if (TextUtils.isEmpty(str)) {
            BulletinFactory.global().createSimpleBulletin(R.raw.error, string).show();
        } else {
            BulletinFactory.global().createSimpleBulletin(R.raw.error, string, str).show();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:

        if (r1.length() > 0) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File c(int i, MessageObject messageObject) {
        File file;
        File pathToMessage;
        String str = messageObject.messageOwner.attachPath;
        if (!TextUtils.isEmpty(str)) {
            file = new File(str);
            if (file.exists()) {
            }
        }
        file = null;
        return (file != null || (pathToMessage = FileLoader.getInstance(i).getPathToMessage(messageObject.messageOwner)) == null || !pathToMessage.exists() || pathToMessage.length() <= 0) ? file : pathToMessage;
    }

    public static boolean d(MessageObject messageObject) {
        p94 p94Var;
        if (messageObject != null) {
            ArrayList arrayList = a;
            if (!arrayList.isEmpty()) {
                try {
                    int i = messageObject.currentAccount;
                    long dialogId = messageObject.getDialogId();
                    int id = messageObject.getId();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            p94Var = null;
                            break;
                        }
                        p94Var = (p94) arrayList.get(i2);
                        if (p94Var.a == i && p94Var.b == dialogId && p94Var.c == id) {
                            break;
                        }
                        i2++;
                    }
                    if (p94Var != null) {
                        return true;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return false;
    }

    public static void e() {
        long currentTimeMillis = System.currentTimeMillis() - 300000;
        ArrayList arrayList = null;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = a;
            if (i >= arrayList2.size()) {
                break;
            }
            p94 p94Var = (p94) arrayList2.get(i);
            if (p94Var.f < currentTimeMillis) {
                int i2 = i - 1;
                arrayList2.remove(i);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(p94Var);
                i = i2;
            }
            i++;
        }
        if (arrayList != null) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                try {
                    p94 p94Var2 = (p94) arrayList.get(i3);
                    NotificationCenter.getInstance(p94Var2.a).postNotificationName(NotificationCenter.voiceTranscriptionUpdate, new Object[]{p94Var2.d});
                } catch (Throwable th) {
                    FileLog.e(th, false);
                }
            }
        }
    }

    public static void f(p94 p94Var, File file) {
        if (file == null || !file.exists() || file.length() == 0) {
            b(p94Var, null);
            return;
        }
        try {
            boolean isRoundVideo = p94Var.d.isRoundVideo();
            o74.s(file, o94.d(file, isRoundVideo), isRoundVideo ? "video/mp4" : "audio/ogg", new xx3(p94Var, (byte) 10));
        } catch (Throwable th) {
            FileLog.e(th, false);
            if (a.contains(p94Var)) {
                b(p94Var, null);
            }
        }
    }
}
