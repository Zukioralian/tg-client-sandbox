package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

public final class bd {
    public static final Uri g = Uri.parse("content://androidx.car.app.connection");
    public final Context a;
    public final xi3 b;
    public final Executor c;
    public final ad d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;

    public bd(Context context, xi3 xi3Var) {
        this.a = context.getApplicationContext();
        this.b = xi3Var;
        Executor a = dt.a();
        this.c = a;
        this.d = new ad(this, (byte) 0);
        this.e = new AtomicBoolean();
        this.f = new AtomicBoolean();
        a.execute(new zc(this, (byte) 1));
    }

    public final /* synthetic */ void a() {
        IntentFilter intentFilter = new IntentFilter("androidx.car.app.connection.action.CAR_CONNECTION_UPDATED");
        int i = Build.VERSION.SDK_INT;
        ad adVar = this.d;
        Context context = this.a;
        if (i >= 33) {
            context.registerReceiver(adVar, intentFilter, 2);
        } else {
            fi.n(context, adVar, intentFilter, 2);
        }
        b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x001e, code lost:

        if (r4 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        Cursor query = null;
        AtomicBoolean atomicBoolean = this.e;
        boolean z = atomicBoolean.get();
        boolean z2 = false;
        try {
            query = this.a.getContentResolver().query(g, new String[]{"CarConnectionState"}, null, null, null);
        } catch (Exception unused) {
        }
        if (query != null) {
            try {
                int columnIndex = query.getColumnIndex("CarConnectionState");
                if (columnIndex != -1 && query.moveToNext()) {
                    boolean z3 = query.getInt(columnIndex) != 0;
                    query.close();
                    z2 = z3;
                    atomicBoolean.set(z2);
                    if (z != z2 || this.f.get()) {
                    }
                    this.b.run();
                    return;
                }
            } finally {
            }
        }
        query.close();
        atomicBoolean.set(z2);
        if (z != z2) {
        }
    }
}
