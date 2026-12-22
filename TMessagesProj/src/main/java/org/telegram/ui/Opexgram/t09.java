package org.telegram.ui.Opexgram;
import java.util.Collections;
import java.util.List;

public abstract class t09 {
    public static final d19 a = new d19();
    public static final q19 b = new q19();

    public abstract void a(hx8 hx8Var, hx8 hx8Var2, long j);

    public void b(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) ca9.l(obj, j);
        if (list instanceof y09) {
            unmodifiableList = ((y09) list).zze();
        } else {
            if (d19.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof r59) && (list instanceof fz8)) {
                fz8 fz8Var = (fz8) list;
                if (fz8Var.zza()) {
                    fz8Var.zzb();
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        ca9.d(j, obj, unmodifiableList);
    }
}
