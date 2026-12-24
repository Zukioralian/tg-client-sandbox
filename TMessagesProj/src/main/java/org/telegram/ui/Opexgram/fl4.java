package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.LaunchActivity;

public abstract class fl4 {
    public static SharedPreferences a;
    public static volatile boolean b;
    public static boolean c;
    public static boolean d;
    public static boolean e;
    public static boolean f;
    public static boolean g;
    public static boolean h;
    public static boolean i;
    public static el4 j;
    public static final m94 k;

    static {
        k = new m94((byte) 2);
    }

    public static boolean a(boolean z) {
        SharedConfig.ProxyInfo proxyInfo = SharedConfig.currentProxy;
        if (z && proxyInfo == null) {
            return false;
        }
        h = true;
        try {
            MessagesController.getGlobalMainSettings().edit().putBoolean("proxy_enabled", z).commit();
            if (z) {
                ConnectionsManager.setProxySettings(true, proxyInfo.settings);
            } else {
                ConnectionsManager.setProxySettings(false, null);
            }
            NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.proxySettingsChanged, new Object[0]);
            h = false;
            return true;
        } catch (Throwable th) {
            try {
                FileLog.e("OpexgramProxyVpn: switching the proxy failed", th);
                return false;
            } finally {
                h = false;
            }
        }
    }

    public static void b() {
        if (b) {
            return;
        }
        synchronized (fl4.class) {
            if (b) {
                return;
            }
            try {
                SharedPreferences c2 = c();
                c = c2.getBoolean("enabled", false);
                d = c2.getBoolean("suspended", false);
                b = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized SharedPreferences c() {
        SharedPreferences sharedPreferences;
        synchronized (fl4.class) {
            sharedPreferences = a;
            if (sharedPreferences == null) {
                sharedPreferences = ApplicationLoader.applicationContext.getSharedPreferences("opexgram_proxy_vpn", 0);
                a = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d() {
        Exception e = null;
        boolean z;
        ConnectivityManager connectivityManager;
        NetworkCapabilities networkCapabilities;
        if (!c) {
            return;
        }
        try {
            connectivityManager = (ConnectivityManager) ApplicationLoader.applicationContext.getSystemService("connectivity");
        } catch (Throwable th) {
            FileLog.e("OpexgramProxyVpn: reading network state failed", th);
        }
        try {
            if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())) != null) {
                if (networkCapabilities.hasTransport(4)) {
                    z = true;
                    e = z;
                    if (z) {
                        f = false;
                        if (!d) {
                            return;
                        }
                        e(false);
                        if (!a(true)) {
                            return;
                        }
                        int i2 = R.raw.done;
                        int i3 = R.string.OpexgramProxyVpnResumed;
                        if (!LaunchActivity.isActive) {
                            return;
                        } else {
                            BulletinFactory.global().createSimpleBulletin(i2, LocaleController.getString(i3)).show();
                        }
                    } else {
                        if (f || d || !SharedConfig.isProxyEnabled()) {
                            return;
                        }
                        e(true);
                        a(false);
                        int i4 = R.raw.info;
                        int i5 = R.string.OpexgramProxyVpnPaused;
                        if (!LaunchActivity.isActive) {
                            return;
                        } else {
                            BulletinFactory.global().createSimpleBulletin(i4, LocaleController.getString(i5)).show();
                        }
                    }
                    return;
                }
            }
            if (z) {
            }
            return;
        } catch (Throwable unused) {
            return;
        }
        z = false;
        e = z;
    }

    public static void e(boolean z) {
        d = z;
        try {
            c().edit().putBoolean("suspended", z).apply();
        } catch (Throwable unused) {
        }
    }

    public static void f() {
        if (g) {
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) ApplicationLoader.applicationContext.getSystemService("connectivity");
            if (connectivityManager == null) {
                return;
            }
            if (j == null) {
                j = new el4();
            }
            if (Build.VERSION.SDK_INT >= 24) {
                connectivityManager.registerDefaultNetworkCallback(j);
            } else {
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(4).removeCapability(15).build(), j);
            }
            g = true;
        } catch (Throwable th) {
            FileLog.e("OpexgramProxyVpn: cannot watch the network", th);
        }
    }
}
