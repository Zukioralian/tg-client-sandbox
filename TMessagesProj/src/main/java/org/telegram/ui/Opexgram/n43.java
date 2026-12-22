package org.telegram.ui.Opexgram;
import android.view.ScaleGestureDetector;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.tgnet.ConnectionsManager;

public final class n43 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ o43 a;

    public n43(o43 o43Var) {
        this.a = o43Var;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        int[] iArr = hi4.a;
        int i = iArr[0];
        int i2 = iArr[iArr.length - 1];
        o43 o43Var = this.a;
        float scaleFactor = scaleGestureDetector.getScaleFactor() * o43Var.C0;
        o43Var.C0 = scaleFactor;
        float max = Math.max(i, Math.min(i2, o43Var.D0 * scaleFactor));
        o43Var.C0 = max / o43Var.D0;
        int round = Math.round(max);
        int i3 = iArr[0];
        int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (int i5 : iArr) {
            int abs = Math.abs(i5 - round);
            if (abs < i4) {
                i3 = i5;
                i4 = abs;
            }
        }
        if (i3 != o43Var.w) {
            o43Var.setFontScale(i3);
            AndroidUtilities.vibrateCursor(o43Var);
        }
        float z = of4.z(max, o43Var.w, 1.08f, 0.92f);
        o43Var.B0 = z;
        o43Var.E0.set(z, true);
        o43Var.invalidate();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        o43 o43Var = this.a;
        if (o43Var.I != 1 || o43Var.h == null) {
            return false;
        }
        o43Var.A0 = true;
        o43Var.w0 = false;
        o43Var.s0 = false;
        o43Var.C0 = 1.0f;
        o43Var.D0 = o43Var.w;
        o43Var.x0.abortAnimation();
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        o43 o43Var = this.a;
        o43Var.A0 = false;
        o43Var.B0 = 1.0f;
        o43Var.invalidate();
    }
}
