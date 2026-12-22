package org.telegram.ui.Opexgram;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;

public final class x51 implements v32 {
    public final CancellationSignal a;
    public final Executor b;
    public final a51 c;

    public x51(CancellationSignal cancellationSignal, Executor executor, a51 a51Var) {
        this.a = cancellationSignal;
        this.b = executor;
        this.c = a51Var;
    }

    public final Object invoke(Object obj) {
        return CredentialProviderPlayServicesImpl.$r8$lambda$McATJhcckTZ1GXTTotrMY9ugoKk(this.a, this.b, this.c, (Void) obj);
    }
}
