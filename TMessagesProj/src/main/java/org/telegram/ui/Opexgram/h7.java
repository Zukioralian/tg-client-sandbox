package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class h7 implements s81 {
    public final s81 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public h7(s81 s81Var, byte[] bArr, byte[] bArr2) {
        this.a = s81Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override // s81
    public final void addTransferListener(um6 um6Var) {
        um6Var.getClass();
        this.a.addTransferListener(um6Var);
    }

    @Override // s81
    public final void close() throws java.io.IOException {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    @Override // s81
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // s81
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // s81
    public final long open(y81 y81Var) throws java.io.IOException {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                w81 w81Var = new w81(this.a, y81Var);
                this.d = new CipherInputStream(w81Var, cipher);
                if (w81Var.d) {
                    return -1L;
                }
                w81Var.a.open(w81Var.b);
                w81Var.d = true;
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                le6.i(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            le6.i(e2);
            return 0L;
        }
    }

    @Override // j81
    public final int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        this.d.getClass();
        int read = this.d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
