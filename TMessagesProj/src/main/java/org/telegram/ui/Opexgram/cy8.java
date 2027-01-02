package org.telegram.ui.Opexgram;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.zip.GZIPInputStream;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.FileLog;
import org.telegram.tgnet.ConnectionsManager;

public abstract class cy8 {
    public static byte[] a(InputStream inputStream, boolean z) {
        try {
        if (z) {
            inputStream = new GZIPInputStream(inputStream);
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait);
            byte[] bArr = new byte[16384];
            int i = 0;
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    inputStream.close();
                    return byteArray;
                }
                i += read;
                if (i > 8388608) {
                    throw new IllegalStateException("badge snapshot is implausibly large");
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static gg b(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        Throwable th = null;
        HttpURLConnection httpURLConnection;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
            try {
                httpURLConnection.setRequestMethod(str);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(i);
                httpURLConnection.setRequestProperty("Accept", "application/json");
                httpURLConnection.setRequestProperty("User-Agent", "Opexgram/" + BuildVars.BUILD_VERSION_STRING);
                if (str3 != null) {
                    httpURLConnection.setRequestProperty("If-None-Match", str3);
                }
                if (str4 != null) {
                    httpURLConnection.setRequestProperty("Authorization", "Bearer ".concat(str4));
                }
                if (str5 != null) {
                    httpURLConnection.setRequestProperty(str5, str6);
                }
                if (str7 != null) {
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(str7.getBytes("UTF-8"));
                        outputStream.close();
                    } finally {
                    }
                }
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 304 || responseCode == 204) {
                    gg ggVar = new gg(responseCode, str3, (byte[]) null);
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused) {
                    }
                    return ggVar;
                }
                if (responseCode / 100 != 2) {
                    gg ggVar2 = new gg(responseCode, (String) null, (byte[]) null);
                    try {
                        httpURLConnection.disconnect();
                    } catch (Throwable unused2) {
                    }
                    return ggVar2;
                }
                gg ggVar3 = new gg(responseCode, httpURLConnection.getHeaderField("ETag"), a(httpURLConnection.getInputStream(), "gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding())));
                try {
                    httpURLConnection.disconnect();
                } catch (Throwable unused3) {
                }
                return ggVar3;
            } catch (Throwable th$1) {
                th = th$1;
                try {
                    FileLog.e(th, false);
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused4) {
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused5) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }

        return null;
}
}
