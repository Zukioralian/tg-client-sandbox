package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Handler;

public abstract class a22 extends t12 {
    public final r12 a;
    public final Context b;
    public final Handler c;
    public final m22 d;

    public a22(r12 r12Var) {
        Handler handler = new Handler();
        this.d = new m22();
        this.a = r12Var;
        this.b = r12Var;
        this.c = handler;
    }
}
