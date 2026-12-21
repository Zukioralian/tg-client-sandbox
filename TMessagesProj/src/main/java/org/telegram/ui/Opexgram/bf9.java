package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;

public final /* synthetic */ class bf9 implements Handler.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bf9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 30);
            sb.append("Received response to request: ");
            sb.append(i);
            Log.d("MessengerIpcClient", sb.toString());
        }
        hh9 hh9Var = (hh9) this.b;
        synchronized (hh9Var) {
            SparseArray sparseArray = hh9Var.e;
            al9 al9Var = (al9) sparseArray.get(i);
            if (al9Var == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            hh9Var.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                al9Var.c(new wo("Not supported by GmsCore", null));
                return true;
            }
            switch (al9Var.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        al9Var.b(null);
                        return true;
                    }
                    al9Var.c(new wo("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    al9Var.b(bundle);
                    return true;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                return a(message);
            default:
                int i = message.what;
                if (i == 0) {
                    gj9 gj9Var = (gj9) this.b;
                    synchronized (gj9Var.a) {
                        sc9 sc9Var = (sc9) message.obj;
                        df9 df9Var = (df9) gj9Var.a.get(sc9Var);
                        if (df9Var != null && df9Var.a.isEmpty()) {
                            if (df9Var.c) {
                                sc9 sc9Var2 = df9Var.e;
                                gj9 gj9Var2 = df9Var.h;
                                gj9Var2.c.removeMessages(1, sc9Var2);
                                gj9Var2.d.b0(gj9Var2.b, df9Var);
                                df9Var.c = false;
                                df9Var.b = (byte) 2;
                            }
                            gj9Var.a.remove(sc9Var);
                        }
                    }
                } else {
                    if (i != 1) {
                        return false;
                    }
                    gj9 gj9Var3 = (gj9) this.b;
                    synchronized (gj9Var3.a) {
                        sc9 sc9Var3 = (sc9) message.obj;
                        df9 df9Var2 = (df9) gj9Var3.a.get(sc9Var3);
                        if (df9Var2 != null && df9Var2.b == 3) {
                            String valueOf = String.valueOf(sc9Var3);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = df9Var2.f;
                            if (componentName == null) {
                                sc9Var3.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = sc9Var3.b;
                                vy8.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            df9Var2.onServiceDisconnected(componentName);
                        }
                    }
                }
                return true;
        }
    }
}
