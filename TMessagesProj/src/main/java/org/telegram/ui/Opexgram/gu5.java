package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public final class gu5 {
    public final h91 a;
    public final hu5 b;
    public final Context c;
    public final String d;
    public final yb6 e;
    public final LinkedHashSet f;

    public gu5(Context context, String str, Set set, h91 h91Var, hu5 hu5Var) {
        set.getClass();
        oz4 oz4Var = new oz4((byte) 1, context, str);
        this.a = h91Var;
        this.b = hu5Var;
        this.c = context;
        this.d = str;
        this.e = new yb6(oz4Var);
        this.f = set == ju5.a ? null : new LinkedHashSet(set);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:

        if (r4.isEmpty() == false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, k21 k21Var) {
        fu5 fu5Var;
        Object obj2;
        int i;
        if (k21Var instanceof fu5) {
            fu5Var = (fu5) k21Var;
            int i2 = fu5Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fu5Var.d = i2 - Integer.MIN_VALUE;
                obj2 = fu5Var.b;
                i = fu5Var.d;
                boolean z = true;
                if (i != 0) {
                    a09.b(obj2);
                    fu5Var.a = this;
                    fu5Var.d = 1;
                    obj2 = this.a.invoke(obj, fu5Var);
                    c31 c31Var = c31.a;
                    if (obj2 == c31Var) {
                        return c31Var;
                    }
                } else {
                    if (i != 1) {
                        le6.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = fu5Var.a;
                    a09.b(obj2);
                }
                if (((Boolean) obj2).booleanValue()) {
                    return Boolean.FALSE;
                }
                LinkedHashSet linkedHashSet = this.f;
                yb6 yb6Var = this.e;
                if (linkedHashSet != null) {
                    SharedPreferences sharedPreferences = (SharedPreferences) yb6Var.a();
                    if (!linkedHashSet.isEmpty()) {
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            if (sharedPreferences.contains((String) it.next())) {
                                break;
                            }
                        }
                    }
                    z = false;
                    return Boolean.valueOf(z);
                }
                Map<String, ?> all = ((SharedPreferences) yb6Var.a()).getAll();
                all.getClass();
            }
        }
        fu5Var = new fu5(this, k21Var);
        obj2 = fu5Var.b;
        i = fu5Var.d;
        boolean z2 = true;
        if (i != 0) {
        }
        if (((Boolean) obj2).booleanValue()) {
        }
    }
}
