package org.telegram.ui.Opexgram;

public class wy2 extends sw6 {
    public static final wv3 d = new wv3((byte) (19));
    public final jx5 b = new jx5();
    public boolean c = false;

    @Override // sw6
    public final void b() {
        jx5 jx5Var = this.b;
        int i = jx5Var.c;
        for (int i2 = 0; i2 < i; i2++) {
            vy2 vy2Var = (vy2) jx5Var.b[i2];
            md7 md7Var = vy2Var.l;
            md7Var.b();
            md7Var.c = true;
            k50 k50Var = vy2Var.n;
            if (k50Var != null) {
                vy2Var.g(k50Var);
            }
            vy2 vy2Var2 = md7Var.a;
            if (vy2Var2 == null) {
                le6.f("No listener register");
                return;
            }
            if (vy2Var2 != vy2Var) {
                bq2.j("Attempting to unregister the wrong listener");
                return;
            }
            md7Var.a = null;
            md7Var.d = true;
            md7Var.b = false;
            md7Var.c = false;
            md7Var.e = false;
        }
        int i3 = jx5Var.c;
        Object[] objArr = jx5Var.b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        jx5Var.c = 0;
    }
}
