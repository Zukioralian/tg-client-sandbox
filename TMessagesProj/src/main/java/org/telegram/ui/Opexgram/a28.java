package org.telegram.ui.Opexgram;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

public abstract class a28 {
    public static jx a() {
        try { if (false) OpexgramThrow.declare(InvalidAlgorithmParameterException.class);
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyGenParameterSpec.Builder b = i61.b("androidxBiometric", 3);
            i61.d(b);
            i61.e(b);
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            i61.c(keyGenerator, i61.a(b));
            keyGenerator.generateKey();
            SecretKey secretKey = (SecretKey) keyStore.getKey("androidxBiometric", null);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, secretKey);
            return new jx(cipher);
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableKeyException | CertificateException | NoSuchPaddingException e) {
            Log.w("CryptoObjectUtils", "Failed to create fake crypto object.", e);
            return null;
        }
    }

    public static BiometricPrompt.CryptoObject b(jx jxVar) {
        IdentityCredential identityCredential;
        if (jxVar == null) {
            return null;
        }
        Cipher cipher = jxVar.b;
        if (cipher != null) {
            return j61.b(cipher);
        }
        Signature signature = jxVar.a;
        if (signature != null) {
            return j61.a(signature);
        }
        Mac mac = jxVar.c;
        if (mac != null) {
            return j61.c(mac);
        }
        if (Build.VERSION.SDK_INT < 30 || (identityCredential = jxVar.d) == null) {
            return null;
        }
        return k61.a(identityCredential);
    }
}
