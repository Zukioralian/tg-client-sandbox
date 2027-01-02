package org.telegram.ui.Opexgram;





import android.R;
import android.app.IntentService;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.util.Log;

public abstract class zk5 extends IntentService {
    private final Intent assistantGoServiceIntent;
    private yk5 assistantGoVerificationServiceConnection;
    private final long connectionTimeout;
    public final boolean dbg;
    private final Intent gsaServiceIntent;
    private yk5 searchActionVerificationServiceConnection;

    public zk5() {
        super("SearchActionVerificationClientService");
        Intent intent = new Intent("com.google.android.googlequicksearchbox.SEARCH_ACTION_VERIFICATION_SERVICE").setPackage("com.google.android.googlequicksearchbox");
        this.gsaServiceIntent = intent;
        Intent intent2 = new Intent("com.google.android.apps.assistant.go.verification.VERIFICATION_SERVICE").setPackage("com.google.android.apps.assistant");
        this.assistantGoServiceIntent = intent2;
        this.dbg = a();
        if (isTestingMode()) {
            intent.setPackage("com.google.verificationdemo.fakeverification");
            intent2.setPackage("com.google.verificationdemo.fakeverification");
        }
        this.connectionTimeout = getConnectionTimeout();
    }

    public final boolean a() {
        return isTestingMode() || !"user".equals(Build.TYPE);
    }

