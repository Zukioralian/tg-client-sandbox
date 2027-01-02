package org.telegram.ui.Opexgram;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;

public abstract class fz3 {
    protected qy3 asyncRunner;
    volatile ServerSocket myServerSocket;
    private Thread myThread;
    public ez3 tempFileManagerFactory;
    private static final Pattern CONTENT_DISPOSITION_PATTERN = Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);
    private static final Pattern CONTENT_TYPE_PATTERN = Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);
    private static final Pattern CONTENT_DISPOSITION_ATTRIBUTE_PATTERN = Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");
    static final Logger LOG = Logger.getLogger(fz3.class.getName());
    private dz3 serverSocketFactory = new cp9((byte) (19));
    public final String hostname = null;
    public final int myPort = 61578;

    public fz3() {
        setTempFileManagerFactory(new su0((byte) 20));
        setAsyncRunner(new ws0((byte) 3));
    }

    public static final void a(Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Closeable) {
                    ((Closeable) obj).close();
                } else if (obj instanceof Socket) {
                    ((Socket) obj).close();
                } else {
                    if (!(obj instanceof ServerSocket)) {
                        throw new IllegalArgumentException("Unknown object to close");
                    }
                    ((ServerSocket) obj).close();
                }
            } catch (IOException e) {
                LOG.log(Level.SEVERE, "Could not close", (Throwable) e);
            }
        }
    }

    public static String decodePercent(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e) {
            LOG.log(Level.WARNING, "Encoding not supported, ignored", (Throwable) e);
            return null;
        }
    }

    public static az3 newFixedLengthResponse(yy3 yy3Var, String str, String str2) {
        byte[] bArr;
        sy3 sy3Var = new sy3(str);
        if (str2 == null) {
            return newFixedLengthResponse(yy3Var, str, new ByteArrayInputStream(new byte[0]), 0L);
        }
        String str3 = sy3Var.b;
        try {
            if (!Charset.forName(str3 == null ? "US-ASCII" : str3).newEncoder().canEncode(str2) && str3 == null) {
                sy3Var = new sy3(str + "; charset=UTF-8");
            }
            String str4 = sy3Var.b;
            bArr = str2.getBytes(str4 != null ? str4 : "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            LOG.log(Level.SEVERE, "encoding problem, responding nothing", (Throwable) e);
            bArr = new byte[0];
        }
        return newFixedLengthResponse(yy3Var, sy3Var.a, new ByteArrayInputStream(bArr), bArr.length);
    }

    public ry3 createClientHandler(Socket socket, InputStream inputStream) {
        return new ry3(this, inputStream, socket);
    }

    public cz3 createServerRunnable(int i) {
        return new cz3(this, i);
    }

    public dz3 getServerSocketFactory() {
        return this.serverSocketFactory;
    }

    public abstract az3 serve(vy3 vy3Var);

    public void setAsyncRunner(qy3 qy3Var) {
        this.asyncRunner = qy3Var;
    }

    public void setTempFileManagerFactory(ez3 ez3Var) {
        this.tempFileManagerFactory = ez3Var;
    }

    public void start(int i, boolean z) {
        try {
        ((cp9) getServerSocketFactory()).getClass();
        this.myServerSocket = new ServerSocket();
        this.myServerSocket.setReuseAddress(true);
        cz3 createServerRunnable = createServerRunnable(i);
        Thread thread = new Thread(createServerRunnable);
        this.myThread = thread;
        thread.setDaemon(z);
        this.myThread.setName("NanoHttpd Main Listener");
        this.myThread.start();
        while (!createServerRunnable.c && createServerRunnable.b == null) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
        IOException iOException = createServerRunnable.b;
        if (iOException != null) {
            throw iOException;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public void stop() {
        try {
            a(this.myServerSocket);
            ws0 ws0Var = (ws0) this.asyncRunner;
            ws0Var.getClass();
            ArrayList arrayList = new ArrayList((List) ws0Var.c);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ry3 ry3Var = (ry3) obj;
                a(ry3Var.a);
                a(ry3Var.b);
            }
            Thread thread = this.myThread;
            if (thread != null) {
                thread.join();
            }
        } catch (Exception e) {
            LOG.log(Level.SEVERE, "Could not stop all connections", (Throwable) e);
        }
    }

    public boolean useGzipWhenAccepted(az3 az3Var) {
        String str = az3Var.b;
        if (str != null) {
            return str.toLowerCase().contains("text/") || az3Var.b.toLowerCase().contains("/json");
        }
        return false;
    }

    public static az3 newFixedLengthResponse(yy3 yy3Var, String str, InputStream inputStream, long j) {
        return new az3(yy3Var, str, inputStream, j);
    }
}
