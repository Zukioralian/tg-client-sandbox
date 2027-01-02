package org.telegram.ui.Opexgram;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

public abstract class p29 {
    public static void a(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            pk6.a(view, charSequence);
            return;
        }
        rk6 rk6Var = rk6.r;
        if (rk6Var != null && rk6Var.a == view) {
            rk6.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new rk6(view, charSequence);
            return;
        }
        rk6 rk6Var2 = rk6.s;
        if (rk6Var2 != null && rk6Var2.a == view) {
            rk6Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }
}
