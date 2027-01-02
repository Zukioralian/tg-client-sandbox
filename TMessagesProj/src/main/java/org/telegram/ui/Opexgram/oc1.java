package org.telegram.ui.Opexgram;
import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

public final class oc1 extends ku {
    public final boolean a;
    public final int b;
    public final int c;
    public final String d;
    public final pr1 e;
    public final pr1 f;
    public y81 h;
    public HttpURLConnection l;
    public InputStream n;
    public boolean p;
    public int r;
    public long s;
    public long t;

    public oc1(String str, int i, int i2, boolean z, pr1 pr1Var) {
        super(true);
        this.d = str;
        this.b = i;
        this.c = i2;
        this.a = z;
        this.e = pr1Var;
        this.f = new pr1((byte) 12);
    }

    public final void b() {
        HttpURLConnection httpURLConnection = this.l;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                ak7.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // s81
    public final void close() {
        try {
        try {
            InputStream inputStream = this.n;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    String str = et6.a;
                    throw new bh2(e, 2000, 3);
                }
            }
        } finally {
            this.n = null;
            b();
            if (this.p) {
                this.p = false;
                transferEnded();
            }
            this.l = null;
            this.h = null;
            TrafficStats.clearThreadStatsTag();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // ku, s81
    public final Map getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.l;
        return httpURLConnection == null ? lb5.h : new nc1(httpURLConnection.getHeaderFields());
    }

    @Override // s81
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.l;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        y81 y81Var = this.h;
        if (y81Var != null) {
            return y81Var.a;
        }
        return null;
    }

