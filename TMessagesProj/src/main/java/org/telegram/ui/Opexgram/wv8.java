package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.concurrent.ExecutionException;
import org.telegram.tgnet.ConnectionsManager;

public abstract class wv8 {
    public static boolean a() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            kx1.c();
            kx1 c = kx1.c();
            c.a();
            Context context = c.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), ConnectionsManager.RequestFlagNeedQuickAck)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0152 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0188 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(Intent intent) {
        if (d(intent)) {
            c("_nr", intent.getExtras());
        }

        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || !a()) {
            return;
        }

        mn6 transportFactory = (mn6) kx1.c().b(mn6.class);
        if (transportFactory == null) {
            Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
            return;
        }

        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = Bundle.EMPTY;
        }

        int ttl = 0;
        Object ttlValue = extras.get("google.ttl");
        if (ttlValue instanceof Integer) {
            ttl = ((Integer) ttlValue).intValue();
        } else if (ttlValue instanceof String) {
            try {
                ttl = Integer.parseInt((String) ttlValue);
            } catch (NumberFormatException e) {
                Log.w("FirebaseMessaging", "Invalid TTL: " + ttlValue);
            }
        }

        String to = extras.getString("google.to");
        if (TextUtils.isEmpty(to)) {
            try {
                to = (String) Tasks.await(((ox1) kx1.c().b(px1.class)).e());
            } catch (InterruptedException | ExecutionException e) {
                le6.i(e);
                return;
            }
        }

        kx1 app = kx1.c();
        app.a();
        String packageName = app.a.getPackageName();
        nu3 messageType = zd7.s(extras) ? nu3.DISPLAY_NOTIFICATION : nu3.DATA_MESSAGE;

        String priority = extras.getString("google.delivered_priority");
        if (priority == null && !"1".equals(extras.getString("google.priority_reduced"))) {
            priority = extras.getString("google.priority");
        }
        int eventPriority = "high".equals(priority) ? 10 : "normal".equals(priority) ? 5 : 0;

        String messageId = extras.getString("google.message_id");
        if (messageId == null) {
            messageId = extras.getString("message_id");
        }
        if (messageId == null) {
            messageId = "";
        }

        String from = extras.getString("from");
        if (from == null || !from.startsWith("/topics/")) {
            from = null;
        }
        String topic = from != null ? from : "";

        String collapseKey = extras.getString("collapse_key");
        if (collapseKey == null) {
            collapseKey = "";
        }
        String analyticsLabel = extras.getString("google.c.a.m_l");
        if (analyticsLabel == null) {
            analyticsLabel = "";
        }
        String campaignLabel = extras.getString("google.c.a.c_l");
        if (campaignLabel == null) {
            campaignLabel = "";
        }

        long projectNumber = 0L;
        boolean projectNumberParsed = false;
        if (extras.containsKey("google.c.sender.id")) {
            try {
                projectNumber = Long.parseLong(extras.getString("google.c.sender.id"));
                projectNumberParsed = true;
            } catch (NumberFormatException e) {
                Log.w("FirebaseMessaging", "error parsing project number", e);
            }
        }
        kx1 appForSenderId = kx1.c();
        vx1 options = appForSenderId.c;
        appForSenderId.a();
        if (!projectNumberParsed) {
            String senderId = options.e;
            if (senderId != null) {
                try {
                    projectNumber = Long.parseLong(senderId);
                    projectNumberParsed = true;
                } catch (NumberFormatException e) {
                    Log.w("FirebaseMessaging", "error parsing sender ID", e);
                }
            }
        }
        if (!projectNumberParsed) {
            appForSenderId.a();
            String appId = options.b;
            try {
                if (appId.startsWith("1:")) {
                    String[] appIdParts = appId.split(":");
                    if (appIdParts.length >= 2 && !appIdParts[1].isEmpty()) {
                        projectNumber = Long.parseLong(appIdParts[1]);
                    }
                } else {
                    projectNumber = Long.parseLong(appId);
                }
            } catch (NumberFormatException e) {
                Log.w("FirebaseMessaging", "error parsing app ID", e);
            }
        }
        if (projectNumber < 0L) {
            projectNumber = 0L;
        }

        pu3 event = new pu3(projectNumber, messageId, to, messageType, packageName, collapseKey, eventPriority, ttl, topic, analyticsLabel, campaignLabel);
        try {
            ((nn6) transportFactory).a("FCM_CLIENT_EVENT_LOGGING", new lp1("proto"), new gk3((byte) 15))
                    .a(new gr(null, new qu3(event), o05.a, new ur(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)))));
        } catch (RuntimeException e) {
            Log.w("FirebaseMessaging", "Failed to send big query analytics payload.", e);
        }
    }

    public static void c(String str, Bundle bundle) {
        try {
            kx1.c();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException e) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e);
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException e2) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e2);
                }
            }
            String str2 = zd7.s(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Logging to scion event=" + str + " scionPayload=" + bundle2);
            }
            if (kx1.c().b(vc.class) == null) {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            } else {
                be4.c();
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    public static boolean d(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }
}
