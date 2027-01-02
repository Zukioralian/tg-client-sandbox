package org.telegram.ui.Opexgram;

import android.content.Context;
import android.graphics.PointF;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class yk7 extends vg3 {
    public final /* synthetic */ byte n = 0;
    public final x2 p;

    public yk7(Context context, l88 l88Var) {
        super(context, "FaceNativeHandle", "face");
        this.p = l88Var;
        m();
    }

    @Override // org.telegram.ui.Opexgram.vg3
    public final Object i(mm1 mm1Var, Context context) {
        mr8 u19Var;
        fh9 fh9Var;
        byte b = this.n;
        x2 x2Var = this.p;
        Object obj = null;
        switch (b) {
            case 0:
                if (mm1.a(context, "com.google.android.gms.vision.dynamite.face") > mm1.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = mm1Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = e69.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        u19Var = queryLocalInterface instanceof mr8 ? (mr8) queryLocalInterface : new u19(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    u19Var = null;
                } else {
                    IBinder b3 = mm1Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = e69.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        u19Var = queryLocalInterface2 instanceof mr8 ? (mr8) queryLocalInterface2 : new u19(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                    }
                    u19Var = null;
                }
                if (u19Var != null) {
                    p44 p44Var = new p44(context);
                    l88 l88Var = (l88) x2Var;
                    vy8.h(l88Var);
                    u19 u19Var2 = (u19) u19Var;
                    Parcel a = u19Var2.a();
                    int i3 = tw7.a;
                    a.writeStrongBinder(p44Var);
                    tw7.a(a, l88Var);
                    Parcel q = u19Var2.q(a, 1);
                    IBinder readStrongBinder = q.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        obj = queryLocalInterface3 instanceof ow8 ? (ow8) queryLocalInterface3 : new ow8(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                    }
                    q.recycle();
                    break;
                }
                break;
            default:
                IBinder b4 = mm1Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    fh9Var = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    fh9Var = queryLocalInterface4 instanceof fh9 ? (fh9) queryLocalInterface4 : new fh9(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                }
                if (fh9Var != null) {
                    p44 p44Var2 = new p44(context);
                    s19 s19Var = (s19) x2Var;
                    vy8.h(s19Var);
                    Parcel a2 = fh9Var.a();
                    int i4 = tw7.a;
                    a2.writeStrongBinder(p44Var2);
                    tw7.a(a2, s19Var);
                    Parcel q2 = fh9Var.q(a2, 1);
                    IBinder readStrongBinder2 = q2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        obj = queryLocalInterface5 instanceof ve9 ? (ve9) queryLocalInterface5 : new ve9(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                    }
                    q2.recycle();
                    break;
                }
                break;
        }
        return obj;
    }

    @Override // org.telegram.ui.Opexgram.vg3
    public final void j() {
        switch (this.n) {
            case 0:
                ow8 ow8Var = (ow8) m();
                vy8.h(ow8Var);
                ow8Var.s(ow8Var.a());
                break;
            default:
                if (k()) {
                    ve9 ve9Var = (ve9) m();
                    vy8.h(ve9Var);
                    ve9Var.s(ve9Var.a());
                    break;
                }
                break;
        }
    }

    public final bt1[] n(ByteBuffer byteBuffer, rm9 rm9Var) {
        gr2[] gr2VarArr;
        dc9[] dc9VarArr;
        if (!k()) {
            return new bt1[0];
        }
        try { if (false) OpexgramThrow.declare(RemoteException.class);
            p44 p44Var = new p44(byteBuffer);
            ow8 ow8Var = (ow8) m();
            vy8.h(ow8Var);
            Parcel a = ow8Var.a();
            int i = tw7.a;
            a.writeStrongBinder(p44Var);
            tw7.a(a, rm9Var);
            Parcel q = ow8Var.q(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) q.createTypedArray(FaceParcel.CREATOR);
            q.recycle();
            bt1[] bt1VarArr = new bt1[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.zza;
                new PointF(faceParcel.zzb, faceParcel.zzc);
                LandmarkParcel[] landmarkParcelArr = faceParcel.zzi;
                if (landmarkParcelArr == null) {
                    gr2VarArr = new gr2[0];
                } else {
                    gr2[] gr2VarArr2 = new gr2[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        gr2VarArr2[i4] = new gr2(new PointF(landmarkParcel.zza, landmarkParcel.zzb), landmarkParcel.zzc);
                    }
                    gr2VarArr = gr2VarArr2;
                }
                com.google.android.gms.vision.face.internal.client.zza[] le7VarArr = faceParcel.zzm;
                if (le7VarArr == null) {
                    dc9VarArr = new dc9[0];
                } else {
                    dc9[] dc9VarArr2 = new dc9[le7VarArr.length];
                    for (int i5 = 0; i5 < le7VarArr.length; i5++) {
                        PointF[] pointFArr = le7VarArr[i5].zza;
                        dc9VarArr2[i5] = new dc9((byte) 15);
                    }
                    dc9VarArr = dc9VarArr2;
                }
                bt1VarArr[i2] = new bt1(i3, gr2VarArr, dc9VarArr);
            }
            return bt1VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new bt1[0];
        }
    }

    public yk7(Context context, s19 s19Var) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.p = s19Var;
        m();
    }

    @Override
    public ug3 d(String str) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void f(zf3 zf3Var) {
        throw new UnsupportedOperationException();
    }
}
