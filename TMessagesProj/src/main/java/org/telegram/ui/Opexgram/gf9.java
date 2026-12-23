package org.telegram.ui.Opexgram;
import android.util.Log;
import com.google.android.gms.common.api.Status;

public final /* synthetic */ class gf9 implements com.google.android.gms.common.api.ResultCallback<com.google.android.gms.common.api.Result> {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ve3 b;

    public /* synthetic */ gf9(ve3 ve3Var, byte b) {
        this.a = b;
        this.b = ve3Var;
    }

    @Override
    public final void onResult(com.google.android.gms.common.api.Result oe5Var) {
        byte b = this.a;
        ve3 ve3Var = this.b;
        im7 im7Var = (im7) oe5Var;
        switch (b) {
            case 0:
                Status g = im7Var.g();
                int i = g.getStatusCode();
                if (i != 0) {
                    y03 y03Var = ve3Var.a;
                    Log.w(y03Var.a, y03Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + g.getStatusMessage(), new Object[0]));
                }
                ve3Var.l = null;
                if (!ve3Var.h.isEmpty()) {
                    ya5 ya5Var = ve3Var.i;
                    t85 t85Var = ve3Var.j;
                    ya5Var.removeCallbacks(t85Var);
                    ya5Var.postDelayed(t85Var, 500L);
                    break;
                }
                break;
            default:
                Status g2 = im7Var.g();
                int i2 = g2.getStatusCode();
                if (i2 != 0) {
                    y03 y03Var2 = ve3Var.a;
                    Log.w(y03Var2.a, y03Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + g2.getStatusMessage(), new Object[0]));
                }
                ve3Var.k = null;
                if (!ve3Var.h.isEmpty()) {
                    ya5 ya5Var2 = ve3Var.i;
                    t85 t85Var2 = ve3Var.j;
                    ya5Var2.removeCallbacks(t85Var2);
                    ya5Var2.postDelayed(t85Var2, 500L);
                    break;
                }
                break;
        }
    }
}
