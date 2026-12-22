package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.util.Log;

public final class yk5 implements ServiceConnection {
    public ci2 a;
    public final /* synthetic */ zk5 b;

    public yk5(zk5 zk5Var) {
        this.b = zk5Var;
    }

    public final boolean a() {
        return this.a != null;
    }

    public final boolean b(Intent intent, Bundle bundle) {
        ci2 ci2Var = this.a;
        if (ci2Var != null) {
            ai2 ai2Var = (ai2) ci2Var;
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.search.verification.api.ISearchActionVerificationService");
            int i = ev0.a;
            if (intent == null) {
                obtain.writeInt(0);
            } else {
                obtain.writeInt(1);
                intent.writeToParcel(obtain, 0);
            }
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            Parcel a = ai2Var.a(obtain, 1);
            boolean z = a.readInt() != 0;
            a.recycle();
            if (z) {
                return true;
            }
        }
        return false;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean z;
        ci2 ai2Var;
        z = this.b.dbg;
        if (z) {
            Log.d("SAVerificationClientS", "onServiceConnected");
        }
        int i = bi2.a;
        if (iBinder == null) {
            ai2Var = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.search.verification.api.ISearchActionVerificationService");
            ai2Var = queryLocalInterface instanceof ci2 ? (ci2) queryLocalInterface : new ai2(iBinder);
        }
        this.a = ai2Var;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z;
        this.a = null;
        z = this.b.dbg;
        if (z) {
            Log.d("SAVerificationClientS", "onServiceDisconnected");
        }
    }
}
