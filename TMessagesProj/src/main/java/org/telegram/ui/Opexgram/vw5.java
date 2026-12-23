package org.telegram.ui.Opexgram;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Arrays;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

public final class vw5 {
    public final SocketFactory a;
    public final z6 b;
    public final short c;
    public int d = 1;
    public short e = 250;
    public boolean f;
    public Socket g;

    public vw5(SocketFactory socketFactory, z6 z6Var, int i, gz8 gz8Var, SSLSocketFactory sSLSocketFactory) {
        this.a = socketFactory;
        this.b = z6Var;
        this.c = (short) i;
    }

    public final void a() throws t47 {
        String peer = "";
        z6 address = this.b;
        xw5 connector = new xw5(this.a, address, this.c, this.d, this.e);
        InetAddress[] addresses = null;
        UnknownHostException dnsFailure = null;
        try {
            addresses = InetAddress.getAllByName(address.a);
            Arrays.sort(addresses, new hf3((byte) 11));
        } catch (UnknownHostException failure) {
            dnsFailure = failure;
        }
        if (addresses == null || addresses.length <= 0) {
            if (dnsFailure == null) {
                dnsFailure = new UnknownHostException("No IP addresses found");
            }
            throw new t47(44, "Failed to resolve hostname " + address + ": " + dnsFailure.getMessage(), dnsFailure);
        }
        Socket socket;
        try {
            socket = connector.a(addresses);
            this.g = socket;
        } catch (Exception failure) {
            throw new t47(44, "Failed to connect to '" + address + "': " + failure.getMessage(), failure);
        }
        if (socket instanceof SSLSocket) {
            SSLSocket sslSocket = (SSLSocket) socket;
            String hostname = address.a;
            if (!this.f || a54.a.verify(hostname, sslSocket.getSession())) {
                return;
            }
            try {
                peer = " (" + sslSocket.getSession().getPeerPrincipal().toString() + ")";
            } catch (Exception ignored) {
            }
            throw new pg2(49, w80.l("The certificate of the peer", peer, " does not match the expected hostname (", hostname, ")"));
        }
    }
}
