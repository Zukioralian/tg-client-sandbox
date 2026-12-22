package org.telegram.ui.Opexgram;
import androidx.appcompat.widget.ActionBarContextView;
import java.util.ArrayList;

public final class hc1 implements nx6 {
    public static final int[] d = {8, 13, 11, 2, 0, 1, 7};
    public boolean a;
    public byte b;
    public Object c;

    public static void c(int i, ArrayList arrayList) {
        int i2 = 0;
        while (true) {
            if (i2 >= 7) {
                i2 = -1;
                break;
            } else if (d[i2] == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1 || arrayList.contains(Integer.valueOf(i))) {
            return;
        }
        arrayList.add(Integer.valueOf(i));
    }

    @Override // nx6
    public final void a() {
        this.a = true;
    }

    @Override // nx6
    public final void b() {
        super/*android.view.ViewGroup*/.setVisibility(0);
        this.a = false;
    }

    public final t02 d(t02 t02Var) {
        if (!this.a || !((do9) this.c).supportsFormat(t02Var)) {
            return t02Var;
        }
        s02 a = t02Var.a();
        String str = t02Var.l;
        a.s = ev3.n("application/x-media3-cues");
        a.T = ((do9) this.c).g(t02Var);
        StringBuilder sb = new StringBuilder();
        sb.append(t02Var.t);
        sb.append(str != null ? " ".concat(str) : "");
        a.k = sb.toString();
        a.x = Long.MAX_VALUE;
        return new t02(a);
    }

    @Override // nx6
    public final void onAnimationEnd() {
        if (this.a) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.c;
        actionBarContextView.f = null;
        super/*android.view.ViewGroup*/.setVisibility(this.b);
    }
}
