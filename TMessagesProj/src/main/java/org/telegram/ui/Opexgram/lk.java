package org.telegram.ui.Opexgram;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;

import java.util.List;

public final class lk {
    public int a;
    public byte b;
    public String c;
    public String d;
    public Object e;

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

    public static String b(kx1 kx1Var) {
        kx1Var.a();
        vx1 vx1Var = kx1Var.c;
        String str = vx1Var.e;
        if (str != null) {
            return str;
        }
        kx1Var.a();
        String str2 = vx1Var.b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] split = str2.split(":");
        if (split.length < 2) {
            return null;
        }
        String str3 = split[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public final synchronized String a() {
        if (this.c == null) {
            f();
        }
        return this.c;
    }

    public final synchronized int c() {
        PackageInfo d;
        if (this.a == 0 && (d = d("com.google.android.gms")) != null) {
            this.a = d.versionCode;
        }
        return this.a;
    }

    public final PackageInfo d(String str) {
        try {
            return ((Context) this.e).getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Failed to find package " + e);
            return null;
        }
    }

    public final boolean e() {
        int i;
        synchronized (this) {
            byte b = this.b;
            if (b != 0) {
                i = b;
            } else {
                PackageManager packageManager = ((Context) this.e).getPackageManager();
                if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
                    Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
                    i = 0;
                } else {
                    if (!sy8.a()) {
                        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                        intent.setPackage("com.google.android.gms");
                        List queryIntentServices = packageManager.queryIntentServices(intent, 0);
                        if (queryIntentServices != null && queryIntentServices.size() > 0) {
                            this.b = 1;
                            i = 1;
                        }
                    }
                    Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
                    intent2.setPackage("com.google.android.gms");
                    List queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
                    if (queryBroadcastReceivers != null && queryBroadcastReceivers.size() > 0) {
                        this.b = 2;
                        i = 2;
                    } else {
                        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
                        if (sy8.a()) {
                            this.b = 2;
                            i = 2;
                        } else {
                            this.b = 1;
                            i = 1;
                        }
                    }
                }
            }
        }
        return i != 0;
    }

    public final synchronized void f() {
        PackageInfo d = d(((Context) this.e).getPackageName());
        if (d != null) {
            this.c = Integer.toString(d.versionCode);
            this.d = d.versionName;
        }
    }
}
