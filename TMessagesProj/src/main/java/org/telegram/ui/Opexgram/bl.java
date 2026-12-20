package org.telegram.ui.Opexgram;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public final class bl extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(af3 af3Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 3;
        this.b = af3Var;
    }

    private final void a(Message message) {
        ke2 ke2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            sb1 sb1Var = (sb1) this.b;
            ni3 ni3Var = sb1Var.c;
            if (obj == sb1Var.z) {
                if (sb1Var.p == 2 || sb1Var.j()) {
                    sb1Var.z = null;
                    if (obj2 instanceof Exception) {
                        ni3Var.z((Exception) obj2, false);
                        return;
                    }
                    try {
                        sb1Var.b.k(((id3) obj2).a);
                        ni3Var.c = null;
                        HashSet hashSet = (HashSet) ni3Var.b;
                        sj2 q = sj2.q(hashSet);
                        hashSet.clear();
                        qj2 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            sb1 sb1Var2 = (sb1) listIterator.next();
                            if (sb1Var2.m()) {
                                sb1Var2.i(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        ni3Var.z(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            sb1 sb1Var3 = (sb1) this.b;
            if (obj == sb1Var3.x && sb1Var3.j()) {
                sb1Var3.x = null;
                synchronized (sb1Var3.o) {
                    j53 j53Var = sb1Var3.y;
                    j53Var.getClass();
                    ke2Var = new ke2((byte) 19);
                    ((pj2) j53Var.b).f();
                    sb1Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    sb1Var3.l((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] j = sb1Var3.b.j(sb1Var3.v, ((id3) obj2).a);
                    if (sb1Var3.w != null && j != null && j.length != 0) {
                        sb1Var3.w = j;
                    }
                    sb1Var3.p = (byte) 4;
                    sb1Var3.h(new rs0(ke2Var, (byte) 16));
                } catch (Exception | NoSuchMethodError e2) {
                    sb1Var3.l(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        di3 di3Var;
        yh3 yh3Var;
        bl blVar;
        if (message.what == 1) {
            synchronized (((yh3) this.b).a) {
                di3Var = (di3) ((yh3) this.b).d.get();
                yh3Var = (yh3) this.b;
                blVar = yh3Var.e;
            }
            if (di3Var == null || yh3Var != di3Var.b() || blVar == null) {
                return;
            }
            di3Var.d((qj3) message.obj);
            ((yh3) this.b).a(di3Var, blVar);
            di3Var.d(null);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        cl clVar = null;
        clVar = null;
        clVar = null;
        clVar = null;
        clVar = null;
        clVar = null;
        switch (this.a) {
            case 0:
                dl dlVar = (dl) this.b;
                int i = message.what;
                if (i == 1) {
                    cl clVar2 = (cl) message.obj;
                    try {
                        dlVar.a.queueInputBuffer(clVar2.a, 0, clVar2.b, clVar2.d, clVar2.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = dlVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                    clVar = clVar2;
                } else if (i == 2) {
                    cl clVar3 = (cl) message.obj;
                    int i2 = clVar3.a;
                    MediaCodec.CryptoInfo cryptoInfo = clVar3.c;
                    long j = clVar3.d;
                    int i3 = clVar3.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            dlVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (dl.l) {
                                dlVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e2) {
                        AtomicReference atomicReference2 = dlVar.d;
                        while (!atomicReference2.compareAndSet(null, e2) && atomicReference2.get() == null) {
                        }
                    }
                    clVar = clVar3;
                } else if (i == 3) {
                    dlVar.e.e();
                } else if (i != 4) {
                    AtomicReference atomicReference3 = dlVar.d;
                    IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                    while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
                    }
                } else {
                    try {
                        dlVar.a.setParameters((Bundle) message.obj);
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = dlVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                if (clVar != null) {
                    dl.e(clVar);
                    return;
                }
                return;
            case 1:
                a(message);
                return;
            case 2:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((vb1) this.b).s;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        sb1 sb1Var = (sb1) obj;
                        sb1Var.o();
                        if (Arrays.equals(sb1Var.v, bArr)) {
                            if (message.what == 2 && sb1Var.p == 4) {
                                String str = et6.a;
                                sb1Var.i(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 3:
                int i5 = message.what;
                int i6 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((af3) this.b).j;
                za5 za5Var = (za5) sparseArray.get(i6);
                if (za5Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i6);
                if (i5 == 3) {
                    za5Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i5 == 4) {
                        za5.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 4:
                if3 if3Var = (if3) this.b;
                bl blVar = if3Var.H;
                int i7 = message.what;
                if (i7 == 1) {
                    if3Var.e((List) message.obj);
                    return;
                }
                if (i7 == 2) {
                    if (if3Var.l.isEmpty()) {
                        if3Var.h(2);
                        blVar.removeMessages(2);
                        blVar.removeMessages(3);
                        blVar.sendMessageDelayed(blVar.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i7 == 3 && if3Var.l.isEmpty()) {
                    if3Var.h(3);
                    blVar.removeMessages(2);
                    blVar.removeMessages(3);
                    blVar.removeMessages(1);
                    if3Var.e.h(if3Var.f);
                    return;
                }
                return;
            case 5:
                if (message.what == 1) {
                    fg3 fg3Var = (fg3) this.b;
                    List list = (List) message.obj;
                    fg3Var.w = SystemClock.uptimeMillis();
                    fg3Var.n.clear();
                    fg3Var.n.addAll(list);
                    fg3Var.p.a();
                    return;
                }
                return;
            case 6:
                qg3 qg3Var = (qg3) this.b;
                int i8 = message.what;
                if (i8 == 1) {
                    qg3Var.l();
                    return;
                } else {
                    if (i8 != 2 || qg3Var.H == null) {
                        return;
                    }
                    qg3Var.H = null;
                    qg3Var.m();
                    return;
                }
            case 7:
                vg3 vg3Var = (vg3) this.b;
                int i9 = message.what;
                if (i9 != 1) {
                    if (i9 == 2) {
                        vg3Var.b = false;
                        vg3Var.f((zf3) vg3Var.h);
                        return;
                    }
                    return;
                }
                vg3Var.c = false;
                vg5 vg5Var = (vg5) vg3Var.f;
                if (vg5Var != null) {
                    q02 q02Var = (q02) vg3Var.l;
                    a82 a82Var = (a82) vg5Var.b;
                    bh3 d = a82Var.d(vg3Var);
                    if (d != null) {
                        a82Var.m(d, q02Var);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                b(message);
                return;
            default:
                rh3 rh3Var = (rh3) message.obj;
                di diVar = (di) this.b;
                if (diVar.K(rh3Var)) {
                    qh3 qh3Var = rh3Var.e;
                    qh3Var.getClass();
                    qh3Var.e();
                    diVar.S(rh3Var);
                    return;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bl(Object obj, Looper looper, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ bl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl(Looper looper, di diVar) {
        super(looper);
        this.a = (byte) 9;
        this.b = diVar;
    }
}
