package org.telegram.ui.Opexgram;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLException;

public final class uy3 implements vy3 {
    public final j53 a;
    public final OutputStream b;
    public final BufferedInputStream c;
    public int d;
    public int e;
    public String f;
    public int g;
    public HashMap h;
    public final HashMap i;
    public ty3 j;
    public final String k;
    public String l;
    public final /* synthetic */ fz3 m;

    public uy3(fz3 fz3Var, j53 j53Var, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
        this.m = fz3Var;
        this.a = j53Var;
        this.c = new BufferedInputStream(inputStream, 8192);
        this.b = outputStream;
        this.k = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "127.0.0.1" : inetAddress.getHostAddress().toString();
        if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress()) {
            inetAddress.getHostName().getClass();
        }
        this.i = new HashMap();
    }

    public static void b(HashMap hashMap, String str) {
        String trim;
        String str2;
        StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            int indexOf = nextToken.indexOf(61);
            if (indexOf >= 0) {
                trim = fz3.decodePercent(nextToken.substring(0, indexOf)).trim();
                str2 = fz3.decodePercent(nextToken.substring(indexOf + 1));
            } else {
                trim = fz3.decodePercent(nextToken).trim();
                str2 = "";
            }
            List list = (List) hashMap.get(trim);
            if (list == null) {
                list = new ArrayList();
                hashMap.put(trim, list);
            }
            list.add(str2);
        }
    }

    public static int d(int i, byte[] bArr) {
        int i2;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i) {
                return 0;
            }
            byte b = bArr[i3];
            if (b == 13 && bArr[i4] == 10 && (i2 = i3 + 3) < i && bArr[i3 + 2] == 13 && bArr[i2] == 10) {
                return i3 + 4;
            }
            if (b == 10 && bArr[i4] == 10) {
                return i3 + 2;
            }
            i3 = i4;
        }
    }

    public final void a(BufferedReader bufferedReader, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        try {
        String decodePercent;
        Logger logger;
        try {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(readLine);
            boolean hasMoreTokens = stringTokenizer.hasMoreTokens();
            zy3 zy3Var = zy3.BAD_REQUEST;
            if (!hasMoreTokens) {
                throw new bz3(zy3Var, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
            }
            hashMap.put("method", stringTokenizer.nextToken());
            if (!stringTokenizer.hasMoreTokens()) {
                throw new bz3(zy3Var, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
            }
            String nextToken = stringTokenizer.nextToken();
            int indexOf = nextToken.indexOf(63);
            if (indexOf >= 0) {
                b(hashMap2, nextToken.substring(indexOf + 1));
                decodePercent = fz3.decodePercent(nextToken.substring(0, indexOf));
            } else {
                decodePercent = fz3.decodePercent(nextToken);
            }
            if (stringTokenizer.hasMoreTokens()) {
                this.l = stringTokenizer.nextToken();
            } else {
                this.l = "HTTP/1.1";
                logger = fz3.LOG;
                logger.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
            }
            String readLine2 = bufferedReader.readLine();
            while (readLine2 != null && !readLine2.trim().isEmpty()) {
                int indexOf2 = readLine2.indexOf(58);
                if (indexOf2 >= 0) {
                    hashMap3.put(readLine2.substring(0, indexOf2).trim().toLowerCase(Locale.US), readLine2.substring(indexOf2 + 1).trim());
                }
                readLine2 = bufferedReader.readLine();
            }
            hashMap.put("uri", decodePercent);
        } catch (IOException e) {
            throw new bz3("SERVER INTERNAL ERROR: IOException: " + e.getMessage(), e);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void c() {
        HashMap hashMap = this.i;
        zy3 zy3Var = zy3.INTERNAL_ERROR;
        fz3 fz3Var = this.m;
        j53 j53Var = this.a;
        BufferedInputStream bufferedInputStream = this.c;
        OutputStream outputStream = this.b;
        try {
            try { if (false) OpexgramThrow.declare(SocketTimeoutException.class); if (false) OpexgramThrow.declare(SocketException.class);
                try {
                    try {
                        try {
                            byte[] bArr = new byte[8192];
                            boolean z = false;
                            this.d = 0;
                            this.e = 0;
                            bufferedInputStream.mark(8192);
                            try {
                                int read = bufferedInputStream.read(bArr, 0, 8192);
                                if (read == -1) {
                                    fz3.a(bufferedInputStream);
                                    fz3.a(outputStream);
                                    throw new SocketException("NanoHttpd Shutdown");
                                }
                                while (read > 0) {
                                    int i = this.e + read;
                                    this.e = i;
                                    int d = d(i, bArr);
                                    this.d = d;
                                    if (d > 0) {
                                        break;
                                    }
                                    int i2 = this.e;
                                    read = bufferedInputStream.read(bArr, i2, 8192 - i2);
                                }
                                if (this.d < this.e) {
                                    bufferedInputStream.reset();
                                    bufferedInputStream.skip(this.d);
                                }
                                this.h = new HashMap();
                                hashMap.clear();
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.e)));
                                HashMap hashMap2 = new HashMap();
                                a(bufferedReader, hashMap2, this.h, hashMap);
                                String str = this.k;
                                if (str != null) {
                                    hashMap.put("remote-addr", str);
                                    hashMap.put("http-client-ip", str);
                                }
                                int a = x93.a((String) hashMap2.get("method"));
                                this.g = a;
                                if (a == 0) {
                                    throw new bz3(zy3.BAD_REQUEST, "BAD REQUEST: Syntax error. HTTP verb " + ((String) hashMap2.get("method")) + " unhandled.");
                                }
                                this.f = (String) hashMap2.get("uri");
                                this.j = new ty3(hashMap);
                                String str2 = (String) hashMap.get("connection");
                                boolean z2 = "HTTP/1.1".equals(this.l) && (str2 == null || !str2.matches("(?i).*close.*"));
                                az3 serve = fz3Var.serve(this);
                                if (serve == null) {
                                    throw new bz3(zy3Var, "SERVER INTERNAL ERROR: Serve() returned a null response.");
                                }
                                String str3 = (String) hashMap.get("accept-encoding");
                                this.j.g();
                                serve.h = this.g;
                                if (fz3Var.useGzipWhenAccepted(serve) && str3 != null && str3.contains("gzip")) {
                                    z = true;
                                }
                                serve.n = z;
                                serve.p = z2;
                                serve.d(outputStream);
                                if (!z2 || serve.b()) {
                                    throw new SocketException("NanoHttpd Shutdown");
                                }
                                fz3.a(serve);
                                j53Var.l();
                            } catch (SSLException e) {
                                throw e;
                            } catch (IOException unused) {
                                fz3.a(bufferedInputStream);
                                fz3.a(outputStream);
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                        } catch (SSLException e2) {
                            fz3.newFixedLengthResponse(zy3Var, "text/plain", "SSL PROTOCOL FAILURE: " + e2.getMessage()).d(outputStream);
                            fz3.a(outputStream);
                        }
                    } catch (IOException e3) {
                        fz3.newFixedLengthResponse(zy3Var, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e3.getMessage()).d(outputStream);
                        fz3.a(outputStream);
                    }
                } catch (bz3 e4) {
                    fz3.newFixedLengthResponse(e4.a, "text/plain", e4.getMessage()).d(outputStream);
                    fz3.a(outputStream);
                }
            } catch (SocketException e5) {
                throw OpexgramThrow.sneaky(e5);
            } catch (SocketTimeoutException e6) {
                throw OpexgramThrow.sneaky(e6);
            }
        } finally {
            fz3.a(null);
            j53Var.l();
        }
    }
}
