package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Collections;
import java.util.Map;

public final class y56 implements s81 {
    public final s81 a;
    public long b;
    public Uri c;
    public Map d;

    public y56(s81 s81Var) {
        s81Var.getClass();
        this.a = s81Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // s81
    public final void addTransferListener(um6 um6Var) {
        um6Var.getClass();
        this.a.addTransferListener(um6Var);
    }

    @Override // s81
    public final void close() throws java.io.IOException {
        this.a.close();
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
        s81 s81Var = this.a;
        this.c = y81Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return s81Var.open(y81Var);
        } finally {
            Uri uri = s81Var.getUri();
            if (uri != null) {
                this.c = uri;
            }
            this.d = s81Var.getResponseHeaders();
        }
    }

    @Override // j81
    public final int read(byte[] bArr, int i, int i2) throws java.io.IOException {
        int read = this.a.read(bArr, i, i2);
        if (read != -1) {
            this.b += read;
        }
        return read;
    }
}
