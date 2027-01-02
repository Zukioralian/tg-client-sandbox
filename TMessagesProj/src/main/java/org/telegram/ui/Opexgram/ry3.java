package org.telegram.ui.Opexgram;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class ry3 implements Runnable {
    public final InputStream a;
    public final Socket b;
    public final /* synthetic */ fz3 c;

    public ry3(fz3 fz3Var, InputStream inputStream, Socket socket) {
        this.c = fz3Var;
        this.a = inputStream;
        this.b = socket;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
        Exception e = null;
        Throwable th = null;
        Logger logger;
        OutputStream outputStream = null;
        ez3 ez3Var;
        InputStream inputStream = this.a;
        fz3 fz3Var = this.c;
        Socket socket = this.b;
        OutputStream outputStream2 = null;
        try {
            try {
                outputStream = socket.getOutputStream();
            } catch (Throwable th$1) {
                th = th$1;
            }
        } catch (Exception e$1) {
            e = e$1;
        }
        try {
            ez3Var = fz3Var.tempFileManagerFactory;
            ((su0) ez3Var).getClass();
            uy3 uy3Var = new uy3(fz3Var, new j53((byte) 23), this.a, outputStream, socket.getInetAddress());
            while (!socket.isClosed()) {
                uy3Var.c();
            }
            fz3.a(outputStream);
        } catch (Exception e2) {
            e = e2;
            outputStream2 = outputStream;
            if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                logger = fz3.LOG;
                logger.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
            }
            fz3.a(outputStream2);
            fz3.a(inputStream);
            fz3.a(socket);
            ((List) ((ws0) fz3Var.asyncRunner).c).remove(this);
        } catch (Throwable th2) {
            th = th2;
            outputStream2 = outputStream;
            fz3.a(outputStream2);
            fz3.a(inputStream);
            fz3.a(socket);
            ((List) ((ws0) fz3Var.asyncRunner).c).remove(this);
            throw th;
        }
        fz3.a(inputStream);
        fz3.a(socket);
        ((List) ((ws0) fz3Var.asyncRunner).c).remove(this);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }
}
