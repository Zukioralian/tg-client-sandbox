package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.BetaUpdate;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC$TL_messages_getHistory;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.BackupImageView;

public final class up4 implements NotificationCenter.NotificationCenterDelegate {
    public static final Pattern a;
    public static final Pattern b;
    public static final Pattern c;
    public static final Pattern d;
    public static final up4 e;
    public static final ArrayList f;
    public static BetaUpdate h;
    public static TLRPC.Document l;
    public static MessageObject n;
    public static String p;
    public static int r;
    public static boolean s;
    public static boolean t;
    public static float v;
    public static long w;

    static {
        a = Pattern.compile("\\d+(?:\\.\\d+)+(?:[-_.]?(?:alpha|beta|rc|b)\\.?\\d*)?", 2);
        b = Pattern.compile("(?<![0-9])\\d{3,9}(?![0-9])");
        c = Pattern.compile("\\d+(?:\\.\\d+)*");
        d = Pattern.compile("(alpha|beta|rc|b)\\.?(\\d*)", 2);
        e = new up4();
        f = new ArrayList();
        r = -1;
    }

    public static void a(ng1 ng1Var) {
        ArrayList arrayList = f;
        if (arrayList.contains(ng1Var)) {
            return;
        }
        arrayList.add(ng1Var);
    }

    public static void b(BackupImageView backupImageView) {
        int dp;
        xl4.h();
        if (xl4.g) {
            aa4 aa4Var = eh5.a;
            int[] iArr = ca4.k;
            ga4.a();
            if (!ga4.f) {
                dp = xl4.a(0, AndroidUtilities.dp(36.0f) / 2);
                backupImageView.setImageResource(R.mipmap.ic_launcher);
                backupImageView.setOutlineProvider(new tp4(dp));
                backupImageView.setClipToOutline(true);
            }
        }
        dp = AndroidUtilities.dp(9.0f);
        backupImageView.setImageResource(R.mipmap.ic_launcher);
        backupImageView.setOutlineProvider(new tp4(dp));
        backupImageView.setClipToOutline(true);
    }

    public static void c() {
        int i;
        if (t) {
            if (l != null && (i = r) >= 0) {
                FileLoader.getInstance(i).cancelLoadFile(l);
            }
            l();
            i();
        }
    }

    public static void d(Runnable runnable, boolean z) {
        if (s) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (!z) {
            vp4.a();
            if (!vp4.c || (w != 0 && System.currentTimeMillis() - w < 3600000)) {
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            }
        }
        int i = UserConfig.selectedAccount;
        if (!UserConfig.getInstance(i).isClientActivated() || nb4.a(i)) {
            i = 0;
            while (true) {
                if (i >= 5) {
                    i = -1;
                    break;
                } else if (UserConfig.getInstance(i).isClientActivated() && !nb4.a(i)) {
                    break;
                } else {
                    i++;
                }
            }
        }
        if (i < 0) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        s = true;
        w = System.currentTimeMillis();
        TLRPC.Chat userOrChat = MessagesController.getInstance(i).getUserOrChat("opexgramCI");
        if (userOrChat instanceof TLRPC.Chat) {
            k(i, userOrChat, runnable);
            return;
        }
        TLObject tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
        ((TLRPC.TL_contacts_resolveUsername) tL_contacts_resolveUsername).username = "opexgramCI";
        ConnectionsManager.getInstance(i).sendRequest(tL_contacts_resolveUsername, new rp4(i, runnable));
    }

    public static boolean e(Activity activity, Theme.ResourcesProvider resourcesProvider) {
        if (Build.VERSION.SDK_INT < 26 || ApplicationLoader.applicationContext.getPackageManager().canRequestPackageInstalls()) {
            return true;
        }
        AlertsCreator.createApkRestrictedDialog(activity, resourcesProvider).show();
        return false;
    }

