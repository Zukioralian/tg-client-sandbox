package org.telegram.ui.Opexgram;
import java.util.TreeSet;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.EditTextCell;
import org.telegram.ui.Cells.TextInfoPrivacyCell;
import org.telegram.ui.Components.CreateBotAlert;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public final class q31 implements Runnable {
    public final boolean[] a;
    public final int[] b;
    public final n4 c;
    public final String[] d;
    public final ButtonWithCounterView e;
    public final EditTextCell f;
    public final TreeSet h;
    public final oz0 l;
    public final TextInfoPrivacyCell n;
    public final Theme.ResourcesProvider p;
    public final int[] r;
    public final Runnable[] s;
    public final int[] t;
    public final int v;
    public final v8 w;
    public final BottomSheet x;

    public q31(boolean[] zArr, int[] iArr, n4 n4Var, String[] strArr, ButtonWithCounterView buttonWithCounterView, EditTextCell editTextCell, TreeSet treeSet, oz0 oz0Var, TextInfoPrivacyCell textInfoPrivacyCell, Theme.ResourcesProvider resourcesProvider, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, v8 v8Var, BottomSheet bottomSheet) {
        this.a = zArr;
        this.b = iArr;
        this.c = n4Var;
        this.d = strArr;
        this.e = buttonWithCounterView;
        this.f = editTextCell;
        this.h = treeSet;
        this.l = oz0Var;
        this.n = textInfoPrivacyCell;
        this.p = resourcesProvider;
        this.r = iArr2;
        this.s = runnableArr;
        this.t = iArr3;
        this.v = i;
        this.w = v8Var;
        this.x = bottomSheet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CreateBotAlert.d(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.l, this.n, this.p, this.r, this.s, this.t, this.v, this.w, this.x);
    }
}
