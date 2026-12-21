package org.telegram.ui.Opexgram;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.support.v4.media.session.f;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.framework.ReconnectionService;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

public final class lq9 {
    public static final y03 v = new y03("MediaSessionManager", null);
    public final Context a;
    public final ra0 b;
    public final bm7 c;
    public final or5 d;
    public final c34 e;
    public final ComponentName f;
    public final ComponentName g;
    public final wv0 h;
    public final wv0 i;
    public final xe9 j;
    public final ya5 k;
    public final sx7 l;
    public final yk9 m;
    public sb5 n;
    public CastDevice o;
    public oi3 p;
    public boolean q;
    public PlaybackStateCompat.CustomAction r;
    public PlaybackStateCompat.CustomAction s;
    public PlaybackStateCompat.CustomAction t;
    public PlaybackStateCompat.CustomAction u;

    public lq9(Context context, ra0 ra0Var, bm7 bm7Var) {
        c34 c34Var;
        this.a = context;
        this.b = ra0Var;
        this.c = bm7Var;
        y03 y03Var = pa0.l;
        vy8.e("Must be called from the main thread.");
        pa0 pa0Var = pa0.n;
        xe9 xe9Var = null;
        this.d = pa0Var != null ? pa0Var.b() : null;
        qa0 qa0Var = ra0Var.f;
        this.e = qa0Var == null ? null : qa0Var.d;
        this.m = new yk9(this, (byte) 2);
        String str = qa0Var == null ? null : qa0Var.b;
        this.f = !TextUtils.isEmpty(str) ? new ComponentName(context, str) : null;
        String str2 = qa0Var == null ? null : qa0Var.a;
        this.g = !TextUtils.isEmpty(str2) ? new ComponentName(context, str2) : null;
        wv0 wv0Var = new wv0(context);
        this.h = wv0Var;
        wv0Var.e = new a76(this, (byte) 14);
        wv0 wv0Var2 = new wv0(context);
        this.i = wv0Var2;
        wv0Var2.e = new vn5((Object) this, (byte) 17);
        this.k = new ya5(Looper.getMainLooper(), (byte) 3);
        y03 y03Var2 = xe9.u;
        qa0 qa0Var2 = ra0Var.f;
        if (qa0Var2 != null && (c34Var = qa0Var2.d) != null) {
            x28 x28Var = c34Var.R;
            if (x28Var != null) {
                ArrayList a = yq9.a(x28Var);
                int[] b = yq9.b(x28Var);
                int size = a == null ? 0 : a.size();
                if (a == null || a.isEmpty()) {
                    Log.e(y03Var2.a, y03Var2.d(u14.class.getSimpleName().concat(" doesn't provide any action."), new Object[0]));
                } else if (a.size() > 5) {
                    Log.e(y03Var2.a, y03Var2.d(u14.class.getSimpleName().concat(" provides more than 5 actions."), new Object[0]));
                } else if (b == null || (b.length) == 0) {
                    Log.e(y03Var2.a, y03Var2.d(u14.class.getSimpleName().concat(" doesn't provide any actions for compact view."), new Object[0]));
                } else {
                    for (int i : b) {
                        if (i < 0 || i >= size) {
                            Log.e(y03Var2.a, y03Var2.d(u14.class.getSimpleName().concat("provides a compact view action whose index is out of bounds."), new Object[0]));
                            break;
                        }
                    }
                }
            }
            xe9Var = new xe9(context);
        }
        this.j = xe9Var;
        this.l = new sx7(this, (byte) 4);
    }

