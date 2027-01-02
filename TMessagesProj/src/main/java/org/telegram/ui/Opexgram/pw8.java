package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.tasks.Tasks;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicLong;

public final class pw8 extends i53 {
    public static final nt1[] k = {xp4.c};
    public static final cp9 l = cp9.c;
    public final Context d;
    public final ja6 e;
    public final so9 f;
    public final t79 g;
    public boolean h = true;
    public boolean i;
    public mp9 j;

    public pw8(ov3 ov3Var, ja6 ja6Var, so9 so9Var, t79 t79Var) {
        vy8.i(ov3Var, "MlKitContext can not be null");
        vy8.i(ja6Var, "SubjectSegmenterOptions can not be null");
        this.d = ov3Var.b();
        this.e = ja6Var;
        this.f = so9Var;
        this.g = t79Var;
    }

    @Override // xv3
    public final synchronized void b() {
        try {
        qp9 op9Var;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = false;
        try {
            z = ((aw3) Tasks.await(new wt1(this.d, wt1.p, te.g, h82.c).f(new ze9(k, (byte) 1)).addOnFailureListener(new cp9((byte) 28)))).a;
        } catch (InterruptedException | ExecutionException e) {
            Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e);
        }
        if (!z) {
            if (!this.i) {
                xp4.b(this.d, k);
                this.i = true;
            }
            f(if9.c, elapsedRealtime);
            throw new pv3("Waiting for the subject segmentation optional module to be downloaded. Please wait.", 14);
        }
        try {
            mp9 mp9Var = this.j;
            if (mp9Var == null) {
                IBinder b = mm1.c(this.d, mm1.b, "com.google.android.gms.mlkit_subject_segmentation").b("com.google.android.gms.mlkit.segmentation.subject.SubjectSegmenterCreator");
                if (b == null) {
                    op9Var = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator");
                    op9Var = queryLocalInterface instanceof qp9 ? (qp9) queryLocalInterface : new op9(b, "com.google.mlkit.vision.segmentation.subject.aidls.ISubjectSegmenterCreator", (byte) 8);
                }
                p44 p44Var = new p44(this.d);
                this.e.getClass();
                ja6 ja6Var = this.e;
                mp9Var = ((op9) op9Var).x(p44Var, new xp9(false, ja6Var.a, ja6Var.b, false, ja6Var.c));
                this.j = mp9Var;
            }
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                mp9Var.getClass();
                Parcel obtain = Parcel.obtain();
                obtain.writeInterfaceToken(mp9Var.c);
                mp9Var.t(obtain, 1);
                f(if9.b, elapsedRealtime);
            } catch (RemoteException e2) {
                f(if9.d, elapsedRealtime);
                throw new pv3("Failed to init module subject segmenter", e2);
            }
        } catch (Exception e3) {
            f(if9.f, elapsedRealtime);
            throw new pv3("Failed to load subject segmentation module", e3);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // xv3
    public final synchronized void c() {
        try {
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                mp9 mp9Var = this.j;
                if (mp9Var != null) {
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken(mp9Var.c);
                    mp9Var.t(obtain, 2);
                }
                this.j = null;
            } catch (RemoteException unused) {
                Log.e("SubjectSegmenterTask", "Failed to release subject segmenter");
            }
            this.h = true;
            so9 so9Var = this.f;
            lf9 lf9Var = lf9.ON_DEVICE_SUBJECT_SEGMENTATION_CLOSE;
            so9Var.getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (so9Var.d(lf9Var, elapsedRealtime)) {
                so9Var.i.put(lf9Var, Long.valueOf(elapsedRealtime));
                sk6 sk6Var = new sk6();
                sk6Var.c = re9.TYPE_THIN;
                s47.a(1, new ka0(so9Var, new zk(sk6Var, 0), lf9Var, so9Var.c(), (byte) 5));
            }
        } finally {
            this.j = null;
        }
    }

    @Override // i53
    public final Object e(kl2 kl2Var) {
        try {
        ha6 ha6Var;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            mp9 mp9Var = this.j;
            vy8.h(mp9Var);
            fp9 fp9Var = new fp9(-1, kl2Var.b, kl2Var.c, SystemClock.elapsedRealtime(), a08.a(kl2Var.d));
            Bitmap bitmap = kl2Var.a;
            vy8.h(bitmap);
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                vp9 x = mp9Var.x(new p44(bitmap), fp9Var);
                ArrayList arrayList = new ArrayList();
                if (this.e.b) {
                    ArrayList arrayList2 = x.a;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        sp9 sp9Var = (sp9) obj;
                        float[] fArr = sp9Var.a;
                        if (fArr != null) {
                            FloatBuffer allocate = FloatBuffer.allocate(fArr.length);
                            allocate.put(fArr);
                            allocate.rewind();
                        }
                        arrayList.add(new ga6(sp9Var.b, sp9Var.c, sp9Var.d, sp9Var.e, sp9Var.f));
                    }
                }
                g(if9.b, elapsedRealtime, this.h, kl2Var, x);
                this.h = false;
                float[] fArr2 = x.b;
                if (fArr2 != null) {
                    FloatBuffer allocate2 = FloatBuffer.allocate(fArr2.length);
                    allocate2.put(fArr2);
                    allocate2.rewind();
                }
                ha6Var = new ha6(arrayList);
            } catch (RemoteException e) {
                g(if9.e, elapsedRealtime, this.h, kl2Var, null);
                throw new pv3("Failed to run thin subject segmenter.", e);
            }
        }
        return ha6Var;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void f(if9 if9Var, long j) {
        this.f.b(new bo(j, this, if9Var), lf9.ON_DEVICE_SUBJECT_SEGMENTATION_LOAD);
    }

    public final void g(if9 if9Var, long j, boolean z, kl2 kl2Var, vp9 vp9Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.b(new mx6(this, elapsedRealtime, if9Var, z, kl2Var, vp9Var), lf9.ON_DEVICE_SUBJECT_SEGMENTATION_INFERENCE);
        pw3 pw3Var = new pw3((byte) 27);
        pw3Var.d = this.e.a();
        pw3Var.b = if9Var;
        pw3Var.c = Boolean.valueOf(z);
        b28 b28Var = new b28(pw3Var);
        lf9 lf9Var = lf9.UNKNOWN_EVENT;
        s47.a(1, new pd9(this.f, b28Var, elapsedRealtime));
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = currentTimeMillis - elapsedRealtime;
        t79 t79Var = this.g;
        short s = if9Var.a;
        synchronized (t79Var) {
            AtomicLong atomicLong = t79Var.b;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() == -1 || elapsedRealtime2 - t79Var.b.get() > 1800000) {
                t79Var.a.h(new xd6(0, Arrays.asList(new bv3(24336, s, 0, j2, currentTimeMillis, null, null, 0, -1)))).addOnFailureListener(new ws0((Object) t79Var, elapsedRealtime2, (byte) 9));
            }
        }
    }
}
