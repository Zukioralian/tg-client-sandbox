package org.telegram.ui.Opexgram;
import android.hardware.fingerprint.FingerprintManager;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

public final class ex1 extends FingerprintManager.AuthenticationCallback {
    public final /* synthetic */ zd7 a;

    public ex1(zd7 zd7Var) {
        this.a = zd7Var;
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationError(int i, CharSequence charSequence) {
        ((up) this.a.a).c.a(i, charSequence);
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationFailed() {
        WeakReference weakReference = ((up) this.a.a).c.a;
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

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationHelp(int i, CharSequence charSequence) {
        WeakReference weakReference = ((up) this.a.a).c.a;
        if (weakReference.get() != null) {
            px pxVar = (px) weakReference.get();
            ay3 ay3Var = pxVar.r;
            if (ay3Var == null) {
                ay3Var = new ay3();
                pxVar.r = ay3Var;
            }
            px.f(ay3Var, charSequence);
        }
    }

    @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
    public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
        zd7 zd7Var = this.a;
        di f = fx1.f(fx1.b(authenticationResult));
        zd7Var.getClass();
        jx jxVar = null;
        if (f != null) {
            Cipher cipher = (Cipher) f.c;
            if (cipher != null) {
                jxVar = new jx(cipher);
            } else {
                Signature signature = (Signature) f.b;
                if (signature != null) {
                    jxVar = new jx(signature);
                } else {
                    Mac mac = (Mac) f.d;
                    if (mac != null) {
                        jxVar = new jx(mac);
                    }
                }
            }
        }
        ((up) zd7Var.a).c.b(new ix(jxVar, 2));
    }
}
