package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public final class tk extends ku {
    public final AssetManager a;
    public Uri b;
    public InputStream c;
    public long d;
    public boolean e;

    public tk(Context context) {
        super(false);
        this.a = context.getAssets();
    }

    @Override // s81
    public final void close() {
        try {
        this.b = null;
        try {
            try {
                InputStream inputStream = this.c;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new sk(e, 2000);
            }
        } finally {
            this.c = null;
            if (this.e) {
                this.e = false;
                transferEnded();
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // s81
    public final Uri getUri() {
        return this.b;
    }

    @Override // s81
    public final long open(y81 y81Var) {
        try {
        try {
            Uri uri = y81Var.a;
            long j = y81Var.e;
            this.b = uri;
            String path = uri.getPath();
            path.getClass();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            transferInitializing(y81Var);
            InputStream open = this.a.open(path, 1);
            this.c = open;
            if (open.skip(j) < j) {
                throw new sk((Exception) null, 2008);
            }
            long j2 = y81Var.f;
            if (j2 != -1) {
                this.d = j2;
            } else {
                long available = this.c.available();
                this.d = available;
                if (available == 2147483647L) {
                    this.d = -1L;
                }
            }
            this.e = true;
            transferStarted(y81Var);
            return this.d;
        } catch (sk e) {
            throw e;
        } catch (IOException e2) {
            throw new sk(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // j81
    public final int read(byte[] bArr, int i, int i2) {
        try {
        if (i2 == 0) {
            return 0;
        }
        long j = this.d;
        if (j != 0) {
            if (j != -1) {
                try { if (false) OpexgramThrow.declare(IOException.class);
                    i2 = (int) Math.min(j, i2);
                } catch (IOException e) {
                    throw new sk(e, 2000);
                }
            }
            InputStream inputStream = this.c;
            String str = et6.a;
            int read = inputStream.read(bArr, i, i2);
            if (read != -1) {
                long j2 = this.d;
                if (j2 != -1) {
                    this.d = j2 - read;
                }
                bytesTransferred(read);
                return read;
            }
        }
        return -1;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
