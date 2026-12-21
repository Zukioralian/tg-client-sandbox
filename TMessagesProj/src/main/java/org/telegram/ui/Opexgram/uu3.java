package org.telegram.ui.Opexgram;
import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

public final class uu3 {
    public final pr1 a;
    public final di b;
    public final HashMap c;

    public uu3(Context context, di diVar) {
        pr1 pr1Var = new pr1((byte) 18, (Object) context, false);
        this.c = new HashMap();
        this.a = pr1Var;
        this.b = diVar;
    }

    public final synchronized ln6 a(String str) {
        if (this.c.containsKey(str)) {
            return (ln6) this.c.get(str);
        }
        CctBackendFactory F = this.a.F(str);
        if (F == null) {
            return null;
        }
        di diVar = this.b;
        ln6 create = F.create(new fr((Context) diVar.d, (pu0) diVar.b, (pu0) diVar.c, str));
        this.c.put(str, create);
        return create;
    }
}
