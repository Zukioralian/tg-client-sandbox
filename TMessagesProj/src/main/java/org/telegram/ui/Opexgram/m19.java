package org.telegram.ui.Opexgram;
import java.util.concurrent.Executor;

public abstract class m19 {
    public static ax7 a(ja6 ja6Var) {
        tq7 tq7Var = (tq7) ov3.c().a(tq7.class);
        pw8 pw8Var = (pw8) tq7Var.a.b(ja6Var);
        Executor executor = (Executor) tq7Var.b.a.get();
        so9 b = ap9.b();
        ax7 ax7Var = new ax7(pw8Var, executor);
        sk6 sk6Var = new sk6();
        sk6Var.c = re9.TYPE_THIN;
        fj9 fj9Var = new fj9();
        fj9Var.b = ja6Var.a();
        fj9Var.a = if9.NO_ERROR;
        sk6Var.d = new uk9(fj9Var);
        s47.a(1, new ka0(b, new zk(sk6Var, 1), lf9.ON_DEVICE_SUBJECT_SEGMENTATION_CREATE, b.c(), (byte) 5));
        return ax7Var;
    }
}