    public final void a(sb5 sb5Var, CastDevice castDevice) {
        ComponentName componentName;
        ra0 ra0Var = this.b;
        qa0 qa0Var = ra0Var == null ? null : ra0Var.f;
        if (this.q || ra0Var == null || qa0Var == null || this.e == null || sb5Var == null || castDevice == null || (componentName = this.g) == null) {
            v.b("skip attaching media session", new Object[0]);
            return;
        }
        this.n = sb5Var;
        sb5Var.p(this.m);
        this.o = castDevice;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setComponent(componentName);
        Context context = this.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, ConnectionsManager.FileTypeFile);
        if (qa0Var.f) {
            oi3 oi3Var = new oi3(context, "CastMediaSession", componentName, broadcast);
            this.p = oi3Var;
            j(0, null);
            CastDevice castDevice2 = this.o;
            if (castDevice2 != null && !TextUtils.isEmpty(castDevice2.d)) {
                Bundle bundle = new Bundle();
                String string = context.getResources().getString(2131689513, this.o.d);
                qi qiVar = MediaMetadataCompat.d;
                if (qiVar.containsKey("android.media.metadata.ALBUM_ARTIST") && ((Integer) qiVar.get("android.media.metadata.ALBUM_ARTIST")).intValue() != 1) {
                    bq2.j("The android.media.metadata.ALBUM_ARTIST key cannot be used to put a String");
                    return;
                } else {
                    bundle.putCharSequence("android.media.metadata.ALBUM_ARTIST", string);
                    oi3Var.d(new MediaMetadataCompat(bundle));
                }
            }
            oi3Var.c(new wm9(this), null);
            oi3Var.b(true);
            this.c.r(oi3Var);
        }
        this.q = true;
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        MediaInfo d;
        ge3 ge3Var;
        boolean z;
        boolean z2;
        u99 u99Var;
        Uri uri;
        by5 by5Var;
        ye3 c;
        MediaInfo mediaInfo;
        sb5 sb5Var = this.n;
        if (sb5Var != null) {
            int s = sb5Var.s();
            MediaInfo d2 = sb5Var.d();
            if (sb5Var.k() && (c = sb5Var.c()) != null && (mediaInfo = c.a) != null) {
                d2 = mediaInfo;
            }
            j(s, d2);
            if (!sb5Var.h()) {
                h();
                i();
                return;
            }
            if (s != 0) {
                xe9 xe9Var = this.j;
                if (xe9Var != null) {
                    boolean z3 = false;
                    v.b("Update media notification.", new Object[0]);
                    CastDevice castDevice = this.o;
                    sb5 sb5Var2 = this.n;
                    oi3 oi3Var = this.p;
                    if (castDevice != null && sb5Var2 != null && oi3Var != null && (d = sb5Var2.d()) != null && (ge3Var = d.d) != null) {
                        ArrayList arrayList = ge3Var.a;
                        jl3 e = sb5Var2.e();
                        if (e != null) {
                            int i = e.x;
                            if (i == 1 || i == 2 || i == 3) {
                                z = true;
                                z2 = z;
                                boolean z4 = sb5Var2.f() == 2;
                                int i2 = d.b;
                                ge3.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                String string = ge3Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                String str = castDevice.d;
                                u99 u99Var2 = new u99(z4, i2, string, str, oi3Var.a.c, z, z2);
                                boolean z5 = z4;
                                boolean z6 = z;
                                boolean z7 = z2;
                                u99Var = xe9Var.k;
                                if (u99Var != null || z5 != u99Var.b || i2 != u99Var.c || !ua0.d(string, u99Var.d) || !ua0.d(str, u99Var.e) || z6 != u99Var.f || z7 != u99Var.g) {
                                    xe9Var.k = u99Var2;
                                    xe9Var.b();
                                }
                                by5 by5Var2 = new by5((arrayList != null || arrayList.isEmpty()) ? null : (d47) arrayList.get(0));
                                uri = (Uri) by5Var2.b;
                                by5Var = xe9Var.l;
                                if (by5Var != null || !ua0.d(uri, (Uri) by5Var.b)) {
                                    wv0 wv0Var = xe9Var.i;
                                    wv0Var.e = new by5(xe9Var, by5Var2, z3, (byte) 24);
                                    wv0Var.p(uri);
                                }
                            } else {
                                Integer num = (Integer) e.J.get(e.c);
                                if (num != null) {
                                    boolean z8 = num.intValue() > 0;
                                    z = num.intValue() < e.y.size() + (-1);
                                    z2 = z8;
                                    if (sb5Var2.f() == 2) {
                                    }
                                    int i22 = d.b;
                                    ge3.c(1, "com.google.android.gms.cast.metadata.TITLE");
                                    String string2 = ge3Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                                    String str2 = castDevice.d;
                                    u99 u99Var22 = new u99(z4, i22, string2, str2, oi3Var.a.c, z, z2);
                                    boolean z52 = z4;
                                    boolean z62 = z;
                                    boolean z72 = z2;
                                    u99Var = xe9Var.k;
                                    if (u99Var != null) {
                                    }
                                    xe9Var.k = u99Var22;
                                    xe9Var.b();
                                    by5 by5Var22 = new by5((arrayList != null || arrayList.isEmpty()) ? null : (d47) arrayList.get(0));
                                    uri = (Uri) by5Var22.b;
                                    by5Var = xe9Var.l;
                                    if (by5Var != null) {
                                    }
                                    wv0 wv0Var2 = xe9Var.i;
                                    wv0Var2.e = new by5(xe9Var, by5Var22, z3, (byte) 24);
                                    wv0Var2.p(uri);
                                }
                            }
                        }
                        z = false;
                        z2 = z;
                        if (sb5Var2.f() == 2) {
                        }
                        int i222 = d.b;
                        ge3.c(1, "com.google.android.gms.cast.metadata.TITLE");
                        String string22 = ge3Var.b.getString("com.google.android.gms.cast.metadata.TITLE");
                        String str22 = castDevice.d;
                        u99 u99Var222 = new u99(z4, i222, string22, str22, oi3Var.a.c, z, z2);
                        boolean z522 = z4;
                        boolean z622 = z;
                        boolean z722 = z2;
                        u99Var = xe9Var.k;
                        if (u99Var != null) {
                        }
                        xe9Var.k = u99Var222;
                        xe9Var.b();
                        by5 by5Var222 = new by5((arrayList != null || arrayList.isEmpty()) ? null : (d47) arrayList.get(0));
                        uri = (Uri) by5Var222.b;
                        by5Var = xe9Var.l;
                        if (by5Var != null) {
                        }
                        wv0 wv0Var22 = xe9Var.i;
                        wv0Var22.e = new by5(xe9Var, by5Var222, z3, (byte) 24);
                        wv0Var22.p(uri);
                    }
                }
                if (sb5Var.k()) {
                    return;
                }
                g(true);
            }
        }
    }

    public final long c(String str, int i, Bundle bundle) {
        long j;
        int hashCode = str.hashCode();
        if (hashCode != -945151566) {
            if (hashCode != -945080078) {
                if (hashCode == 235550565 && str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    int i2 = 3;
                    if (i == 3) {
                        j = 514;
                    } else {
                        i2 = i;
                        j = 512;
                    }
                    if (i2 != 2) {
                        return j;
                    }
                    return 516L;
                }
            } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                sb5 sb5Var = this.n;
                if (sb5Var != null && sb5Var.h()) {
                    jl3 e = sb5Var.e();
                    vy8.h(e);
                    if ((e.l & 128) != 0 || e.x != 0) {
                        return 16L;
                    }
                    Integer num = (Integer) e.J.get(e.c);
                    if (num != null && num.intValue() > 0) {
                        return 16L;
                    }
                }
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
                return 0L;
            }
        } else if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
            sb5 sb5Var2 = this.n;
            if (sb5Var2 != null && sb5Var2.h()) {
                jl3 e2 = sb5Var2.e();
                vy8.h(e2);
                if ((e2.l & 64) != 0 || e2.x != 0) {
                    return 32L;
                }
                Integer num2 = (Integer) e2.J.get(e2.c);
                if (num2 != null && num2.intValue() < e2.y.size() - 1) {
                    return 32L;
                }
            }
            bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
        }
        return 0L;
    }

    public final Uri d(ge3 ge3Var) {
        qa0 qa0Var = this.b.f;
        if (qa0Var != null) {
            qa0Var.b();
        }
        ArrayList arrayList = ge3Var.a;
        d47 d47Var = (arrayList == null || arrayList.isEmpty()) ? null : (d47) ge3Var.a.get(0);
        if (d47Var == null) {
            return null;
        }
        return d47Var.b;
    }

    public final void e(Bitmap bitmap, int i) {
        MediaMetadata metadata;
        oi3 oi3Var = this.p;
        if (oi3Var == null) {
            return;
        }
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            bitmap.eraseColor(0);
        }
        oi3 oi3Var2 = this.p;
        MediaMetadataCompat mediaMetadataCompat = null;
        if (oi3Var2 != null && (metadata = ((a) oi3Var2.b.b).a.getMetadata()) != null) {
            qi qiVar = MediaMetadataCompat.d;
            Parcel obtain = Parcel.obtain();
            metadata.writeToParcel(obtain, 0);
            obtain.setDataPosition(0);
            MediaMetadataCompat createFromParcel = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
            obtain.recycle();
            createFromParcel.b = metadata;
            mediaMetadataCompat = createFromParcel;
        }
        j53 j53Var = mediaMetadataCompat == null ? new j53((byte) 21) : new j53(mediaMetadataCompat);
        j53Var.q(i == 0 ? "android.media.metadata.DISPLAY_ICON" : "android.media.metadata.ALBUM_ART", bitmap);
        oi3Var.d(new MediaMetadataCompat((Bundle) j53Var.b));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(f fVar, String str, t14 t14Var) {
        PlaybackStateCompat.CustomAction customAction;
        PlaybackStateCompat.CustomAction customAction2;
        PlaybackStateCompat.CustomAction customAction3;
        int hashCode = str.hashCode();
        Context context = this.a;
        PlaybackStateCompat.CustomAction customAction4 = null;
        c34 c34Var = this.e;
        switch (hashCode) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    customAction = this.s;
                    if (customAction == null && c34Var != null) {
                        long j = c34Var.c;
                        y03 y03Var = yq9.a;
                        int i = c34Var.N;
                        if (j == 10000) {
                            i = c34Var.O;
                        } else if (j == 30000) {
                            i = c34Var.P;
                        }
                        int i2 = c34Var.v;
                        if (j == 10000) {
                            i2 = c34Var.w;
                        } else if (j == 30000) {
                            i2 = c34Var.x;
                        }
                        String string = context.getResources().getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            if (i2 == 0) {
                                bq2.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_REWIND, string, i2, null);
                                this.s = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                    fVar.a(customAction4);
                                    break;
                                }
                            }
                        } else {
                            bq2.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (t14Var != null) {
                    String str2 = t14Var.c;
                    int i3 = t14Var.b;
                    if (!TextUtils.isEmpty(str)) {
                        if (!TextUtils.isEmpty(str2)) {
                            if (i3 == 0) {
                                bq2.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction4 = new PlaybackStateCompat.CustomAction(str, str2, i3, null);
                            }
                        } else {
                            bq2.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    } else {
                        bq2.j("You must specify an action to build a CustomAction");
                        break;
                    }
                }
                if (customAction4 != null) {
                }
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    customAction = this.t;
                    if (customAction == null && c34Var != null) {
                        String string2 = context.getResources().getString(c34Var.Q);
                        int i4 = c34Var.y;
                        if (!TextUtils.isEmpty(string2)) {
                            if (i4 == 0) {
                                bq2.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_STOP_CASTING, string2, i4, null);
                                this.t = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            bq2.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (t14Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    customAction = this.u;
                    if (customAction == null && c34Var != null) {
                        String string3 = context.getResources().getString(c34Var.Q);
                        int i5 = c34Var.y;
                        if (!TextUtils.isEmpty(string3)) {
                            if (i5 == 0) {
                                bq2.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction3 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_DISCONNECT, string3, i5, null);
                                this.u = customAction3;
                                customAction4 = customAction3;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            bq2.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (t14Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    customAction = this.r;
                    if (customAction == null && c34Var != null) {
                        long j2 = c34Var.c;
                        y03 y03Var2 = yq9.a;
                        int i6 = c34Var.K;
                        if (j2 == 10000) {
                            i6 = c34Var.L;
                        } else if (j2 == 30000) {
                            i6 = c34Var.M;
                        }
                        int i7 = c34Var.r;
                        if (j2 == 10000) {
                            i7 = c34Var.s;
                        } else if (j2 == 30000) {
                            i7 = c34Var.t;
                        }
                        String string4 = context.getResources().getString(i6);
                        if (!TextUtils.isEmpty(string4)) {
                            if (i7 == 0) {
                                bq2.j("You must specify an icon resource id to build a CustomAction");
                                break;
                            } else {
                                customAction2 = new PlaybackStateCompat.CustomAction(MediaIntentReceiver.ACTION_FORWARD, string4, i7, null);
                                this.r = customAction2;
                                customAction4 = customAction2;
                                if (customAction4 != null) {
                                }
                            }
                        } else {
                            bq2.j("You must specify a name to build a CustomAction");
                            break;
                        }
                    }
                    customAction4 = customAction;
                    if (customAction4 != null) {
                    }
                }
                if (t14Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
            default:
                if (t14Var != null) {
                }
                if (customAction4 != null) {
                }
                break;
        }
    }

    public final void g(boolean z) {
        if (this.b.h) {
            ya5 ya5Var = this.k;
            sx7 sx7Var = this.l;
            if (sx7Var != null) {
                ya5Var.removeCallbacks(sx7Var);
            }
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            try {
                context.startService(intent);
            } catch (IllegalStateException unused) {
                if (z) {
                    ya5Var.postDelayed(sx7Var, 1000L);
                }
            }
        }
    }

    public final void h() {
        xe9 xe9Var = this.j;
        if (xe9Var != null) {
            v.b("Stopping media notification.", new Object[0]);
            wv0 wv0Var = xe9Var.i;
            wv0Var.q();
            wv0Var.e = null;
            NotificationManager notificationManager = xe9Var.b;
            if (notificationManager != null) {
                notificationManager.cancel("castMediaNotification", 1);
            }
        }
    }

    public final void i() {
        if (this.b.h) {
            this.k.removeCallbacks(this.l);
            Context context = this.a;
            Intent intent = new Intent(context, (Class<?>) ReconnectionService.class);
            intent.setPackage(context.getPackageName());
            context.stopService(intent);
        }
    }

    public final void j(int i, MediaInfo mediaInfo) {
        PlaybackStateCompat b;
        oi3 oi3Var;
        ge3 ge3Var;
        MediaMetadataCompat mediaMetadataCompat;
        Bitmap bitmap;
        MediaMetadata metadata;
        PendingIntent activity;
        int i2;
        oi3 oi3Var2 = this.p;
        if (oi3Var2 != null) {
            bi3 bi3Var = oi3Var2.a;
            Bundle bundle = new Bundle();
            f fVar = new f();
            sb5 sb5Var = this.n;
            c34 c34Var = this.e;
            if (sb5Var == null || this.j == null) {
                b = fVar.b();
            } else {
                fVar.c(i, (sb5Var.s() == 0 || sb5Var.j()) ? 0L : sb5Var.a(), 1.0f);
                if (i == 0) {
                    b = fVar.b();
                } else {
                    x28 x28Var = c34Var != null ? c34Var.R : null;
                    sb5 sb5Var2 = this.n;
                    long j = (sb5Var2 == null || sb5Var2.j() || this.n.n()) ? 0L : 256L;
                    if (x28Var != null) {
                        ArrayList a = yq9.a(x28Var);
                        if (a != null) {
                            int size = a.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj = a.get(i3);
                                i3++;
                                ArrayList arrayList = a;
                                t14 t14Var = (t14) obj;
                                int i4 = size;
                                String str = t14Var.a;
                                if (TextUtils.equals(str, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                    j |= c(str, i, bundle);
                                } else {
                                    f(fVar, str, t14Var);
                                }
                                size = i4;
                                a = arrayList;
                            }
                        }
                    } else if (c34Var != null) {
                        ArrayList arrayList2 = c34Var.a;
                        int size2 = arrayList2.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj2 = arrayList2.get(i5);
                            i5++;
                            ArrayList arrayList3 = arrayList2;
                            String str2 = (String) obj2;
                            if (TextUtils.equals(str2, MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_PREV) || TextUtils.equals(str2, MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                                i2 = size2;
                                j |= c(str2, i, bundle);
                            } else {
                                i2 = size2;
                                f(fVar, str2, null);
                            }
                            size2 = i2;
                            arrayList2 = arrayList3;
                        }
                    }
                    fVar.e = j;
                    b = fVar.b();
                }
            }
            oi3Var2.e(b);
            if (c34Var != null && c34Var.S) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS", true);
            }
            if (c34Var != null && c34Var.T) {
                bundle.putBoolean("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT", true);
            }
            if (bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS") || bundle.containsKey("android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT")) {
                bi3Var.a.setExtras(bundle);
            }
            if (i == 0) {
                oi3Var2.d(new MediaMetadataCompat(new Bundle()));
                return;
            }
            if (this.n != null) {
                ComponentName componentName = this.f;
                if (componentName == null) {
                    activity = null;
                } else {
                    Intent intent = new Intent();
                    intent.setComponent(componentName);
                    activity = PendingIntent.getActivity(this.a, 0, intent, 201326592);
                }
                if (activity != null) {
                    bi3Var.a.setSessionActivity(activity);
                }
            }
            sb5 sb5Var3 = this.n;
            if (sb5Var3 == null || (oi3Var = this.p) == null || mediaInfo == null || (ge3Var = mediaInfo.d) == null) {
                return;
            }
            Bundle bundle2 = ge3Var.b;
            long j2 = sb5Var3.j() ? 0L : mediaInfo.e;
            ge3.c(1, "com.google.android.gms.cast.metadata.TITLE");
            String string = bundle2.getString("com.google.android.gms.cast.metadata.TITLE");
            ge3.c(1, "com.google.android.gms.cast.metadata.SUBTITLE");
            String string2 = bundle2.getString("com.google.android.gms.cast.metadata.SUBTITLE");
            oi3 oi3Var3 = this.p;
            if (oi3Var3 == null || (metadata = ((a) oi3Var3.b.b).a.getMetadata()) == null) {
                mediaMetadataCompat = null;
            } else {
                qi qiVar = MediaMetadataCompat.d;
                Parcel obtain = Parcel.obtain();
                metadata.writeToParcel(obtain, 0);
                obtain.setDataPosition(0);
                mediaMetadataCompat = MediaMetadataCompat.CREATOR.createFromParcel(obtain);
                obtain.recycle();
                mediaMetadataCompat.b = metadata;
            }
            j53 j53Var = mediaMetadataCompat == null ? new j53((byte) 21) : new j53(mediaMetadataCompat);
            j53Var.r(j2);
            if (string != null) {
                j53Var.s("android.media.metadata.TITLE", string);
                j53Var.s("android.media.metadata.DISPLAY_TITLE", string);
            }
            if (string2 != null) {
                j53Var.s("android.media.metadata.DISPLAY_SUBTITLE", string2);
            }
            oi3Var.d(new MediaMetadataCompat((Bundle) j53Var.b));
            Uri d = d(ge3Var);
            if (d != null) {
                this.h.p(d);
                bitmap = null;
            } else {
                bitmap = null;
                e(null, 0);
            }
            Uri d2 = d(ge3Var);
            if (d2 != null) {
                this.i.p(d2);
            } else {
                e(bitmap, 3);
            }
        }
    }
}
