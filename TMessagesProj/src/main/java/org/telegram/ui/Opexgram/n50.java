package org.telegram.ui.Opexgram;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import org.telegram.messenger.FileLog;
import org.telegram.tgnet.ConnectionsManager;

public final class n50 implements cl7 {
    public static final zy4 f = new zy4();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n50(j24 j24Var) {
        Notification.Builder builder;
        String str;
        int i;
        Notification.BubbleMetadata bubbleMetadata;
        int i2;
        Notification.BubbleMetadata bubbleMetadata2;
        p03 p03Var;
        Bundle[] bundleArr;
        ArrayList arrayList;
        int i3;
        ArrayList arrayList2;
        this.e = new Bundle();
        this.d = j24Var;
        Context context = j24Var.a;
        ArrayList arrayList3 = j24Var.G;
        ArrayList arrayList4 = j24Var.c;
        ArrayList arrayList5 = j24Var.d;
        this.b = context;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = ol2.a(context, j24Var.y);
            this.c = builder;
        } else {
            builder = new Notification.Builder(context);
            this.c = builder;
        }
        Notification notification = j24Var.F;
        Context context2 = null;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(j24Var.e).setContentText(j24Var.f).setContentInfo(null).setContentIntent(j24Var.g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & ConnectionsManager.RequestFlagNeedQuickAck) != 0).setNumber(j24Var.i).setProgress(j24Var.n, j24Var.o, j24Var.p);
        IconCompat iconCompat = j24Var.h;
        builder.setLargeIcon(iconCompat == null ? null : lq8.a(iconCompat, context));
        builder.setSubText(j24Var.m).setUsesChronometer(false).setPriority(j24Var.j);
        ArrayList arrayList6 = j24Var.b;
        int size = arrayList6.size();
        int i4 = 0;
        while (true) {
            str = "android.support.allowGeneratedReplies";
            if (i4 >= size) {
                break;
            }
            Object obj = arrayList6.get(i4);
            i4++;
            y14 y14Var = (y14) obj;
            IconCompat a = y14Var.a();
            byte b = y14Var.f;
            boolean z = y14Var.d;
            Bundle bundle = y14Var.a;
            ArrayList arrayList7 = arrayList6;
            int i5 = size;
            Notification.Action.Builder builder2 = new Notification.Action.Builder(a != null ? lq8.a(a, context2) : context2, y14Var.h, y14Var.i);
            qb5[] qb5VarArr = y14Var.c;
            if (qb5VarArr != null) {
                RemoteInput[] a2 = qb5.a(qb5VarArr);
                int length = a2.length;
                int i6 = 0;
                while (i6 < length) {
                    RemoteInput[] remoteInputArr = a2;
                    builder2.addRemoteInput(remoteInputArr[i6]);
                    i6++;
                    a2 = remoteInputArr;
                }
            }
            Bundle bundle2 = new Bundle(bundle);
            bundle2.putBoolean("android.support.allowGeneratedReplies", z);
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 24) {
                sv.j(builder2, z);
            }
            bundle2.putInt("android.support.action.semanticAction", b);
            if (i7 >= 28) {
                bf.s(builder2, b);
            }
            if (i7 >= 29) {
                fi.r(builder2);
            }
            if (i7 >= 31) {
                om.f(builder2);
            }
            bundle2.putBoolean("android.support.action.showsUserInterface", y14Var.e);
            builder2.addExtras(bundle2);
            ((Notification.Builder) this.c).addAction(builder2.build());
            arrayList6 = arrayList7;
            size = i5;
            context2 = null;
        }
        Bundle bundle3 = j24Var.v;
        if (bundle3 != null) {
            ((Bundle) this.e).putAll(bundle3);
        }
        ((Notification.Builder) this.c).setShowWhen(j24Var.k);
        ((Notification.Builder) this.c).setLocalOnly(j24Var.t);
        ((Notification.Builder) this.c).setGroup(j24Var.q);
        ((Notification.Builder) this.c).setSortKey(j24Var.s);
        ((Notification.Builder) this.c).setGroupSummary(j24Var.r);
        this.a = j24Var.C;
        ((Notification.Builder) this.c).setCategory(j24Var.u);
        ((Notification.Builder) this.c).setColor(j24Var.w);
        ((Notification.Builder) this.c).setVisibility(j24Var.x);
        ((Notification.Builder) this.c).setPublicVersion(null);
        ((Notification.Builder) this.c).setSound(notification.sound, notification.audioAttributes);
        if (Build.VERSION.SDK_INT < 28) {
            if (arrayList4 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(arrayList4.size());
                int size2 = arrayList4.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj2 = arrayList4.get(i8);
                    i8++;
                    xu4 xu4Var = (xu4) obj2;
                    CharSequence charSequence = xu4Var.a;
                    String str2 = xu4Var.c;
                    if (str2 == null) {
                        if (charSequence != null) {
                            str2 = "name:" + ((Object) charSequence);
                        } else {
                            str2 = "";
                        }
                    }
                    arrayList2.add(str2);
                }
            }
            if (arrayList2 != null) {
                if (arrayList3 == null) {
                    arrayList3 = arrayList2;
                } else {
                    ri riVar = new ri(arrayList3.size() + arrayList2.size());
                    riVar.addAll(arrayList2);
                    riVar.addAll(arrayList3);
                    arrayList3 = new ArrayList(riVar);
                }
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            int i9 = 0;
            while (i9 < size3) {
                Object obj3 = arrayList3.get(i9);
                i9++;
                ((Notification.Builder) this.c).addPerson((String) obj3);
            }
        }
        if (arrayList5.size() > 0) {
            Bundle bundle4 = j24Var.v;
            if (bundle4 == null) {
                bundle4 = new Bundle();
                j24Var.v = bundle4;
            }
            Bundle bundle5 = bundle4.getBundle("android.car.EXTENSIONS");
            bundle5 = bundle5 == null ? new Bundle() : bundle5;
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                y14 y14Var2 = (y14) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a3 = y14Var2.a();
                Bundle bundle9 = y14Var2.a;
                bundle8.putInt("icon", a3 != null ? a3.g() : 0);
                bundle8.putCharSequence("title", y14Var2.h);
                bundle8.putParcelable("actionIntent", y14Var2.i);
                Bundle bundle10 = new Bundle(bundle9);
                bundle10.putBoolean(str, y14Var2.d);
                bundle8.putBundle("extras", bundle10);
                qb5[] qb5VarArr2 = y14Var2.c;
                if (qb5VarArr2 == null) {
                    arrayList = arrayList5;
                    i3 = i10;
                    bundleArr = null;
                } else {
                    bundleArr = new Bundle[qb5VarArr2.length];
                    arrayList = arrayList5;
                    i3 = i10;
                    int i11 = 0;
                    while (i11 < qb5VarArr2.length) {
                        qb5 qb5Var = qb5VarArr2[i11];
                        int i12 = i11;
                        Bundle bundle11 = new Bundle();
                        qb5Var.getClass();
                        qb5[] qb5VarArr3 = qb5VarArr2;
                        String str3 = str;
                        bundle11.putString("resultKey", "extra_voice_reply");
                        bundle11.putCharSequence("label", qb5Var.a);
                        bundle11.putCharSequenceArray("choices", null);
                        bundle11.putBoolean("allowFreeFormInput", true);
                        bundle11.putBundle("extras", qb5Var.b);
                        HashSet hashSet = qb5Var.c;
                        if (!hashSet.isEmpty()) {
                            ArrayList<String> arrayList8 = new ArrayList<>(hashSet.size());
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                arrayList8.add((String) it.next());
                            }
                            bundle11.putStringArrayList("allowedDataTypes", arrayList8);
                        }
                        bundleArr[i12] = bundle11;
                        i11 = i12 + 1;
                        qb5VarArr2 = qb5VarArr3;
                        str = str3;
                    }
                }
                String str4 = str;
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", y14Var2.e);
                bundle8.putInt("semanticAction", y14Var2.f);
                bundle7.putBundle(num, bundle8);
                i10 = i3 + 1;
                arrayList5 = arrayList;
                str = str4;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            Bundle bundle12 = j24Var.v;
            Bundle bundle13 = bundle12;
            if (bundle12 == null) {
                Bundle bundle14 = new Bundle();
                j24Var.v = bundle14;
                bundle13 = bundle14;
            }
            bundle13.putBundle("android.car.EXTENSIONS", bundle5);
            ((Bundle) this.e).putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 24) {
            ((Notification.Builder) this.c).setExtras(j24Var.v);
            sv.k((Notification.Builder) this.c);
        }
        if (i13 >= 26) {
            ol2.h((Notification.Builder) this.c);
            ol2.j((Notification.Builder) this.c);
            ol2.k((Notification.Builder) this.c, j24Var.z);
            ol2.l((Notification.Builder) this.c, j24Var.B);
            ol2.i((Notification.Builder) this.c, j24Var.C ? 1 : 0);
            if (!TextUtils.isEmpty(j24Var.y)) {
                bubbleMetadata = null;
                i = 0;
                ((Notification.Builder) this.c).setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
                if (i13 >= 28) {
                    int size4 = arrayList4.size();
                    int i14 = i;
                    while (i14 < size4) {
                        Object obj4 = arrayList4.get(i14);
                        i14++;
                        xu4 xu4Var2 = (xu4) obj4;
                        Notification.Builder builder3 = (Notification.Builder) this.c;
                        xu4Var2.getClass();
                        bf.a(builder3, bf.u(xu4Var2));
                    }
                }
                i2 = Build.VERSION.SDK_INT;
                if (i2 >= 29) {
                    return;
                }
                fi.o((Notification.Builder) this.c, j24Var.D);
                Notification.Builder builder4 = (Notification.Builder) this.c;
                h24 h24Var = j24Var.E;
                if (h24Var != null) {
                    if (i2 >= 30) {
                        bubbleMetadata2 = g24.a(h24Var);
                    } else if (i2 == 29) {
                        bubbleMetadata2 = f24.a(h24Var);
                    }
                    fi.q(builder4, bubbleMetadata2);
                    p03Var = j24Var.A;
                    if (p03Var == null) {
                        fi.u((Notification.Builder) this.c, p03Var.b);
                        return;
                    }
                    return;
                }
                bubbleMetadata2 = bubbleMetadata;
                fi.q(builder4, bubbleMetadata2);
                p03Var = j24Var.A;
                if (p03Var == null) {
                }
            }
        }
        i = 0;
        bubbleMetadata = null;
        if (i13 >= 28) {
        }
        i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
        }
    }

    public static String c(String str) {
        String a = str == null ? "" : str.trim();
        return a.isEmpty() ? "" : jp0.l(a.substring(0, a.offsetByCodePoints(0, 1)));
    }

    public static void j(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // cl7
    public final ArrayList a(kl2 kl2Var) {
        Bitmap createBitmap;
        if (((sw7) this.e) == null) {
            zzb();
        }
        if (((sw7) this.e) == null) {
            throw new pv3("Waiting for the image labeling module to be downloaded. Please wait.", 14);
        }
        Bitmap bitmap = kl2Var.a;
        vy8.h(bitmap);
        int i = kl2Var.d;
        int i2 = kl2Var.b;
        int i3 = kl2Var.c;
        if (i == 0) {
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        } else {
            Matrix matrix = new Matrix();
            matrix.postRotate(i);
            createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
        }
        try {
            sw7 sw7Var = (sw7) this.e;
            vy8.h(sw7Var);
            p44 p44Var = new p44(createBitmap);
            Parcel p = sw7Var.p();
            int i4 = iq7.a;
            p.writeStrongBinder(p44Var);
            p.writeInt(1);
            int r = d09.r(p, 20293);
            d09.q(p, 2, 4);
            p.writeInt(-1);
            d09.s(p, r);
            Parcel r2 = sw7Var.r(p, 1);
            wl8[] wl8VarArr = (wl8[]) r2.createTypedArray(wl8.CREATOR);
            r2.recycle();
            ArrayList arrayList = new ArrayList();
            for (wl8 wl8Var : wl8VarArr) {
                arrayList.add(new vi2(wl8Var.c, wl8Var.d, wl8Var.b, wl8Var.a));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new pv3("Failed to run legacy image labeler.", e);
        }
    }

    public final void b() {
        File file = (File) this.b;
        BufferedOutputStream bufferedOutputStream = (BufferedOutputStream) this.c;
        if (this.a) {
            return;
        }
        this.a = true;
        StringBuilder sb = new StringBuilder();
        while (!((ArrayList) this.d).isEmpty()) {
            sb.append(e());
        }
        try {
            k(sb.toString());
            bufferedOutputStream.flush();
            try {
                bufferedOutputStream.close();
            } catch (Throwable th) {
                FileLog.e("ChatExport: closing " + file + " failed", th);
            }
        } catch (Throwable th2) {
            try {
                bufferedOutputStream.close();
            } catch (Throwable th3) {
                FileLog.e("ChatExport: closing " + file + " failed", th3);
            }
            throw th2;
        }
    }

    public final String d() {
        ArrayList arrayList = (ArrayList) this.d;
        StringBuilder sb = new StringBuilder(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append(' ');
        }
        return sb.toString();
    }

    public final String e() {
        ArrayList arrayList = (ArrayList) this.d;
        if (arrayList.isEmpty()) {
            return "";
        }
        lp0 lp0Var = (lp0) nv1.h(1, arrayList);
        StringBuilder sb = new StringBuilder();
        if (lp0Var.b) {
            sb.append('\n');
            sb.append(d());
        }
        sb.append("</");
        sb.append(lp0Var.a);
        sb.append('>');
        if (lp0Var.b) {
            sb.append('\n');
        }
        return sb.toString();
    }

    public final String f(String str) {
        return h("div", mp0.e("class", str));
    }

    public final String g(int i, String str, dp0 dp0Var) {
        StringBuilder sb = new StringBuilder(h("div", mp0.e("class", "message service", "id", "message" + i)));
        sb.append(f("body details"));
        sb.append(str);
        sb.append(e());
        if (dp0Var != null && !((xo0) dp0Var.b.c).a.isEmpty()) {
            lk lkVar = new lk();
            vo0 vo0Var = ((mp0) this.e).d;
            lkVar.a = vo0Var.e;
            lkVar.c = vo0Var.c;
            lkVar.d = vo0Var.d;
            lkVar.b = (byte) 60;
            sb.append(f("userpic_wrap"));
            sb.append(i(lkVar));
            sb.append(e());
        }
        sb.append(e());
        return sb.toString();
    }

    public final String h(String str, TreeMap treeMap) {
        lp0 lp0Var = new lp0();
        lp0Var.b = true;
        lp0Var.a = str;
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (Map.Entry entry : treeMap.entrySet()) {
            String str2 = (String) entry.getKey();
            if ("inline".equals(str2)) {
                lp0Var.b = false;
            } else if ("empty".equals(str2)) {
                z = true;
            } else {
                sb.append(' ');
                sb.append(str2);
                sb.append("=\"");
                sb.append(jp0.l((String) entry.getValue()));
                sb.append('\"');
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (lp0Var.b) {
            sb2.append('\n');
            sb2.append(d());
        }
        sb2.append('<');
        sb2.append(str);
        sb2.append((CharSequence) sb);
        sb2.append(z ? "/" : "");
        sb2.append('>');
        if (lp0Var.b) {
            sb2.append('\n');
        }
        if (!z) {
            ((ArrayList) this.d).add(lp0Var);
        }
        return sb2.toString();
    }

    public final String i(lk lkVar) {
        String str = ((int) lkVar.b) + "px";
        String str2 = "width: " + str + "; height: " + str;
        StringBuilder sb = new StringBuilder(h("div", mp0.e("class", "userpic userpic" + (lkVar.a + 1), "style", str2)));
        if (((String) lkVar.e).isEmpty()) {
            sb.append(h("div", mp0.e("class", "initials", "style", "line-height: ".concat(str))));
        } else {
            sb.append(h("div", mp0.e("class", "initials", "style", "line-height: ".concat(str), "title", (String) lkVar.e)));
        }
        sb.append(c(lkVar.c));
        sb.append(c(lkVar.d));
        sb.append(e());
        sb.append(e());
        return sb.toString();
    }

    public final void k(String str) {
        if (str.isEmpty()) {
            return;
        }
        ((BufferedOutputStream) this.c).write(str.getBytes(StandardCharsets.UTF_8));
    }

    @Override // cl7
    public final void zzb() {
        sf8 z28Var;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((sw7) this.e) == null) {
            try {
                IBinder b = mm1.c(context, mm1.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = i88.b;
                if (b == null) {
                    z28Var = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    z28Var = queryLocalInterface instanceof sf8 ? (sf8) queryLocalInterface : new z28(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                }
                sw7 x = ((z28) z28Var).x(new p44(context), (kw8) this.c);
                this.e = x;
                if (x != null || this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                xp4.a(context);
                this.a = true;
            } catch (RemoteException e) {
                throw new pv3("Failed to create legacy image labeler.", e);
            } catch (km1 e2) {
                if (str.equals("com.google.android.gms.vision.dynamite")) {
                    throw new pv3("Failed to load deprecated vision dynamite module.", e2);
                }
                if (this.a) {
                    return;
                }
                Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                xp4.a(context);
                this.a = true;
            }
        }
    }

    @Override // cl7
    public final void zzc() {
        sw7 sw7Var = (sw7) this.e;
        if (sw7Var != null) {
            try {
                sw7Var.t(sw7Var.p(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public n50(Context context, zi2 zi2Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new kw8(zi2Var.a, 1, -1, 1);
        k82.b.getClass();
        this.d = w82.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public n50(xs1 xs1Var, t02 t02Var, qg6 qg6Var, do9 do9Var, boolean z) {
        this.b = xs1Var;
        this.c = t02Var;
        this.d = qg6Var;
        this.e = do9Var;
        this.a = z;
    }

    public n50(mp0 mp0Var, File file) {
        this.e = mp0Var;
        this.d = new ArrayList();
        this.b = file;
        this.c = new BufferedOutputStream(new FileOutputStream(file), ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait);
        k("<!DOCTYPE html>" + h("html", mp0.e(new String[0])) + h("head", mp0.e(new String[0])) + h("meta", mp0.e("charset", "utf-8", "empty", "")) + h("title", mp0.e("inline", "")) + "Exported Data" + e() + h("meta", mp0.e("content", "width=device-width, initial-scale=1.0", "name", "viewport", "empty", "")) + h("link", mp0.e("href", "css/style.css", "rel", "stylesheet", "empty", "")) + h("script", mp0.e("src", "js/script.js", "type", "text/javascript")) + e() + e() + h("body", mp0.e("onload", "CheckLocation();")) + f("page_wrap"));
    }
}
