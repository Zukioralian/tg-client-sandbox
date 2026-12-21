package org.telegram.ui.Opexgram;
import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;

public final class kc5 implements Iterable {
    public final kw2 a;

    public kc5(jc5 jc5Var, Interpolator interpolator, long j) {
        this.a = new kw2(new pr1(this, jc5Var, false, (byte) 26), interpolator, j);
    }

    public final void g(Object obj, boolean z) {
        this.a.l(obj != null ? Collections.singletonList(obj) : null, z);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.a.b.iterator();
    }
}
