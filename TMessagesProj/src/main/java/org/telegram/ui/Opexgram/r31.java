package org.telegram.ui.Opexgram;
import android.content.Context;
import java.util.TreeSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.EditTextCell;
import org.telegram.ui.Cells.TextInfoPrivacyCell;
import org.telegram.ui.Components.CreateBotAlert;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;

public final class r31 implements Runnable {
    public final TextInfoPrivacyCell E;
    public final Context F;
    public final boolean[] a;
    public final int[] b;
    public final EditTextCell c;
    public final TreeSet d;
    public final String[] e;
    public final q31 f;
    public final EditTextCell h;
    public final int[] l;
    public final n4 n;
    public final ButtonWithCounterView p;
    public final boolean r;
    public final int s;
    public final TLRPC.User t;
    public final boolean[] v;
    public final Utilities.Callback w;
    public final BottomSheet x;
    public final v8 y;
    public final Theme.ResourcesProvider z;

    public r31(boolean[] zArr, int[] iArr, EditTextCell editTextCell, TreeSet treeSet, String[] strArr, q31 q31Var, EditTextCell editTextCell2, int[] iArr2, n4 n4Var, ButtonWithCounterView buttonWithCounterView, boolean z, int i, TLRPC.User user, boolean[] zArr2, Utilities.Callback callback, BottomSheet bottomSheet, v8 v8Var, Theme.ResourcesProvider resourcesProvider, TextInfoPrivacyCell textInfoPrivacyCell, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = editTextCell;
        this.d = treeSet;
        this.e = strArr;
        this.f = q31Var;
        this.h = editTextCell2;
        this.l = iArr2;
        this.n = n4Var;
        this.p = buttonWithCounterView;
        this.r = z;
        this.s = i;
        this.t = user;
        this.v = zArr2;
        this.w = callback;
        this.x = bottomSheet;
        this.y = v8Var;
        this.z = resourcesProvider;
        this.E = textInfoPrivacyCell;
        this.F = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CreateBotAlert.e(this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.l, this.n, this.p, this.r, this.s, this.t, this.v, this.w, this.x, this.y, this.z, this.E, this.F);
    }
}
