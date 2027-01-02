package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

public final class tq6 extends ku {
    public final byte[] a;
    public final DatagramPacket b;
    public Uri c;
    public DatagramSocket d;
    public MulticastSocket e;
    public InetAddress f;
    public boolean h;
    public int l;

    public tq6() {
        super(true);
        byte[] bArr = new byte[2000];
        this.a = bArr;
        this.b = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // s81
    public final void close() {
        this.c = null;
        MulticastSocket multicastSocket = this.e;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.e = null;
        }
        DatagramSocket datagramSocket = this.d;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.d = null;
        }
        this.f = null;
        this.l = 0;
        if (this.h) {
            this.h = false;
            transferEnded();
        }
    }

    @Override // s81
    public final Uri getUri() {
        return this.c;
    }

    @Override // s81
    public final long open(y81 y81Var) {
        try {
        Uri uri = y81Var.a;
        this.c = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.c.getPort();
        transferInitializing(y81Var);
        try {
            this.f = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f, port);
            if (this.f.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.e = multicastSocket;
                multicastSocket.joinGroup(this.f);
                this.d = this.e;
            } else {
                this.d = new DatagramSocket(inetSocketAddress);
            }
            this.d.setSoTimeout(8000);
            this.h = true;
            transferStarted(y81Var);
            return -1L;
        } catch (IOException e) {
            throw new sq6(e, 2001);
        } catch (SecurityException e2) {
            throw new sq6(e2, 2006);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // j81
    public final int read(byte[] bArr, int i, int i2) {
        try {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.l;
        DatagramPacket datagramPacket = this.b;
        if (i3 == 0) {
            try {
                DatagramSocket datagramSocket = this.d;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.l = length;
                bytesTransferred(length);
            } catch (SocketTimeoutException e) {
                throw new sq6(e, 2002);
            } catch (IOException e2) {
                throw new sq6(e2, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i4 = this.l;
        int min = Math.min(i4, i2);
        System.arraycopy(this.a, length2 - i4, bArr, i, min);
        this.l -= min;
        return min;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