    public final URL i(URL url, String str) {
        try {
        if (str == null) {
            throw new bh2("Null location redirect", 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new bh2(yz4.j("Unsupported protocol redirect: ", protocol), 2001);
            }
            if (this.a || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new bh2("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", 2001);
        } catch (MalformedURLException e) {
            throw new bh2(e, 2001, 1);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final HttpURLConnection m(y81 y81Var) {
        try {
        HttpURLConnection n;
        URL url = new URL(y81Var.a.toString());
        byte b = y81Var.b;
        byte[] bArr = y81Var.c;
        long j = y81Var.e;
        long j2 = y81Var.f;
        byte b2 = 1;
        int i = 0;
        boolean z = (y81Var.h & 1) == 1;
        if (!this.a) {
            return n(url, b, bArr, j, j2, z, true, y81Var.d);
        }
        while (true) {
            int i2 = i + 1;
            if (i > 20) {
                throw new bh2(new NoRouteToHostException(rq5.o(i2, "Too many redirects: ")), 2001, 1);
            }
            n = n(url, b, bArr, j, j2, z, false, y81Var.d);
            int responseCode = n.getResponseCode();
            String headerField = n.getHeaderField("Location");
            if ((b == b2 || b == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                n.disconnect();
                url = i(url, headerField);
            } else {
                if (b != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                n.disconnect();
                url = i(url, headerField);
                bArr = null;
                b = 1;
            }
            i = i2;
            b2 = 1;
        }
        return n;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final HttpURLConnection n(URL url, int i, byte[] bArr, long j, long j2, boolean z, boolean z2, Map map) {
        try {
        String sb;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.b);
        httpURLConnection.setReadTimeout(this.c);
        HashMap hashMap = new HashMap();
        hashMap.putAll(this.e.H());
        hashMap.putAll(this.f.H());
        hashMap.putAll(map);
        for (Map.Entry entry : ((Map<?, ?>) hashMap).entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = eh2.a;
        if (j == 0 && j2 == -1) {
            sb = null;
        } else {
            StringBuilder k = yz4.k(j, "bytes=", "-");
            if (j2 != -1) {
                k.append((j + j2) - 1);
            }
            sb = k.toString();
        }
        if (sb != null) {
            httpURLConnection.setRequestProperty("Range", sb);
        }
        String str2 = this.d;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z2);
        httpURLConnection.setDoOutput(bArr != null);
        int i2 = y81.i;
        if (i == 1) {
            str = "GET";
        } else if (i == 2) {
            str = "POST";
        } else {
            if (i != 3) {
                le6.d();
                return null;
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final void o(long j) {
        try {
        if (j != 0) {
            byte[] bArr = new byte[4096];
            while (j > 0) {
                int min = (int) Math.min(j, 4096L);
                InputStream inputStream = this.n;
                String str = et6.a;
                int read = inputStream.read(bArr, 0, min);
                if (Thread.currentThread().isInterrupted()) {
                    throw new bh2(new InterruptedIOException(), 2000, 1);
                }
                if (read == -1) {
                    throw new bh2();
                }
                j -= read;
                bytesTransferred(read);
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    /* JADX WARN: Removed duplicated region for block: B:24:0x012e A[Catch: IOException -> 0x0155, TRY_LEAVE, TryCatch #0 {IOException -> 0x0155, blocks: (B:22:0x0126, B:24:0x012e), top: B:21:0x0126 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011c  */
    @Override // s81
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long open(y81 y81Var) {
        try {
        boolean z;
        long j;
        HttpURLConnection httpURLConnection;
        long j2 = 0L;
        this.h = y81Var;
        this.t = 0L;
        this.s = 0L;
        transferInitializing(y81Var);
        try {
            Thread currentThread = Thread.currentThread();
            TrafficStats.setThreadStatsTag((int) (Build.VERSION.SDK_INT < 36 ? currentThread.getId() : currentThread.threadId()));
            HttpURLConnection m = m(y81Var);
            long j3 = y81Var.f;
            long j4 = y81Var.e;
            this.l = m;
            this.r = m.getResponseCode();
            m.getResponseMessage();
            int i = this.r;
            long j5 = -1;
            if (i < 200 || i > 299) {
                Map<String, List<String>> headerFields = m.getHeaderFields();
                if (this.r == 416) {
                    String headerField = m.getHeaderField("Content-Range");
                    Pattern pattern = eh2.a;
                    if (TextUtils.isEmpty(headerField)) {
                        j = -1;
                        z = true;
                    } else {
                        Matcher matcher = eh2.b.matcher(headerField);
                        z = true;
                        if (matcher.matches()) {
                            String group = matcher.group(1);
                            group.getClass();
                            j = Long.parseLong(group);
                        } else {
                            j = -1;
                        }
                    }
                    if (j4 == j) {
                        this.p = z;
                        transferStarted(y81Var);
                        if (j3 != -1) {
                            return j3;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = m.getErrorStream();
                try {
                    if (errorStream != null) {
                        p60.b(errorStream);
                    } else {
                        String str = et6.a;
                    }
                } catch (IOException unused) {
                    String str2 = et6.a;
                }
                b();
                throw new dh2(this.r, this.r == 416 ? new v81(2008) : null, headerFields);
            }
            m.getContentType();
            if (this.r != 200 || j4 == 0) {
                j4 = 0;
            }
            boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(m.getHeaderField("Content-Encoding"));
            if (equalsIgnoreCase) {
                httpURLConnection = m;
                this.s = j3;
            } else if (j3 != -1) {
                this.s = j3;
                httpURLConnection = m;
            } else {
                String headerField2 = m.getHeaderField("Content-Length");
                String headerField3 = m.getHeaderField("Content-Range");
                Pattern pattern2 = eh2.a;
                if (!TextUtils.isEmpty(headerField2)) {
                    try {
                        j2 = -1;
                        j5 = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        ak7.c("HttpUtil", "Unexpected Content-Length [" + headerField2 + "]");
                    }
                    if (!TextUtils.isEmpty(headerField3)) {
                        Matcher matcher2 = eh2.a.matcher(headerField3);
                        if (matcher2.matches()) {
                            try {
                                String group2 = matcher2.group(2);
                                group2.getClass();
                                long parseLong = Long.parseLong(group2);
                                String group3 = matcher2.group(1);
                                group3.getClass();
                                httpURLConnection = m;
                                long parseLong2 = (parseLong - Long.parseLong(group3)) + 1;
                                if (j5 < 0) {
                                    j5 = parseLong2;
                                } else if (j5 != parseLong2) {
                                    try {
                                        ak7.f("HttpUtil", "Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                                        j5 = Math.max(j5, parseLong2);
                                    } catch (NumberFormatException unused3) {
                                        ak7.c("HttpUtil", "Unexpected Content-Range [" + headerField3 + "]");
                                        this.s = j5 == j2 ? j5 - j4 : j2;
                                        this.n = httpURLConnection.getInputStream();
                                        if (equalsIgnoreCase) {
                                        }
                                        this.p = true;
                                        transferStarted(y81Var);
                                        o(j4);
                                        return this.s;
                                    }
                                }
                            } catch (NumberFormatException unused4) {
                                httpURLConnection = m;
                            }
                            this.s = j5 == j2 ? j5 - j4 : j2;
                        }
                    }
                    httpURLConnection = m;
                    this.s = j5 == j2 ? j5 - j4 : j2;
                }
                j2 = -1;
                if (!TextUtils.isEmpty(headerField3)) {
                }
                httpURLConnection = m;
                this.s = j5 == j2 ? j5 - j4 : j2;
            }
            try {
                this.n = httpURLConnection.getInputStream();
                if (equalsIgnoreCase) {
                    this.n = new GZIPInputStream(this.n);
                }
                this.p = true;
                transferStarted(y81Var);
                try { if (false) OpexgramThrow.declare(IOException.class);
                    o(j4);
                    return this.s;
                } catch (IOException e) {
                    b();
                    if (e instanceof bh2) {
                        throw ((bh2) e);
                    }
                    throw new bh2(e, 2000, 1);
                }
            } catch (IOException e2) {
                b();
                throw new bh2(e2, 2000, 1);
            }
        } catch (IOException e3) {
            b();
            throw bh2.a(e3, 1);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // j81
    public final int read(byte[] bArr, int i, int i2) {
        try {
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.s;
            if (j != -1) {
                long j2 = j - this.t;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                }
                return -1;
            }
            InputStream inputStream = this.n;
            String str = et6.a;
            int read = inputStream.read(bArr, i, i2);
            if (read != -1) {
                this.t += read;
                bytesTransferred(read);
                return read;
            }
            return -1;
        } catch (IOException e) {
            String str2 = et6.a;
            throw bh2.a(e, 2);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
