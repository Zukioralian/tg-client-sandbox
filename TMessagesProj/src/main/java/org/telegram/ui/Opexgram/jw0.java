package org.telegram.ui.Opexgram;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.telegram.tgnet.ConnectionsManager;

public abstract class jw0 {
    public static final AtomicInteger a = new AtomicInteger((int) SystemClock.elapsedRealtime());

    /* JADX WARN: Can't wrap try/catch for region: R(75:0|1|(3:2|3|(1:5))|233|7|8|(3:209|210|(73:212|(66:214|(1:216)|11|(1:13)|14|(1:16)|17|(57:19|(1:195)|23|(1:25)|26|(1:28)(2:185|(1:190)(1:189))|29|(1:31)|32|(1:34)(5:173|(1:175)|176|(1:178)(1:184)|(1:180)(2:181|(1:183)))|35|(1:37)(6:152|(4:155|(2:162|163)(1:165)|164|153)|168|169|(1:171)|172)|38|(1:40)(1:151)|(1:42)|43|(39:147|148|(1:49)|50|(1:52)|53|(33:138|(1:142)|(1:57)|58|(29:133|(1:137)|(1:62)|63|(25:130|(1:132)|(1:67)|68|(21:126|127|(1:72)|73|(3:116|117|(18:119|(1:121)|122|(1:77)|78|(4:80|81|82|(2:84|(12:86|(3:88|(1:91)|92)|93|(1:95)|96|(1:98)|99|(1:101)|102|(1:104)|105|106)(2:108|109))(2:110|111))|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)(2:123|124))|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|45|(39:143|144|(0)|50|(0)|53|(0)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|47|(0)|50|(0)|53|(0)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|196|(2:204|205)|(1:203)|23|(0)|26|(0)(0)|29|(0)|32|(0)(0)|35|(0)(0)|38|(0)(0)|(0)|43|(0)|45|(0)|47|(0)|50|(0)|53|(0)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)|217|(69:219|(1:221)|11|(0)|14|(0)|17|(0)|196|(1:198)|204|205|(1:201)|203|23|(0)|26|(0)(0)|29|(0)|32|(0)(0)|35|(0)(0)|38|(0)(0)|(0)|43|(0)|45|(0)|47|(0)|50|(0)|53|(0)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106)(1:229)|222|(3:224|(1:226)(1:228)|227)|11|(0)|14|(0)|17|(0)|196|(0)|204|205|(0)|203|23|(0)|26|(0)(0)|29|(0)|32|(0)(0)|35|(0)(0)|38|(0)(0)|(0)|43|(0)|45|(0)|47|(0)|50|(0)|53|(0)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106))|10|11|(0)|14|(0)|17|(0)|196|(0)|204|205|(0)|203|23|(0)|26|(0)(0)|29|(0)|32|(0)(0)|35|(0)(0)|38|(0)(0)|(0)|43|(0)|45|(0)|47|(0)|50|(0)|53|(0)|55|(0)|58|(0)|60|(0)|63|(0)|65|(0)|68|(0)|70|(0)|73|(0)|75|(0)|78|(0)|115|(0)|93|(0)|96|(0)|99|(0)|102|(0)|105|106) */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0156, code lost:

        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0157, code lost:

