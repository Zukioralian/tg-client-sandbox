package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.SharedConfig;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;

public final /* synthetic */ class sp4 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ TLObject b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ int d;

    public /* synthetic */ sp4(TLObject tLObject, int i, Runnable runnable) {
        this.b = tLObject;
        this.d = i;
        this.c = runnable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x016c, code lost:

        if (r7 > 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0196, code lost:

        up4.h = new org.telegram.messenger.BetaUpdate(r8, r15, r5.message);
        up4.l = r6;
        up4.r = r3;
        up4.p = org.telegram.messenger.FileLoader.getAttachFileName(r6);
        up4.n = new org.telegram.messenger.MessageObject(r3, r5, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0194, code lost:

        if (r10 > r7) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00a0 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        TLRPC.Document document;
        String str;
        int i;
        int i2;
        int compare;
        int i3;
        TLRPC.MessageMedia messageMedia;
        String documentFileName;
        byte b = this.a;
        TLGen_Chat chat = null;
        int i4 = this.d;
        Runnable runnable = this.c;
        TLObject messages_messages = this.b;
        switch (b) {
            case 0:
                if (messages_messages instanceof TLGen_contacts_ResolvedPeer) {
                    TLGen_contacts_ResolvedPeer tL_contacts_resolvedPeer = (TLGen_contacts_ResolvedPeer) messages_messages;
                    MessagesController.getInstance(i4).putUsers(tL_contacts_resolvedPeer.users, false);
                    MessagesController.getInstance(i4).putChats(tL_contacts_resolvedPeer.chats, false);
                    if (!tL_contacts_resolvedPeer.chats.isEmpty()) {
                        chat = (TLGen_Chat) tL_contacts_resolvedPeer.chats.get(0);
                    }
                }
                if (chat != null) {
                    up4.k(i4, chat, runnable);
                    break;
                } else {
                    up4.s = false;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            default:
                if (!(messages_messages instanceof TLGen_messages_Messages)) {
                    up4.s = false;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                } else {
                    TLGen_messages_Messages messages_messages2 = (TLGen_messages_Messages) messages_messages;
                    MessagesController.getInstance(i4).putUsers(messages_messages2.users, false);
                    MessagesController.getInstance(i4).putChats(messages_messages2.chats, false);
                    ArrayList arrayList = messages_messages2.messages;
                    int i5 = 0;
                    while (true) {
                        if (i5 < arrayList.size()) {
                            message = (TLRPC.Message) arrayList.get(i5);
                            if (message == null || (messageMedia = message.media) == null || (document = messageMedia.document) == null || (!"application/vnd.android.package-archive".equalsIgnoreCase(document.mime_type) && ((documentFileName = FileLoader.getDocumentFileName(document)) == null || !documentFileName.toLowerCase().endsWith(".apk")))) {
                                document = null;
                            }
                            if (document != null) {
                                String documentFileName2 = FileLoader.getDocumentFileName(document);
                                if (!TextUtils.isEmpty(documentFileName2)) {
                                    Pattern pattern = up4.a;
                                    int lastIndexOf = documentFileName2.lastIndexOf(46);
                                    Matcher matcher = pattern.matcher(lastIndexOf > 0 ? documentFileName2.substring(0, lastIndexOf) : documentFileName2);
                                    if (matcher.find()) {
                                        str = matcher.group();
                                        if (str == null) {
                                            int lastIndexOf2 = documentFileName2.lastIndexOf(46);
                                            if (lastIndexOf2 > 0) {
                                                documentFileName2 = documentFileName2.substring(0, lastIndexOf2);
                                            }
                                            Matcher matcher2 = up4.b.matcher(documentFileName2.replace(str, " "));
                                            if (matcher2.find()) {
                                                try {
                                                    i = Integer.parseInt(matcher2.group());
                                                } catch (NumberFormatException unused) {
                                                }
                                            }
                                        }
                                    }
                                }
                                str = null;
                                if (str == null) {
                                }
                            }
                            i5++;
                        } else {
                            message = null;
                            document = null;
                            str = null;
                            break;
                        }
                    }
                    i = 0;
                    if (BuildVars.LOGS_ENABLED) {
                        FileLog.d("opexgram updates: latest " + str + " (" + i + "), local " + BuildVars.BUILD_VERSION_STRING + " (" + SharedConfig.buildVersion() + ")");
                    }
                    if (message != null) {
                        String str2 = BuildVars.BUILD_VERSION_STRING;
                        int[] f = up4.f(str);
                        int[] f2 = up4.f(str2);
                        int i6 = 0;
                        while (true) {
                            i2 = 1;
                            if (i6 < Math.max(f.length, f2.length)) {
                                int i7 = i6 < f.length ? f[i6] : 0;
                                int i8 = i6 < f2.length ? f2[i6] : 0;
                                if (i7 != i8) {
                                    compare = i7 < i8 ? -1 : 1;
                                    break;
                                } else {
                                    i6++;
                                }
                            } else {
                                compare = Integer.compare(up4.j(str), up4.j(str2));
                                break;
                            }
                        }
                        if (compare == 0) {
                            int buildVersion = SharedConfig.buildVersion();
                            if (i > 0 && buildVersion > 0) {
                                int i9 = i;
                                int i10 = 1;
                                while (i9 >= 10) {
                                    i9 /= 10;
                                    i10++;
                                }
                                int i11 = i10 + 1;
                                int i12 = buildVersion;
                                while (i12 >= 10) {
                                    i12 /= 10;
                                    i2++;
                                }
                                if (i11 != i2) {
                                    i3 = i;
                                    break;
                                } else {
                                    i3 = (buildVersion % 10) + (i * 10);
                                    break;
                                }
                            }
                        }
                        up4.s = false;
                        up4.i();
                        if (runnable == null) {
                            runnable.run();
                            break;
                        }
                    }
                    up4.c();
                    up4.h = null;
                    up4.l = null;
                    up4.n = null;
                    up4.p = null;
                    up4.r = -1;
                    up4.s = false;
                    up4.i();
                    if (runnable == null) {
                    }
                }
                break;
        }
    }

    public /* synthetic */ sp4(TLObject tLObject, Runnable runnable, int i) {
        this.b = tLObject;
        this.c = runnable;
        this.d = i;
    }
}
