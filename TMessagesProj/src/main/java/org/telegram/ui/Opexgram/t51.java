package org.telegram.ui.Opexgram;
import android.content.Context;
import android.credentials.CreateCredentialRequest;
import android.credentials.CredentialManager;
import android.credentials.CredentialOption;
import android.credentials.GetCredentialRequest;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.util.concurrent.Executor;

public final class t51 implements e51 {
    public final CredentialManager a;

    public t51(Context context) {
        context.getClass();
        this.a = (CredentialManager) context.getSystemService("credential");
    }

    @Override // e51
    public final boolean isAvailableOnDevice() {
        return Build.VERSION.SDK_INT >= 34 && this.a != null;
    }

    @Override // e51
    public final void onCreateCredential(Context context, z31 z31Var, CancellationSignal cancellationSignal, Executor executor, a51 a51Var) {
        context.getClass();
        w72 w72Var = (w72) a51Var;
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            w72Var.onError(new t31("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        s51 s51Var = new s51(w72Var, (o41) z31Var, this);
        credentialManager.getClass();
        Bundle bundle = z31Var.a;
        d4 d4Var = z31Var.c;
        Bundle bundle2 = new Bundle();
        bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_ID", d4Var.b);
        String str = d4Var.c;
        if (!TextUtils.isEmpty(str)) {
            bundle2.putCharSequence("androidx.credentials.BUNDLE_KEY_USER_DISPLAY_NAME", str);
        }
        bundle2.putParcelable("androidx.credentials.BUNDLE_KEY_CREDENTIAL_TYPE_ICON", Icon.createWithResource(context, 2131230871));
        bundle.putBundle("androidx.credentials.BUNDLE_KEY_REQUEST_DISPLAY_INFO", bundle2);
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = new CreateCredentialRequest.Builder("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle, z31Var.b).setIsSystemProviderRequired(false).setAlwaysSendAppInfoToProvider(true);
        alwaysSendAppInfoToProvider.getClass();
        CreateCredentialRequest build = alwaysSendAppInfoToProvider.build();
        build.getClass();
        credentialManager.createCredential(context, build, cancellationSignal, executor, s51Var);
    }

    @Override // e51
    public final void onGetCredential(Context context, h62 h62Var, CancellationSignal cancellationSignal, Executor executor, a51 a51Var) {
        context.getClass();
        executor.getClass();
        CredentialManager credentialManager = this.a;
        if (credentialManager == null) {
            a51Var.onError(new e62("Your device doesn't support credential manager", (byte) 3));
            return;
        }
        s51 s51Var = new s51(a51Var, this);
        credentialManager.getClass();
        Bundle o = xu0.o("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        o.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", h62Var.b);
        o.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        GetCredentialRequest.Builder builder = new GetCredentialRequest.Builder(o);
        for (Object obj : h62Var.a) {
            d51 d51Var = (d51) obj;
            builder.addCredentialOption(new CredentialOption.Builder(d51Var.a, d51Var.b, d51Var.c).setIsSystemProviderRequired(false).setAllowedProviders(d51Var.d).build());
        }
        GetCredentialRequest build = builder.build();
        build.getClass();
        credentialManager.getCredential(context, build, cancellationSignal, executor, s51Var);
    }

    @Override
    public final void onGetCredential(Context context, k05 k05Var, CancellationSignal cancellationSignal, Executor executor, a51 a51Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void onPrepareCredential(h62 h62Var, CancellationSignal cancellationSignal, Executor executor, a51 a51Var) {
        throw new UnsupportedOperationException();
    }
}
