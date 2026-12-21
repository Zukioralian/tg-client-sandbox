package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;

public final class th3 {
    public static final Object c = new Object();
    public static final HashMap d = new HashMap();
    public final wi3 a;
    public ph3 b;

    public th3(Context context, String str, zx4 zx4Var, gb5 gb5Var, gb5 gb5Var2, gb5 gb5Var3, do9 do9Var, Bundle bundle, Bundle bundle2, xx xxVar) {
        synchronized (c) {
            HashMap hashMap = d;
            if (hashMap.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=".concat(str));
            }
            hashMap.put(str, this);
        }
        this.a = new wi3(this, context, str, zx4Var, gb5Var, gb5Var2, gb5Var3, do9Var, bundle, bundle2, xxVar);
    }
}
