package org.telegram.ui.Opexgram;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class b07 implements pb5 {
    public final String[] a;

    @Override // pb5
    public final void accept(Object obj, Object obj2) {
        v19 v19Var = new v19((TaskCompletionSource) obj2, (byte) 0);
        ch7 ch7Var = (ch7) ((af9) obj).k();
        Parcel p = ch7Var.p();
        wp7.d(p, v19Var);
        p.writeStringArray(this.a);
        ch7Var.u(p, 5);
    }

    public b07(String[] strArr) {
        this.a = strArr;
    }
}
