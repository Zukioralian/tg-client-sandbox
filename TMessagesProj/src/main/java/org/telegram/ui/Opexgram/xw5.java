package org.telegram.ui.Opexgram;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

public final class xw5 {
    public final SocketFactory a;
    public final z6 b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public xw5(SocketFactory socketFactory, z6 z6Var, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = z6Var;
        this.c = (short) (i);
        this.d = i2;
        this.e = (short) (i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Socket a(InetAddress[] inetAddressArr) {
        try {
        int i = 0;
        ir5 ir5Var = new ir5((byte) 22, false);
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        i8 i8Var = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                i8 i8Var2 = new i8(i4, (byte) 12);
                arrayList.add(new ww5(ir5Var, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, i8Var, i8Var2));
                i8Var = i8Var2;
                i2 = i4;
            }
        }
        ir5Var.c = arrayList;
        ir5Var.b = new CountDownLatch(((ArrayList) ir5Var.c).size());
        ArrayList arrayList2 = (ArrayList) ir5Var.c;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((ww5) obj).start();
        }
        ((CountDownLatch) ir5Var.b).await();
        Socket socket = (Socket) ir5Var.d;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) ir5Var.e;
        if (exc != null) {
            throw exc;
        }
        throw new t47(44, "No viable interface to connect");

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
