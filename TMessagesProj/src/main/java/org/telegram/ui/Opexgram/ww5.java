package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

public final class ww5 extends Thread {
    public final ir5 a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final i8 e;
    public final i8 f;

    /* JADX WARN: Multi-variable type inference failed */
    public ww5(ir5 ir5Var, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, i8 i8Var, i8 i8Var2) {
        this.a = ir5Var;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = (short) i;
        this.e = i8Var;
        this.f = i8Var2;
    }

    public final void a(Exception exc) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.G(exc);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    public final void b(Socket socket) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.I(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            i8 i8Var = this.e;
            if (i8Var != null) {
                ((CountDownLatch) i8Var.c).await(i8Var.b, TimeUnit.MILLISECONDS);
            }
            ir5 ir5Var = this.a;
            synchronized (ir5Var) {
                z = ((Socket) ir5Var.d) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = ki5.a;
            createSocket.connect(this.c, this.d);
            b(createSocket);
        } catch (Exception e) {
            a(e);
            if (0 != 0) {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
        }
    }
}
