package org.telegram.ui.Opexgram;
import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

public final class zv3 extends FutureTask {
    public final /* synthetic */ wk a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zv3(wk wkVar, yv3 yv3Var) {
        super(yv3Var);
        this.a = wkVar;
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        wk wkVar = this.a;
        AtomicBoolean atomicBoolean = wkVar.d;
        try {
            Object obj = get();
            if (atomicBoolean.get()) {
                return;
            }
            wkVar.b(obj);
        } catch (InterruptedException e) {
            Log.w("AsyncTask", e);
        } catch (CancellationException unused) {
            if (atomicBoolean.get()) {
                return;
            }
            wkVar.b(null);
        } catch (ExecutionException e2) {
            le6.g("An error occurred while executing doInBackground()", e2.getCause());
        } catch (Throwable th) {
            le6.g("An error occurred while executing doInBackground()", th);
        }
    }
}
