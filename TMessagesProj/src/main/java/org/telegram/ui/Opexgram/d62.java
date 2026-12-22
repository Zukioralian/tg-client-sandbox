package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

public final class d62 extends l51 {
    public final Context e;
    public a51 f;
    public Executor g;
    public CancellationSignal h;
    public final l41 i;

    public d62(Context context) {
        context.getClass();
        this.e = context;
        this.i = new l41(this, new Handler(Looper.getMainLooper()), (byte) 4);
    }
}
