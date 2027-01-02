package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public final class h07 implements cl7 {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public h07(Context context, Looper looper, ac6 ac6Var) {
        this.c = new by5(context.getApplicationContext(), (byte) 5);
        this.d = ac6Var.a(looper, null);
        this.e = ac6Var.a(Looper.getMainLooper(), null);
    }

    @Override // cl7
    public final ArrayList a(kl2 kl2Var) {
        try {
        if (((pf9) this.e) == null) {
            zzb();
        }
        pf9 pf9Var = (pf9) this.e;
        vy8.h(pf9Var);
        if (!this.a) {
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                pf9Var.t(pf9Var.p(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new pv3("Failed to init thin image labeler.", e);
            }
        }
        int i = kl2Var.b;
        int i2 = kl2Var.c;
        int a = a08.a(kl2Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = kl2Var.a;
        vy8.h(bitmap);
        p44 p44Var = new p44(bitmap);
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            Parcel p = pf9Var.p();
            int i3 = iq7.a;
            p.writeStrongBinder(p44Var);
            p.writeInt(1);
            int r = d09.r(p, 20293);
            d09.q(p, 1, 4);
            p.writeInt(-1);
            d09.q(p, 2, 4);
            p.writeInt(i);
            d09.q(p, 3, 4);
            p.writeInt(i2);
            d09.q(p, 4, 4);
            p.writeInt(a);
            d09.q(p, 5, 8);
            p.writeLong(elapsedRealtime);
            d09.s(p, r);
            Parcel r2 = pf9Var.r(p, 3);
            ArrayList createTypedArrayList = r2.createTypedArrayList(zf9.CREATOR);
            r2.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                zf9 zf9Var = (zf9) obj;
                arrayList.add(new vi2(zf9Var.b, zf9Var.d, zf9Var.a, zf9Var.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new pv3("Failed to run thin image labeler.", e2);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void b(boolean z, boolean z2) {
        cc6 cc6Var = (cc6) this.d;
        if (z && z2) {
            cc6Var.e(new uo1(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        cc6 cc6Var2 = (cc6) this.e;
        cc6Var2.a.postDelayed(new pz6(this, atomicBoolean, (byte) 5), 1000L);
        cc6Var.e(new k80(this, atomicBoolean, z, z2, (byte) 6));
    }

    public final void c(boolean z) {
        if (this.b != z) {
            this.b = z;
            if (this.a) {
                b(true, z);
            }
        }
    }

    @Override // cl7
    public final void zzb() {
        try {
        wf9 rf9Var;
        Context context = (Context) this.c;
        if (((pf9) this.e) != null) {
            return;
        }
        try { if (false) OpexgramThrow.declare(km1.class); if (false) OpexgramThrow.declare(RemoteException.class);
            IBinder b = mm1.c(context, mm1.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = uf9.b;
            if (b == null) {
                rf9Var = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                rf9Var = queryLocalInterface instanceof wf9 ? (wf9) queryLocalInterface : new rf9(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
            }
            this.e = ((rf9) rf9Var).x(new p44(context), new eg9(((zi2) this.d).a, -1));
        } catch (RemoteException e) {
            throw new pv3("Failed to create thin image labeler.", e);
        } catch (km1 unused) {
            if (!this.b) {
                xp4.a(context);
                this.b = true;
            }
            throw new pv3("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // cl7
    public final void zzc() {
        pf9 pf9Var = (pf9) this.e;
        if (pf9Var != null) {
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                pf9Var.t(pf9Var.p(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public h07(Context context, zi2 zi2Var) {
        this.c = context;
        this.d = zi2Var;
    }
}
