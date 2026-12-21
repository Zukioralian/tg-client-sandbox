package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class ag8 {
    public static final y03 i = new y03("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final or5 a;
    public final kn7 b;
    public final dg7 c;
    public Long e;
    public on6 g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public ag8(Context context, wt1 wt1Var, or5 or5Var, kn7 kn7Var, dg7 dg7Var) {
        this.a = or5Var;
        this.b = kn7Var;
        this.c = dg7Var;
    }

    public final void a(final ud9 ud9Var, final int i2) {
        this.f.execute(new Runnable() { // from class: q88
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                gr grVar;
                on6 on6Var;
                sd9 n = ud9.n(ud9Var);
                ag8 ag8Var = ag8.this;
                String str = ag8Var.d;
                n.c();
                ud9.v((ud9) n.b, str);
                n.c();
                ud9.w((ud9) n.b, str);
                Long l = ag8Var.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    ud9.x((ud9) n.b, longValue);
                }
                ud9 ud9Var2 = (ud9) n.a();
                byte b = ag8Var.h;
                int i3 = b - 1;
                gr grVar2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        grVar = new gr(Integer.valueOf(s - 1), ud9Var2, o05.a, null);
                    }
                    ag8.i.b("analytics event: %s", grVar2);
                    vy8.h(grVar2);
                    on6Var = ag8Var.g;
                    if (on6Var == null) {
                        on6Var.a(grVar2);
                        return;
                    }
                    return;
                }
                grVar = new gr(Integer.valueOf(s - 1), ud9Var2, o05.b, null);
                grVar2 = grVar;
                ag8.i.b("analytics event: %s", grVar2);
                vy8.h(grVar2);
                on6Var = ag8Var.g;
                if (on6Var == null) {
                }
            }
        });
    }
}
