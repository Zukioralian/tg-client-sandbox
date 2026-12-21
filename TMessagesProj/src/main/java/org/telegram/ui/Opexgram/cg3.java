package org.telegram.ui.Opexgram;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import android.view.Window;

public final class cg3 implements View.OnClickListener {
    public final /* synthetic */ byte a = 2;
    public final Object b;
    public final /* synthetic */ Object c;

    public cg3(ok6 ok6Var) {
        this.c = ok6Var;
        Context context = ok6Var.a.getContext();
        CharSequence charSequence = ok6Var.h;
        l5 l5Var = new l5();
        l5Var.e = 4096;
        l5Var.g = 4096;
        l5Var.l = null;
        l5Var.m = null;
        l5Var.n = false;
        l5Var.o = false;
        l5Var.p = 16;
        l5Var.i = context;
        l5Var.a = charSequence;
        this.b = l5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                dg3 dg3Var = (dg3) obj;
                ch3 ch3Var = (ch3) obj2;
                dg3Var.e.h.t = ch3Var;
                ch3Var.l();
                dg3Var.b.setVisibility(4);
                dg3Var.c.setVisibility(0);
                break;
            case 1:
                ok6 ok6Var = (ok6) obj;
                Window.Callback callback = ok6Var.k;
                if (callback != null && ok6Var.l) {
                    callback.onMenuItemSelected(0, (l5) obj2);
                    break;
                }
                break;
            default:
                try {
                    ((Context) obj2).startActivity((Intent) obj);
                    break;
                } catch (ActivityNotFoundException e) {
                    Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e);
                    return;
                }
        }
    }

    public cg3(Context context, Intent intent) {
        this.b = context;
        this.c = intent;
    }

    public cg3(dg3 dg3Var, ch3 ch3Var) {
        this.c = dg3Var;
        this.b = ch3Var;
    }
}
