package org.telegram.ui.Opexgram;
import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;

public final class s61 extends ContentObserver {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s61(ab6 ab6Var) {
        super(new Handler());
        this.b = ab6Var;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case 0:
                ab6 ab6Var = (ab6) this.b;
                if (!ab6Var.b || (cursor = ab6Var.c) == null || cursor.isClosed()) {
                    return;
                }
                ab6Var.a = ab6Var.c.requery();
                return;
            default:
                gf7 gf7Var = (gf7) this.b;
                synchronized (gf7Var.d) {
                    gf7Var.e = null;
                }
                ((gf7) this.b).b();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s61(gf7 gf7Var) {
        super(null);
        this.b = gf7Var;
    }
}
