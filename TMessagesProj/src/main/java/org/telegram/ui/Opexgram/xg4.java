package org.telegram.ui.Opexgram;

import android.net.Uri;

import org.telegram.messenger.ApplicationLoader;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public abstract class xg4 {
    public static final /* synthetic */ int a = 0;

    public static byte[] a(Uri uri) throws IOException {
        InputStream openInputStream = ApplicationLoader.applicationContext.getContentResolver().openInputStream(uri);
        try {
            if (openInputStream == null) {
                throw new IOException("no stream for " + uri);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(65536);
            byte[] bArr = new byte[65536];
            while (true) {
                int read = openInputStream.read(bArr);
                if (read <= 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    openInputStream.close();
                    return byteArray;
                }
                if (((long) (byteArrayOutputStream.size() + read)) <= 31457280L) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    throw new wg4();
                }
            }
        } catch (Throwable th) {
            if (openInputStream != null) {
                try {
                    openInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
