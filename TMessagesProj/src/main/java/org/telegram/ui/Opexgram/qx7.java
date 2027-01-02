package org.telegram.ui.Opexgram;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public abstract class qx7 {
    public static void a(InputStream inputStream, ByteArrayOutputStream byteArrayOutputStream) {
        try {
        byte[] bArr = new byte[8192];
        int read = inputStream.read(bArr);
        while (read >= 0) {
            byteArrayOutputStream.write(bArr, 0, read);
            read = inputStream.read(bArr);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}
