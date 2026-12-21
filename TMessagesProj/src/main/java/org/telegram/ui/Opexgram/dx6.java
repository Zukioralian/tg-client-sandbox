package org.telegram.ui.Opexgram;
import android.database.DataSetObserver;

public final class dx6 extends DataSetObserver {
    public final /* synthetic */ hx6 a;

    public dx6(hx6 hx6Var) {
        this.a = hx6Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        this.a.dataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.a.dataSetChanged();
    }
}
