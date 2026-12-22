package org.telegram.ui.Opexgram;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt.AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

import androidx.biometric.BiometricPrompt;
public final class qp extends BiometricPrompt.AuthenticationCallback {
    public final /* synthetic */ tp a;

    public qp(tp tpVar) {
        this.a = tpVar;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        this.a.a(i, charSequence);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((nx) this.a).a;
        if (weakReference.get() == null || !((px) weakReference.get()).l) {
            return;
        }
        px pxVar = (px) weakReference.get();
        ay3 ay3Var = pxVar.s;
        if (ay3Var == null) {
            ay3Var = new ay3();
            pxVar.s = ay3Var;
        }
        px.f(ay3Var, Boolean.TRUE);
    }

    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential b;
        jx jxVar = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher d = j61.d(cryptoObject);
            if (d != null) {
                jxVar = new jx(d);
            } else {
                Signature f = j61.f(cryptoObject);
                if (f != null) {
                    jxVar = new jx(f);
                } else {
                    Mac e = j61.e(cryptoObject);
                    if (e != null) {
                        jxVar = new jx(e);
                    } else if (Build.VERSION.SDK_INT >= 30 && (b = k61.b(cryptoObject)) != null) {
                        jxVar = new jx(b);
                    }
                }
            }
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = -1;
        if (i >= 30) {
            if (authenticationResult != null) {
                i2 = sp.a(authenticationResult);
            }
        } else if (i != 29) {
            i2 = 2;
        }
        this.a.b(new ix(jxVar, i2));
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}
