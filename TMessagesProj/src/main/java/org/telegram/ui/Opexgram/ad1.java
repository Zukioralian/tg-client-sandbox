package org.telegram.ui.Opexgram;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.List;

public final class ad1 implements nu2 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public ad1(Object obj) {
        this.a = (byte) 2;
        this.b = obj;
        st0 st0Var = st0.c;
        Class<?> cls = obj.getClass();
        qt0 qt0Var = (qt0) st0Var.a.get(cls);
        this.c = qt0Var == null ? st0Var.a(cls, null) : qt0Var;
    }

    @Override // nu2
    public final void b(qu2 qu2Var, gu2 gu2Var) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                tn1 tn1Var = (tn1) obj;
                int i = zc1.a[gu2Var.ordinal()];
                if (i == 3) {
                    (Build.VERSION.SDK_INT >= 28 ? yy0.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new d80((byte) 1), 500L);
                    tn1Var.a.b(tn1Var);
                } else if (i == 7) {
                    bq2.j("ON_ANY must not been send by anybody");
                    break;
                }
                nu2 nu2Var = (nu2) obj2;
                if (nu2Var != null) {
                    nu2Var.b(qu2Var, gu2Var);
                    break;
                }
                break;
            case 1:
                if (gu2Var == gu2.ON_START) {
                    ((iu2) obj).b(this);
                    ((wj5) obj2).d();
                    break;
                }
                break;
            default:
                HashMap hashMap = ((qt0) obj2).a;
                qt0.a((List) hashMap.get(gu2Var), qu2Var, gu2Var, obj);
                qt0.a((List) hashMap.get(gu2.ON_ANY), qu2Var, gu2Var, obj);
                break;
        }
    }

    public /* synthetic */ ad1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
