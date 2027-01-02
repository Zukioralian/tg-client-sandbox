package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Task;

public final class x82 extends i82 {
    public static byte l = 1;

    public final Intent f() {
        int h = h();
        int i = h - 1;
        if (h == 0) {
            throw null;
        }
        Object teVar = this.e;
        Context context = this.a;
        if (i == 2) {
            yd7.a.a("getFallbackSignInIntent()", new Object[0]);
            Intent a = yd7.a(context, (GoogleSignInOptions) teVar);
            a.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
            return a;
        }
        if (i == 3) {
            return yd7.a(context, (GoogleSignInOptions) teVar);
        }
        yd7.a.a("getNoImplementationSignInIntent()", new Object[0]);
        Intent a2 = yd7.a(context, (GoogleSignInOptions) teVar);
        a2.setAction("com.google.android.gms.auth.NO_IMPL");
        return a2;
    }

    public final Task g() {
        BasePendingResult basePendingResult;
        byte b = 0;
        boolean z = h() == 3;
        yd7.a.a("Signing out", new Object[0]);
        yd7.b(this.a);
        kb7 kb7Var = this.i;
        if (z) {
            BasePendingResult z56Var = new z56(kb7Var, b);
            z56Var.setResult(Status.RESULT_SUCCESS);
            basePendingResult = z56Var;
        } else {
            wd7 wd7Var = new wd7(kb7Var, (byte) 0);
            kb7Var.b.d(1, wd7Var);
            basePendingResult = wd7Var;
        }
        return ql7.a(basePendingResult, new dc9((byte) 24));
    }

    public final synchronized int h() {
        byte b;
        b = l;
        if (b == 1) {
            Context context = this.a;
            j82 j82Var = j82.e;
            int c = j82Var.c(context, 12451000);
            if (c == 0) {
                b = 4;
                l = (byte) 4;
            } else if (j82Var.a(context, c, null) != null || mm1.a(context, "com.google.android.gms.auth.api.fallback") == 0) {
                b = 2;
                l = (byte) 2;
            } else {
                b = 3;
                l = (byte) 3;
            }
        }
        return b;
    }
    public x82(android.content.Context context, ve veVar, Object teVar, h82 h82Var) {
        super(context, veVar, teVar, h82Var);
    }

}