    public final boolean b(String str) {
        ApplicationInfo applicationInfo;
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
                if (applicationInfo.enabled) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("SAVerificationClientS", "Couldn't find package name ".concat(str), e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(String str, Intent intent, yk5 yk5Var) {
        String message;
        boolean b = false;
        if (str.equals("com.google.android.googlequicksearchbox") || str.equals("com.google.android.apps.assistant")) {
            if (a() || l09.a(this, str)) {
                if (intent.hasExtra("SearchActionVerificationClientExtraIntent")) {
                    Intent intent2 = (Intent) intent.getParcelableExtra("SearchActionVerificationClientExtraIntent");
                    if (this.dbg) {
                        Log.d("SAVerificationClientU", "Intent:");
                        String valueOf = String.valueOf(intent2);
                        StringBuilder sb = new StringBuilder(valueOf.length() + 1);
                        sb.append("\t");
                        sb.append(valueOf);
                        Log.d("SAVerificationClientU", sb.toString());
                        Bundle extras = intent2.getExtras();
                        if (extras != null) {
                            Log.d("SAVerificationClientU", "Extras:");
                            for (String str2 : extras.keySet()) {
                                Log.d("SAVerificationClientU", String.format("\t%s: %s", str2, extras.get(str2)));
                            }
                        }
                    }
                    if (yk5Var.a()) {
                        try { if (false) OpexgramThrow.declare(RemoteException.class);
                            ai2 ai2Var = (ai2) yk5Var.a;
                            ai2Var.getClass();
                            Parcel obtain = Parcel.obtain();
                            obtain.writeInterfaceToken("com.google.android.search.verification.api.ISearchActionVerificationService");
                            Parcel a = ai2Var.a(obtain, 2);
                            int readInt = a.readInt();
                            a.recycle();
                            Log.i("SAVerificationClientS", str + " Service API version: " + readInt);
                            Bundle bundle = new Bundle();
                            b = yk5Var.b(intent2, bundle);
                            performAction(intent2, b, bundle);
                            message = "";
                        } catch (RemoteException e) {
                            String valueOf2 = String.valueOf(e.getMessage());
                            Log.e("SAVerificationClientS", valueOf2.length() != 0 ? "Remote exception: ".concat(valueOf2) : new String("Remote exception: "));
                            message = e.getMessage();
                        } catch (Exception e2) {
                            String valueOf3 = String.valueOf(e2.getMessage());
                            Log.e("SAVerificationClientS", valueOf3.length() != 0 ? "Exception: ".concat(valueOf3) : new String("Exception: "));
                            message = e2.getMessage();
                        }
                        if (intent2.hasExtra("com.google.android.voicesearch.extra.SEND_MESSAGE_RESULT_RECEIVER")) {
                            ResultReceiver resultReceiver = (ResultReceiver) intent2.getExtras().getParcelable("com.google.android.voicesearch.extra.SEND_MESSAGE_RESULT_RECEIVER");
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("com.google.android.voicesearch.extra.ERROR_MESSAGE", message);
                            resultReceiver.send(b ? 0 : -1, bundle2);
                        }
                        return b;
                    }
                    Log.e("SAVerificationClientS", String.format("VerificationService is not connected to %s, unable to check intent: %s", str, intent));
                    message = "VerificationService is not connected to %s, unable to check intent: %s";
                    b = false;
                    if (intent2.hasExtra("com.google.android.voicesearch.extra.SEND_MESSAGE_RESULT_RECEIVER")) {
                    }
                    return b;
                }
                if (this.dbg) {
                    String valueOf4 = String.valueOf(intent);
                    StringBuilder sb2 = new StringBuilder(valueOf4.length() + 28);
                    sb2.append("No extra, nothing to check: ");
                    sb2.append(valueOf4);
                    Log.d("SAVerificationClientS", sb2.toString());
                }
            } else if (this.dbg) {
                Log.d("SAVerificationClientS", "Cannot verify the intent with package " + str + " in unsafe mode.");
                return false;
            }
        } else if (this.dbg) {
            Log.d("SAVerificationClientS", "Unsupported package " + str + " for verification.");
            return false;
        }
        return false;
    }

    public long getConnectionTimeout() {
        return 1000L;
    }

    public boolean isTestingMode() {
        return false;
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onCreate() {
        if (this.dbg) {
            Log.d("SAVerificationClientS", "onCreate");
        }
        super.onCreate();
        this.searchActionVerificationServiceConnection = new yk5(this);
        if (b("com.google.android.googlequicksearchbox") && (a() || l09.a(this, "com.google.android.googlequicksearchbox"))) {
            bindService(this.gsaServiceIntent, this.searchActionVerificationServiceConnection, 1);
        }
        this.assistantGoVerificationServiceConnection = new yk5(this);
        if (b("com.google.android.apps.assistant") && (a() || l09.a(this, "com.google.android.apps.assistant"))) {
            bindService(this.assistantGoServiceIntent, this.assistantGoVerificationServiceConnection, 1);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            postForegroundNotification();
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onDestroy() {
        if (this.dbg) {
            Log.d("SAVerificationClientS", "onDestroy");
        }
        super.onDestroy();
        if (this.searchActionVerificationServiceConnection.a()) {
            unbindService(this.searchActionVerificationServiceConnection);
        }
        if (this.assistantGoVerificationServiceConnection.a()) {
            unbindService(this.assistantGoVerificationServiceConnection);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        if (intent == null) {
            if (this.dbg) {
                Log.d("SAVerificationClientS", "Unable to verify null intent");
                return;
            }
            return;
        }
        long nanoTime = System.nanoTime();
        while (true) {
            boolean b = b("com.google.android.googlequicksearchbox");
            boolean z = true;
            boolean z2 = !b || this.searchActionVerificationServiceConnection.a();
            if (this.dbg) {
                Log.d("SAVerificationClientS", "GSA app com.google.android.googlequicksearchbox installed: " + b + " connected " + this.searchActionVerificationServiceConnection.a());
            }
            boolean b2 = b("com.google.android.apps.assistant");
            if (b2 && !this.assistantGoVerificationServiceConnection.a()) {
                z = false;
            }
            if (this.dbg) {
                Log.d("SAVerificationClientS", "AssistantGo app com.google.android.apps.assistant installed: " + b2 + " connected " + this.assistantGoVerificationServiceConnection.a());
            }
            if ((!z2 || !z) && System.nanoTime() - nanoTime < this.connectionTimeout * 1000000) {
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e) {
                    if (this.dbg) {
                        String valueOf = String.valueOf(e);
                        StringBuilder sb = new StringBuilder(valueOf.length() + 33);
                        sb.append("Unexpected InterruptedException: ");
                        sb.append(valueOf);
                        Log.d("SAVerificationClientS", sb.toString());
                    }
                }
            } else {
                break;
            }
        }
        if (c("com.google.android.googlequicksearchbox", intent, this.searchActionVerificationServiceConnection)) {
            Log.i("SAVerificationClientS", "Verified the intent with GSA.");
            return;
        }
        Log.i("SAVerificationClientS", "Unable to verify the intent with GSA.");
        if (c("com.google.android.apps.assistant", intent, this.assistantGoVerificationServiceConnection)) {
            Log.i("SAVerificationClientS", "Verified the intent with Assistant Go.");
        } else {
            Log.i("SAVerificationClientS", "Unable to verify the intent with Assistant Go.");
        }
    }

    public abstract void performAction(Intent intent, boolean z, Bundle bundle);

    public void postForegroundNotification() {
        gd.g();
        NotificationChannel notificationChannel = new NotificationChannel("Assistant_verifier", getApplicationContext().getResources().getString(2131230720), 2);
        notificationChannel.enableVibration(false);
        notificationChannel.enableLights(false);
        notificationChannel.setShowBadge(false);
        ((NotificationManager) getApplicationContext().getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        j24 j24Var = new j24(getApplicationContext(), "Assistant_verifier");
        j24Var.q = "Assistant_verifier";
        j24Var.e = j24.c(getApplicationContext().getResources().getString(2131230721));
        j24Var.F.icon = R.drawable.ic_dialog_email;
        j24Var.j = -2;
        j24Var.x = 1;
        startForeground(10000, j24Var.b());
    }
}
