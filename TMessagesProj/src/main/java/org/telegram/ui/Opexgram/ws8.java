package org.telegram.ui.Opexgram;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

public abstract class ws8 {
    public static lr2 a() {
        kr2 kr2Var = (kr2) ov3.c().a(kr2.class);
        xf8 xf8Var = kr2Var.b;
        xf8Var.getClass();
        m79 m79Var = kr2Var.a;
        lr2 lr2Var = new lr2(xf8Var, m79Var, (Executor) kr2Var.c.a.get());
        ir5 ir5Var = new ir5((byte) 27, false);
        ir5Var.d = lr2Var.f;
        nv8 nv8Var = new nv8();
        nv8Var.b = lr2.e();
        ir5Var.e = new by8(nv8Var);
        zk zkVar = new zk(ir5Var, 1);
        Task task = m79Var.e;
        s47.a(1, new ka0(m79Var, zkVar, er8.ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE, task.isSuccessful() ? (String) task.getResult() : du2.c.a(m79Var.g), (byte) 3));
        ((xf8) lr2Var.d.get()).b.incrementAndGet();
        return lr2Var;
    }
}
