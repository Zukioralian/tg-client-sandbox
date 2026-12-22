package org.telegram.ui.Opexgram;

import java.util.Collections;
import java.util.List;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public abstract class zp9 {
    public static final wp9 a = new wp9();
    public static final yp9 b = new yp9();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) gr9.g(obj, j);
        if (list instanceof tp9) {
            unmodifiableList = ((tp9) list).zzd();
        } else {
            if (wp9.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof qq9) && (list instanceof dp9)) {
                kn9 kn9Var = (kn9) ((dp9) list);
                boolean z = kn9Var.a;
                if (z && z) {
                    kn9Var.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        gr9.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
