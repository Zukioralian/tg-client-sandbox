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

    /* JADX WARN: Multi-variable type inference failed */
    public vw5(SocketFactory socketFactory, z6 z6Var, int i, gz8 gz8Var, SSLSocketFactory sSLSocketFactory) {
        this.a = socketFactory;
        this.b = z6Var;
        this.c = (short) i;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        InetAddress[] inetAddressArr;
        String str = "";
        int i = this.d;
        short s = this.e;
        SocketFactory socketFactory = this.a;
        z6 z6Var = this.b;
        xw5 xw5Var = new xw5(socketFactory, z6Var, this.c, i, s);
        UnknownHostException unknownHostException = null;
        try {
            inetAddressArr = InetAddress.getAllByName(z6Var.a);
            try {
                Arrays.sort(inetAddressArr, new hf3((byte) 11));
            } catch (UnknownHostException e) {
                e = e;
                unknownHostException = e;
                if (inetAddressArr != null) {
                }
                if (unknownHostException == null) {
                }
                throw new t47(44, "Failed to resolve hostname " + z6Var + ": " + unknownHostException.getMessage(), unknownHostException);
            }
        } catch (UnknownHostException e2) {
            e = e2;
            inetAddressArr = null;
        }
        if (inetAddressArr != null || inetAddressArr.length <= 0) {
            if (unknownHostException == null) {
                unknownHostException = new UnknownHostException("No IP addresses found");
            }
            throw new t47(44, "Failed to resolve hostname " + z6Var + ": " + unknownHostException.getMessage(), unknownHostException);
        }
        try {
            Socket a = xw5Var.a(inetAddressArr);
            this.g = a;
            if (a instanceof SSLSocket) {
                SSLSocket sSLSocket = (SSLSocket) a;
                String str2 = z6Var.a;
                if (!this.f || a54.a.verify(str2, sSLSocket.getSession())) {
                    return;
                }
                try {
                    str = " (" + sSLSocket.getSession().getPeerPrincipal().toString() + ")";
                } catch (Exception unused) {
                }
                throw new pg2(49, w80.l("The certificate of the peer", str, " does not match the expected hostname (", str2, ")"));
            }
        } catch (Exception e3) {
            throw new t47(44, "Failed to connect to '" + z6Var + "': " + e3.getMessage(), e3);
        }
    }
}
