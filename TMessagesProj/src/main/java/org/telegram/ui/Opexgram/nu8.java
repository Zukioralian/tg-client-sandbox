package org.telegram.ui.Opexgram;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URLEncoder;
import java.util.zip.GZIPInputStream;

public abstract class nu8 {
    public static String a(String str) {
        try {
        if (str == null) {
            try {
                str = "";
            } catch (Throwable unused) {
                return "";
            }
        }
        return URLEncoder.encode(str, "UTF-8");

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static String b(HttpURLConnection httpURLConnection) {
        try {
        InputStream gZIPInputStream = "gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding()) ? new GZIPInputStream(httpURLConnection.getInputStream()) : httpURLConnection.getInputStream();
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
            byte[] bArr = new byte[8192];
            int i = 0;
            while (true) {
                int read = gZIPInputStream.read(bArr);
                if (read == -1) {
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString("UTF-8");
                    gZIPInputStream.close();
                    return byteArrayOutputStream2;
                }
                i += read;
                if (i > 524288) {
                    throw new IllegalStateException("lyrics response is implausibly large");
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Throwable th) {
            if (gZIPInputStream != null) {
                try {
                    gZIPInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
