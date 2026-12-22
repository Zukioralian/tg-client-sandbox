package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class cz3 implements Runnable {
    public final int a;
    public IOException b;
    public boolean c = false;
    public final /* synthetic */ fz3 d;

    public cz3(fz3 fz3Var, int i) {
        this.d = fz3Var;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServerSocket serverSocket;
        String str;
        InetSocketAddress inetSocketAddress;
        int i;
        Logger logger;
        ServerSocket serverSocket2;
        ServerSocket serverSocket3;
        String str2;
        int i2;
        fz3 fz3Var = this.d;
        try {
            serverSocket = fz3Var.myServerSocket;
            str = fz3Var.hostname;
            if (str != null) {
                str2 = fz3Var.hostname;
                i2 = fz3Var.myPort;
                inetSocketAddress = new InetSocketAddress(str2, i2);
            } else {
                i = fz3Var.myPort;
                inetSocketAddress = new InetSocketAddress(i);
            }
            serverSocket.bind(inetSocketAddress);
            this.c = true;
            do {
                try {
                    serverSocket3 = fz3Var.myServerSocket;
                    Socket accept = serverSocket3.accept();
                    int i3 = this.a;
                    if (i3 > 0) {
                        accept.setSoTimeout(i3);
                    }
                    InputStream inputStream = accept.getInputStream();
                    ((ws0) fz3Var.asyncRunner).s(fz3Var.createClientHandler(accept, inputStream));
                } catch (IOException e) {
                    logger = fz3.LOG;
                    logger.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                }
                serverSocket2 = fz3Var.myServerSocket;
            } while (!serverSocket2.isClosed());
        } catch (IOException e2) {
            this.b = e2;
        }
    }
}
