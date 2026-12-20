package org.telegram.ui.Opexgram;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;

public final class el7 extends ya5 {
    public final /* synthetic */ uu a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el7(uu uuVar, Looper looper) {
        super(looper, (byte) 4);
        this.a = uuVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        ee7 ee7Var;
        uu uuVar = this.a;
        int i = uuVar.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (ee7Var = (ee7) message.obj) != null) {
                ee7Var.c();
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !uuVar.r()) {
            ee7 ee7Var2 = (ee7) message.obj;
            if (ee7Var2 != null) {
                ee7Var2.c();
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            uuVar.z = new sz0(message.arg2, null, null);
            if (!uuVar.A) {
                TextUtils.isEmpty(uuVar.l());
            }
            sz0 sz0Var = uuVar.z;
            if (sz0Var == null) {
                sz0Var = new sz0(8, null, null);
            }
            uuVar.o.a(sz0Var);
            uuVar.s(sz0Var);
            return;
        }
        if (i4 == 5) {
            sz0 sz0Var2 = uuVar.z;
            if (sz0Var2 == null) {
                sz0Var2 = new sz0(8, null, null);
            }
            uuVar.o.a(sz0Var2);
            uuVar.s(sz0Var2);
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            sz0 sz0Var3 = new sz0(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            uuVar.o.a(sz0Var3);
            uuVar.s(sz0Var3);
            return;
        }
        if (i4 == 6) {
            uuVar.A(5, null);
            j95 j95Var = uuVar.t;
            if (j95Var != null) {
                ((l82) j95Var.b).onConnectionSuspended(message.arg2);
            }
            uuVar.t(message.arg2);
            uuVar.y(5, 1, null);
            return;
        }
        if (i4 == 2 && !uuVar.q()) {
            ee7 ee7Var3 = (ee7) message.obj;
            if (ee7Var3 != null) {
                ee7Var3.c();
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            Log.wtf("GmsClient", xu0.r(i5, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i5).length() + 34)), new Exception());
            return;
        }
        ee7 ee7Var4 = (ee7) message.obj;
        synchronized (ee7Var4) {
            bool = ee7Var4.a;
            if (ee7Var4.b) {
                String obj2 = ee7Var4.toString();
                StringBuilder sb = new StringBuilder(obj2.length() + 47);
                sb.append("Callback proxy ");
                sb.append(obj2);
                sb.append(" being reused. This is not safe.");
                Log.w("GmsClient", sb.toString());
            }
        }
        if (bool != null) {
            uu uuVar2 = ee7Var4.f;
            int i6 = ee7Var4.d;
            if (i6 != 0) {
                uuVar2.A(1, null);
                Bundle bundle = ee7Var4.e;
                ee7Var4.b(new sz0(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!ee7Var4.a()) {
                uuVar2.A(1, null);
                ee7Var4.b(new sz0(8, null, null));
            }
        }
        synchronized (ee7Var4) {
            ee7Var4.b = true;
        }
        ee7Var4.c();
    }
}
