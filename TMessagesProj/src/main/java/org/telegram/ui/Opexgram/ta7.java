package org.telegram.ui.Opexgram;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;

public final class ta7 extends la7 {
    public final WeakReference c;

    public ta7(va7 va7Var) {
        super((byte) 1);
        this.c = new WeakReference(va7Var);
    }

    @Override // la7
    public final void s(rc7 rc7Var) {
        va7 va7Var = (va7) this.c.get();
        if (va7Var == null) {
            return;
        }
        ra7 ra7Var = new ra7(this, va7Var, va7Var, rc7Var);
        wa7 wa7Var = va7Var.a.e;
        wa7Var.sendMessage(wa7Var.obtainMessage(1, ra7Var));
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void f(Status status, qq1 qq1Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void n(Status status, pk2 pk2Var) {
        throw new UnsupportedOperationException();
    }
}
