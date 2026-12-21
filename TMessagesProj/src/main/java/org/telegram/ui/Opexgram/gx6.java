package org.telegram.ui.Opexgram;
import android.view.View;
import java.util.Comparator;

public final class gx6 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zw6 zw6Var = (zw6) ((View) obj).getLayoutParams();
        zw6 zw6Var2 = (zw6) ((View) obj2).getLayoutParams();
        boolean z = zw6Var.a;
        return z != zw6Var2.a ? z ? 1 : -1 : zw6Var.e - zw6Var2.e;
    }
}
