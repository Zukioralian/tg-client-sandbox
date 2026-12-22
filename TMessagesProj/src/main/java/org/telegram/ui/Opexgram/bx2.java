package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

public final class bx2 implements View.OnTouchListener {
    public final /* synthetic */ cx2 a;

    public bx2(cx2 cx2Var) {
        this.a = cx2Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        cx2 cx2Var = this.a;
        zw2 zw2Var = cx2Var.y;
        Handler handler = cx2Var.G;
        jg jgVar = cx2Var.K;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0 && jgVar != null && jgVar.isShowing() && x >= 0 && x < jgVar.getWidth() && y >= 0 && y < jgVar.getHeight()) {
            handler.postDelayed(zw2Var, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        handler.removeCallbacks(zw2Var);
        return false;
    }
}
