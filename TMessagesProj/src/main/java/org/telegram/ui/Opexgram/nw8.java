package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final /* synthetic */ class nw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh9 b;

    public /* synthetic */ nw8(hh9 hh9Var, byte b) {
        this.a = b;
        this.b = hh9Var;
    }

    private final void a() {
        while (true) {
            hh9 hh9Var = this.b;
            synchronized (hh9Var) {
                if (hh9Var.a != 2) {
                    return;
                }
                ArrayDeque arrayDeque = hh9Var.d;
                if (arrayDeque.isEmpty()) {
                    hh9Var.d();
                    return;
                }
                al9 al9Var = (al9) arrayDeque.poll();
                SparseArray sparseArray = hh9Var.e;
                int i = al9Var.a;
                sparseArray.put(i, al9Var);
                ((ScheduledExecutorService) hh9Var.f.c).schedule(new z42(hh9Var, al9Var, (byte) 19), 30L, TimeUnit.SECONDS);
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(al9Var)));
                }
                jq9 jq9Var = hh9Var.f;
                Messenger messenger = hh9Var.b;
                byte b = al9Var.c;
                Message obtain = Message.obtain();
                obtain.what = b;
                obtain.arg1 = i;
                obtain.replyTo = messenger;
                Bundle bundle = new Bundle();
                bundle.putBoolean("oneWay", al9Var.a());
                bundle.putString("pkg", ((Context) jq9Var.b).getPackageName());
                bundle.putBundle("data", al9Var.d);
                obtain.setData(bundle);
                try {
                    fj9 fj9Var = hh9Var.c;
                    Messenger messenger2 = (Messenger) fj9Var.a;
                    if (messenger2 != null) {
                        messenger2.send(obtain);
                    } else {
                        xw7 xw7Var = (xw7) fj9Var.b;
                        if (xw7Var == null) {
                            throw new IllegalStateException("Both messengers are null");
                        }
                        xw7Var.a.send(obtain);
                    }
                } catch (RemoteException e) {
                    hh9Var.b(e.getMessage());
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                hh9 hh9Var = this.b;
                synchronized (hh9Var) {
                    if (hh9Var.a == 1) {
                        hh9Var.b("Timed out while binding");
                    }
                }
                return;
            case 1:
                a();
                return;
            default:
                this.b.b("Service disconnected");
                return;
        }
    }
}
