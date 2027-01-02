package org.telegram.ui.Opexgram;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

public final class q47 {
    public final vw5 a;
    public final i8 b;
    public final ir5 c;
    public final ax1 d;
    public final pw4 e;
    public final pw4 f;
    public x47 h;
    public y47 i;
    public u85 j;
    public i87 k;
    public TreeMap l;
    public ArrayList m;
    public boolean n;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public w47 t;
    public w47 u;
    public ru4 v;
    public final Object g = new Object();
    public final Object o = new Object();

    public q47(boolean z, String str, String str2, String str3, vw5 vw5Var) {
        this.a = vw5Var;
        i8 i8Var = new i8((byte) 13, false);
        i8Var.b = 1;
        i8Var.c = z47.a;
        this.b = i8Var;
        this.c = new ir5(str, str2, str3, z);
        this.d = new ax1(this);
        this.e = new pw4(this, "PingSender", new do9());
        this.f = new pw4(this, "PongSender", new do9());
    }

    public final void a() {
        synchronized (this.o) {
            if (this.n) {
                return;
            }
            this.n = true;
            ax1 ax1Var = this.d;
            TreeMap treeMap = this.l;
            ArrayList arrayList = (ArrayList) ax1Var.p();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                r47 r47Var = (r47) obj;
                try {
                    r47Var.onConnected((q47) ax1Var.b, treeMap);
                } catch (Throwable th) {
                    ax1Var.c(r47Var, th);
                }
            }
        }
    }

    public final void b() throws t47 {
        z47 z47Var;
        synchronized (this.b) {
            i8 i8Var = this.b;
            if (((z47) i8Var.c) != z47.a) {
                throw new t47(1, "The current state of the WebSocket is not CREATED.");
            }
            z47Var = z47.b;
            i8Var.c = z47Var;
        }
        this.d.f(z47Var);
        try {
            vw5 vw5Var = this.a;
            try {
                vw5Var.a();
            } catch (t47 e) {
                Socket socket = vw5Var.g;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (IOException unused) {
                    }
                }
                throw e;
            }
            this.l = h(vw5Var.g);
        } catch (t47 e2) {
            Socket socket2 = this.a.g;
            if (socket2 != null) {
                try {
                    socket2.close();
                } catch (Throwable unused2) {
                }
            }
            i8 i8Var3 = this.b;
            z47 z47Var3 = z47.e;
            i8Var3.c = z47Var3;
            this.d.f(z47Var3);
            throw e2;
        }
        ArrayList arrayList = this.m;
        ru4 ru4Var = null;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u47 u47Var = (u47) obj;
                if (u47Var instanceof ru4) {
                    ru4Var = (ru4) u47Var;
                    break;
                }
            }
        }
        this.v = ru4Var;
        i8 i8Var2 = this.b;
        z47 z47Var2 = z47.c;
        i8Var2.c = z47Var2;
        this.d.f(z47Var2);
        i();
    }

    public final void c() {
        synchronized (this.b) {
            int ordinal = ((z47) this.b.c).ordinal();
            byte b = 1;
            if (ordinal == 0) {
                lz0 lz0Var = new lz0("FinishThread", this, uf6.d, b);
                ax1 ax1Var = lz0Var.a.d;
                if (ax1Var != null) {
                    ax1Var.g(lz0Var.b, lz0Var);
                }
                lz0Var.start();
                return;
            }
            if (ordinal != 2) {
                return;
            }
            i8 i8Var = this.b;
            z47 z47Var = z47.d;
            i8Var.c = z47Var;
            if (i8Var.b == 1) {
                i8Var.b = 3;
            }
            g(w47.a(1000, null));
            this.d.f(z47Var);
            j();
        }
    }

    public final void d() {
        z47 z47Var;
        this.e.f();
        this.f.f();
        Socket socket = this.a.g;
        if (socket != null) {
            try {
                socket.close();
            } catch (Throwable unused) {
            }
        }
        synchronized (this.b) {
            i8 i8Var = this.b;
            z47Var = z47.e;
            i8Var.c = z47Var;
        }
        this.d.f(z47Var);
        ax1 ax1Var = this.d;
        w47 w47Var = this.t;
        w47 w47Var2 = this.u;
        int i = 0;
        boolean z = this.b.b == 2;
        ArrayList arrayList = (ArrayList) ax1Var.p();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r47 r47Var = (r47) obj;
            try {
                r47Var.onDisconnected((q47) ax1Var.b, w47Var, w47Var2, z);
            } catch (Throwable th) {
                ax1Var.c(r47Var, th);
            }
        }
    }

    public final void e() {
        boolean z;
        synchronized (this.g) {
            this.p = true;
            z = this.q;
        }
        a();
        if (z) {
            f();
        }
    }

    public final void f() {
        pw4 pw4Var = this.e;
        synchronized (pw4Var) {
        }
        pw4Var.d();
        this.f.e();
    }

    public final void finalize() throws Throwable {
        boolean z;
        z47 z47Var = z47.a;
        synchronized (this.b) {
            z = ((z47) this.b.c) == z47Var;
        }
        if (z) {
            d();
        }
        super.finalize();
    }

    public final void g(w47 w47Var) {
        if (w47Var != null) {
            synchronized (this.b) {
                z47 z47Var = (z47) this.b.c;
                if (z47Var == z47.c || z47Var == z47.d) {
                    i87 i87Var = this.k;
                    if (i87Var == null) {
                        return;
                    }
                    i87Var.e(w47Var);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x031f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TreeMap h(Socket socket) throws t47 {
        int i;
        int i2;
        u47 u47Var;
        u47 u47Var2;
        String str;
        x47 x47Var;
        try {
            x47Var = new x47(new BufferedInputStream(socket.getInputStream()));
        } catch (IOException failure) {
            throw new t47(2, "Failed to get the input stream of the raw socket: " + failure.getMessage(), failure);
        }
        y47 y47Var;
        try {
            y47Var = new y47(new BufferedOutputStream(socket.getOutputStream()));
        } catch (IOException failure) {
            throw new t47(3, "Failed to get the output stream from the raw socket: " + failure.getMessage(), failure);
        }
                byte[] bArr = new byte[16];
                nv3.a.nextBytes(bArr);
                String a = a81.a(bArr);
                ir5 ir5Var = this.c;
                ir5Var.e = a;
                String j = x93.j("GET ", (String) ir5Var.d, " HTTP/1.1");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new String[]{"Host", (String) ir5Var.c});
                arrayList.add(ir5.h);
                arrayList.add(ir5.l);
                arrayList.add(ir5.n);
                arrayList.add(new String[]{"Sec-WebSocket-Key", (String) ir5Var.e});
                String str2 = (String) ir5Var.b;
                if (str2 != null && str2.length() != 0) {
                    arrayList.add(new String[]{"Authorization", "Basic " + a81.a(nv3.a(str2))});
                }
                StringBuilder l = yz4.l(j, "\r\n");
                int size = arrayList.size();
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    i = 1;
                    if (i4 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i4);
                    i4++;
                    String[] strArr = (String[]) obj;
                    l.append(strArr[0]);
                    l.append(": ");
                    l.append(strArr[1]);
                    l.append("\r\n");
                }
                l.append("\r\n");
                String sb = l.toString();
                ax1 ax1Var = this.d;
                ArrayList arrayList2 = (ArrayList) ax1Var.p();
                int size2 = arrayList2.size();
                int i5 = 0;
                while (i5 < size2) {
                    int i6 = i5 + 1;
                    r47 r47Var = (r47) arrayList2.get(i5);
                    try {
                        r47Var.onSendingHandshake((q47) ax1Var.b, j, arrayList);
                    } catch (Throwable th) {
                        ax1Var.c(r47Var, th);
                    }
                    i5 = i6;
                }
                try {
                    y47Var.write(nv3.a(sb));
                    y47Var.flush();
                } catch (IOException failure) {
                    throw new t47(4, "Failed to send an opening handshake request to the server: " + failure.getMessage(), failure);
                }
                w72 w72Var = new w72((Object) this, (byte) 17);
                String b;
                try { if (false) OpexgramThrow.declare(IOException.class);
                    b = nv3.b(x47Var);
                } catch (IOException failure) {
                    throw new t47(5, "Failed to read an opening handshake response from the server: " + failure.getMessage(), failure);
                }
                if (b == null || b.length() == 0) {
                    throw new t47(6, "The status line of the opening handshake response is empty.");
                }
                xf4 xf4Var;
                try {
                    xf4Var = new xf4(b, (byte) 2);
                } catch (Exception failure) {
                    throw new t47(7, "The status line of the opening handshake response is badly formatted. The status line is: ".concat(b));
                }
                            TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                            StringBuilder sb2 = null;
                            while (true) {
                                String b2;
                                try { if (false) OpexgramThrow.declare(IOException.class);
                                    b2 = nv3.b(x47Var);
                                } catch (IOException e) {
                                    throw new t47(9, "An error occurred while HTTP header section was being read: " + e.getMessage(), e);
                                }
                                if (b2 == null || b2.length() == 0) {
                                    break;
                                }
                                char charAt = b2.charAt(0);
                                if (charAt != ' ' && charAt != '\t') {
                                    if (sb2 != null) {
                                        w72.T(sb2.toString(), treeMap);
                                    }
                                    sb2 = new StringBuilder(b2);
                                } else if (sb2 != null) {
                                    sb2.append(b2.replaceAll("^[ \t]+", " "));
                                }
                            }
                            if (sb2 != null) {
                                w72.T(sb2.toString(), treeMap);
                            }
                            if (xf4Var.b != 101) {
                                try {
                                    i2 = Integer.parseInt((String) ((List) treeMap.get("Content-Length")).get(0));
                                } catch (Exception unused) {
                                    i2 = -1;
                                }
                                if (i2 > 0) {
                                    try {
                                        x47Var.a(i2, new byte[i2]);
                                    } catch (Throwable unused2) {
                                    }
                                }
                                throw new d74(8, "The status code of the opening handshake response is not '101 Switching Protocols'. The status line is: " + xf4Var, xf4Var);
                            }
                            List list = (List) treeMap.get("Upgrade");
                            if (list == null || list.size() == 0) {
                                throw new d74(10, "The opening handshake response does not contain 'Upgrade' header.", xf4Var);
                            }
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                String[] split = ((String) it.next()).split("\\s*,\\s*");
                                int length = split.length;
                                int i7 = 0;
                                while (i7 < length) {
                                    if ("websocket".equalsIgnoreCase(split[i7])) {
                                        List list2 = (List) treeMap.get("Connection");
                                        if (list2 == null || list2.size() == 0) {
                                            throw new d74(12, "The opening handshake response does not contain 'Connection' header.", xf4Var);
                                        }
                                        Iterator it2 = list2.iterator();
                                        while (it2.hasNext()) {
                                            String[] split2 = ((String) it2.next()).split("\\s*,\\s*");
                                            int length2 = split2.length;
                                            int i8 = 0;
                                            while (i8 < length2) {
                                                if ("Upgrade".equalsIgnoreCase(split2[i8])) {
                                                    List list3 = (List) treeMap.get("Sec-WebSocket-Accept");
                                                    if (list3 == null) {
                                                        throw new d74(14, "The opening handshake response does not contain 'Sec-WebSocket-Accept' header.", xf4Var);
                                                    }
                                                    acceptValidation: {
                                                        String receivedAccept = (String) list3.get(0);
                                                        String acceptInput = nv1.k(a, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
                                                        String expectedAccept;
                                                        try {
                                                            expectedAccept = a81.a(MessageDigest.getInstance("SHA-1").digest(nv3.a(acceptInput)));
                                                        } catch (Exception ignored) {
                                                            break acceptValidation;
                                                        }
                                                        if (!expectedAccept.equals(receivedAccept)) {
                                                            throw new d74(15, "The value of 'Sec-WebSocket-Accept' header is different from the expected one.", xf4Var);
                                                        }
                                                    }
                                                    List list4 = (List) treeMap.get("Sec-WebSocket-Extensions");
                                                    if (list4 != null && list4.size() != 0) {
                                                        ArrayList arrayList3 = new ArrayList();
                                                        Iterator it3 = list4.iterator();
                                                        while (it3.hasNext()) {
                                                            String[] split3 = ((String) it3.next()).split("\\s*,\\s*");
                                                            if (split3.length > 0) {
                                                                String str3 = split3[0];
                                                                if (str3 != null) {
                                                                    String[] split4 = str3.trim().split("\\s*;\\s*");
                                                                    if (split4.length != 0) {
                                                                        String str4 = split4[0];
                                                                        if (j29.a(str4)) {
                                                                            if ("permessage-deflate".equals(str4)) {
                                                                                ru4 ru4Var = new ru4(str4);
                                                                                ru4Var.c = 32768;
                                                                                u47Var2 = ru4Var;
                                                                            } else {
                                                                                u47Var2 = new u47(str4);
                                                                            }
                                                                            int i9 = i;
                                                                            while (i9 < split4.length) {
                                                                                String[] split5 = split4[i9].split("\\s*=\\s*", 2);
                                                                                if (split5.length != 0 && split5[0].length() != 0) {
                                                                                    String str5 = split5[0];
                                                                                    if (j29.a(str5)) {
                                                                                        if (split5.length != 2 || (str = split5[i]) == null) {
                                                                                            str = null;
                                                                                        } else {
                                                                                            int length3 = str.length();
                                                                                            if (length3 >= 2 && str.charAt(0) == '\"') {
                                                                                                int i10 = length3 - 1;
                                                                                                if (str.charAt(i10) == '\"') {
                                                                                                    str = str.substring(i, i10);
                                                                                                    if (str.indexOf(92) >= 0) {
                                                                                                        int length4 = str.length();
                                                                                                        StringBuilder sb3 = new StringBuilder();
                                                                                                        boolean z = false;
                                                                                                        for (int i11 = 0; i11 < length4; i11++) {
                                                                                                            char charAt2 = str.charAt(i11);
                                                                                                            if (charAt2 != '\\' || z) {
                                                                                                                sb3.append(charAt2);
                                                                                                                z = false;
                                                                                                            } else {
                                                                                                                z = true;
                                                                                                            }
                                                                                                        }
                                                                                                        str = sb3.toString();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (str == null || j29.a(str)) {
                                                                                            if (!j29.a(str5)) {
                                                                                                bq2.j("'key' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            if (str != null && !j29.a(str)) {
                                                                                                bq2.j("'value' is not a valid token.");
                                                                                                return null;
                                                                                            }
                                                                                            u47Var2.b.put(str5, str);
                                                                                        }
                                                                                    } else {
                                                                                        continue;
                                                                                    }
                                                                                }
                                                                                i9++;
                                                                                i = 1;
                                                                            }
                                                                            u47Var = u47Var2;
                                                                            if (u47Var != null) {
                                                                                throw new d74(16, yz4.j("The value in 'Sec-WebSocket-Extensions' failed to be parsed: ", str3), xf4Var);
                                                                            }
                                                                            String str6 = u47Var.a;
                                                                            ir5 ir5Var2 = ((q47) w72Var.b).c;
                                                                            if (str6 == null) {
                                                                                ir5Var2.getClass();
                                                                            }
                                                                            throw new d74(17, yz4.j("The extension contained in the Sec-WebSocket-Extensions header is not supported: ", str6), xf4Var);
                                                                        }
                                                                    }
                                                                }
                                                                u47Var = null;
                                                                if (u47Var != null) {
                                                                }
                                                            }
                                                        }
                                                        int size3 = arrayList3.size();
                                                        u47 u47Var3 = null;
                                                        while (i3 < size3) {
                                                            Object obj2 = arrayList3.get(i3);
                                                            i3++;
                                                            u47 u47Var4 = (u47) obj2;
                                                            if (u47Var4 instanceof ru4) {
                                                                if (u47Var3 != null) {
                                                                    throw new d74(18, w80.l("'", u47Var3.a, "' extension and '", u47Var4.a, "' extension conflict with each other."), xf4Var);
                                                                }
                                                                u47Var3 = u47Var4;
                                                            }
                                                        }
                                                        ((q47) w72Var.b).m = arrayList3;
                                                    }
                                                    w72Var.c0(xf4Var, treeMap);
                                                    this.h = x47Var;
                                                    this.i = y47Var;
                                                    return treeMap;
                                                }
                                                i8++;
                                                i = 1;
                                            }
                                        }
                                        throw new d74(13, "'Upgrade' was not found in 'Connection' header.", xf4Var);
                                    }
                                    i7++;
                                    i = 1;
                                }
                            }
                            throw new d74(11, "'websocket' was not found in 'Upgrade' header.", xf4Var);
    }

    public final void i() {
        u85 u85Var = new u85(this);
        i87 i87Var = new i87(this);
        synchronized (this.g) {
            this.j = u85Var;
            this.k = i87Var;
        }
        ax1 ax1Var = u85Var.a.d;
        if (ax1Var != null) {
            ax1Var.g(u85Var.b, u85Var);
        }
        ax1 ax1Var2 = i87Var.a.d;
        if (ax1Var2 != null) {
            ax1Var2.g(i87Var.b, i87Var);
        }
        u85Var.start();
        i87Var.start();
    }

    public final void j() {
        u85 u85Var;
        i87 i87Var;
        synchronized (this.g) {
            u85Var = this.j;
            i87Var = this.k;
            this.j = null;
            this.k = null;
        }
        if (u85Var != null) {
            u85Var.h();
        }
        if (i87Var != null) {
            i87Var.f();
        }
    }
}
