package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.ConnectionsManager;

public final class du8 extends f82 {
    public final ExecutorService F;
    public final vb5 G;
    public final vb5 H;
    public final vb5 I;
    public final vb5 J;
    public final vb5 K;
    public final vb5 L;
    public final vb5 M;
    public final vb5 N;
    public final vb5 O;
    public final vb5 P;
    public final mv8 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du8(ny0 ny0Var, l82 l82Var, m82 m82Var, Context context, Looper looper) {
        super(14, ny0Var, l82Var, m82Var, context, looper);
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        mv8 a = mv8.a(context);
        this.G = new vb5((byte) 2);
        this.H = new vb5((byte) 2);
        this.I = new vb5((byte) 2);
        this.J = new vb5((byte) 2);
        this.K = new vb5((byte) 2);
        this.L = new vb5((byte) 2);
        this.M = new vb5((byte) 2);
        this.N = new vb5((byte) 2);
        this.O = new vb5((byte) 2);
        this.P = new vb5((byte) 2);
        vy8.h(unconfigurableExecutorService);
        this.F = unconfigurableExecutorService;
        this.Q = a;
        File file = new File(new File(context.getFilesDir(), "wearos_assets"), "streamtmp");
        file.mkdirs();
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                file2.delete();
            }
        }
    }

    @Override // uu
    public final void a(su suVar) {
        el7 el7Var = this.k;
        AtomicInteger atomicInteger = this.C;
        Context context = this.h;
        if (!v()) {
            try {
                Bundle bundle = context.getPackageManager().getApplicationInfo("com.google.android.wearable.app.cn", ConnectionsManager.RequestFlagNeedQuickAck).metaData;
                int i = bundle != null ? bundle.getInt("com.google.android.wearable.api.version", 0) : 0;
                if (i < 8600000) {
                    Log.w("WearableClient", "The Wear OS app is out of date. Requires API version 8600000 but found " + i);
                    Intent intent = new Intent("com.google.android.wearable.app.cn.UPDATE_ANDROID_WEAR").setPackage("com.google.android.wearable.app.cn");
                    if (context.getPackageManager().resolveActivity(intent, ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait) == null) {
                        intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.wearable.app.cn").build());
                    }
                    PendingIntent activity = PendingIntent.getActivity(context, 0, intent, uw7.a);
                    vy8.i(suVar, "Connection progress callbacks cannot be null.");
                    this.o = suVar;
                    el7Var.sendMessage(el7Var.obtainMessage(3, atomicInteger.get(), 6, activity));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                vy8.i(suVar, "Connection progress callbacks cannot be null.");
                this.o = suVar;
                el7Var.sendMessage(el7Var.obtainMessage(3, atomicInteger.get(), 16, null));
                return;
            }
        }
        super.a(suVar);
    }

    @Override // uu
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return queryLocalInterface instanceof e98 ? (e98) queryLocalInterface : new e98(iBinder, "com.google.android.gms.wearable.internal.IWearableService", (byte) 9);
    }

    @Override // uu
    public final nt1[] f() {
        return wn7.a;
    }

    @Override // uu
    public final int i() {
        return 8600000;
    }

    @Override // uu
    public final String l() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // uu
    public final String n() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // uu
    public final String o() {
        return this.Q.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // uu
    public final void u(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (Log.isLoggable("WearableClient", 2)) {
            Log.v("WearableClient", "onPostInitHandler: statusCode " + i);
        }
        if (i == 0) {
            this.G.a(iBinder);
            this.H.a(iBinder);
            this.I.a(iBinder);
            this.K.a(iBinder);
            this.L.a(iBinder);
            this.M.a(iBinder);
            this.N.a(iBinder);
            this.O.a(iBinder);
            this.P.a(iBinder);
            this.J.a(iBinder);
            i = 0;
        }
        super.u(i, iBinder, bundle, i2);
    }

    @Override // uu
    public final boolean v() {
        return !this.Q.b();
    }

    @Override // uu
    public final boolean x() {
        return true;
    }
}
