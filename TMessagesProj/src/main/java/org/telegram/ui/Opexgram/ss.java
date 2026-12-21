package org.telegram.ui.Opexgram;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public final class ss {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(ss.class, "notCompletedCount$volatile");
    public final te1[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public ss(te1[] te1VarArr) {
        this.a = te1VarArr;
        this.notCompletedCount$volatile = te1VarArr.length;
    }
}
