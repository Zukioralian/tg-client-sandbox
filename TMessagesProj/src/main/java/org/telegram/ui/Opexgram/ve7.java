package org.telegram.ui.Opexgram;
import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.data.DataHolder;

public final class ve7 extends o87 {
    public volatile int b;
    public final /* synthetic */ r37 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve7(r37 r37Var) {
        super("com.google.android.gms.wearable.internal.IWearableListener", (byte) 12);
        this.c = r37Var;
        this.b = -1;
    }

    public static final void s(m78 m78Var, boolean z, byte[] bArr) {
        try {
            m78Var.getClass();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken(m78Var.c);
            int i = oq7.a;
            obtain.writeInt(z ? 1 : 0);
            obtain.writeByteArray(bArr);
            try {
                m78Var.b.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RemoteException e) {
            Log.e("WearableLS", "Failed to send a response back", e);
        }
    }

    @Override // o87
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        m78 m78Var;
        m78 m78Var2 = null;
        if (i == 13) {
            Object obj = (bf8) oq7.a(parcel, bf8.CREATOR);
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                m78Var2 = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IRpcResponseCallback");
                if (queryLocalInterface instanceof m78) {
                    m78Var2 = (m78) queryLocalInterface;
                } else {
                    m78Var = new m78(readStrongBinder, "com.google.android.gms.wearable.internal.IRpcResponseCallback", (byte) 9);
                    oq7.b(parcel);
                    r(new ad5(this, obj, m78Var, false, (byte) 9), "onRequestReceived", obj);
                }
            }
            m78Var = m78Var2;
            oq7.b(parcel);
            r(new ad5(this, obj, m78Var, false, (byte) 9), "onRequestReceived", obj);
        } else if (i != 14) {
            byte b = 23;
            byte b2 = 24;
            boolean z = false;
            switch (i) {
                case 1:
                    DataHolder dataHolder = (DataHolder) oq7.a(parcel, DataHolder.CREATOR);
                    oq7.b(parcel);
                    try {
                        if (!r(new gv7((Object) this, (Object) dataHolder, z, (byte) 21), "onDataItemChanged", String.valueOf(dataHolder) + ", rows=" + dataHolder.getCount())) {
                            break;
                        }
                    } finally {
                        dataHolder.close();
                    }
                    break;
                case 2:
                    Object obj2 = (bf8) oq7.a(parcel, bf8.CREATOR);
                    oq7.b(parcel);
                    r(new z42(this, obj2, false, (byte) 20), "onMessageReceived", obj2);
                    break;
                case 3:
                    ti8 ti8Var = (ti8) oq7.a(parcel, ti8.CREATOR);
                    oq7.b(parcel);
                    r(new um9(this, ti8Var, (byte) 0), "onPeerConnected", ti8Var);
                    break;
                case 4:
                    ti8 ti8Var2 = (ti8) oq7.a(parcel, ti8.CREATOR);
                    oq7.b(parcel);
                    r(new um9(this, ti8Var2, (byte) 1), "onPeerDisconnected", ti8Var2);
                    break;
                case 5:
                    Object createTypedArrayList = parcel.createTypedArrayList(ti8.CREATOR);
                    oq7.b(parcel);
                    r(new z42(this, createTypedArrayList, false, (byte) 23), "onConnectedNodes", createTypedArrayList);
                    break;
                case 6:
                    Object obj3 = (f69) oq7.a(parcel, f69.CREATOR);
                    oq7.b(parcel);
                    r(new z42(this, obj3, false, (byte) 24), "onNotificationReceived", obj3);
                    break;
                case 7:
                    Object obj4 = (gm7) oq7.a(parcel, gm7.CREATOR);
                    oq7.b(parcel);
                    r(new z42(this, obj4, false, (byte) 25), "onChannelEvent", obj4);
                    break;
                case 8:
                    Object obj5 = (fi7) oq7.a(parcel, fi7.CREATOR);
                    oq7.b(parcel);
                    r(new gv7(this, obj5, z, b), "onConnectedCapabilityChanged", obj5);
                    break;
                case 9:
                    Object obj6 = (nr8) oq7.a(parcel, nr8.CREATOR);
                    oq7.b(parcel);
                    r(new gv7(this, obj6, z, b2), "onEntityUpdate", obj6);
                    break;
                default:
                    return false;
            }
        } else {
            oq7.b(parcel);
        }
        return true;
    }

    public final boolean r(Runnable runnable, String str, Object obj) {
        Object obj2;
        boolean z;
        pc9 pc9Var;
        ComponentName componentName;
        if (Log.isLoggable("WearableLS", 3)) {
            componentName = this.c.zza;
            Log.d("WearableLS", String.format("%s: %s %s", str, componentName.toString(), obj));
        }
        int callingUid = Binder.getCallingUid();
        if (callingUid != this.b) {
            if (mv8.a(this.c).b() && f39.b(this.c, callingUid, "com.google.android.wearable.app.cn")) {
                this.b = callingUid;
            } else {
                if (!f39.a(this.c, callingUid)) {
                    Log.e("WearableLS", "Caller is not GooglePlayServices; caller UID: " + callingUid);
                    return false;
                }
                this.b = callingUid;
            }
        }
        obj2 = this.c.zzf;
        synchronized (obj2) {
            r37 r37Var = this.c;
            z = r37Var.zzg;
            if (z) {
                return false;
            }
            pc9Var = r37Var.zzb;
            pc9Var.post(runnable);
            return true;
        }
    }
}
