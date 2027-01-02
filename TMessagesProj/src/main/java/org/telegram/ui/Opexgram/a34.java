package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class a34 implements Handler.Callback, ServiceConnection {
    public final Context a;
    public final Handler b;
    public final HashMap c = new HashMap();
    public HashSet d = new HashSet();

    public a34(Context context) {
        this.a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(z24 z24Var) {
        boolean z;
        ArrayDeque arrayDeque = z24Var.d;
        ComponentName componentName = z24Var.a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + arrayDeque.size() + " queued tasks");
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (z24Var.b) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.a;
            boolean bindService = context.bindService(component, this, 33);
            z24Var.b = bindService;
            if (bindService) {
                z24Var.e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z = z24Var.b;
        }
        if (!z || z24Var.c == null) {
            b(z24Var);
            return;
        }
        while (true) {
            x24 x24Var = (x24) arrayDeque.peek();
            if (x24Var == null) {
                break;
            }
            try { if (false) OpexgramThrow.declare(RemoteException.class); if (false) OpexgramThrow.declare(DeadObjectException.class);
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + x24Var);
                }
                x24Var.a(z24Var.c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(z24Var);
    }

    public final void b(z24 z24Var) {
        ComponentName componentName = z24Var.a;
        ArrayDeque arrayDeque = z24Var.d;
        Handler handler = this.b;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = z24Var.e;
        int i2 = i + 1;
        z24Var.e = i2;
        if (i2 <= 6) {
            int i3 = (1 << i) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i3 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i3);
            return;
        }
        Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + z24Var.e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i = message.what;
        wh2 wh2Var = null;
        if (i == 0) {
            x24 x24Var = (x24) message.obj;
            String string = Settings.Secure.getString(this.a.getContentResolver(), "enabled_notification_listeners");
            synchronized (b34.c) {
                if (string != null) {
                    if (!string.equals(b34.d)) {
                        String[] split = string.split(":", -1);
                        HashSet hashSet2 = new HashSet(split.length);
                        for (String str : split) {
                            ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                            if (unflattenFromString != null) {
                                hashSet2.add(unflattenFromString.getPackageName());
                            }
                        }
                        b34.e = hashSet2;
                        b34.d = string;
                    }
                }
                hashSet = b34.e;
            }
            if (!hashSet.equals(this.d)) {
                this.d = hashSet;
                List<ResolveInfo> queryIntentServices = this.a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
                HashSet hashSet3 = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet3.add(componentName);
                        }
                    }
                }
                Iterator it = hashSet3.iterator();
                while (it.hasNext()) {
                    ComponentName componentName2 = (ComponentName) it.next();
                    if (!this.c.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Adding listener record for " + componentName2);
                        }
                        this.c.put(componentName2, new z24(componentName2));
                    }
                }
                Iterator it2 = this.c.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!hashSet3.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                        }
                        z24 z24Var = (z24) entry.getValue();
                        if (z24Var.b) {
                            this.a.unbindService(this);
                            z24Var.b = false;
                        }
                        z24Var.c = null;
                        it2.remove();
                    }
                }
            }
            for (Object value : this.c.values()) {
                z24 z24Var2 = (z24) value;
                z24Var2.d.add(x24Var);
                a(z24Var2);
            }
        } else if (i == 1) {
            y24 y24Var = (y24) message.obj;
            ComponentName componentName3 = y24Var.a;
            IBinder iBinder = y24Var.b;
            z24 z24Var3 = (z24) this.c.get(componentName3);
            if (z24Var3 != null) {
                int i2 = vh2.a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface(wh2.g);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof wh2)) {
                        uh2 uh2Var = new uh2();
                        uh2Var.a = iBinder;
                        wh2Var = uh2Var;
                    } else {
                        wh2Var = (wh2) queryLocalInterface;
                    }
                }
                z24Var3.c = wh2Var;
                z24Var3.e = 0;
                a(z24Var3);
                return true;
            }
        } else if (i == 2) {
            z24 z24Var4 = (z24) this.c.get((ComponentName) message.obj);
            if (z24Var4 != null) {
                if (z24Var4.b) {
                    this.a.unbindService(this);
                    z24Var4.b = false;
                }
                z24Var4.c = null;
                return true;
            }
        } else {
            if (i != 3) {
                return false;
            }
            z24 z24Var5 = (z24) this.c.get((ComponentName) message.obj);
            if (z24Var5 != null) {
                a(z24Var5);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.b.obtainMessage(1, new y24(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.b.obtainMessage(2, componentName).sendToTarget();
    }
}
