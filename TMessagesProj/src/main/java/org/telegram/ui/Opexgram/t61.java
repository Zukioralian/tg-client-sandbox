package org.telegram.ui.Opexgram;
import android.database.DataSetObserver;

public final class t61 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t61(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ab6 ab6Var = (ab6) obj;
                ab6Var.a = true;
                ab6Var.notifyDataSetChanged();
                break;
            default:
                cx2 cx2Var = (cx2) obj;
                if (cx2Var.K.isShowing()) {
                    cx2Var.e();
                    break;
                }
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ab6 ab6Var = (ab6) obj;
                ab6Var.a = false;
                ab6Var.notifyDataSetInvalidated();
                break;
            default:
                ((cx2) obj).dismiss();
                break;
        }
    }
}
