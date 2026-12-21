package org.telegram.ui.Opexgram;
import android.util.Log;
import androidx.car.app.hardware.info.EnergyProfile;

public final /* synthetic */ class vm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn7 b;

    public /* synthetic */ vm7(kn7 kn7Var, byte b) {
        this.a = b;
        this.b = kn7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kn7 kn7Var = this.b;
        switch (b) {
            case 0:
                y03 y03Var = kn7.i;
                Log.i(y03Var.a, y03Var.d("transfer with type = %d has timed out", Integer.valueOf(kn7Var.e)));
                kn7Var.b(EnergyProfile.EVCONNECTOR_TYPE_OTHER);
                break;
            default:
                vn5 vn5Var = new vn5((Object) kn7Var, (byte) 12);
                or5 or5Var = kn7Var.f;
                vy8.h(or5Var);
                or5Var.a(vn5Var);
                break;
        }
    }
}
