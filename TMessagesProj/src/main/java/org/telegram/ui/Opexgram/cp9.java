package org.telegram.ui.Opexgram;
import android.util.Log;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Executors;

public final class cp9 implements s21, Continuation, wm6, s60, g44, z45, dz3, uw6, ua6, rv6, jy0, OnFailureListener {
    public static cp9 b;
    public static final cp9 c = new cp9((byte) 1);
    public static final cp9 d = new cp9((byte) 2);
    public static final /* synthetic */ cp9 e = new cp9((byte) 3);
    public static final cp9 f = new cp9((byte) 4);
    public static final cp9 h = new cp9((byte) 5);
    public static final cp9 l = new cp9((byte) 6);
    public static final cp9 n = new cp9((byte) 7);
    public static final cp9 p = new cp9((byte) 8);
    public static final cp9 r = new cp9((byte) 9);
    public static final /* synthetic */ cp9 s = new cp9((byte) 10);
    public static final cp9 t = new cp9((byte) 11);
    public static final /* synthetic */ cp9 v = new cp9((byte) 12);
    public final /* synthetic */ byte a;

    public /* synthetic */ cp9(byte b2) {
        this.a = b2;
    }

    public static synchronized void c() {
        synchronized (cp9.class) {
            if (b == null) {
                b = new cp9((byte) 0);
            }
        }
    }

    @Override // g44
    public final Object J() {
        return new ArrayList();
    }

    @Override // s60
    public final byte[] a(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // wm6
    public final Object apply(Object obj) {
        switch (this.a) {
        }
        return (byte[]) obj;
    }

    @Override // jy0
    public final Object b(ir5 ir5Var) {
        switch (this.a) {
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return new wv3((byte) 0);
            default:
                return new vb5(ir5Var.H(ub5.class));
        }
    }

    @Override // rv6
    public final void d() {
    }

    @Override // ua6
    public final wa6 e(t02 t02Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // ua6
    public final int g(t02 t02Var) {
        return 1;
    }

    @Override // z45
    public final Object get() {
        return new vd2(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override // rv6
    public final void h() {
    }

    @Override // uw6
    public final sw6 i(Class cls, w41 w41Var) {
        w41Var.getClass();
        return new sj5();
    }

    @Override // uw6
    public final /* synthetic */ sw6 l(pt0 pt0Var, w41 w41Var) {
        return rq5.a(this, pt0Var, w41Var);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
    }

    @Override // rv6
    public final void onFirstFrameRendered() {
    }

    @Override // rv6
    public final void onVideoSizeChanged(uv6 uv6Var) {
    }

    @Override // ua6
    public final boolean supportsFormat(t02 t02Var) {
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        ve veVar = wt1.r;
        return null;
    }
}
