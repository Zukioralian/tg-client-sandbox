package org.telegram.ui.Opexgram;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

public final class am3 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, sm3 {
    public zl3 a;
    public j8 b;
    public vw2 c;

    @Override // sm3
    public final boolean K(zl3 zl3Var) {
        return false;
    }

    @Override // sm3
    public final void c(zl3 zl3Var, boolean z) {
        j8 j8Var;
        if ((z || zl3Var == this.a) && (j8Var = this.b) != null) {
            j8Var.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        zl3 zl3Var = this.a;
        vw2 vw2Var = this.c;
        uw2 uw2Var = vw2Var.f;
        if (uw2Var == null) {
            uw2Var = new uw2(vw2Var);
            vw2Var.f = uw2Var;
        }
        zl3Var.q(uw2Var.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.c.c(this.a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        zl3 zl3Var = this.a;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                zl3Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return zl3Var.performShortcut(i, keyEvent, 0);
    }
}
