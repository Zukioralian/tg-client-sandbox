package org.telegram.ui.Opexgram;
import android.hardware.biometrics.BiometricPrompt;

public abstract class sp {
    public static int a(BiometricPrompt.AuthenticationResult authenticationResult) {
        return authenticationResult.getAuthenticationType();
    }
}
