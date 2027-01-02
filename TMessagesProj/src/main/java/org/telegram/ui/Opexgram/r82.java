package org.telegram.ui.Opexgram;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import org.telegram.messenger.GoogleLocationProvider;

public final /* synthetic */ class r82 implements OnCompleteListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n01 b;

    public /* synthetic */ r82(n01 n01Var, byte b) {
        this.a = b;
        this.b = n01Var;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        byte b = this.a;
        n01 n01Var = this.b;
        switch (b) {
            case 0:
                GoogleLocationProvider.opex_lambda$getLastLocation$0(n01Var, task);
                break;
            default:
                GoogleLocationProvider.opex_lambda$checkLocationSettings$1(n01Var, task);
                break;
        }
    }
}
