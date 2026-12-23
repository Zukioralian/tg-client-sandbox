package org.telegram.ui.Opexgram;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.OpexgramFirebaseMessagingBridge;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class vb6 implements Runnable {
    public final long a;
    public final PowerManager.WakeLock b;
    public final FirebaseMessaging c;
    public final ThreadPoolExecutor d = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new w34("firebase-iid-executor"));

    public vb6(FirebaseMessaging firebaseMessaging, long j) {
        this.c = firebaseMessaging;
        this.a = j;
        PowerManager.WakeLock newWakeLock = ((PowerManager) OpexgramFirebaseMessagingBridge.getApplicationContext(firebaseMessaging).getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.b = newWakeLock;
        newWakeLock.setReferenceCounted(false);
    }

    public final boolean a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) OpexgramFirebaseMessagingBridge.getApplicationContext(this.c).getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final boolean b() throws IOException {
        try {
            if (OpexgramFirebaseMessagingBridge.blockingGetToken(this.c) == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e) {
            String message = e.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                if (e.getMessage() != null) {
                    throw e;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        PowerManager.WakeLock wakeLock = this.b;
        ir5 permissions = ir5.s();
        FirebaseMessaging messaging = this.c;
        if (permissions.v(OpexgramFirebaseMessagingBridge.getApplicationContext(messaging))) {
            wakeLock.acquire();
        }
        try {
            try {
                OpexgramFirebaseMessagingBridge.setSyncScheduledOrRunning(messaging, true);
                if (!OpexgramFirebaseMessagingBridge.isGmsCorePresent(messaging)) {
                    OpexgramFirebaseMessagingBridge.setSyncScheduledOrRunning(messaging, false);
                } else if (!ir5.s().u(OpexgramFirebaseMessagingBridge.getApplicationContext(messaging)) || a()) {
                    if (b()) {
                        OpexgramFirebaseMessagingBridge.setSyncScheduledOrRunning(messaging, false);
                    } else {
                        OpexgramFirebaseMessagingBridge.syncWithDelaySeconds(messaging, this.a);
                    }
                } else {
                    ub6 receiver = new ub6();
                    receiver.c = this;
                    receiver.a();
                }
            } catch (IOException exception) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + exception.getMessage() + ". Won't retry the operation.");
                OpexgramFirebaseMessagingBridge.setSyncScheduledOrRunning(messaging, false);
            }
        } finally {
            if (ir5.s().v(OpexgramFirebaseMessagingBridge.getApplicationContext(messaging))) {
                wakeLock.release();
            }
        }
    }
}
