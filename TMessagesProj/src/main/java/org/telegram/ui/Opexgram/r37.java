package org.telegram.ui.Opexgram;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.List;

public abstract class r37 extends Service implements hc0 {
    private ComponentName zza;
    private pc9 zzb;
    private IBinder zzc;
    private Intent zzd;
    private Looper zze;
    private boolean zzg;
    private final Object zzf = new Object();
    private ol7 zzh = new ol7(new vn5((Object) this, (byte) 16));

    public Looper getLooper() {
        Looper looper = this.zze;
        if (looper != null) {
            return looper;
        }
        HandlerThread handlerThread = new HandlerThread("WearableListenerService");
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.zze = looper2;
        return looper2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
    
        if (r1.equals("com.google.android.gms.wearable.BIND_LISTENER") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0022, code lost:
    
        if (r1.equals("com.google.android.gms.wearable.CHANNEL_EVENT") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002b, code lost:
    
        if (r1.equals("com.google.android.gms.wearable.DATA_CHANGED") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0034, code lost:
    
        if (r1.equals("com.google.android.gms.wearable.MESSAGE_RECEIVED") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003d, code lost:
    
        if (r1.equals("com.google.android.gms.wearable.REQUEST_RECEIVED") != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        if (r1.equals("com.google.android.gms.wearable.CAPABILITY_CHANGED") != false) goto L28;
     */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IBinder onBind(Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null) {
            return null;
        }
        switch (action.hashCode()) {
            case -1487371046:
                break;
            case -1140095138:
                break;
            case -786751258:
                break;
            case 915816236:
                break;
            case 1003809169:
                break;
            case 1460975593:
                break;
            default:
                if (Log.isLoggable("WearableLS", 3)) {
                    Log.d("WearableLS", "onBind: Provided bind intent (" + intent.toString() + ") is not allowed");
                    break;
                }
                break;
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.zza = new ComponentName(this, getClass().getName());
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", "onCreate: ".concat(String.valueOf(this.zza)));
        }
        this.zzb = new pc9(this, getLooper());
        Intent intent = new Intent("com.google.android.gms.wearable.BIND_LISTENER");
        this.zzd = intent;
        intent.setComponent(this.zza);
        this.zzc = new ve7(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", "onDestroy: ".concat(String.valueOf(this.zza)));
        }
        synchronized (this.zzf) {
            this.zzg = true;
            pc9 pc9Var = this.zzb;
            if (pc9Var == null) {
                throw new IllegalStateException("onDestroy: mServiceHandler not set, did you override onCreate() but forget to call super.onCreate()? component=".concat(String.valueOf(this.zza)));
            }
            pc9Var.getLooper().quit();
            pc9Var.a("quit");
        }
        super.onDestroy();
    }

    public abstract void onMessageReceived(nn3 nn3Var);

    public Task<byte[]> onRequest(String str, String str2, byte[] bArr) {
        return null;
    }

    public void onChannelClosed(mc0 mc0Var, int i, int i2) {
    }

    public void onChannelOpened(mc0 mc0Var) {
    }

    public void onInputClosed(mc0 mc0Var, int i, int i2) {
    }

    public void onOutputClosed(mc0 mc0Var, int i, int i2) {
    }

    public void onCapabilityChanged(h90 h90Var) {
    }

    @Override // hc0
    public void onChannelOpened(mb0 mb0Var) {
    }

    public void onConnectedNodes(List<o14> list) {
    }

    public void onDataChanged(c81 c81Var) {
    }

    public void onEntityUpdate(ne7 ne7Var) {
    }

    public void onNotificationReceived(zk7 zk7Var) {
    }

    public void onPeerConnected(o14 o14Var) {
    }

    public void onPeerDisconnected(o14 o14Var) {
    }

    @Override // hc0
    public void onChannelClosed(mb0 mb0Var, int i, int i2) {
    }

    @Override // hc0
    public void onInputClosed(mb0 mb0Var, int i, int i2) {
    }

    @Override // hc0
    public void onOutputClosed(mb0 mb0Var, int i, int i2) {
    }
}
