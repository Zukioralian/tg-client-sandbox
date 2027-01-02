package org.telegram.ui.Opexgram;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/loth/projects/opexgram-foss/work/scratch/dex/classes.dex */
public final class h01 implements xq5 {
    public final AtomicReference a;

    public h01(dr5 dr5Var) {
        this.a = new AtomicReference(dr5Var);
    }

    @Override // org.telegram.ui.Opexgram.xq5
    public final Iterator iterator() {
        xq5 xq5Var = (xq5) this.a.getAndSet(null);
        if (xq5Var != null) {
            return xq5Var.iterator();
        }
        le6.f("This sequence can be consumed only once.");
        return null;
    }
}
