package org.telegram.ui.Opexgram;
import java.util.ArrayList;

public final class on1 extends ol8 {
    public final /* synthetic */ wv a;

    public on1(wv wvVar) {
        this.a = wvVar;
    }

    @Override // ol8
    public final void a(Throwable th) {
        ((sn1) this.a.a).d(th);
    }

    @Override // ol8
    public final void b(ir5 ir5Var) {
        wv wvVar = this.a;
        wvVar.c = ir5Var;
        wvVar.b = new ni3((ir5) wvVar.c, new b99((byte) 17), ((sn1) wvVar.a).h);
        sn1 sn1Var = (sn1) wvVar.a;
        ArrayList arrayList = new ArrayList();
        sn1Var.a.writeLock().lock();
        try {
            sn1Var.c = (byte) 1;
            arrayList.addAll(sn1Var.b);
            sn1Var.b.clear();
            sn1Var.a.writeLock().unlock();
            sn1Var.d.post(new qn1(arrayList, sn1Var.c, null));
        } catch (Throwable th) {
            sn1Var.a.writeLock().unlock();
            throw th;
        }
    }
}
