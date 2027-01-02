package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

public final class k81 extends ku {
    public y81 a;
    public byte[] b;
    public int c;
    public int d;

    @Override // s81
    public final void close() {
        if (this.b != null) {
            this.b = null;
            transferEnded();
        }
        this.a = null;
    }

    @Override // s81
    public final Uri getUri() {
        y81 y81Var = this.a;
        if (y81Var != null) {
            return y81Var.a;
        }
        return null;
    }

    @Override // s81
    public final long open(y81 y81Var) {
        try {
        byte[] decode;
        transferInitializing(y81Var);
        this.a = y81Var;
        Uri uri = y81Var.a;
        long j = y81Var.f;
        Uri normalizeScheme = uri.normalizeScheme();
        String scheme = normalizeScheme.getScheme();
        wy8.h("data".equals(scheme), "Unsupported scheme: %s", scheme);
        String schemeSpecificPart = normalizeScheme.getSchemeSpecificPart();
        String str = et6.a;
        String[] split = schemeSpecificPart.split(",", -1);
        if (split.length != 2) {
            throw new wr4("Unexpected URI format: " + normalizeScheme, null, true, 0);
        }
        String str2 = split[1];
        if (split[0].contains(";base64")) {
            try {
                decode = Base64.decode(str2, 0);
                this.b = decode;
            } catch (IllegalArgumentException e) {
                throw new wr4(yz4.j("Error while parsing Base64 encoded string: ", str2), e, true, 0);
            }
        } else {
            decode = URLDecoder.decode(str2, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
            this.b = decode;
        }
        long j2 = y81Var.e;
        if (j2 > decode.length) {
            this.b = null;
            throw new v81(2008);
        }
        int i = (int) j2;
        this.c = i;
        int length = decode.length - i;
        this.d = length;
        if (j != -1) {
            this.d = (int) Math.min(length, j);
        }
        transferStarted(y81Var);
        return j != -1 ? j : this.d;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // j81
    public final int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.d;
        if (i3 == 0) {
            return -1;
        }
        int min = Math.min(i2, i3);
        byte[] bArr2 = this.b;
        String str = et6.a;
        System.arraycopy(bArr2, this.c, bArr, i, min);
        this.c += min;
        this.d -= min;
        bytesTransferred(min);
        return min;
    }

    public k81(boolean z) {
        super(z);
    }

}
