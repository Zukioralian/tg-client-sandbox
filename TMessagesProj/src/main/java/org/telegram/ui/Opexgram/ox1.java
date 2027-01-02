package org.telegram.ui.Opexgram;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

public final class ox1 implements px1 {
    public static final Object l = new Object();
    public final kx1 a;
    public final mx1 b;
    public final pr1 c;
    public final ft6 d;
    public final ut2 e;
    public final Object f;
    public final ExecutorService g;
    public final fr5 h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public ox1(kx1 kx1Var, a55 a55Var, ExecutorService executorService, fr5 fr5Var) {
        kx1Var.a();
        mx1 mx1Var = new mx1(kx1Var.a, a55Var);
        pr1 pr1Var = new pr1(kx1Var);
        wv3 wv3Var = wv3.v;
        if (wv3Var == null) {
            wv3Var = new wv3((byte) 23);
            wv3.v = wv3Var;
        }
        ft6 ft6Var = ft6.c;
        if (ft6Var == null) {
            ft6Var = new ft6(wv3Var);
            ft6.c = ft6Var;
        }
        ut2 ut2Var = new ut2(new iy0(kx1Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = kx1Var;
        this.b = mx1Var;
        this.c = pr1Var;
        this.d = ft6Var;
        this.e = ut2Var;
        this.g = executorService;
        this.h = fr5Var;
    }

    public final void a(l56 l56Var) {
        synchronized (this.f) {
            this.k.add(l56Var);
        }
    }

    public final synchronized void b(tr trVar, tr trVar2) {
        boolean r2 = false;
        boolean z = trVar2.b == 4;
        String str = trVar2.a;
        if (z && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals(trVar.a, str)) {
                r2 = !(trVar.b == 4);
            } else {
                r2 = true;
            }
        }
        if (r2) {
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                FirebaseMessaging firebaseMessaging = ((sx1) it.next()).a;
                if (firebaseMessaging != null) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "FID Change detected! Triggering re-sync");
                    }
                    firebaseMessaging.getToken();
                }
            }
        }
    }

    public final void c() {
        tr M;
        byte b;
        synchronized (l) {
            kx1 kx1Var = this.a;
            kx1Var.a();
            ni3 a = ni3.a(kx1Var.a);
            try {
                M = this.c.M();
                int i = M.b;
                b = 1;
                if (i == 2 || i == 1) {
                    String i2 = i(M);
                    pr1 pr1Var = this.c;
                    sr a2 = M.a();
                    a2.a = i2;
                    a2.b = 3;
                    M = a2.a();
                    pr1Var.J(M);
                }
            } finally {
                if (a != null) {
                    a.D();
                }
            }
        }
        l(M);
        this.h.execute(new nx1(this, b));
    }

    public final tr d(tr trVar) {
        try {
        Throwable th = null;
        HttpURLConnection httpURLConnection;
        int responseCode = 0;
        String str = null;
        yr yrVar = null;
        kx1 kx1Var = this.a;
        kx1Var.a();
        String str2 = kx1Var.c.a;
        String str3 = trVar.a;
        kx1Var.a();
        String str4 = kx1Var.c.h;
        String str5 = trVar.d;
        mx1 mx1Var = this.b;
        va0 va0Var = mx1Var.c;
        if (!va0Var.b()) {
            throw new qx1("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = mx1.a("projects/" + str4 + "/installations/" + str3 + "/authTokens:generate");
        for (int i = 0; i <= 1; i++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c = mx1Var.c(a, str2);
            try { if (false) OpexgramThrow.declare(IOException.class);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str5);
                    c.setDoOutput(true);
                    mx1.h(c);
                    responseCode = c.getResponseCode();
                    va0Var.d(responseCode);
                } catch (Throwable th$1) {
                    th = th$1;
                    httpURLConnection = c;
                }
            } catch (IOException | AssertionError unused) {
                httpURLConnection = c;
            }
            if (responseCode >= 200 && responseCode < 300) {
                yrVar = mx1.f(c);
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                str = null;
            } else {
                mx1.b(c, null, str2, str4);
                httpURLConnection = c;
                try {
                    try { if (false) OpexgramThrow.declare(IOException.class);
                    } catch (IOException | AssertionError unused2) {
                        continue;
                    }
                    if (responseCode == 401 || responseCode == 404) {
                        if (((byte) (0 | 1)) != 1) {
                            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                        }
                        str = null;
                        yr yrVar2 = new yr(null, 0L, 3);
                        httpURLConnection.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        yrVar = yrVar2;
                    } else {
                        if (responseCode == 429) {
                            throw new qx1("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            if (((byte) (0 | 1)) != 1) {
                                throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                            }
                            yr yrVar3 = new yr(null, 0L, 2);
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            yrVar = yrVar3;
                            str = null;
                        } else {
                            httpURLConnection.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            }
            int E = yz4.E(yrVar.c);
            if (E != 0) {
                if (E == 1) {
                    sr a2 = trVar.a();
                    a2.g = "BAD CONFIG";
                    a2.b = 5;
                    return a2.a();
                }
                if (E != 2) {
                    throw new qx1("Firebase Installations Service is unavailable. Please try again later.");
                }
                m(str);
                sr a3 = trVar.a();
                a3.b = 2;
                return a3.a();
            }
            String str6 = yrVar.a;
            long j = yrVar.b;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            sr a4 = trVar.a();
            a4.c = str6;
            a4.e = j;
            byte b = (byte) (a4.h | 1);
            a4.f = currentTimeMillis;
            a4.h = (byte) (b | 2);
            return a4.a();
        }
        throw new qx1("Firebase Installations Service is unavailable. Please try again later.");

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final Task e() {
        String str;
        h();
        synchronized (this) {
            str = this.i;
        }
        if (str != null) {
            return Tasks.forResult(str);
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new k62(taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new nx1(this, (byte) 0));
        return task;
    }

    public final Task f() {
        h();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        a(new b62(this.d, taskCompletionSource));
        Task task = taskCompletionSource.getTask();
        this.g.execute(new nx1(this, (byte) 2));
        return task;
    }

    public final void g(tr trVar) {
        synchronized (l) {
            kx1 kx1Var = this.a;
            kx1Var.a();
            ni3 a = ni3.a(kx1Var.a);
            try {
                this.c.J(trVar);
            } finally {
                if (a != null) {
                    a.D();
                }
            }
        }
    }

    public final void h() {
        kx1 kx1Var = this.a;
        kx1Var.a();
        vy8.g(kx1Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        kx1Var.a();
        vy8.g(kx1Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        kx1Var.a();
        vy8.g(kx1Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        kx1Var.a();
        String str = kx1Var.c.b;
        Pattern pattern = ft6.b;
        vy8.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        kx1Var.a();
        vy8.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", ft6.b.matcher(kx1Var.c.a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:

        if ("[DEFAULT]".equals(r1) != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(tr trVar) {
        PublicKey publicKey;
        kx1 kx1Var = this.a;
        kx1Var.a();
        String str = kx1Var.b;
        if (!str.equals("CHIME_ANDROID_SDK")) {
            kx1Var.a();
        }
        if (trVar.b == 1) {
            co2 co2Var = ((pi2) this.e.get()).a;
            String str2 = null;
            String str3 = (String) co2Var.b(pi2.d, null);
            if (str3 != null) {
                str2 = str3;
            } else {
                String str4 = (String) co2Var.b(pi2.c, null);
                if (str4 != null) {
                    try {
                        publicKey = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str4, 8)));
                    } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
                        Log.w("ContentValues", "Invalid key stored " + e);
                        publicKey = null;
                    }
                    if (publicKey != null) {
                        try {
                            byte[] digest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
                            digest[0] = (byte) (((digest[0] & 15) + 112) & 255);
                            str2 = Base64.encodeToString(digest, 0, 8, 11);
                        } catch (NoSuchAlgorithmException unused) {
                            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
                        }
                    }
                }
            }
            return TextUtils.isEmpty(str2) ? b99.g() : str2;
        }
        return b99.g();
    }

    public final tr j(tr trVar) {
        try {
        int responseCode = 0;
        kr e = null;
        String str = trVar.a;
        String str2 = null;
        if (str != null && str.length() == 11) {
            pi2 pi2Var = (pi2) this.e.get();
            pi2Var.getClass();
            String[] strArr = pi2.e;
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = (String) pi2Var.a.b(new pz4(nv1.m("|T|", pi2Var.b, "|", strArr[i])), null);
                if (str3 == null || str3.isEmpty()) {
                    i++;
                } else if (str3.startsWith("{")) {
                    try {
                        str2 = new JSONObject(str3).getString("token");
                    } catch (JSONException unused) {
                    }
                } else {
                    str2 = str3;
                }
            }
        }
        kx1 kx1Var = this.a;
        kx1Var.a();
        String str4 = kx1Var.c.a;
        kx1Var.a();
        String str5 = kx1Var.c.h;
        kx1Var.a();
        String str6 = kx1Var.c.b;
        mx1 mx1Var = this.b;
        va0 va0Var = mx1Var.c;
        if (!va0Var.b()) {
            throw new qx1("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a = mx1.a("projects/" + str5 + "/installations");
        for (int i2 = 0; i2 <= 1; i2++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c = mx1Var.c(a, str4);
            try {
                try {
                    c.setRequestMethod("POST");
                    c.setDoOutput(true);
                    if (str2 != null) {
                        c.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    mx1.g(c, str, str6);
                    responseCode = c.getResponseCode();
                    va0Var.d(responseCode);
                } finally {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused2) {
            }
            if (responseCode >= 200 && responseCode < 300) {
                e = mx1.e(c);
            } else {
                mx1.b(c, str6, str4, str5);
                if (responseCode == 429) {
                    throw new qx1("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    kr krVar = new kr(null, null, null, null, 2);
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    e = krVar;
                } else {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            }
            int E = yz4.E(e.e);
            if (E != 0) {
                if (E != 1) {
                    throw new qx1("Firebase Installations Service is unavailable. Please try again later.");
                }
                sr a2 = trVar.a();
                a2.g = "BAD CONFIG";
                a2.b = 5;
                return a2.a();
            }
            String str7 = e.b;
            String str8 = e.c;
            this.d.a.getClass();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            yr yrVar = e.d;
            String str9 = yrVar.a;
            long j = yrVar.b;
            sr a3 = trVar.a();
            a3.a = str7;
            a3.b = 4;
            a3.c = str9;
            a3.d = str8;
            a3.e = j;
            byte b = (byte) (a3.h | 1);
            a3.f = currentTimeMillis;
            a3.h = (byte) (b | 2);
            return a3.a();
        }
        throw new qx1("Firebase Installations Service is unavailable. Please try again later.");

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void k(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((l56) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void l(tr trVar) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((l56) it.next()).b(trVar)) {
                    it.remove();
                }
            }
        }
    }

    public final synchronized void m(String str) {
        this.i = str;
    }
}
