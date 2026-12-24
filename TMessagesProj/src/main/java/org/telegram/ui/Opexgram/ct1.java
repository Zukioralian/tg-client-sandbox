package org.telegram.ui.Opexgram;

import android.content.Context;
import android.util.Log;

/* loaded from: classes.dex */
public final class ct1 {
    public final Context a;
    public boolean b = false;
    public boolean c = true;
    public boolean d = false;

    public ct1(Context context) {
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final dt1 a() {
        boolean z;
        l88 l88Var = new l88();
        boolean z2 = this.d;
        l88Var.a = z2 ? 1 : 0;
        boolean z3 = this.b;
        l88Var.b = z3 ? 1 : 0;
        boolean z4 = false;
        l88Var.c = 0;
        l88Var.d = false;
        l88Var.e = this.c;
        l88Var.f = -1.0f;
        if (z2 == 2 || z3 != 2) {
            z = true;
        } else {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        }
        if (l88Var.b == 2 && l88Var.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new dt1(new yk7(this.a, l88Var));
        }
        bq2.j("Invalid build options");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i) {
        if (i == 0 || i == 1 || i == 2) {
            this.b = i;
            return;
        }
        StringBuilder sb = new StringBuilder(34);
        sb.append("Invalid landmark type: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (i == 0 || i == 1 || i == 2) {
            this.d = i;
            return;
        }
        StringBuilder sb = new StringBuilder(25);
        sb.append("Invalid mode: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }
}
