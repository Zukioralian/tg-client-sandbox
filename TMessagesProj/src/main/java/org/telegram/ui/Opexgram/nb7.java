package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

public final class nb7 implements OnCompleteListener {
    public final o82 a;
    public final char b;
    public final cf c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public nb7(o82 o82Var, int i, cf cfVar, long j, long j2) {
        this.a = o82Var;
        this.b = i;
        this.c = cfVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static uz0 a(hb7 hb7Var, uu uuVar, int i) {
        rw8 rw8Var = uuVar.B;
        uz0 uz0Var = rw8Var == null ? null : rw8Var.d;
        if (uz0Var != null && uz0Var.b) {
            int[] iArr = uz0Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = uz0Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (hb7Var.n >= uz0Var.e) {
                    return uz0Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (hb7Var.n >= uz0Var.e) {
                        break;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        long j2;
        o82 o82Var = this.a;
        if (o82Var.f()) {
            wg5 wg5Var = (wg5) vg5.n().b;
            if (wg5Var == null || wg5Var.b) {
                hb7 hb7Var = (hb7) o82Var.p.get(this.c);
                if (hb7Var != null) {
                    f82 f82Var = hb7Var.b;
                    if (f82Var instanceof uu) {
                        f82 f82Var2 = f82Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = f82Var2.v;
                        if (wg5Var != null) {
                            z &= wg5Var.c;
                            i = wg5Var.d;
                            i3 = wg5Var.e;
                            i2 = wg5Var.a;
                            if (f82Var2.B != null && !f82Var2.r()) {
                                uz0 a = a(hb7Var, f82Var2, this.b);
                                if (a == null) {
                                    return;
                                }
                                boolean z2 = a.c && j3 > 0;
                                i3 = a.e;
                                z = z2;
                            }
                        } else {
                            i = 5000;
                            i2 = 0;
                            i3 = 100;
                        }
                        int i7 = i;
                        int i8 = -1;
                        if (task.isSuccessful()) {
                            i5 = 0;
                        } else if (task.isCanceled()) {
                            i6 = -1;
                            i5 = 100;
                        } else {
                            Exception exception = task.getException();
                            if (exception instanceof we) {
                                Status status = ((we) exception).getStatus();
                                i4 = status.a;
                                sz0 sz0Var = status.d;
                                if (sz0Var != null) {
                                    i5 = i4;
                                    i6 = sz0Var.b;
                                }
                            } else {
                                i4 = EnergyProfile.EVCONNECTOR_TYPE_OTHER;
                            }
                            i5 = i4;
                            i6 = -1;
                        }
                        if (z) {
                            long j4 = this.e;
                            long currentTimeMillis = System.currentTimeMillis();
                            i8 = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = currentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        ob7 ob7Var = new ob7(new bv3(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        ya5 ya5Var = o82Var.t;
                        ya5Var.sendMessage(ya5Var.obtainMessage(18, ob7Var));
                    }
                }
            }
        }
    }
}