    public static int[] f(String str) {
        if (TextUtils.isEmpty(str)) {
            return new int[0];
        }
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return new int[0];
        }
        String[] split = matcher.group().split("\\.");
        int[] iArr = new int[split.length];
        for (int i = 0; i < split.length; i++) {
            try {
                iArr[i] = Integer.parseInt(split[i]);
            } catch (NumberFormatException unused) {
                iArr[i] = 0;
            }
        }
        return iArr;
    }

    public static void g() {
        int i;
        if (l == null || (i = r) < 0 || t) {
            return;
        }
        t = true;
        v = 0.0f;
        NotificationCenter notificationCenter = NotificationCenter.getInstance(i);
        int i2 = NotificationCenter.fileLoaded;
        up4 up4Var = e;
        notificationCenter.addObserver(up4Var, i2);
        NotificationCenter.getInstance(r).addObserver(up4Var, NotificationCenter.fileLoadFailed);
        NotificationCenter.getInstance(r).addObserver(up4Var, NotificationCenter.fileLoadProgressChanged);
        FileLoader.getInstance(r).loadFile(l, n, 3, 1);
        i();
    }

    public static File h() {
        int i;
        if (l != null && (i = r) >= 0) {
            File pathToAttach = FileLoader.getInstance(i).getPathToAttach(l, true);
            if (pathToAttach == null || !pathToAttach.exists()) {
                pathToAttach = FileLoader.getInstance(r).getPathToAttach(l, false);
            }
            if (pathToAttach != null && pathToAttach.exists() && pathToAttach.length() == l.size) {
                return pathToAttach;
            }
        }
        return null;
    }

    public static void i() {
        ArrayList arrayList = f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((Runnable) arrayList.get(size)).run();
        }
    }

    public static int j(String str) {
        if (TextUtils.isEmpty(str)) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        Matcher matcher = d.matcher(str);
        if (!matcher.find()) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        int i = 1;
        String lowerCase = matcher.group(1).toLowerCase();
        int i2 = 0;
        if ("alpha".equals(lowerCase)) {
            i = 0;
        } else if ("rc".equals(lowerCase)) {
            i = 2;
        }
        try {
            if (!matcher.group(2).isEmpty()) {
                i2 = Integer.parseInt(matcher.group(2));
            }
        } catch (NumberFormatException unused) {
        }
        return (i * 100000) + i2;
    }

    public static void k(int i, TLRPC.Chat chat, Runnable runnable) {
        TLRPC.InputPeer inputPeer = MessagesController.getInstance(i).getInputPeer(-chat.id);
        if (inputPeer == null) {
            s = false;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        TLRPC$TL_messages_getHistory tLRPC$TL_messages_getHistory = new TLRPC$TL_messages_getHistory();
        tLRPC$TL_messages_getHistory.peer = inputPeer;
        tLRPC$TL_messages_getHistory.limit = 40;
        ConnectionsManager.getInstance(i).sendRequest(tLRPC$TL_messages_getHistory, new rp4(runnable, i));
    }

    public static void l() {
        t = false;
        v = 0.0f;
        int i = r;
        if (i >= 0) {
            NotificationCenter notificationCenter = NotificationCenter.getInstance(i);
            int i2 = NotificationCenter.fileLoaded;
            up4 up4Var = e;
            notificationCenter.removeObserver(up4Var, i2);
            NotificationCenter.getInstance(r).removeObserver(up4Var, NotificationCenter.fileLoadFailed);
            NotificationCenter.getInstance(r).removeObserver(up4Var, NotificationCenter.fileLoadProgressChanged);
        }
    }

    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str = p;
        if (str == null || objArr.length == 0 || !str.equals(objArr[0])) {
            return;
        }
        if (i == NotificationCenter.fileLoaded) {
            l();
            i();
            return;
        }
        if (i == NotificationCenter.fileLoadFailed) {
            l();
            i();
        } else if (i == NotificationCenter.fileLoadProgressChanged) {
            long longValue = ((Long) objArr[1]).longValue();
            long longValue2 = ((Long) objArr[2]).longValue();
            float min = longValue2 <= 0 ? 0.0f : Math.min(1.0f, longValue / longValue2);
            if (Math.abs(min - v) >= 0.01f || min >= 1.0f) {
                v = min;
                i();
            }
        }
    }
}
