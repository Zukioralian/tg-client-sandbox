package org.telegram.ui.Opexgram;
import android.os.Build;
import android.view.View;
import java.util.Objects;

public class i77 {
    public static final l77 b;
    public final l77 a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 34 ? new a77() : i >= 30 ? new z67() : i >= 29 ? new y67() : new x67()).b().a.a().a.b().a.c();
    }

    public i77(l77 l77Var) {
        this.a = l77Var;
    }

    public l77 a() {
        return this.a;
    }

    public l77 b() {
        return this.a;
    }

    public l77 c() {
        return this.a;
    }

    public ck1 e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i77)) {
            return false;
        }
        i77 i77Var = (i77) obj;
        return o() == i77Var.o() && n() == i77Var.n() && Objects.equals(k(), i77Var.k()) && Objects.equals(i(), i77Var.i()) && Objects.equals(e(), i77Var.e());
    }

    public ml2 f(int i) {
        return ml2.e;
    }

    public ml2 g(int i) {
        if ((i & 8) == 0) {
            return ml2.e;
        }
        bq2.j("Unable to query the maximum insets for IME");
        return null;
    }

    public ml2 h() {
        return k();
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), e()});
    }

    public ml2 i() {
        return ml2.e;
    }

    public ml2 j() {
        return k();
    }

    public ml2 k() {
        return ml2.e;
    }

    public ml2 l() {
        return k();
    }

    public l77 m(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean n() {
        return false;
    }

    public boolean o() {
        return false;
    }

    public boolean p(int i) {
        return true;
    }

    public void d(View view) {
    }

    public void q(ml2[] ml2VarArr) {
    }

    public void r(l77 l77Var) {
    }

    public void s(ml2 ml2Var) {
    }

    public void t(int i) {
    }
}
