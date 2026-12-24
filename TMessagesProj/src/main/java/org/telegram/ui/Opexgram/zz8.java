package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.concurrent.Executor;

public abstract class zz8 {
    public static void a(int i, int i2, Intent intent, Executor executor, a51 a51Var, CancellationSignal cancellationSignal) {
        i62 i62Var;
        String string;
        Bundle bundle;
        boolean z = l51.c;
        if (i != (z ? 1 : 0)) {
            Log.w("GetCredentialController", "Returned request code " + (z ? 1 : 0) + " which  does not match what was given " + i);
            return;
        }
        f51 f51Var = l51.a;
        if (i2 != -1) {
            f62 e62Var = new e62(w18.a(i2), (byte) 2);
            if (i2 == 0) {
                e62Var = new c62("activity is cancelled by the user.");
            }
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (y51.a(cancellationSignal)) {
                return;
            }
            executor.execute(new u51(a51Var, e62Var, (byte) 2));
            return;
        }
        if (intent == null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (y51.a(cancellationSignal)) {
                return;
            }
            executor.execute(new f41(a51Var, (byte) 10));
            return;
        }
        int i3 = Build.VERSION.SDK_INT;
        f62 f62Var = null;
        if (i3 >= 34) {
            i62Var = m3.d(intent);
        } else {
            Bundle bundleExtra = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
            i62Var = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) ? null : new i62(t18.a(string, bundle));
        }
        if (i62Var != null) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (y51.a(cancellationSignal)) {
                return;
            }
            executor.execute(new w65(a51Var, i62Var, (byte) 12));
            return;
        }
        if (i3 >= 34) {
            f62Var = m3.c(intent);
        } else {
            int i4 = f62.a;
            Bundle bundleExtra2 = intent.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
            if (bundleExtra2 != null) {
                String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                if (string2 == null) {
                    bq2.j("Bundle was missing exception type.");
                    return;
                }
                f62Var = p08.b(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
            }
        }
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (y51.a(cancellationSignal)) {
            return;
        }
        executor.execute(new u51(a51Var, f62Var, (byte) 1));
    }
}
