package org.telegram.ui.Opexgram;

public final class lk {
    public int a;
    public byte b;
    public String c;
    public String d;
    public Object e;

    public final synchronized String a() {
        if (this.c == null) {
            f();
        }
        return this.c;
    }

    public final synchronized void f() {
        android.content.pm.PackageInfo info = d(((android.content.Context) this.e).getPackageName());
        if (info != null) {
            this.c = Integer.toString(info.versionCode);
            this.d = info.versionName;
        }
    }

    public static String b(kx1 app) {
        app.a();
        vx1 options = app.c;
        if (options.e != null) {
            return options.e;
        }
        app.a();
        String applicationId = options.b;
        if (!applicationId.startsWith("1:")) {
            return applicationId;
        }
        String[] parts = applicationId.split(":");
        return parts.length < 2 || parts[1].isEmpty() ? null : parts[1];
    }

    public final synchronized int c() {
        if (this.a == 0) {
            android.content.pm.PackageInfo info = d("com.google.android.gms");
            if (info != null) {
                this.a = info.versionCode;
            }
        }
        return this.a;
    }

    public final android.content.pm.PackageInfo d(String packageName) {
        try {
            return ((android.content.Context) this.e).getPackageManager().getPackageInfo(packageName, 0);
        } catch (android.content.pm.PackageManager.NameNotFoundException exception) {
            android.util.Log.w("FirebaseMessaging", "Failed to find package " + exception);
            return null;
        }
    }

    public lk() {
        this.b = 0x2a;
        this.c = "";
        this.d = "";
        this.e = "";
    }

    public lk(String str, int i, String str2, String str3, long j) {
        this.b = (byte) i;
        this.c = str.concat(str2);
        this.d = str2;
        this.a = (int) j;
        this.e = str3;
    }
}
