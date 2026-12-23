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

    public final Object a(Object value, k21 continuation) {
        fu5 state;
        if (continuation instanceof fu5 && ((((fu5) continuation).d & Integer.MIN_VALUE) != 0)) {
            state = (fu5) continuation;
            state.d -= Integer.MIN_VALUE;
        } else {
            state = new fu5(this, continuation);
        }
        Object result = state.b;
        gu5 migration = this;
        int label = state.d;
        if (label == 0) {
            a09.b(result);
            state.a = migration;
            state.d = 1;
            result = migration.a.invoke(value, state);
            if (result == c31.a) {
                return c31.a;
            }
        } else if (label == 1) {
            migration = state.a;
            a09.b(result);
        } else {
            le6.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        if (!((Boolean) result).booleanValue()) {
            return Boolean.FALSE;
        }
        LinkedHashSet keys = migration.f;
        yb6 preferences = migration.e;
        boolean hasKeys = true;
        if (keys == null) {
            Map<String, ?> all = ((SharedPreferences) preferences.a()).getAll();
            all.getClass();
            if (all.isEmpty()) {
                hasKeys = false;
            }
        } else {
            SharedPreferences stored = (SharedPreferences) preferences.a();
            hasKeys = false;
            if (!keys.isEmpty()) {
                Iterator iterator = keys.iterator();
                while (iterator.hasNext()) {
                    if (stored.contains((String) iterator.next())) {
                        hasKeys = true;
                        break;
                    }
                }
            }
        }
        return Boolean.valueOf(hasKeys);
    }
}
