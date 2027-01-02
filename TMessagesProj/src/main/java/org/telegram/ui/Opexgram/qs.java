package org.telegram.ui.Opexgram;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public final class qs extends mo2 {
    public static final /* synthetic */ long l;
    static {
        try {
            l = ak.a.objectFieldOffset(qs.class.getDeclaredField("_disposer$volatile"));
        } catch (Throwable _opexEx) {
            throw OpexgramThrow.sneaky(_opexEx);
        }
    }
    private volatile /* synthetic */ Object _disposer$volatile;
    public final c90 e;
    public ek1 f;
    public final /* synthetic */ ss h;

    public qs(ss ssVar, c90 c90Var) {
        this.h = ssVar;
        this.e = c90Var;
    }

    @Override // mo2
    public final void l(Throwable th) {
        c90 c90Var = this.e;
        if (th != null) {
            j01 E = c90Var.E(new ux0(th, false), null);
            if (E != null) {
                c90Var.e(E);
                rs rsVar = (rs) ak.a.getObjectVolatile(this, l);
                if (rsVar != null) {
                    rsVar.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = ss.b;
        ss ssVar = this.h;
        if (atomicIntegerFieldUpdater.decrementAndGet(ssVar) == 0) {
            te1[] te1VarArr = ssVar.a;
            ArrayList arrayList = new ArrayList(te1VarArr.length);
            for (te1 te1Var : te1VarArr) {
                arrayList.add(te1Var.getCompleted());
            }
            c90Var.resumeWith(arrayList);
        }
    }
}
