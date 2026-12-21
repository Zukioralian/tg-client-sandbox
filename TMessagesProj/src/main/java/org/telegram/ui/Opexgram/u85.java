package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;

public final class u85 extends a57 {
    public boolean c;
    public w47 d;
    public final ArrayList e;
    public final ru4 f;
    public final Object h;
    public Timer l;
    public t85 n;
    public short p;
    public boolean r;

    public u85(q47 q47Var) {
        super("ReadingThread", q47Var, uf6.a);
        this.e = new ArrayList();
        this.h = new Object();
        this.f = q47Var.v;
    }

    @Override // a57
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            t47 t47Var = new t47(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            ax1 ax1Var = this.a.d;
            ax1Var.d(t47Var);
            ax1Var.h(t47Var);
        }
        q47 q47Var = this.a;
        w47 w47Var = this.d;
        synchronized (q47Var.g) {
            q47Var.r = true;
            q47Var.t = w47Var;
            if (q47Var.s) {
                q47Var.d();
            }
        }
    }

    public final void b(byte[] bArr) {
        ax1 ax1Var = this.a.d;
        ArrayList arrayList = (ArrayList) ax1Var.p();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r47 r47Var = (r47) obj;
            try {
                r47Var.onBinaryMessage((q47) ax1Var.b, bArr);
            } catch (Throwable th) {
                ax1Var.c(r47Var, th);
            }
        }
    }

    public final void c(byte[] bArr) {
        q47 q47Var = this.a;
        q47Var.getClass();
        ax1 ax1Var = q47Var.d;
        int i = 0;
        try {
            SecureRandom secureRandom = nv3.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) ax1Var.p();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                r47 r47Var = (r47) obj;
                try {
                    r47Var.onTextMessage((q47) ax1Var.b, str);
                } catch (Throwable th) {
                    ax1Var.c(r47Var, th);
                }
            }
        } catch (Throwable th2) {
            t47 t47Var = new t47(37, "Failed to convert payload data into a string: " + th2.getMessage(), th2);
            q47Var.d.d(t47Var);
            ArrayList arrayList2 = (ArrayList) ax1Var.p();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                r47 r47Var2 = (r47) obj2;
                try {
                    r47Var2.onTextMessageError((q47) ax1Var.b, t47Var, bArr);
                } catch (Throwable th3) {
                    ax1Var.c(r47Var2, th3);
                }
            }
        }
    }

    public final void d() {
        synchronized (this.h) {
            Timer timer = this.l;
            if (timer != null) {
                timer.cancel();
                this.l = null;
            }
            t85 t85Var = this.n;
            if (t85Var != null) {
                t85Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.f.c(bArr);
        } catch (t47 e) {
            q47 q47Var = this.a;
            q47Var.d.d(e);
            ax1 ax1Var = q47Var.d;
            ArrayList arrayList = (ArrayList) ax1Var.p();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                r47 r47Var = (r47) obj;
                try {
                    r47Var.onMessageDecompressionError((q47) ax1Var.b, e, bArr);
                } catch (Throwable th) {
                    ax1Var.c(r47Var, th);
                }
            }
            q47Var.g(w47.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(w47 w47Var) {
        byte[] bArr;
        z47 z47Var;
        ax1 ax1Var = this.a.d;
        ArrayList arrayList = (ArrayList) ax1Var.p();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            r47 r47Var = (r47) obj;
            try {
                r47Var.onFrame((q47) ax1Var.b, w47Var);
            } catch (Throwable th) {
                ax1Var.c(r47Var, th);
            }
        }
        int i3 = w47Var.e;
        boolean z = true;
        if (i3 == 0) {
            ArrayList arrayList2 = this.e;
            q47 q47Var = this.a;
            ax1 ax1Var2 = q47Var.d;
            ArrayList arrayList3 = (ArrayList) ax1Var2.p();
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                r47 r47Var2 = (r47) obj2;
                try {
                    r47Var2.onContinuationFrame((q47) ax1Var2.b, w47Var);
                } catch (Throwable th2) {
                    ax1Var2.c(r47Var2, th2);
                }
            }
            arrayList2.add(w47Var);
            if (w47Var.a) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    int size3 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj3 = arrayList2.get(i5);
                        i5++;
                        byte[] bArr2 = ((w47) obj3).g;
                        if (bArr2 != null && bArr2.length != 0) {
                            byteArrayOutputStream.write(bArr2);
                        }
                    }
                    bArr = byteArrayOutputStream.toByteArray();
                } catch (IOException | OutOfMemoryError e) {
                    t47 t47Var = new t47(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                    this.a.d.d(t47Var);
                    ax1 ax1Var3 = q47Var.d;
                    ArrayList arrayList4 = (ArrayList) ax1Var3.p();
                    int size4 = arrayList4.size();
                    int i6 = 0;
                    while (i6 < size4) {
                        Object obj4 = arrayList4.get(i6);
                        i6++;
                        r47 r47Var3 = (r47) obj4;
                        try {
                            r47Var3.onMessageError((q47) ax1Var3.b, t47Var, arrayList2);
                        } catch (Throwable th3) {
                            ax1Var3.c(r47Var3, th3);
                        }
                    }
                    q47Var.g(w47.a(1009, t47Var.getMessage()));
                    bArr = null;
                }
                byte[] e2 = bArr != null ? (this.f == null || !((w47) arrayList2.get(0)).b) ? bArr : e(bArr) : null;
                if (e2 == null) {
                    return false;
                }
                if (((w47) arrayList2.get(0)).e == 1) {
                    c(e2);
                } else {
                    b(e2);
                }
                arrayList2.clear();
            }
            return true;
        }
        if (i3 == 1) {
            ax1 ax1Var4 = this.a.d;
            ArrayList arrayList5 = (ArrayList) ax1Var4.p();
            int size5 = arrayList5.size();
            while (i < size5) {
                Object obj5 = arrayList5.get(i);
                i++;
                r47 r47Var4 = (r47) obj5;
                try {
                    r47Var4.onTextFrame((q47) ax1Var4.b, w47Var);
                } catch (Throwable th4) {
                    ax1Var4.c(r47Var4, th4);
                }
            }
            if (w47Var.a) {
                byte[] bArr3 = w47Var.g;
                if (this.f != null && w47Var.b) {
                    bArr3 = e(bArr3);
                }
                c(bArr3);
            } else {
                this.e.add(w47Var);
            }
        } else if (i3 != 2) {
            switch (i3) {
                case 8:
                    i8 i8Var = this.a.b;
                    this.d = w47Var;
                    synchronized (i8Var) {
                        z47 z47Var2 = (z47) i8Var.c;
                        z47Var = z47.d;
                        if (z47Var2 == z47Var || z47Var2 == z47.e) {
                            z = false;
                        } else {
                            i8Var.c = z47Var;
                            if (i8Var.b == 1) {
                                i8Var.b = 2;
                            }
                            this.a.g(w47Var);
                        }
                    }
                    if (z) {
                        this.a.d.f(z47Var);
                    }
                    ax1 ax1Var5 = this.a.d;
                    ArrayList arrayList6 = (ArrayList) ax1Var5.p();
                    int size6 = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size6) {
                        Object obj6 = arrayList6.get(i7);
                        i7++;
                        r47 r47Var5 = (r47) obj6;
                        try {
                            r47Var5.onCloseFrame((q47) ax1Var5.b, w47Var);
                        } catch (Throwable th5) {
                            ax1Var5.c(r47Var5, th5);
                        }
                    }
                    return false;
                case 9:
                    q47 q47Var2 = this.a;
                    ax1 ax1Var6 = q47Var2.d;
                    ArrayList arrayList7 = (ArrayList) ax1Var6.p();
                    int size7 = arrayList7.size();
                    while (i < size7) {
                        Object obj7 = arrayList7.get(i);
                        i++;
                        r47 r47Var6 = (r47) obj7;
                        try {
                            r47Var6.onPingFrame((q47) ax1Var6.b, w47Var);
                        } catch (Throwable th6) {
                            ax1Var6.c(r47Var6, th6);
                        }
                    }
                    byte[] bArr4 = w47Var.g;
                    w47 w47Var2 = new w47();
                    w47Var2.a = true;
                    w47Var2.e = 10;
                    w47Var2.c(bArr4);
                    q47Var2.g(w47Var2);
                    return true;
                case 10:
                    ax1 ax1Var7 = this.a.d;
                    ArrayList arrayList8 = (ArrayList) ax1Var7.p();
                    int size8 = arrayList8.size();
                    while (i < size8) {
                        Object obj8 = arrayList8.get(i);
                        i++;
                        r47 r47Var7 = (r47) obj8;
                        try {
                            r47Var7.onPongFrame((q47) ax1Var7.b, w47Var);
                        } catch (Throwable th7) {
                            ax1Var7.c(r47Var7, th7);
                        }
                    }
                default:
                    return true;
            }
        } else {
            ax1 ax1Var8 = this.a.d;
            ArrayList arrayList9 = (ArrayList) ax1Var8.p();
            int size9 = arrayList9.size();
            while (i < size9) {
                Object obj9 = arrayList9.get(i);
                i++;
                r47 r47Var8 = (r47) obj9;
                try {
                    r47Var8.onBinaryFrame((q47) ax1Var8.b, w47Var);
                } catch (Throwable th8) {
                    ax1Var8.c(r47Var8, th8);
                }
            }
            if (w47Var.a) {
                byte[] bArr5 = w47Var.g;
                if (this.f != null && w47Var.b) {
                    bArr5 = e(bArr5);
                }
                b(bArr5);
            } else {
                this.e.add(w47Var);
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        w47 b;
        w47 w47Var;
        t47 t47Var;
        int E;
        this.a.e();
        while (true) {
            synchronized (this) {
                if (!this.c) {
                    q47 q47Var = this.a;
                    w47 w47Var2 = null;
                    try {
                        w47Var = q47Var.h.b();
                    } catch (InterruptedIOException e) {
                        e = e;
                        w47Var = null;
                    } catch (IOException e2) {
                        e = e2;
                        w47Var = null;
                    } catch (t47 e3) {
                        e = e3;
                        w47Var = null;
                    }
                    try {
                        j(w47Var);
                        w47Var2 = w47Var;
                    } catch (InterruptedIOException e4) {
                        e = e4;
                        if (!this.c) {
                            t47Var = new t47(24, "Interruption occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = t47Var;
                            if (e instanceof m14) {
                                this.r = true;
                                q47Var.getClass();
                            } else {
                                this.a.d.d(e);
                                ax1 ax1Var = q47Var.d;
                                ArrayList arrayList = (ArrayList) ax1Var.p();
                                int size = arrayList.size();
                                int i = 0;
                                while (i < size) {
                                    Object obj = arrayList.get(i);
                                    i++;
                                    r47 r47Var = (r47) obj;
                                    try {
                                        r47Var.onFrameError((q47) ax1Var.b, e, w47Var);
                                    } catch (Throwable th) {
                                        ax1Var.c(r47Var, th);
                                    }
                                }
                            }
                            E = yz4.E(e.a);
                            int i2 = 1002;
                            if (E != 47) {
                                switch (E) {
                                    case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                                    case 20:
                                        break;
                                    case 21:
                                    case 22:
                                        i2 = 1009;
                                        break;
                                    default:
                                        switch (E) {
                                        }
                                    case 23:
                                    case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                                        i2 = 1008;
                                        break;
                                }
                            }
                            q47Var.g(w47.a(i2, e.getMessage()));
                        }
                        if (w47Var2 == null) {
                        }
                        if (!this.r) {
                            i();
                            while (true) {
                                try {
                                    b = this.a.h.b();
                                    if (b.e != 8) {
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        }
                        d();
                    } catch (IOException e5) {
                        e = e5;
                        if (!this.c || !isInterrupted()) {
                            t47Var = new t47(25, "An I/O error occurred while a frame was being read from the web socket: " + e.getMessage(), e);
                            e = t47Var;
                            if (e instanceof m14) {
                            }
                            E = yz4.E(e.a);
                            int i22 = 1002;
                            if (E != 47) {
                            }
                            q47Var.g(w47.a(i22, e.getMessage()));
                        }
                        if (w47Var2 == null) {
                        }
                        if (!this.r) {
                        }
                        d();
                    } catch (t47 e6) {
                        e = e6;
                        if (e instanceof m14) {
                        }
                        E = yz4.E(e.a);
                        int i222 = 1002;
                        if (E != 47) {
                        }
                        q47Var.g(w47.a(i222, e.getMessage()));
                        if (w47Var2 == null) {
                        }
                        if (!this.r) {
                        }
                        d();
                    }
                    if (w47Var2 == null && f(w47Var2)) {
                    }
                }
            }
        }
        if (!this.r && this.d == null) {
            i();
            while (true) {
                b = this.a.h.b();
                if (b.e != 8) {
                    this.d = b;
                } else if (isInterrupted()) {
                }
            }
        }
        d();
    }

    public final void h() {
        synchronized (this) {
            if (this.c) {
                return;
            }
            this.c = true;
            interrupt();
            this.p = (short) 10000;
            i();
        }
    }

    public final void i() {
        synchronized (this.h) {
            Timer timer = this.l;
            if (timer != null) {
                timer.cancel();
                this.l = null;
            }
            t85 t85Var = this.n;
            if (t85Var != null) {
                t85Var.cancel();
                this.n = null;
            }
            this.n = new t85(this, (byte) 0);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.l = timer2;
            timer2.schedule(this.n, this.p);
        }
    }

    public final void j(w47 w47Var) {
        byte[] bArr;
        int i;
        this.a.getClass();
        if ((this.f == null || !((i = w47Var.e) == 1 || i == 2)) && w47Var.b) {
            throw new t47(29, "The RSV1 bit of a frame is set unexpectedly.");
        }
        if (w47Var.c) {
            throw new t47(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        if (w47Var.d) {
            throw new t47(29, "The RSV3 bit of a frame is set unexpectedly.");
        }
        int i2 = w47Var.e;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            switch (i2) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new t47(31, "A frame has an unknown opcode: 0x" + Integer.toHexString(w47Var.e));
            }
        }
        if (w47Var.f) {
            throw new t47(30, "A frame from the server is masked.");
        }
        if (8 > i2 || i2 > 15) {
            boolean z = this.e.size() != 0;
            i2 = w47Var.e;
            if (i2 == 0) {
                if (!z) {
                    throw new t47(33, "A continuation frame was detected although a continuation had not started.");
                }
            } else if (z) {
                throw new t47(34, "A non-control frame was detected although the existing continuation had not been closed.");
            }
        } else if (!w47Var.a) {
            throw new t47(32, "A control frame is fragmented.");
        }
        if (8 > i2 || i2 > 15 || (bArr = w47Var.g) == null || 125 >= bArr.length) {
            return;
        }
        throw new t47(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + bArr.length);
    }
}
