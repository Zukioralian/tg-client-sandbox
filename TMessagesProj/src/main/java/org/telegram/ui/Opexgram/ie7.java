package org.telegram.ui.Opexgram;
import org.telegram.messenger.IMapsProvider;
import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import org.telegram.messenger.GoogleMapsProvider;
import org.telegram.messenger.IMapsProvider.OnCameraMoveStartedListener;
import org.telegram.messenger.IMapsProvider.OnMarkerClickListener;

public final class ie7 extends o87 {
    public final /* synthetic */ byte b = 4;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie7(p8 p8Var) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = p8Var;
    }

    @Override // o87
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        boolean opex_lambda$setOnMarkerClickListener$1;
        byte b = this.b;
        ze7 ze7Var = null;
        uf8 uf8Var = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i == 1) {
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                        ze7Var = queryLocalInterface instanceof ze7 ? (ze7) queryLocalInterface : new rr9(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                    fq7.a(parcel);
                    throw new UnsupportedOperationException();
                }
                break;
            case 1:
                s82 s82Var = (s82) obj;
                if (i == 1) {
                    s82Var.onFinish();
                } else if (i == 2) {
                    s82Var.onCancel();
                }
                parcel2.writeNoException();
                break;
            case 2:
                if (i == 1) {
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                        uf8Var = queryLocalInterface2 instanceof uf8 ? (uf8) queryLocalInterface2 : new uf8(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                    fq7.a(parcel);
                    throw new UnsupportedOperationException();
                }
                break;
            case 3:
                if (i == 1) {
                    xh2 r = p44.r(parcel.readStrongBinder());
                    fq7.a(parcel);
                    ((r82) obj).b.accept((Location) p44.s(r));
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 4:
                if (i == 1) {
                    ((p8) obj).b.run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            case 5:
                if (i == 1) {
                    int readInt = parcel.readInt();
                    fq7.a(parcel);
                    throw new UnsupportedOperationException();
                }
                break;
            case 6:
                if (i == 1) {
                    ((p8) obj).b.run();
                    parcel2.writeNoException();
                    break;
                }
                break;
            default:
                if (i == 1) {
                    ((p8) obj).b.run();
                    parcel2.writeNoException();
                    break;
                }
                break;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie7(p8 p8Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = p8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie7(p8 p8Var, char c) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = p8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie7(x01 x01Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = x01Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie7(rr1 rr1Var) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = rr1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie7(r82 r82Var) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = r82Var;
    }

    public ie7(s82 s82Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = s82Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie7(s54 s54Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = s54Var;
    }
}
