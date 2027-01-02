package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

public final class w33 {
    public static final w33 d = new w33(1, null, 0);
    public static final w33 e = new w33(2, null, 0);
    public int a;
    public byte b;
    public final Object c;

    public w33(int i, c43 c43Var, int i2) {
        this.b = (byte) i;
        this.c = c43Var;
        this.a = i2;
    }

    public final synchronized int a() {
        byte implementation = this.b;
        if (implementation != 0) {
            return implementation;
        }
        Context context = (Context) this.c;
        PackageManager packageManager = context.getPackageManager();
        if (e87.a(context).a.getPackageManager().checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!sy8.a()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> services = packageManager.queryIntentServices(intent, 0);
            if (services != null && !services.isEmpty()) {
                this.b = 1;
                return 1;
            }
        }
        Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
        intent.setPackage("com.google.android.gms");
        List<ResolveInfo> receivers = packageManager.queryBroadcastReceivers(intent, 0);
        if (receivers != null && !receivers.isEmpty()) {
            this.b = 2;
            return 2;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        implementation = sy8.a() ? (byte) 2 : (byte) 1;
        this.b = implementation;
        return implementation;
    }

    public final synchronized int b() {
        PackageInfo packageInfo;
        if (this.a == 0) {
            try { if (false) OpexgramThrow.declare(PackageManager.NameNotFoundException.class);
                packageInfo = e87.a((Context) this.c).a(0, "com.google.android.gms");
            } catch (PackageManager.NameNotFoundException e2) {
                Log.w("Metadata", "Failed to find package ".concat(e2.toString()));
                packageInfo = null;
            }
            if (packageInfo != null) {
                this.a = packageInfo.versionCode;
            }
        }
        return this.a;
    }

    public w33(Context context) {
        this.b = (byte) 0;
        this.c = context;
    }
}
