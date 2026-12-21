package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.Collections;
import java.util.List;

public final class tg7 {
    public final Context a;
    public final String b;
    public final if7 c;
    public final ra0 d;
    public final bm7 e;

    public tg7(Context context, ra0 ra0Var, bm7 bm7Var) {
        String a;
        boolean isEmpty = Collections.unmodifiableList(ra0Var.b).isEmpty();
        String str = ra0Var.a;
        if (isEmpty) {
            a = wx7.a(str);
        } else {
            List unmodifiableList = Collections.unmodifiableList(ra0Var.b);
            if (str == null) {
                bq2.j("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                bq2.j("namespaces cannot be null");
                throw null;
            }
            a = fj9.a(new fj9(str, unmodifiableList));
        }
        this.c = new if7(this);
        this.a = context.getApplicationContext();
        vy8.f(a);
        this.b = a;
        this.d = ra0Var;
        this.e = bm7Var;
    }
}
