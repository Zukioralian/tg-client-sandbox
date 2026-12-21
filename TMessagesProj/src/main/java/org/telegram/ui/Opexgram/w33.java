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

    /* JADX WARN: Multi-variable type inference failed */
    public w33(int i, c43 c43Var, int i2) {
        this.b = i;
        this.c = c43Var;
        this.a = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:

        if (r0.isEmpty() == false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized int a() {
        byte b = this.b;
        if (b != 0) {
            return b;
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
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null) {
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers != null && !queryBroadcastReceivers.isEmpty()) {
            r2 = 2;
            this.b = r2;
            return r2;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        r2 = true == sy8.a() ? (byte) 2 : (byte) 1;
        this.b = r2;
        return r2;
    }

    public final synchronized int b() {
        PackageInfo packageInfo;
        if (this.a == 0) {
            try {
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
