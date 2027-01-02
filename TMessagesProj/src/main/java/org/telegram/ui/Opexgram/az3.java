package org.telegram.ui.Opexgram;
import java.util.TimeZone;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.GZIPOutputStream;

public final class az3 implements Closeable {
    public final yy3 a;
    public final String b;
    public final InputStream c;
    public final long d;
    public final wy3 e = new wy3(this);
    public final HashMap f = new HashMap();
    public int h;
    public boolean l;
    public boolean n;
    public boolean p;

    public az3(yy3 yy3Var, String str, InputStream inputStream, long j) {
        this.a = yy3Var;
        this.b = str;
        if (inputStream == null) {
            this.c = new ByteArrayInputStream(new byte[0]);
            this.d = 0L;
            j = 0;
        } else {
            this.c = inputStream;
            this.d = j;
        }
        this.l = j < 0;
        this.p = true;
    }

    public static void c(PrintWriter printWriter, String str, String str2) {
        printWriter.append((CharSequence) str).append(": ").append((CharSequence) str2).append("\r\n");
    }

    public final String a(String str) {
        return (String) this.f.get(str.toLowerCase());
    }

    public final boolean b() {
        return "close".equals(a("connection"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
        InputStream inputStream = this.c;
        if (inputStream != null) {
            inputStream.close();
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void d(OutputStream outputStream) {
        Logger logger;
        String str = this.b;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        yy3 yy3Var = this.a;
        try {
            if (yy3Var == null) {
                throw new Error("sendResponse(): Status can't be null.");
            }
            String str2 = new sy3(str).b;
            if (str2 == null) {
                str2 = "US-ASCII";
            }
            PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(outputStream, str2)), false);
            zy3 zy3Var = (zy3) yy3Var;
            printWriter.append("HTTP/1.1 ").append("" + ((int) zy3Var.a) + " " + zy3Var.b).append(" \r\n");
            if (str != null) {
                c(printWriter, "Content-Type", str);
            }
            if (a("date") == null) {
                c(printWriter, "Date", simpleDateFormat.format(new Date()));
            }
            for (Map.Entry entry : ((Map<?, ?>) this.e).entrySet()) {
                c(printWriter, (String) entry.getKey(), (String) entry.getValue());
            }
            if (a("connection") == null) {
                c(printWriter, "Connection", this.p ? "keep-alive" : "close");
            }
            if (a("content-length") != null) {
                this.n = false;
            }
            if (this.n) {
                c(printWriter, "Content-Encoding", "gzip");
                this.l = true;
            }
            InputStream inputStream = this.c;
            long j = inputStream != null ? this.d : 0L;
            if (this.h != 5 && this.l) {
                c(printWriter, "Transfer-Encoding", "chunked");
            } else if (!this.n) {
                j = f(printWriter, j);
            }
            printWriter.append("\r\n");
            printWriter.flush();
            if (this.h != 5 && this.l) {
                xy3 xy3Var = new xy3(outputStream);
                if (this.n) {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(xy3Var);
                    e(gZIPOutputStream, -1L);
                    gZIPOutputStream.finish();
                } else {
                    e(xy3Var, -1L);
                }
                xy3Var.a();
            } else if (this.n) {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(outputStream);
                e(gZIPOutputStream2, -1L);
                gZIPOutputStream2.finish();
            } else {
                e(outputStream, j);
            }
            outputStream.flush();
            fz3.a(inputStream);
        } catch (IOException e) {
            logger = fz3.LOG;
            logger.log(Level.SEVERE, "Could not send response to the client", (Throwable) e);
        }
    }

    public final void e(OutputStream outputStream, long j) {
        try {
        byte[] bArr = new byte[16384];
        boolean z = j == -1;
        while (true) {
            if (j <= 0 && !z) {
                return;
            }
            int read = this.c.read(bArr, 0, (int) (z ? 16384L : Math.min(j, 16384L)));
            if (read <= 0) {
                return;
            }
            outputStream.write(bArr, 0, read);
            if (!z) {
                j -= read;
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final long f(PrintWriter printWriter, long j) {
        Logger logger;
        String a = a("content-length");
        if (a != null) {
            try {
                j = Long.parseLong(a);
            } catch (NumberFormatException unused) {
                logger = fz3.LOG;
                logger.severe("content-length was no number ".concat(a));
            }
        }
        printWriter.print("Content-Length: " + j + "\r\n");
        return j;
    }
}
