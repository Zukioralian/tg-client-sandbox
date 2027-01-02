package org.telegram.ui.Opexgram;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public final class i87 extends a57 {
    public final LinkedList c;
    public final ru4 d;
    public boolean e;
    public w47 f;
    public boolean h;

    public i87(q47 q47Var) {
        super("WritingThread", q47Var, uf6.b);
        this.c = new LinkedList();
        this.d = q47Var.v;
    }

    @Override // a57
    public final void a() {
        try {
            c();
        } catch (Throwable th) {
            t47 t47Var = new t47(39, "An uncaught throwable was detected in the writing thread: " + th.getMessage(), th);
            ax1 ax1Var = this.a.d;
            ax1Var.d(t47Var);
            ax1Var.h(t47Var);
        }
        synchronized (this) {
            this.h = true;
            notifyAll();
        }
        d();
    }

    public final void b() {
        try {
        try {
            this.a.i.flush();
            synchronized (this) {
            }
        } catch (IOException e) {
            t47 t47Var = new t47(27, "Flushing frames to the server failed: " + e.getMessage(), e);
            ax1 ax1Var = this.a.d;
            ax1Var.d(t47Var);
            ax1Var.e(t47Var, null);
            throw t47Var;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public final void c() {
        boolean z;
        q47 q47Var = this.a;
        synchronized (q47Var.g) {
            q47Var.q = true;
            z = q47Var.p;
        }
        q47Var.a();
        if (z) {
            q47Var.f();
        }
        while (true) {
            int i = i();
            if (i != 1) {
                if (i == 3) {
                    try {
                        this.a.i.flush();
                    } catch (IOException unused) {
                    }
                } else if (i != 2) {
                    try { if (false) OpexgramThrow.declare(t47.class);
                        h(false);
                    } catch (t47 unused2) {
                    }
                } else {
                    continue;
                }
            }
            try { if (false) OpexgramThrow.declare(t47.class);
                h(true);
                return;
            } catch (t47 unused3) {
                return;
            }
        }
    }

    public final void d() {
        q47 q47Var = this.a;
        w47 w47Var = this.f;
        synchronized (q47Var.g) {
            q47Var.s = true;
            q47Var.u = w47Var;
            if (q47Var.r) {
                q47Var.d();
            }
        }
    }

    public final void e(w47 w47Var) {
        synchronized (this) {
            if (this.h) {
                return;
            }
            if (!this.e && this.f == null) {
                int i = w47Var.e;
                if (!(8 <= i && i <= 15)) {
                    this.a.getClass();
                }
            }
            int i2 = w47Var.e;
            if (i2 == 9 || i2 == 10) {
                LinkedList linkedList = this.c;
                Iterator it = linkedList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    int i4 = ((w47) it.next()).e;
                    if (!(i4 == 9 || i4 == 10)) {
                        break;
                    } else {
                        i3++;
                    }
                }
                linkedList.add(i3, w47Var);
            } else {
                this.c.addLast(w47Var);
            }
            notifyAll();
        }
    }

    public final void f() {
        synchronized (this) {
            this.e = true;
            notifyAll();
        }
    }

    public final void g(w47 w47Var) {
        try {
        z47 z47Var;
        int i;
        byte[] bArr;
        byte[] bArr2;
        ru4 ru4Var = this.d;
        boolean z = true;
        if (ru4Var != null && (((i = w47Var.e) == 1 || i == 2) && w47Var.a && !w47Var.b && (bArr = w47Var.g) != null && bArr.length != 0)) {
            try {
                bArr2 = ru4Var.b(bArr);
            } catch (t47 unused) {
                bArr2 = bArr;
            }
            if (bArr.length > bArr2.length) {
                w47Var.c(bArr2);
                w47Var.b = true;
            }
        }
        ax1 ax1Var = this.a.d;
        ArrayList arrayList = (ArrayList) ax1Var.p();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            r47 r47Var = (r47) obj;
            try {
                r47Var.onSendingFrame((q47) ax1Var.b, w47Var);
            } catch (Throwable th) {
                ax1Var.c(r47Var, th);
            }
        }
        if (this.f != null) {
            ax1 ax1Var2 = this.a.d;
            ArrayList arrayList2 = (ArrayList) ax1Var2.p();
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                r47 r47Var2 = (r47) obj2;
                try {
                    r47Var2.onFrameUnsent((q47) ax1Var2.b, w47Var);
                } catch (Throwable th2) {
                    ax1Var2.c(r47Var2, th2);
                }
            }
            return;
        }
        int i4 = w47Var.e;
        if (i4 == 8) {
            this.f = w47Var;
        }
        if (i4 == 8) {
            i8 i8Var = this.a.b;
            synchronized (i8Var) {
                z47 z47Var2 = (z47) i8Var.c;
                z47Var = z47.d;
                if (z47Var2 == z47Var || z47Var2 == z47.e) {
                    z = false;
                } else {
                    i8Var.c = z47Var;
                    if (i8Var.b == 1) {
                        i8Var.b = 3;
                    }
                }
            }
            if (z) {
                this.a.d.f(z47Var);
            }
        }
        try {
            this.a.i.a(w47Var);
            ax1 ax1Var3 = this.a.d;
            ArrayList arrayList3 = (ArrayList) ax1Var3.p();
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                r47 r47Var3 = (r47) obj3;
                try {
                    r47Var3.onFrameSent((q47) ax1Var3.b, w47Var);
                } catch (Throwable th3) {
                    ax1Var3.c(r47Var3, th3);
                }
            }
        } catch (IOException e) {
            t47 t47Var = new t47(26, "An I/O error occurred when a frame was tried to be sent: " + e.getMessage(), e);
            ax1 ax1Var4 = this.a.d;
            ax1Var4.d(t47Var);
            ax1Var4.e(t47Var, w47Var);
            throw t47Var;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:

        if (r2 != 10) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:

        b();
        r0 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:

        if (r9 != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:

        r8.a.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:

        r2 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:

        if (1000 >= (r2 - r0)) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:

        b();
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001f, code lost:

        g(r2);
        r2 = r2.e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:

        if (r2 == 9) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        while (true) {
            synchronized (this) {
                w47 w47Var = (w47) this.c.poll();
                notifyAll();
                if (w47Var == null) {
                    break;
                }
            }
        }
        if (!z) {
            this.a.getClass();
        }
        b();
    }

    public final int i() {
        synchronized (this) {
            if (this.e) {
                return 1;
            }
            if (this.f != null) {
                return 1;
            }
            if (this.c.size() == 0) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.e) {
                return 1;
            }
            return this.c.size() == 0 ? 2 : 0;
        }
    }
}
