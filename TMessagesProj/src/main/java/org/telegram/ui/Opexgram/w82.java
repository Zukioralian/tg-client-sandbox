package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;

public abstract class w82 {
    public static boolean b = false;
    public static boolean c = false;
    public static final /* synthetic */ int e = 0;
    public static final AtomicBoolean a = new AtomicBoolean();
    public static final AtomicBoolean d = new AtomicBoolean();

    public static int a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            return 0;
        }
    }

    public static boolean b(Context context) {
        try { if (false) OpexgramThrow.declare(PackageManager.NameNotFoundException.class);
            if (!c) {
                PackageInfo a2 = e87.a(context).a(Build.VERSION.SDK_INT >= 28 ? 134217792 : 64, "com.google.android.gms");
                a92.a(context);
                if (a2 == null || a92.b(a2, false) || !a92.b(a2, true)) {
                    b = false;
                } else {
                    b = true;
                }
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e2);
        } finally {
            c = true;
        }
        return b || !"user".equals(Build.TYPE);
    }

    public static int c(Context context, int i) {
        Bundle bundle = null;
        try {
            context.getResources().getString(2131689565);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !d.get()) {
            synchronized (mn7.a) {
                if (!mn7.b) {
                    mn7.b = true;
                    try {
                        bundle = e87.a(context).a.getPackageManager().getApplicationInfo(context.getPackageName(), ConnectionsManager.RequestFlagNeedQuickAck).metaData;
                    } catch (PackageManager.NameNotFoundException e2) {
                        Log.wtf("MetadataValueReader", "This should never happen.", e2);
                    }
                    if (bundle != null) {
                        bundle.getString("com.google.app.id");
                        mn7.c = bundle.getInt("com.google.android.gms.version");
                    }
                }
            }
            int i2 = mn7.c;
            if (i2 == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if (i2 != 12451000) {
                throw new GooglePlayServicesIncorrectManifestValueException(i2);
            }
        }
        boolean requiresStore = false;
        if (!aj8.a(context)) {
            Boolean embedded = aj8.c;
            if (embedded == null) {
                embedded = context.getPackageManager().hasSystemFeature(sy8.a()
                        ? "android.hardware.type.embedded" : "android.hardware.type.iot");
                aj8.c = embedded;
            }
            requiresStore = !embedded;
        }
        vy8.b(i >= 0);
        String packageName = context.getPackageName();
        PackageManager packageManager = context.getPackageManager();
        PackageInfo store = null;
        if (requiresStore) {
            try {
                store = packageManager.getPackageInfo("com.android.vending", Build.VERSION.SDK_INT >= 28 ? 0x8002040 : 0x2040);
            } catch (PackageManager.NameNotFoundException missing) {
                Log.w("GooglePlayServicesUtil", packageName + " requires the Google Play Store, but it is missing.");
                return 9;
            }
        }
        PackageInfo services;
        try {
            services = packageManager.getPackageInfo("com.google.android.gms", Build.VERSION.SDK_INT >= 28 ? 0x8000040 : 0x40);
        } catch (PackageManager.NameNotFoundException missing) {
            Log.w("GooglePlayServicesUtil", packageName + " requires Google Play services, but they are missing.");
            return 1;
        }
        a92.a(context);
        if (!a92.b(services, true)) {
            Log.w("GooglePlayServicesUtil", packageName + " requires Google Play services, but their signature is invalid.");
            return 9;
        }
        if (requiresStore) {
            vy8.h(store);
            if (!a92.b(store, true)) {
                Log.w("GooglePlayServicesUtil", packageName + " requires Google Play Store, but its signature is invalid.");
                return 9;
            }
            if (!store.signatures[0].equals(services.signatures[0])) {
                Log.w("GooglePlayServicesUtil", packageName + " requires Google Play Store, but its signature doesn't match that of Google Play services.");
                return 9;
            }
        }
        int version = services.versionCode;
        if ((version == -1 ? -1 : version / 1000) < (i == -1 ? -1 : i / 1000)) {
            Log.w("GooglePlayServicesUtil", "Google Play services out of date for " + packageName + ".  Requires " + i + " but found " + version);
            return 2;
        }
        ApplicationInfo applicationInfo = services.applicationInfo;
        if (applicationInfo == null) {
            try {
                applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
            } catch (PackageManager.NameNotFoundException missing) {
                Log.wtf("GooglePlayServicesUtil", packageName + " requires Google Play services, but they're missing when getting application info.", missing);
                return 1;
            }
        }
        return applicationInfo.enabled ? 0 : 3;
    }

    public static boolean d(Context context) {
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            return context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled;
        } catch (Exception unused) {
            return false;
        }
    }
}
