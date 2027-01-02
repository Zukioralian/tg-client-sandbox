package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class gx implements rn1 {
    public final Context a;

    public gx(Context context, byte b) {
        switch (b) {
            case 1:
                context.getClass();
                this.a = context;
                break;
            case 2:
                this.a = context.getApplicationContext();
                break;
            default:
                this.a = context.getApplicationContext();
                break;
        }
    }

    public static e51 b(gx gxVar, Object obj) {
        if (obj.equals("androidx.credentials.TYPE_CLEAR_RESTORE_CREDENTIAL")) {
            return gxVar.c();
        }
        if (obj instanceof h62) {
            Iterator it = ((h62) obj).a.iterator();
            while (it.hasNext()) {
                if (((d51) it.next()) instanceof j62) {
                    return gxVar.c();
                }
            }
        }
        Context context = gxVar.a;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback") || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return gxVar.c();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            t51 t51Var = new t51(context);
            t51 t51Var2 = t51Var.isAvailableOnDevice() ? t51Var : null;
            return t51Var2 == null ? gxVar.c() : t51Var2;
        }
        if (i <= 33) {
            return gxVar.c();
        }
        return null;
    }

    @Override // rn1
    public final void a(ol8 ol8Var) {
        xy0 xy0Var = new xy0("EmojiCompatInitializer", (byte) 0);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), xy0Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new oz0((Object) this, (Object) ol8Var, (Object) threadPoolExecutor, (byte) 24));
    }

    public final e51 c() {
        try {
        String string;
        Context context = this.a;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 132);
        ArrayList arrayList = new ArrayList();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                Bundle bundle = serviceInfo.metaData;
                if (bundle != null && (string = bundle.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayList.add(string);
                }
            }
        }
        List j = ov0.j(arrayList);
        if (j.isEmpty()) {
            return null;
        }
        Iterator it = j.iterator();
        e51 e51Var = null;
        while (it.hasNext()) {
            try {
                Object newInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                newInstance.getClass();
                e51 e51Var2 = (e51) newInstance;
                if (!e51Var2.isAvailableOnDevice()) {
                    continue;
                } else {
                    if (e51Var != null) {
                        Log.i("CredProviderFactory", "Only one active OEM CredentialProvider allowed");
                        return null;
                    }
                    e51Var = e51Var2;
                }
            } catch (Throwable unused) {
            }
        }
        return e51Var;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
