package org.telegram.ui.Opexgram;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

public final class xe9 {
    public static final y03 u = new y03("MediaNotificationProxy", null);
    public final Context a;
    public final NotificationManager b;
    public final c34 c;
    public final ComponentName d;
    public final ComponentName e;
    public ArrayList f = new ArrayList();
    public int[] g;
    public final long h;
    public final wv0 i;
    public final Resources j;
    public u99 k;
    public by5 l;
    public y14 m;
    public y14 n;
    public y14 o;
    public y14 p;
    public y14 q;
    public y14 r;
    public y14 s;
    public y14 t;

    public xe9(Context context) {
        this.a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.b = notificationManager;
        y03 y03Var = pa0.l;
        vy8.e("Must be called from the main thread.");
        pa0 pa0Var = pa0.n;
        vy8.h(pa0Var);
        vy8.e("Must be called from the main thread.");
        ra0 ra0Var = pa0Var.e;
        vy8.h(ra0Var);
        qa0 qa0Var = ra0Var.f;
        vy8.h(qa0Var);
        c34 c34Var = qa0Var.d;
        vy8.h(c34Var);
        this.c = c34Var;
        qa0Var.b();
        Resources resources = context.getResources();
        this.j = resources;
        this.d = new ComponentName(context.getApplicationContext(), qa0Var.a);
        String str = c34Var.d;
        if (TextUtils.isEmpty(str)) {
            this.e = null;
        } else {
            this.e = new ComponentName(context.getApplicationContext(), str);
        }
        this.h = c34Var.c;
        int dimensionPixelSize = resources.getDimensionPixelSize(c34Var.z);
        this.i = new wv0(context.getApplicationContext(), new ui2(1, dimensionPixelSize, dimensionPixelSize));
        if (sy8.a() && notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("cast_media_notification", context.getResources().getString(2131689629), 2);
            notificationChannel.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        ef9.a(eb9.CAF_MEDIA_NOTIFICATION_PROXY);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final y14 a(String str) {
        int i;
        int i2;
        int hashCode = str.hashCode();
        long j = this.h;
        PendingIntent pendingIntent = null;
        Resources resources = this.j;
        Context context = this.a;
        ComponentName componentName = this.d;
        c34 c34Var = this.c;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    y14 y14Var = this.r;
                    if (y14Var != null) {
                        return y14Var;
                    }
                    Intent intent = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent.setComponent(componentName);
                    intent.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
                    y03 y03Var = yq9.a;
                    int i3 = c34Var.v;
                    if (j == 10000) {
                        i3 = c34Var.w;
                    } else if (j == 30000) {
                        i3 = c34Var.x;
                    }
                    int i4 = c34Var.N;
                    if (j == 10000) {
                        i4 = c34Var.O;
                    } else if (j == 30000) {
                        i4 = c34Var.P;
                    }
                    y14 b = new x14(i3, broadcast, resources.getString(i4)).b();
                    this.r = b;
                    return b;
                }
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    boolean z = this.k.f;
                    y14 y14Var2 = this.o;
                    if (y14Var2 != null) {
                        return y14Var2;
                    }
                    if (z) {
                        Intent intent2 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent2.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent2, ConnectionsManager.FileTypeFile);
                    }
                    y14 b2 = new x14(c34Var.n, pendingIntent, resources.getString(c34Var.I)).b();
                    this.o = b2;
                    return b2;
                }
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    boolean z2 = this.k.g;
                    y14 y14Var3 = this.p;
                    if (y14Var3 != null) {
                        return y14Var3;
                    }
                    if (z2) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, ConnectionsManager.FileTypeFile);
                    }
                    y14 b3 = new x14(c34Var.p, pendingIntent, resources.getString(c34Var.J)).b();
                    this.p = b3;
                    return b3;
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    y14 y14Var4 = this.t;
                    if (y14Var4 != null) {
                        return y14Var4;
                    }
                    Intent intent4 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent4.setComponent(componentName);
                    y14 b4 = new x14(c34Var.y, PendingIntent.getBroadcast(context, 0, intent4, ConnectionsManager.FileTypeFile), resources.getString(c34Var.Q)).b();
                    this.t = b4;
                    return b4;
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    y14 y14Var5 = this.s;
                    if (y14Var5 != null) {
                        return y14Var5;
                    }
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent5.setComponent(componentName);
                    y14 b5 = new x14(c34Var.y, PendingIntent.getBroadcast(context, 0, intent5, ConnectionsManager.FileTypeFile), resources.getString(c34Var.Q, "")).b();
                    this.s = b5;
                    return b5;
                }
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    u99 u99Var = this.k;
                    int i5 = u99Var.c;
                    if (!u99Var.b) {
                        y14 y14Var6 = this.m;
                        if (y14Var6 != null) {
                            return y14Var6;
                        }
                        Intent intent6 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent6.setComponent(componentName);
                        y14 b6 = new x14(c34Var.l, PendingIntent.getBroadcast(context, 0, intent6, ConnectionsManager.FileTypeFile), resources.getString(c34Var.H)).b();
                        this.m = b6;
                        return b6;
                    }
                    y14 y14Var7 = this.n;
                    if (y14Var7 != null) {
                        return y14Var7;
                    }
                    if (i5 == 2) {
                        i = c34Var.f;
                        i2 = c34Var.F;
                    } else {
                        i = c34Var.h;
                        i2 = c34Var.G;
                    }
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent7.setComponent(componentName);
                    y14 b7 = new x14(i, PendingIntent.getBroadcast(context, 0, intent7, ConnectionsManager.FileTypeFile), resources.getString(i2)).b();
                    this.n = b7;
                    return b7;
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    y14 y14Var8 = this.q;
                    if (y14Var8 != null) {
                        return y14Var8;
                    }
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent8.setComponent(componentName);
                    intent8.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent8, 201326592);
                    y03 y03Var2 = yq9.a;
                    int i6 = c34Var.r;
                    if (j == 10000) {
                        i6 = c34Var.s;
                    } else if (j == 30000) {
                        i6 = c34Var.t;
                    }
                    int i7 = c34Var.K;
                    if (j == 10000) {
                        i7 = c34Var.L;
                    } else if (j == 30000) {
                        i7 = c34Var.M;
                    }
                    y14 b8 = new x14(i6, broadcast2, resources.getString(i7)).b();
                    this.q = b8;
                    return b8;
                }
                break;
        }
        y03 y03Var3 = u;
        Log.e(y03Var3.a, y03Var3.d("Action: %s is not a pre-defined action.", str));
        return null;
    }

    public final void b() {
        PendingIntent activities;
        y14 a;
        NotificationManager notificationManager = this.b;
        if (notificationManager == null || this.k == null) {
            return;
        }
        by5 by5Var = this.l;
        Bitmap bitmap = by5Var == null ? null : (Bitmap) by5Var.c;
        Context context = this.a;
        j24 j24Var = new j24(context, "cast_media_notification");
        j24Var.g(bitmap);
        c34 c34Var = this.c;
        j24Var.F.icon = c34Var.e;
        j24Var.e = j24.c(this.k.d);
        int i = 0;
        j24Var.f = j24.c(this.j.getString(c34Var.E, this.k.e));
        j24Var.f(2, true);
        j24Var.k = false;
        j24Var.x = 1;
        ComponentName componentName = this.e;
        if (componentName == null) {
            activities = null;
        } else {
            Intent intent = new Intent();
            intent.putExtra("targetActivity", componentName);
            intent.setAction(componentName.flattenToString());
            intent.setComponent(componentName);
            ArrayList arrayList = new ArrayList();
            ComponentName component = intent.getComponent();
            if (component == null) {
                component = intent.resolveActivity(context.getPackageManager());
            }
            if (component != null) {
                int size = arrayList.size();
                try { if (false) OpexgramThrow.declare(PackageManager.NameNotFoundException.class);
                    for (Intent a2 = fx8.a(context, component); a2 != null; a2 = fx8.a(context, a2.getComponent())) {
                        arrayList.add(size, a2);
                    }
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e);
                }
            }
            arrayList.add(intent);
            if (arrayList.isEmpty()) {
                le6.f("No intents added to TaskStackBuilder; cannot getPendingIntent");
                return;
            } else {
                Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
                intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
                activities = PendingIntent.getActivities(context, 1, intentArr, 201326592, null);
            }
        }
        if (activities != null) {
            j24Var.g = activities;
        }
        x28 x28Var = c34Var.R;
        y03 y03Var = u;
        if (x28Var != null) {
            y03Var.b("actionsProvider != null", new Object[0]);
            int[] b = yq9.b(x28Var);
            this.g = b == null ? null : (int[]) b.clone();
            ArrayList a3 = yq9.a(x28Var);
            this.f = new ArrayList();
            if (a3 != null) {
                int size2 = a3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj = a3.get(i2);
                    i2++;
                    t14 t14Var = (t14) obj;
                    String str = t14Var.a;
                    if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        a = a(str);
                    } else {
                        Intent intent2 = new Intent(str);
                        intent2.setComponent(this.d);
                        a = new x14(t14Var.b, PendingIntent.getBroadcast(context, 0, intent2, ConnectionsManager.FileTypeFile), t14Var.c).b();
                    }
                    if (a != null) {
                        this.f.add(a);
                    }
                }
            }
        } else {
            y03Var.b("actionsProvider == null", new Object[0]);
            this.f = new ArrayList();
            ArrayList arrayList2 = c34Var.a;
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                y14 a4 = a((String) obj2);
                if (a4 != null) {
                    this.f.add(a4);
                }
            }
            int[] iArr = c34Var.b;
            this.g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList3 = this.f;
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj3 = arrayList3.get(i);
            i++;
            y14 y14Var = (y14) obj3;
            if (y14Var != null) {
                j24Var.b.add(y14Var);
            }
        }
        k24 k24Var = new k24();
        k24Var.e = null;
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            k24Var.e = iArr2;
        }
        MediaSessionCompat.Token mediaSessionCompat$Token = this.k.a;
        if (mediaSessionCompat$Token != null) {
            k24Var.f = mediaSessionCompat$Token;
        }
        j24Var.j(k24Var);
        notificationManager.notify("castMediaNotification", 1, j24Var.b());
    }
}
