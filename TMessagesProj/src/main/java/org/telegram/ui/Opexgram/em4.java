package org.telegram.ui.Opexgram;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.AndroidUtilities;

public final class em4 extends ls1 {
    public final Rect a;
    public final /* synthetic */ fm4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em4(fm4 fm4Var, fm4 fm4Var2) {
        super(fm4Var2);
        this.b = fm4Var;
        this.a = new Rect();
    }

    @Override // ls1
    public final int getVirtualViewAt(float f, float f2) {
        int a;
        fm4 fm4Var = this.b;
        if (fm4Var.r < 0 || (a = fm4Var.a(f)) < 0) {
            return Integer.MIN_VALUE;
        }
        return a;
    }

    @Override // ls1
    public final void getVisibleVirtualViews(List list) {
        fm4 fm4Var = this.b;
        if (fm4Var.getWidth() > 0) {
            for (int i = 0; i < fm4Var.d.length; i++) {
                ((ArrayList) list).add(Integer.valueOf(i));
            }
        }
    }

    @Override // ls1
    public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
        if (i2 != 16 || i < 0) {
            return false;
        }
        fm4 fm4Var = this.b;
        if (i >= fm4Var.d.length) {
            return false;
        }
        gm4 gm4Var = fm4Var.x;
        int[] iArr = gm4.T;
        xl4.h();
        if (xl4.g && xl4.f() == i) {
            return true;
        }
        AndroidUtilities.vibrateCursor(gm4Var);
        gm4Var.e(xl4.n(i), i);
        return true;
    }

    @Override // ls1
    public final void onPopulateNodeForVirtualView(int i, n3 n3Var) {
        fm4 fm4Var = this.b;
        int width = fm4Var.getWidth();
        boolean z = false;
        Rect rect = this.a;
        if (width > 0) {
            fm4Var.b(width);
            rect.set((int) fm4Var.l[i], 0, (int) Math.ceil(fm4Var.l[i] + fm4Var.f[i]), fm4Var.getHeight());
        } else {
            rect.setEmpty();
        }
        n3Var.h(rect);
        AccessibilityNodeInfo accessibilityNodeInfo = n3Var.a;
        n3Var.i("android.widget.RadioButton");
        n3Var.j(fm4Var.d[i]);
        accessibilityNodeInfo.setCheckable(true);
        xl4.h();
        if (xl4.g && xl4.f() == i) {
            z = true;
        }
        accessibilityNodeInfo.setChecked(z);
        n3Var.b(k3.e);
    }
}
