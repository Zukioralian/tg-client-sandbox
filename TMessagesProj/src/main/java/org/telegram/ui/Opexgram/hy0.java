package org.telegram.ui.Opexgram;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;

public class hy0 extends Dialog implements qu2, g54 {
    public su2 a;
    public final f54 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy0(Context context, int i) {
        super(context, i);
        context.getClass();
        this.b = new f54(new uh0(this, (byte) 25));
    }

    public static final void b(hy0 hy0Var) {
        hy0Var.onBackPressed();
    }

    public final void a() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(2131296730, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(2131296731, this);
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        a();
        super.addContentView(view, layoutParams);
    }

    @Override // qu2
    public final iu2 getLifecycle() {
        su2 su2Var = this.a;
        if (su2Var != null) {
            return su2Var;
        }
        su2 su2Var2 = new su2(this);
        this.a = su2Var2;
        return su2Var2;
    }

    @Override // g54
    public final f54 getOnBackPressedDispatcher() {
        return this.b;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.b.a();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            f54 f54Var = this.b;
            f54Var.e = onBackInvokedDispatcher;
            f54Var.b();
        }
        su2 su2Var = this.a;
        if (su2Var == null) {
            su2Var = new su2(this);
            this.a = su2Var;
        }
        su2Var.e(gu2.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        su2 su2Var = this.a;
        if (su2Var == null) {
            su2Var = new su2(this);
            this.a = su2Var;
        }
        su2Var.e(gu2.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        su2 su2Var = this.a;
        if (su2Var == null) {
            su2Var = new su2(this);
            this.a = su2Var;
        }
        su2Var.e(gu2.ON_DESTROY);
        this.a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        view.getClass();
        a();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        a();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        a();
        super.setContentView(view, layoutParams);
    }
}
