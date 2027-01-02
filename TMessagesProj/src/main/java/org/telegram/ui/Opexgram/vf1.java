package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Handler;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.Executor;

public final class vf1 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public final Serializable f;
    public final Object g;
    public Object h;

    public vf1(AssetManager assetManager, Executor executor, j35 j35Var, String str, File file) {
        this.a = false;
        this.b = executor;
        this.c = j35Var;
        this.g = str;
        this.f = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i >= 24 && i <= 34) {
            switch (i) {
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                    bArr = yl7.e;
                    break;
                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                    bArr = yl7.d;
                    break;
                case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                    bArr = yl7.c;
                    break;
                case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                case 30:
                    bArr = yl7.b;
                    break;
                case 31:
                case 32:
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
                case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                    bArr = yl7.a;
                    break;
            }
        }
        this.d = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            ((j35) this.c).r();
            return null;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void b(int i, Serializable serializable) {
        ((Executor) this.b).execute(new uf1(this, i, serializable));
    }

    public final void c() {
        int i = 0;
        a82 a82Var = (a82) this.c;
        PackageManager packageManager = (PackageManager) this.e;
        ArrayList arrayList = (ArrayList) this.f;
        if (this.a) {
            ArrayList arrayList2 = new ArrayList();
            if (Build.VERSION.SDK_INT >= 30) {
                Intent intent = new Intent("android.media.MediaRoute2ProviderService");
                ArrayList arrayList3 = new ArrayList();
                Iterator<ResolveInfo> it = packageManager.queryIntentServices(intent, 0).iterator();
                while (it.hasNext()) {
                    arrayList3.add(it.next().serviceInfo);
                }
                arrayList2 = arrayList3;
            }
            Iterator<ResolveInfo> it2 = packageManager.queryIntentServices(new Intent("android.media.MediaRouteProviderService"), 0).iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                ServiceInfo serviceInfo = it2.next().serviceInfo;
                if (serviceInfo != null) {
                    if ((eh3.c == null ? false : eh3.c().f()) && !arrayList2.isEmpty()) {
                        int size = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size) {
                            Object obj = arrayList2.get(i3);
                            i3++;
                            ServiceInfo serviceInfo2 = (ServiceInfo) obj;
                            if (!serviceInfo.packageName.equals(serviceInfo2.packageName) || !serviceInfo.name.equals(serviceInfo2.name)) {
                            }
                        }
                    }
                    String str = serviceInfo.packageName;
                    String str2 = serviceInfo.name;
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size2) {
                            i4 = -1;
                            break;
                        }
                        ComponentName componentName = ((cb5) arrayList.get(i4)).n;
                        if (componentName.getPackageName().equals(str) && componentName.getClassName().equals(str2)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    if (i4 < 0) {
                        cb5 cb5Var = new cb5((Context) this.b, new ComponentName(serviceInfo.packageName, serviceInfo.name));
                        cb5Var.x = new gs4(this, cb5Var);
                        if (!cb5Var.s) {
                            cb5Var.s = true;
                            cb5Var.r();
                        }
                        i = i2 + 1;
                        arrayList.add(i2, cb5Var);
                        a82Var.a(cb5Var, false);
                    } else if (i4 >= i2) {
                        cb5 cb5Var2 = (cb5) arrayList.get(i4);
                        if (!cb5Var2.s) {
                            cb5Var2.s = true;
                            cb5Var2.r();
                        }
                        if (cb5Var2.v == null && cb5Var2.s && (((zf3) cb5Var2.h) != null || !cb5Var2.r.isEmpty())) {
                            cb5Var2.q();
                            cb5Var2.n();
                        }
                        i = i2 + 1;
                        Collections.swap(arrayList, i4, i2);
                    }
                    i2 = i;
                }
            }
            if (i2 < arrayList.size()) {
                for (int size3 = arrayList.size() - 1; size3 >= i2; size3--) {
                    cb5 cb5Var3 = (cb5) arrayList.get(size3);
                    bh3 d = a82Var.d(cb5Var3);
                    if (d != null) {
                        cb5Var3.getClass();
                        eh3.b();
                        cb5Var3.f = null;
                        cb5Var3.h(null);
                        a82Var.m(d, null);
                        a82Var.a.b(514, d);
                        a82Var.l.remove(d);
                    }
                    arrayList.remove(cb5Var3);
                    cb5Var3.x = null;
                    if (cb5Var3.s) {
                        cb5Var3.s = false;
                        cb5Var3.r();
                    }
                }
            }
        }
    }

    public vf1(Context context, a82 a82Var) {
        this.f = new ArrayList();
        this.g = new ad(this, (byte) 6);
        this.h = new cn2((Object) this, (byte) 16);
        this.b = context;
        this.c = a82Var;
        this.d = new Handler();
        this.e = context.getPackageManager();
    }
}
