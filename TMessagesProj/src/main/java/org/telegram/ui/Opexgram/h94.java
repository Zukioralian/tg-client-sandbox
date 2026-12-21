package org.telegram.ui.Opexgram;
import android.text.TextUtils;
import java.util.ArrayList;

public final /* synthetic */ class h94 implements b84 {
    public final /* synthetic */ i94 a;
    public final /* synthetic */ int b;

    public /* synthetic */ h94(i94 i94Var, int i) {
        this.a = i94Var;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Dialog, i94] */
    @Override // b84
    public final void a(String str, ArrayList arrayList) {
        i94 r0 = this.a;
        if (this.b == r0.G && r0.isShowing()) {
            r0.H = null;
            if (str != null) {
                r0.K = true;
                r0.z0(i94.v0(str), true);
                return;
            }
            r0.K = false;
            if (arrayList != null && arrayList.size() > r0.E.size()) {
                r0.E = arrayList;
            }
            r0.t0();
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Dialog, i94] */
    public final void b(String str, String str2) {
        int i = this.b;
        i94 r2 = this.a;
        if (i == r2.G && r2.isShowing()) {
            r2.I = null;
            if (TextUtils.isEmpty(str)) {
                r2.z0(i94.v0(str2), true);
            } else {
                r2.z0(str, false);
            }
        }
    }
}
