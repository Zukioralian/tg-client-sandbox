package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.SharedConfig;
import org.telegram.tgnet.TLRPC;

public final /* synthetic */ class m94 implements NotificationCenter.NotificationCenterDelegate {
    public final /* synthetic */ byte a;

    public /* synthetic */ m94(byte b) {
        this.a = b;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0067 A[Catch: all -> 0x0089, TryCatch #0 {all -> 0x0089, blocks: (B:32:0x003a, B:35:0x0049, B:37:0x004f, B:39:0x0059, B:43:0x0067, B:45:0x006b, B:47:0x006e, B:49:0x0074, B:50:0x007d, B:52:0x0077, B:53:0x0081, B:55:0x0085, B:60:0x0061), top: B:31:0x003a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        p94 p94Var;
        File c;
        switch (this.a) {
            case 0:
                ArrayList arrayList = o94.a;
                try {
                    if (i == NotificationCenter.didReceiveNewMessages) {
                        o94.e(((Long) objArr[0]).longValue(), (ArrayList) objArr[1], objArr.length > 2 && Boolean.TRUE.equals(objArr[2]), i2);
                        break;
                    } else if (i == NotificationCenter.messageReceivedByServer) {
                        int intValue = ((Integer) objArr[0]).intValue();
                        if (((TLRPC.Message) objArr[2]) != null && !arrayList.isEmpty()) {
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                n94 n94Var = (n94) arrayList.get(i3);
                                if (n94Var.a == i2 && n94Var.c == intValue) {
                                    if (!TextUtils.isEmpty(n94Var.g)) {
                                        o94.b(n94Var);
                                        break;
                                    }
                                }
                            }
                            break;
                        }
                    } else if (i == NotificationCenter.messageSendError) {
                        int intValue2 = ((Integer) objArr[0]).intValue();
                        if (!arrayList.isEmpty()) {
                            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                                n94 n94Var2 = (n94) arrayList.get(i4);
                                if (n94Var2.a == i2 && n94Var2.c == intValue2) {
                                    arrayList.remove(i4);
                                    break;
                                }
                            }
                            break;
                        }
                    }
                } catch (Throwable th) {
                    FileLog.e(th, false);
                    return;
                }
                break;
            case 1:
                ArrayList arrayList2 = q94.a;
                if (!arrayList2.isEmpty() && objArr != null && objArr.length != 0 && (objArr[0] instanceof String)) {
                    try {
                        q94.e();
                        String str = (String) objArr[0];
                        if (!TextUtils.isEmpty(str)) {
                            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                                p94Var = (p94) arrayList2.get(i5);
                                if (p94Var.a == i2 && str.equals(p94Var.e)) {
                                    if (p94Var == null) {
                                        if (i == NotificationCenter.fileLoaded) {
                                            if (objArr.length > 1) {
                                                Object obj = objArr[1];
                                                if (obj instanceof File) {
                                                    c = (File) obj;
                                                    q94.f(p94Var, c);
                                                    break;
                                                }
                                            }
                                            c = q94.c(i2, p94Var.d);
                                            q94.f(p94Var, c);
                                        } else if (i == NotificationCenter.fileLoadFailed) {
                                            q94.b(p94Var, null);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        p94Var = null;
                        if (p94Var == null) {
                        }
                    } catch (Throwable th2) {
                        FileLog.e(th2, false);
                        return;
                    }
                }
                break;
            default:
                if (i == NotificationCenter.proxySettingsChanged && !fl4.h && fl4.c && SharedConfig.isProxyEnabled()) {
                    if (fl4.e) {
                        fl4.f = true;
                    }
                    if (fl4.d) {
                        fl4.e(false);
                        break;
                    }
                }
                break;
        }
    }
}
