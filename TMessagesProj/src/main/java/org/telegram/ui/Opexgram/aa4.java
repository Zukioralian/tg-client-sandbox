package org.telegram.ui.Opexgram;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;

public final class aa4 extends ThreadLocal {
    public final /* synthetic */ byte a;

    public /* synthetic */ aa4(byte b) {
        this.a = b;
    }

    @Override
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                return new Rect();
            case 1:
                return new ba4();
            case 2:
                return new Path();
            case 3:
                return new Matrix();
            case 4:
                return new Path();
            case 5:
                ha4 ha4Var = new ha4();
                ha4Var.b = Long.MIN_VALUE;
                return ha4Var;
            case 6:
                return new RectF();
            case 7:
                return Boolean.FALSE;
            default:
                return 0L;
        }
    }
}
