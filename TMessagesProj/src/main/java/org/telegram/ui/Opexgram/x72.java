package org.telegram.ui.Opexgram;
import android.os.Handler;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

public final class x72 extends Handler {
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ a82 c;

    public x72(a82 a82Var) {
        this.c = a82Var;
    }

    public static void a(yg3 yg3Var, int i, Object obj, int i2) {
        eh3 eh3Var = yg3Var.a;
        xg3 xg3Var = yg3Var.b;
        int i3 = 65280 & i;
        if (i3 != 256) {
            if (i3 != 512) {
                if (i3 == 768 && i == 769) {
                    xg3Var.l((hh3) obj);
                }
                return;
            }
            switch (i) {
                case 513:
                    xg3Var.a();
                    break;
                case 514:
                    xg3Var.c();
                    break;
                case 515:
                    xg3Var.b();
                    break;
            }
        }
        ch3 ch3Var = (i == 264 || i == 262) ? (ch3) ((hr4) obj).b : (ch3) obj;
        ch3 ch3Var2 = (i == 264 || i == 262) ? (ch3) ((hr4) obj).a : null;
        if (ch3Var != null) {
            boolean z = true;
            if ((yg3Var.d & 2) == 0 && !ch3Var.h(yg3Var.c)) {
                hh3 hh3Var = eh3.c().u;
                z = ((hh3Var == null ? false : hh3Var.d) && ch3Var.d() && i == 262 && i2 == 3 && ch3Var2 != null) ? true ^ ch3Var2.d() : false;
            }
            if (z) {
                switch (i) {
                    case 257:
                        xg3Var.d(ch3Var);
                        break;
                    case 258:
                        xg3Var.f(ch3Var);
                        break;
                    case 259:
                        xg3Var.e(ch3Var);
                        break;
                    case 260:
                        xg3Var.k(ch3Var);
                        break;
                    case 261:
                        xg3Var.getClass();
                        break;
                    case 262:
                        xg3Var.h(eh3Var, ch3Var, i2);
                        break;
                    case 263:
                        xg3Var.j(eh3Var, ch3Var, i2);
                        break;
                    case 264:
                        xg3Var.h(eh3Var, ch3Var, i2);
                        break;
                }
            }
        }
    }

    public final void b(int i, Object obj) {
        obtainMessage(i, obj).sendToTarget();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int q;
        ArrayList arrayList = this.a;
        a82 a82Var = this.c;
        ArrayList arrayList2 = a82Var.i;
        gx4 gx4Var = a82Var.s;
        int i = message.what;
        Object obj = message.obj;
        int i2 = message.arg1;
        if (i == 259 && a82Var.e().c.equals(((ch3) obj).c)) {
            a82Var.o(true);
        }
        int i3 = 0;
        ArrayList arrayList3 = this.b;
        if (i == 262) {
            ch3 ch3Var = (ch3) ((hr4) obj).b;
            gx4Var.x(ch3Var);
            if (a82Var.v != null && ch3Var.d()) {
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList3.get(i4);
                    i4++;
                    gx4Var.w((ch3) obj2);
                }
                arrayList3.clear();
            }
        } else if (i != 264) {
            switch (i) {
                case 257:
                    gx4Var.v((ch3) obj);
                    break;
                case 258:
                    gx4Var.w((ch3) obj);
                    break;
                case 259:
                    ch3 ch3Var2 = (ch3) obj;
                    gx4Var.getClass();
                    if (ch3Var2.c() != gx4Var && (q = gx4Var.q(ch3Var2)) >= 0) {
                        gx4Var.C((fx4) gx4Var.z.get(q));
                        break;
                    }
                    break;
            }
        } else {
            ch3 ch3Var3 = (ch3) ((hr4) obj).b;
            arrayList3.add(ch3Var3);
            gx4Var.v(ch3Var3);
            gx4Var.x(ch3Var3);
        }
        try {
            int size2 = arrayList2.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    int size3 = arrayList.size();
                    while (i3 < size3) {
                        Object obj3 = arrayList.get(i3);
                        i3++;
                        a((yg3) obj3, i, obj, i2);
                    }
                    return;
                }
                eh3 eh3Var = (eh3) ((WeakReference) arrayList2.get(size2)).get();
                if (eh3Var == null) {
                    arrayList2.remove(size2);
                } else {
                    arrayList.addAll(eh3Var.b);
                }
            }
        } finally {
            arrayList.clear();
        }
    }
}
