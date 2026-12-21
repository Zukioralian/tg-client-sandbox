package org.telegram.ui.Opexgram;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt.AuthenticationCallback;

public abstract class rp {
    public static BiometricPrompt.AuthenticationCallback a(tp tpVar) {
        return new qp(tpVar);
    }
}