        android.util.Log.w("FirebaseMessaging", "Couldn't get own application info: " + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001a, code lost:

        if (r0 != null) goto L7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0423 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0303 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0503  */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v146 */
    /* JADX WARN: Type inference failed for: r0v147 */
    /* JADX WARN: Type inference failed for: r0v94, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ni3 a(FirebaseMessagingService firebaseMessagingService, zd7 zd7Var) {
        try {
        Bundle bundle;
        String string;
        String packageName;
        PackageManager packageManager;
        String o;
        String o2;
        String q;
        int i;
        String q2;
        Uri defaultUri = null;
        String q3;
        Intent launchIntentForPackage = null;
        PendingIntent activity = null;
        PendingIntent broadcast = null;
        String q4;
        Integer valueOf = null;
        String q5;
        Integer m;
        Integer m2;
        Integer m3;
        String q6;
        Long valueOf2 = null;
        JSONArray n;
        long[] jArr;
        JSONArray n2;
        int[] iArr;
        int r0;
        String q7;
        int i2;
        try {
            ApplicationInfo applicationInfo = firebaseMessagingService.getPackageManager().getApplicationInfo(firebaseMessagingService.getPackageName(), ConnectionsManager.RequestFlagNeedQuickAck);
            if (applicationInfo != null) {
                bundle = applicationInfo.metaData;
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("FirebaseMessaging", "Couldn't get own application info: " + e);
        }
        bundle = Bundle.EMPTY;
        Bundle bundle2 = bundle;
        String q8 = zd7Var.q("gcm.n.android_channel_id");
        int i3 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            if (firebaseMessagingService.getPackageManager().getApplicationInfo(firebaseMessagingService.getPackageName(), 0).targetSdkVersion >= 26) {
                NotificationManager notificationManager = (NotificationManager) firebaseMessagingService.getSystemService(NotificationManager.class);
                if (!TextUtils.isEmpty(q8)) {
                    if (notificationManager.getNotificationChannel(q8) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel requested (" + q8 + ") has not been created by the app. Manifest configuration, or default, value will be used.");
                    }
                    packageName = firebaseMessagingService.getPackageName();
                    Resources resources = firebaseMessagingService.getResources();
                    packageManager = firebaseMessagingService.getPackageManager();
                    j24 j24Var = new j24(firebaseMessagingService, q8);
                    o = zd7Var.o(resources, packageName, "gcm.n.title");
                    if (!TextUtils.isEmpty(o)) {
                        j24Var.e(o);
                    }
                    o2 = zd7Var.o(resources, packageName, "gcm.n.body");
                    if (!TextUtils.isEmpty(o2)) {
                        j24Var.d(o2);
                        e24 e24Var = new e24((byte) 0);
                        e24Var.f = j24.c(o2);
                        j24Var.j(e24Var);
                    }
                    q = zd7Var.q("gcm.n.icon");
                    if (!TextUtils.isEmpty(q)) {
                        i = resources.getIdentifier(q, "drawable", packageName);
                        if ((i == 0 || !b(resources, i)) && ((i = resources.getIdentifier(q, "mipmap", packageName)) == 0 || !b(resources, i))) {
                            Log.w("FirebaseMessaging", "Icon resource " + q + " not found. Notification will use default icon.");
                        }
                        Notification notification = j24Var.F;
                        notification.icon = i;
                        q2 = zd7Var.q("gcm.n.sound2");
                        if (TextUtils.isEmpty(q2)) {
                            q2 = zd7Var.q("gcm.n.sound");
                        }
                        if (TextUtils.isEmpty(q2)) {
                            defaultUri = null;
                        } else if ("default".equals(q2) || resources.getIdentifier(q2, "raw", packageName) == 0) {
                            defaultUri = RingtoneManager.getDefaultUri(2);
                        } else {
                            defaultUri = Uri.parse("android.resource://" + packageName + "/raw/" + q2);
                        }
                        if (defaultUri != null) {
                            notification.sound = defaultUri;
                            notification.audioStreamType = -1;
                            notification.audioAttributes = i24.a(i24.e(i24.c(i24.b(), 4), 5));
                        }
                        q3 = zd7Var.q("gcm.n.click_action");
                        if (TextUtils.isEmpty(q3)) {
                            String q9 = zd7Var.q("gcm.n.link_android");
                            if (TextUtils.isEmpty(q9)) {
                                q9 = zd7Var.q("gcm.n.link");
                            }
                            Uri parse = !TextUtils.isEmpty(q9) ? Uri.parse(q9) : null;
                            if (parse != null) {
                                launchIntentForPackage = new Intent("android.intent.action.VIEW");
                                launchIntentForPackage.setPackage(packageName);
                                launchIntentForPackage.setData(parse);
                            } else {
                                launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageName);
                                if (launchIntentForPackage == null) {
                                    Log.w("FirebaseMessaging", "No activity found to launch app");
                                }
                            }
                        } else {
                            launchIntentForPackage = new Intent(q3);
                            launchIntentForPackage.setPackage(packageName);
                            launchIntentForPackage.setFlags(268435456);
                        }
                        AtomicInteger atomicInteger = a;
                        if (launchIntentForPackage == null) {
                            activity = null;
                        } else {
                            launchIntentForPackage.addFlags(ConnectionsManager.FileTypeFile);
                            Bundle bundle3 = (Bundle) zd7Var.a;
                            Bundle bundle4 = new Bundle(bundle3);
                            for (String str : bundle3.keySet()) {
                                if (str.startsWith("google.c.") || str.startsWith("gcm.n.") || str.startsWith("gcm.notification.")) {
                                    bundle4.remove(str);
                                }
                            }
                            launchIntentForPackage.putExtras(bundle4);
                            if (zd7Var.k("google.c.a.e")) {
                                launchIntentForPackage.putExtra("gcm.n.analytics_data", zd7Var.u());
                            }
                            activity = PendingIntent.getActivity(firebaseMessagingService, atomicInteger.incrementAndGet(), launchIntentForPackage, 1140850688);
                        }
                        j24Var.g = activity;
                        broadcast = !zd7Var.k("google.c.a.e") ? null : PendingIntent.getBroadcast(firebaseMessagingService, atomicInteger.incrementAndGet(), new Intent("com.google.android.c2dm.intent.RECEIVE").setPackage(firebaseMessagingService.getPackageName()).putExtra("wrapped_intent", new Intent("com.google.firebase.messaging.NOTIFICATION_DISMISS").putExtras(zd7Var.u())), 1140850688);
                        if (broadcast != null) {
                            notification.deleteIntent = broadcast;
                        }
                        q4 = zd7Var.q("gcm.n.color");
                        if (!TextUtils.isEmpty(q4)) {
                            try {
                                valueOf = Integer.valueOf(Color.parseColor(q4));
                            } catch (IllegalArgumentException unused) {
                                Log.w("FirebaseMessaging", "Color is invalid: " + q4 + ". Notification will use default color.");
                            }
                            if (valueOf != null) {
                                j24Var.w = valueOf.intValue();
                            }
                            j24Var.f(16, !zd7Var.k("gcm.n.sticky"));
                            j24Var.t = zd7Var.k("gcm.n.local_only");
                            q5 = zd7Var.q("gcm.n.ticker");
                            if (q5 != null) {
                                j24Var.l(q5);
                            }
                            m = zd7Var.m("gcm.n.notification_priority");
                            if (m != null) {
                                if (m.intValue() < -2 || m.intValue() > 2) {
                                    Log.w("FirebaseMessaging", "notificationPriority is invalid " + m + ". Skipping setting notificationPriority.");
                                }
                                if (m != null) {
                                    j24Var.j = m.intValue();
                                }
                                m2 = zd7Var.m("gcm.n.visibility");
                                if (m2 != null) {
                                    if (m2.intValue() < -1 || m2.intValue() > 1) {
                                        Log.w("NotificationParams", "visibility is invalid: " + m2 + ". Skipping setting visibility.");
                                    }
                                    if (m2 != null) {
                                        j24Var.x = m2.intValue();
                                    }
                                    m3 = zd7Var.m("gcm.n.notification_count");
                                    if (m3 != null) {
                                        if (m3.intValue() < 0) {
                                            Log.w("FirebaseMessaging", "notificationCount is invalid: " + m3 + ". Skipping setting notificationCount.");
                                        }
                                        if (m3 != null) {
                                            j24Var.i = m3.intValue();
                                        }
                                        q6 = zd7Var.q("gcm.n.event_time");
                                        if (!TextUtils.isEmpty(q6)) {
                                            try {
                                                valueOf2 = Long.valueOf(Long.parseLong(q6));
                                            } catch (NumberFormatException unused2) {
                                                Log.w("NotificationParams", "Couldn't parse value of " + zd7.B("gcm.n.event_time") + "(" + q6 + ") into a long");
                                            }
                                            if (valueOf2 != null) {
                                                j24Var.k = true;
                                                notification.when = valueOf2.longValue();
                                            }
                                            n = zd7Var.n("gcm.n.vibrate_timings");
                                            if (n != null) {
                                                try { if (false) OpexgramThrow.declare(JSONException.class);
                                                } catch (NumberFormatException | JSONException unused3) {
                                                    Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + n + ". Skipping setting vibrateTimings.");
                                                }
                                                if (n.length() <= 1) {
                                                    throw new JSONException("vibrateTimings have invalid length");
                                                }
                                                int length = n.length();
                                                jArr = new long[length];
                                                for (int i4 = 0; i4 < length; i4++) {
                                                    jArr[i4] = n.optLong(i4);
                                                }
                                                if (jArr != null) {
                                                    notification.vibrate = jArr;
                                                }
                                                n2 = zd7Var.n("gcm.n.light_settings");
                                                if (n2 != null) {
                                                    int[] iArr2 = new int[3];
                                                    try { if (false) OpexgramThrow.declare(JSONException.class);
                                                    } catch (IllegalArgumentException e2) {
                                                        Log.w("NotificationParams", "LightSettings is invalid: " + n2 + ". " + e2.getMessage() + ". Skipping setting LightSettings");
                                                    } catch (JSONException unused4) {
                                                        Log.w("NotificationParams", "LightSettings is invalid: " + n2 + ". Skipping setting LightSettings");
                                                    }
                                                    if (n2.length() != 3) {
                                                        throw new JSONException("lightSettings don't have all three fields");
                                                    }
                                                    int parseColor = Color.parseColor(n2.optString(0));
                                                    if (parseColor == -16777216) {
                                                        throw new IllegalArgumentException("Transparent color is invalid");
                                                    }
                                                    iArr2[0] = parseColor;
                                                    iArr2[1] = n2.optInt(1);
                                                    iArr2[2] = n2.optInt(2);
                                                    iArr = iArr2;
                                                    if (iArr != null) {
                                                        int i5 = iArr[0];
                                                        int i6 = iArr[1];
                                                        int i7 = iArr[2];
                                                        notification.ledARGB = i5;
                                                        notification.ledOnMS = i6;
                                                        notification.ledOffMS = i7;
                                                        if (i6 != 0 && i7 != 0) {
                                                            i3 = 1;
                                                        }
                                                        notification.flags = (notification.flags & (-2)) | i3;
                                                    }
                                                    boolean k = zd7Var.k("gcm.n.default_sound");
                                                    int z = k ? 1 : 0;
                                                    if (zd7Var.k("gcm.n.default_vibrate_timings")) {
                                                        z = (k ? 1 : 0) | 2;
                                                    }
                                                    r0 = z;
                                                    if (zd7Var.k("gcm.n.default_light_settings")) {
                                                        r0 = z | 4;
                                                    }
                                                    notification.defaults = r0;
                                                    if ((r0 & 4) != 0) {
                                                        notification.flags |= 1;
                                                    }
                                                    q7 = zd7Var.q("gcm.n.tag");
                                                    if (TextUtils.isEmpty(q7)) {
                                                        q7 = "FCM-Notification:" + SystemClock.uptimeMillis();
                                                    }
                                                    return new ni3((Object) j24Var, (Object) q7, (byte) 17);
                                                }
                                                iArr = null;
                                                if (iArr != null) {
                                                }
                                                boolean k2 = zd7Var.k("gcm.n.default_sound");
                                                int z2 = k2 ? 1 : 0;
                                                if (zd7Var.k("gcm.n.default_vibrate_timings")) {
                                                }
                                                r0 = z2;
                                                if (zd7Var.k("gcm.n.default_light_settings")) {
                                                }
                                                notification.defaults = r0;
                                                if ((r0 & 4) != 0) {
                                                }
                                                q7 = zd7Var.q("gcm.n.tag");
                                                if (TextUtils.isEmpty(q7)) {
                                                }
                                                return new ni3((Object) j24Var, (Object) q7, (byte) 17);
                                            }
                                            jArr = null;
                                            if (jArr != null) {
                                            }
                                            n2 = zd7Var.n("gcm.n.light_settings");
                                            if (n2 != null) {
                                            }
                                            iArr = null;
                                            if (iArr != null) {
                                            }
                                            boolean k22 = zd7Var.k("gcm.n.default_sound");
                                            int z22 = k22 ? 1 : 0;
                                            if (zd7Var.k("gcm.n.default_vibrate_timings")) {
                                            }
                                            r0 = z22;
                                            if (zd7Var.k("gcm.n.default_light_settings")) {
                                            }
                                            notification.defaults = r0;
                                            if ((r0 & 4) != 0) {
                                            }
                                            q7 = zd7Var.q("gcm.n.tag");
                                            if (TextUtils.isEmpty(q7)) {
                                            }
                                            return new ni3((Object) j24Var, (Object) q7, (byte) 17);
                                        }
                                        valueOf2 = null;
                                        if (valueOf2 != null) {
                                        }
                                        n = zd7Var.n("gcm.n.vibrate_timings");
                                        if (n != null) {
                                        }
                                        jArr = null;
                                        if (jArr != null) {
                                        }
                                        n2 = zd7Var.n("gcm.n.light_settings");
                                        if (n2 != null) {
                                        }
                                        iArr = null;
                                        if (iArr != null) {
                                        }
                                        boolean k222 = zd7Var.k("gcm.n.default_sound");
                                        int z222 = k222 ? 1 : 0;
                                        if (zd7Var.k("gcm.n.default_vibrate_timings")) {
                                        }
                                        r0 = z222;
                                        if (zd7Var.k("gcm.n.default_light_settings")) {
                                        }
                                        notification.defaults = r0;
                                        if ((r0 & 4) != 0) {
                                        }
                                        q7 = zd7Var.q("gcm.n.tag");
                                        if (TextUtils.isEmpty(q7)) {
                                        }
                                        return new ni3((Object) j24Var, (Object) q7, (byte) 17);
                                    }
                                    m3 = null;
                                    if (m3 != null) {
                                    }
                                    q6 = zd7Var.q("gcm.n.event_time");
                                    if (!TextUtils.isEmpty(q6)) {
                                    }
                                    valueOf2 = null;
                                    if (valueOf2 != null) {
                                    }
                                    n = zd7Var.n("gcm.n.vibrate_timings");
                                    if (n != null) {
                                    }
                                    jArr = null;
                                    if (jArr != null) {
                                    }
                                    n2 = zd7Var.n("gcm.n.light_settings");
                                    if (n2 != null) {
                                    }
                                    iArr = null;
                                    if (iArr != null) {
                                    }
                                    boolean k2222 = zd7Var.k("gcm.n.default_sound");
                                    int z2222 = k2222 ? 1 : 0;
                                    if (zd7Var.k("gcm.n.default_vibrate_timings")) {
                                    }
                                    r0 = z2222;
                                    if (zd7Var.k("gcm.n.default_light_settings")) {
                                    }
                                    notification.defaults = r0;
                                    if ((r0 & 4) != 0) {
                                    }
                                    q7 = zd7Var.q("gcm.n.tag");
                                    if (TextUtils.isEmpty(q7)) {
                                    }
                                    return new ni3((Object) j24Var, (Object) q7, (byte) 17);
                                }
                                m2 = null;
                                if (m2 != null) {
                                }
                                m3 = zd7Var.m("gcm.n.notification_count");
                                if (m3 != null) {
                                }
                                m3 = null;
                                if (m3 != null) {
                                }
                                q6 = zd7Var.q("gcm.n.event_time");
                                if (!TextUtils.isEmpty(q6)) {
                                }
                                valueOf2 = null;
                                if (valueOf2 != null) {
                                }
                                n = zd7Var.n("gcm.n.vibrate_timings");
                                if (n != null) {
                                }
                                jArr = null;
                                if (jArr != null) {
                                }
                                n2 = zd7Var.n("gcm.n.light_settings");
                                if (n2 != null) {
                                }
                                iArr = null;
                                if (iArr != null) {
                                }
                                boolean k22222 = zd7Var.k("gcm.n.default_sound");
                                int z22222 = k22222 ? 1 : 0;
                                if (zd7Var.k("gcm.n.default_vibrate_timings")) {
                                }
                                r0 = z22222;
                                if (zd7Var.k("gcm.n.default_light_settings")) {
                                }
                                notification.defaults = r0;
                                if ((r0 & 4) != 0) {
                                }
                                q7 = zd7Var.q("gcm.n.tag");
                                if (TextUtils.isEmpty(q7)) {
                                }
                                return new ni3((Object) j24Var, (Object) q7, (byte) 17);
                            }
                            m = null;
                            if (m != null) {
                            }
                            m2 = zd7Var.m("gcm.n.visibility");
                            if (m2 != null) {
                            }
                            m2 = null;
                            if (m2 != null) {
                            }
                            m3 = zd7Var.m("gcm.n.notification_count");
                            if (m3 != null) {
                            }
                            m3 = null;
                            if (m3 != null) {
                            }
                            q6 = zd7Var.q("gcm.n.event_time");
                            if (!TextUtils.isEmpty(q6)) {
                            }
                            valueOf2 = null;
                            if (valueOf2 != null) {
                            }
                            n = zd7Var.n("gcm.n.vibrate_timings");
                            if (n != null) {
                            }
                            jArr = null;
                            if (jArr != null) {
                            }
                            n2 = zd7Var.n("gcm.n.light_settings");
                            if (n2 != null) {
                            }
                            iArr = null;
                            if (iArr != null) {
                            }
                            boolean k222222 = zd7Var.k("gcm.n.default_sound");
                            int z222222 = k222222 ? 1 : 0;
                            if (zd7Var.k("gcm.n.default_vibrate_timings")) {
                            }
                            r0 = z222222;
                            if (zd7Var.k("gcm.n.default_light_settings")) {
                            }
                            notification.defaults = r0;
                            if ((r0 & 4) != 0) {
                            }
                            q7 = zd7Var.q("gcm.n.tag");
                            if (TextUtils.isEmpty(q7)) {
                            }
                            return new ni3((Object) j24Var, (Object) q7, (byte) 17);
                        }
                        i2 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                        if (i2 != 0) {
                            try {
                                valueOf = Integer.valueOf(firebaseMessagingService.getColor(i2));
                            } catch (Resources.NotFoundException unused5) {
                                Log.w("FirebaseMessaging", "Cannot find the color resource referenced in AndroidManifest.");
                            }
                            if (valueOf != null) {
                            }
                            j24Var.f(16, !zd7Var.k("gcm.n.sticky"));
                            j24Var.t = zd7Var.k("gcm.n.local_only");
                            q5 = zd7Var.q("gcm.n.ticker");
                            if (q5 != null) {
                            }
                            m = zd7Var.m("gcm.n.notification_priority");
                            if (m != null) {
                            }
                            m = null;
                            if (m != null) {
                            }
                            m2 = zd7Var.m("gcm.n.visibility");
                            if (m2 != null) {
                            }
                            m2 = null;
                            if (m2 != null) {
                            }
                            m3 = zd7Var.m("gcm.n.notification_count");
                            if (m3 != null) {
                            }
                            m3 = null;
                            if (m3 != null) {
                            }
                            q6 = zd7Var.q("gcm.n.event_time");
                            if (!TextUtils.isEmpty(q6)) {
                            }
                            valueOf2 = null;
                            if (valueOf2 != null) {
                            }
                            n = zd7Var.n("gcm.n.vibrate_timings");
                            if (n != null) {
                            }
                            jArr = null;
                            if (jArr != null) {
                            }
                            n2 = zd7Var.n("gcm.n.light_settings");
                            if (n2 != null) {
                            }
                            iArr = null;
                            if (iArr != null) {
                            }
                            boolean k2222222 = zd7Var.k("gcm.n.default_sound");
                            int z2222222 = k2222222 ? 1 : 0;
                            if (zd7Var.k("gcm.n.default_vibrate_timings")) {
                            }
                            r0 = z2222222;
                            if (zd7Var.k("gcm.n.default_light_settings")) {
                            }
                            notification.defaults = r0;
                            if ((r0 & 4) != 0) {
                            }
                            q7 = zd7Var.q("gcm.n.tag");
                            if (TextUtils.isEmpty(q7)) {
                            }
                            return new ni3((Object) j24Var, (Object) q7, (byte) 17);
                        }
                        valueOf = null;
                        if (valueOf != null) {
                        }
                        j24Var.f(16, !zd7Var.k("gcm.n.sticky"));
                        j24Var.t = zd7Var.k("gcm.n.local_only");
                        q5 = zd7Var.q("gcm.n.ticker");
                        if (q5 != null) {
                        }
                        m = zd7Var.m("gcm.n.notification_priority");
                        if (m != null) {
                        }
                        m = null;
                        if (m != null) {
                        }
                        m2 = zd7Var.m("gcm.n.visibility");
                        if (m2 != null) {
                        }
                        m2 = null;
                        if (m2 != null) {
                        }
                        m3 = zd7Var.m("gcm.n.notification_count");
                        if (m3 != null) {
                        }
                        m3 = null;
                        if (m3 != null) {
                        }
                        q6 = zd7Var.q("gcm.n.event_time");
                        if (!TextUtils.isEmpty(q6)) {
                        }
                        valueOf2 = null;
                        if (valueOf2 != null) {
                        }
                        n = zd7Var.n("gcm.n.vibrate_timings");
                        if (n != null) {
                        }
                        jArr = null;
                        if (jArr != null) {
                        }
                        n2 = zd7Var.n("gcm.n.light_settings");
                        if (n2 != null) {
                        }
                        iArr = null;
                        if (iArr != null) {
                        }
                        boolean k22222222 = zd7Var.k("gcm.n.default_sound");
                        int z22222222 = k22222222 ? 1 : 0;
                        if (zd7Var.k("gcm.n.default_vibrate_timings")) {
                        }
                        r0 = z22222222;
                        if (zd7Var.k("gcm.n.default_light_settings")) {
                        }
                        notification.defaults = r0;
                        if ((r0 & 4) != 0) {
                        }
                        q7 = zd7Var.q("gcm.n.tag");
                        if (TextUtils.isEmpty(q7)) {
                        }
                        return new ni3((Object) j24Var, (Object) q7, (byte) 17);
                    }
                    i = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                    if (i != 0 || !b(resources, i)) {
                        i = packageManager.getApplicationInfo(packageName, 0).icon;
                    }
                    if (i != 0 || !b(resources, i)) {
                        i = 17301651;
                    }
                    Notification notification2 = j24Var.F;
                    notification2.icon = i;
                    q2 = zd7Var.q("gcm.n.sound2");
                    if (TextUtils.isEmpty(q2)) {
                    }
                    if (TextUtils.isEmpty(q2)) {
                    }
                    if (defaultUri != null) {
                    }
                    q3 = zd7Var.q("gcm.n.click_action");
                    if (TextUtils.isEmpty(q3)) {
                    }
                    AtomicInteger atomicInteger2 = a;
                    if (launchIntentForPackage == null) {
                    }
                    j24Var.g = activity;
                    if (!zd7Var.k("google.c.a.e")) {
                    }
                    if (broadcast != null) {
                    }
                    q4 = zd7Var.q("gcm.n.color");
                    if (!TextUtils.isEmpty(q4)) {
                    }
                    i2 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i2 != 0) {
                    }
                    valueOf = null;
                    if (valueOf != null) {
                    }
                    j24Var.f(16, !zd7Var.k("gcm.n.sticky"));
                    j24Var.t = zd7Var.k("gcm.n.local_only");
                    q5 = zd7Var.q("gcm.n.ticker");
                    if (q5 != null) {
                    }
                    m = zd7Var.m("gcm.n.notification_priority");
                    if (m != null) {
                    }
                    m = null;
                    if (m != null) {
                    }
                    m2 = zd7Var.m("gcm.n.visibility");
                    if (m2 != null) {
                    }
                    m2 = null;
                    if (m2 != null) {
                    }
                    m3 = zd7Var.m("gcm.n.notification_count");
                    if (m3 != null) {
                    }
                    m3 = null;
                    if (m3 != null) {
                    }
                    q6 = zd7Var.q("gcm.n.event_time");
                    if (!TextUtils.isEmpty(q6)) {
                    }
                    valueOf2 = null;
                    if (valueOf2 != null) {
                    }
                    n = zd7Var.n("gcm.n.vibrate_timings");
                    if (n != null) {
                    }
                    jArr = null;
                    if (jArr != null) {
                    }
                    n2 = zd7Var.n("gcm.n.light_settings");
                    if (n2 != null) {
                    }
                    iArr = null;
                    if (iArr != null) {
                    }
                    boolean k222222222 = zd7Var.k("gcm.n.default_sound");
                    int z222222222 = k222222222 ? 1 : 0;
                    if (zd7Var.k("gcm.n.default_vibrate_timings")) {
                    }
                    r0 = z222222222;
                    if (zd7Var.k("gcm.n.default_light_settings")) {
                    }
                    notification2.defaults = r0;
                    if ((r0 & 4) != 0) {
                    }
                    q7 = zd7Var.q("gcm.n.tag");
                    if (TextUtils.isEmpty(q7)) {
                    }
                    return new ni3((Object) j24Var, (Object) q7, (byte) 17);
                }
                q8 = bundle2.getString("com.google.firebase.messaging.default_notification_channel_id");
                if (!TextUtils.isEmpty(q8)) {
                    if (notificationManager.getNotificationChannel(q8) == null) {
                        Log.w("FirebaseMessaging", "Notification Channel set in AndroidManifest.xml has not been created by the app. Default value will be used.");
                    }
                    packageName = firebaseMessagingService.getPackageName();
                    Resources resources2 = firebaseMessagingService.getResources();
                    packageManager = firebaseMessagingService.getPackageManager();
                    j24 j24Var2 = new j24(firebaseMessagingService, q8);
                    o = zd7Var.o(resources2, packageName, "gcm.n.title");
                    if (!TextUtils.isEmpty(o)) {
                    }
                    o2 = zd7Var.o(resources2, packageName, "gcm.n.body");
                    if (!TextUtils.isEmpty(o2)) {
                    }
                    q = zd7Var.q("gcm.n.icon");
                    if (!TextUtils.isEmpty(q)) {
                    }
                    i = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                    if (i != 0) {
                    }
                    i = packageManager.getApplicationInfo(packageName, 0).icon;
                    if (i != 0) {
                    }
                    i = 17301651;
                    Notification notification22 = j24Var2.F;
                    notification22.icon = i;
                    q2 = zd7Var.q("gcm.n.sound2");
                    if (TextUtils.isEmpty(q2)) {
                    }
                    if (TextUtils.isEmpty(q2)) {
                    }
                    if (defaultUri != null) {
                    }
                    q3 = zd7Var.q("gcm.n.click_action");
                    if (TextUtils.isEmpty(q3)) {
                    }
                    AtomicInteger atomicInteger22 = a;
                    if (launchIntentForPackage == null) {
                    }
                    j24Var2.g = activity;
                    if (!zd7Var.k("google.c.a.e")) {
                    }
                    if (broadcast != null) {
                    }
                    q4 = zd7Var.q("gcm.n.color");
                    if (!TextUtils.isEmpty(q4)) {
                    }
                    i2 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                    if (i2 != 0) {
                    }
                    valueOf = null;
                    if (valueOf != null) {
                    }
                    j24Var2.f(16, !zd7Var.k("gcm.n.sticky"));
                    j24Var2.t = zd7Var.k("gcm.n.local_only");
                    q5 = zd7Var.q("gcm.n.ticker");
                    if (q5 != null) {
                    }
                    m = zd7Var.m("gcm.n.notification_priority");
                    if (m != null) {
                    }
                    m = null;
                    if (m != null) {
                    }
                    m2 = zd7Var.m("gcm.n.visibility");
                    if (m2 != null) {
                    }
                    m2 = null;
                    if (m2 != null) {
                    }
                    m3 = zd7Var.m("gcm.n.notification_count");
                    if (m3 != null) {
                    }
                    m3 = null;
                    if (m3 != null) {
                    }
                    q6 = zd7Var.q("gcm.n.event_time");
                    if (!TextUtils.isEmpty(q6)) {
                    }
                    valueOf2 = null;
                    if (valueOf2 != null) {
                    }
                    n = zd7Var.n("gcm.n.vibrate_timings");
                    if (n != null) {
                    }
                    jArr = null;
                    if (jArr != null) {
                    }
                    n2 = zd7Var.n("gcm.n.light_settings");
                    if (n2 != null) {
                    }
                    iArr = null;
                    if (iArr != null) {
                    }
                    boolean k2222222222 = zd7Var.k("gcm.n.default_sound");
                    int z2222222222 = k2222222222 ? 1 : 0;
                    if (zd7Var.k("gcm.n.default_vibrate_timings")) {
                    }
                    r0 = z2222222222;
                    if (zd7Var.k("gcm.n.default_light_settings")) {
                    }
                    notification22.defaults = r0;
                    if ((r0 & 4) != 0) {
                    }
                    q7 = zd7Var.q("gcm.n.tag");
                    if (TextUtils.isEmpty(q7)) {
                    }
                    return new ni3((Object) j24Var2, (Object) q7, (byte) 17);
                }
                Log.w("FirebaseMessaging", "Missing Default Notification Channel metadata in AndroidManifest. Default value will be used.");
                q8 = "fcm_fallback_notification_channel";
                if (notificationManager.getNotificationChannel("fcm_fallback_notification_channel") == null) {
                    int identifier = firebaseMessagingService.getResources().getIdentifier("fcm_fallback_notification_channel_label", "string", firebaseMessagingService.getPackageName());
                    if (identifier == 0) {
                        Log.e("FirebaseMessaging", "String resource \"fcm_fallback_notification_channel_label\" is not found. Using default string channel name.");
                        string = "Misc";
                    } else {
                        string = firebaseMessagingService.getString(identifier);
                    }
                    notificationManager.createNotificationChannel(new NotificationChannel("fcm_fallback_notification_channel", string, 3));
                }
                packageName = firebaseMessagingService.getPackageName();
                Resources resources22 = firebaseMessagingService.getResources();
                packageManager = firebaseMessagingService.getPackageManager();
                j24 j24Var22 = new j24(firebaseMessagingService, q8);
                o = zd7Var.o(resources22, packageName, "gcm.n.title");
                if (!TextUtils.isEmpty(o)) {
                }
                o2 = zd7Var.o(resources22, packageName, "gcm.n.body");
                if (!TextUtils.isEmpty(o2)) {
                }
                q = zd7Var.q("gcm.n.icon");
                if (!TextUtils.isEmpty(q)) {
                }
                i = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
                if (i != 0) {
                }
                i = packageManager.getApplicationInfo(packageName, 0).icon;
                if (i != 0) {
                }
                i = 17301651;
                Notification notification222 = j24Var22.F;
                notification222.icon = i;
                q2 = zd7Var.q("gcm.n.sound2");
                if (TextUtils.isEmpty(q2)) {
                }
                if (TextUtils.isEmpty(q2)) {
                }
                if (defaultUri != null) {
                }
                q3 = zd7Var.q("gcm.n.click_action");
                if (TextUtils.isEmpty(q3)) {
                }
                AtomicInteger atomicInteger222 = a;
                if (launchIntentForPackage == null) {
                }
                j24Var22.g = activity;
                if (!zd7Var.k("google.c.a.e")) {
                }
                if (broadcast != null) {
                }
                q4 = zd7Var.q("gcm.n.color");
                if (!TextUtils.isEmpty(q4)) {
                }
                i2 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
                if (i2 != 0) {
                }
                valueOf = null;
                if (valueOf != null) {
                }
                j24Var22.f(16, !zd7Var.k("gcm.n.sticky"));
                j24Var22.t = zd7Var.k("gcm.n.local_only");
                q5 = zd7Var.q("gcm.n.ticker");
                if (q5 != null) {
                }
                m = zd7Var.m("gcm.n.notification_priority");
                if (m != null) {
                }
                m = null;
                if (m != null) {
                }
                m2 = zd7Var.m("gcm.n.visibility");
                if (m2 != null) {
                }
                m2 = null;
                if (m2 != null) {
                }
                m3 = zd7Var.m("gcm.n.notification_count");
                if (m3 != null) {
                }
                m3 = null;
                if (m3 != null) {
                }
                q6 = zd7Var.q("gcm.n.event_time");
                if (!TextUtils.isEmpty(q6)) {
                }
                valueOf2 = null;
                if (valueOf2 != null) {
                }
                n = zd7Var.n("gcm.n.vibrate_timings");
                if (n != null) {
                }
                jArr = null;
                if (jArr != null) {
                }
                n2 = zd7Var.n("gcm.n.light_settings");
                if (n2 != null) {
                }
                iArr = null;
                if (iArr != null) {
                }
                boolean k22222222222 = zd7Var.k("gcm.n.default_sound");
                int z22222222222 = k22222222222 ? 1 : 0;
                if (zd7Var.k("gcm.n.default_vibrate_timings")) {
                }
                r0 = z22222222222;
                if (zd7Var.k("gcm.n.default_light_settings")) {
                }
                notification222.defaults = r0;
                if ((r0 & 4) != 0) {
                }
                q7 = zd7Var.q("gcm.n.tag");
                if (TextUtils.isEmpty(q7)) {
                }
                return new ni3((Object) j24Var22, (Object) q7, (byte) 17);
            }
        }
        q8 = null;
        packageName = firebaseMessagingService.getPackageName();
        Resources resources222 = firebaseMessagingService.getResources();
        packageManager = firebaseMessagingService.getPackageManager();
        j24 j24Var222 = new j24(firebaseMessagingService, q8);
        o = zd7Var.o(resources222, packageName, "gcm.n.title");
        if (!TextUtils.isEmpty(o)) {
        }
        o2 = zd7Var.o(resources222, packageName, "gcm.n.body");
        if (!TextUtils.isEmpty(o2)) {
        }
        q = zd7Var.q("gcm.n.icon");
        if (!TextUtils.isEmpty(q)) {
        }
        i = bundle2.getInt("com.google.firebase.messaging.default_notification_icon", 0);
        if (i != 0) {
        }
        i = packageManager.getApplicationInfo(packageName, 0).icon;
        if (i != 0) {
        }
        i = 17301651;
        Notification notification2222 = j24Var222.F;
        notification2222.icon = i;
        q2 = zd7Var.q("gcm.n.sound2");
        if (TextUtils.isEmpty(q2)) {
        }
        if (TextUtils.isEmpty(q2)) {
        }
        if (defaultUri != null) {
        }
        q3 = zd7Var.q("gcm.n.click_action");
        if (TextUtils.isEmpty(q3)) {
        }
        AtomicInteger atomicInteger2222 = a;
        if (launchIntentForPackage == null) {
        }
        j24Var222.g = activity;
        if (!zd7Var.k("google.c.a.e")) {
        }
        if (broadcast != null) {
        }
        q4 = zd7Var.q("gcm.n.color");
        if (!TextUtils.isEmpty(q4)) {
        }
        i2 = bundle2.getInt("com.google.firebase.messaging.default_notification_color", 0);
        if (i2 != 0) {
        }
        valueOf = null;
        if (valueOf != null) {
        }
        j24Var222.f(16, !zd7Var.k("gcm.n.sticky"));
        j24Var222.t = zd7Var.k("gcm.n.local_only");
        q5 = zd7Var.q("gcm.n.ticker");
        if (q5 != null) {
        }
        m = zd7Var.m("gcm.n.notification_priority");
        if (m != null) {
        }
        m = null;
        if (m != null) {
        }
        m2 = zd7Var.m("gcm.n.visibility");
        if (m2 != null) {
        }
        m2 = null;
        if (m2 != null) {
        }
        m3 = zd7Var.m("gcm.n.notification_count");
        if (m3 != null) {
        }
        m3 = null;
        if (m3 != null) {
        }
        q6 = zd7Var.q("gcm.n.event_time");
        if (!TextUtils.isEmpty(q6)) {
        }
        valueOf2 = null;
        if (valueOf2 != null) {
        }
        n = zd7Var.n("gcm.n.vibrate_timings");
        if (n != null) {
        }
        jArr = null;
        if (jArr != null) {
        }
        n2 = zd7Var.n("gcm.n.light_settings");
        if (n2 != null) {
        }
        iArr = null;
        if (iArr != null) {
        }
        boolean k222222222222 = zd7Var.k("gcm.n.default_sound");
        int z222222222222 = k222222222222 ? 1 : 0;
        if (zd7Var.k("gcm.n.default_vibrate_timings")) {
        }
        r0 = z222222222222;
        if (zd7Var.k("gcm.n.default_light_settings")) {
        }
        notification2222.defaults = r0;
        if ((r0 & 4) != 0) {
        }
        q7 = zd7Var.q("gcm.n.tag");
        if (TextUtils.isEmpty(q7)) {
        }
        return new ni3((Object) j24Var222, (Object) q7, (byte) 17);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static boolean b(Resources resources, int i) {
        if (Build.VERSION.SDK_INT != 26) {
            return true;
        }
        try {
            if (!(resources.getDrawable(i, null) instanceof AdaptiveIconDrawable)) {
                return true;
            }
            Log.e("FirebaseMessaging", "Adaptive icons cannot be used in notifications. Ignoring icon id: " + i);
            return false;
        } catch (Resources.NotFoundException unused) {
            Log.e("FirebaseMessaging", "Couldn't find resource " + i + ", treating it as an invalid icon");
            return false;
        }
    }
}
