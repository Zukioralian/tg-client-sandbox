package org.telegram.ui.Opexgram;

import org.telegram.ui.Components.UniversalRecyclerView;

public final /* synthetic */ class ya4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db4 b;

    public /* synthetic */ ya4(db4 db4Var, byte b) {
        this.a = b;
        this.b = db4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        db4 db4Var = this.b;
        switch (b) {
            case 0:
                db4Var.i();
                return;
            default:
                UniversalRecyclerView universalRecyclerView = db4Var.listView;
                if (universalRecyclerView != null) {
                    universalRecyclerView.adapter.update(true);
                }
                va4 va4Var = db4Var.h;
                if (va4Var != null) {
                    va4Var.a();
                    return;
                }
                return;
        }
    }
}
