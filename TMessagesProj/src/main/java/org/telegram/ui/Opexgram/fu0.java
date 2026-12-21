package org.telegram.ui.Opexgram;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.scilab.forge.jlatexmath.FontInfo;

public final class fu0 {
    public final eu0 a;
    public js0 b;
    public int c;
    public float d;
    public float e;
    public float f;
    public float g;

    public fu0(eu0 eu0Var) {
        this.a = eu0Var;
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        eu0 eu0Var = this.a;
        if (action == 0) {
            b(view, x, y);
            if (eu0Var.needClickAt(view, x, y)) {
                this.c |= 1;
                this.d = x;
                this.e = y;
                eu0Var.onClickTouchDown(view, x, y);
                if (eu0Var.needLongPress(x, y) && view != null) {
                    if (this.b != null) {
                        h12.d();
                        return false;
                    }
                    this.c |= 2;
                    js0 js0Var = new js0(this, view, (byte) 2);
                    this.b = js0Var;
                    view.postDelayed(js0Var, eu0Var.getLongPressDuration());
                    return true;
                }
            }
        }
        if (action == 1) {
            int i = this.c;
            if ((i & 1) != 0) {
                if ((i & 4) != 0) {
                    eu0Var.onLongPressFinish(view, x, y);
                    this.c &= -5;
                } else {
                    eu0Var.onClickAt(view, x, y);
                    if ((this.c & FontInfo.NUMBER_OF_CHAR_CODES) == 0 && view != null) {
                        view.playSoundEffect(0);
                    }
                }
                b(view, x, y);
                return true;
            }
        } else if (action != 2) {
            if (action == 3 && (this.c & 1) != 0) {
                b(view, x, y);
                return true;
            }
        } else if ((this.c & 1) != 0) {
            eu0Var.onClickTouchMove(view, x, y);
            if ((this.c & 4) != 0) {
                eu0Var.onLongPressMove(view, motionEvent, x, y, this.f, this.g);
                return true;
            }
            if (eu0Var.needCancelTouchBySlopMove() && Math.max(Math.abs(this.d - x), Math.abs(this.e - y)) > ViewConfiguration.get(view.getContext()).getScaledTouchSlop() * 1.89f) {
                b(view, x, y);
                return true;
            }
        }
        return (this.c & 1) != 0;
    }

    public final void b(View view, float f, float f2) {
        int i = this.c;
        if ((i & 2) != 0) {
            this.c = i & (-3);
            js0 js0Var = this.b;
            if (js0Var == null) {
                h12.d();
                return;
            } else {
                view.removeCallbacks(js0Var);
                this.b = null;
            }
        }
        int i2 = this.c;
        int i3 = i2 & 8;
        eu0 eu0Var = this.a;
        if (i3 != 0) {
            this.c = i2 & (-9);
            eu0Var.onLongPressCancelled(view, f, f2);
        }
        int i4 = this.c;
        if ((i4 & 4) != 0) {
            eu0Var.onLongPressFinish(view, f, f2);
            i4 = this.c & (-5);
            this.c = i4;
        }
        if ((i4 & 1) != 0) {
            eu0Var.onClickTouchUp(view, f, f2);
            this.c &= -2;
        }
    }
}
