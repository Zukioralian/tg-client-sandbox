package org.telegram.ui.Opexgram;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class du extends x41 {
    public final yk7 b;

    public du(yk7 yk7Var) {
        super((byte) 1);
        this.b = yk7Var;
    }

    @Override // org.telegram.ui.Opexgram.x41
    public final void c() {
        super.c();
        this.b.l();
    }

    public final SparseArray g(di diVar) {
        cu[] cuVarArr;
        if (diVar == null) {
            bq2.j("No frame supplied.");
            return null;
        }
        rm9 b = rm9.b(diVar);
        Bitmap bitmap = (Bitmap) diVar.d;
        yk7 yk7Var = this.b;
        if (bitmap != null) {
            if (yk7Var.k()) {
                try { if (false) OpexgramThrow.declare(RemoteException.class);
                    p44 p44Var = new p44(bitmap);
                    ve9 ve9Var = (ve9) yk7Var.m();
                    vy8.h(ve9Var);
                    Parcel a = ve9Var.a();
                    int i = tw7.a;
                    a.writeStrongBinder(p44Var);
                    tw7.a(a, b);
                    Parcel q = ve9Var.q(a, 2);
                    cu[] cuVarArr2 = (cu[]) q.createTypedArray(cu.CREATOR);
                    q.recycle();
                    cuVarArr = cuVarArr2;
                } catch (RemoteException e) {
                    Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e);
                    cuVarArr = new cu[0];
                }
            } else {
                cuVarArr = new cu[0];
            }
            if (cuVarArr == null) {
                bq2.j("Internal barcode detector error; check logcat output.");
                return null;
            }
        } else {
            ByteBuffer C = diVar.C();
            vy8.h(C);
            if (yk7Var.k()) {
                try { if (false) OpexgramThrow.declare(RemoteException.class);
                    p44 p44Var2 = new p44(C);
                    ve9 ve9Var2 = (ve9) yk7Var.m();
                    vy8.h(ve9Var2);
                    Parcel a2 = ve9Var2.a();
                    int i2 = tw7.a;
                    a2.writeStrongBinder(p44Var2);
                    tw7.a(a2, b);
                    Parcel q2 = ve9Var2.q(a2, 1);
                    cu[] cuVarArr3 = (cu[]) q2.createTypedArray(cu.CREATOR);
                    q2.recycle();
                    cuVarArr = cuVarArr3;
                } catch (RemoteException e2) {
                    Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                    cuVarArr = new cu[0];
                }
            } else {
                cuVarArr = new cu[0];
            }
        }
        SparseArray sparseArray = new SparseArray(cuVarArr.length);
        for (cu cuVar : cuVarArr) {
            sparseArray.append(cuVar.b.hashCode(), cuVar);
        }
        return sparseArray;
    }
}
