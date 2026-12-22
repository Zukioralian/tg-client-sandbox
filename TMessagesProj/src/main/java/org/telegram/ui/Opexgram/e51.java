package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

public interface e51 {
    boolean isAvailableOnDevice();

    void onCreateCredential(Context context, z31 z31Var, CancellationSignal cancellationSignal, Executor executor, a51 a51Var);

    void onGetCredential(Context context, h62 h62Var, CancellationSignal cancellationSignal, Executor executor, a51 a51Var);

    void onGetCredential(Context context, k05 k05Var, CancellationSignal cancellationSignal, Executor executor, a51 a51Var);

    void onPrepareCredential(h62 h62Var, CancellationSignal cancellationSignal, Executor executor, a51 a51Var);
}
