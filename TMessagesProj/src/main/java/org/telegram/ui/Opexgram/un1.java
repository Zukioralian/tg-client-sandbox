package org.telegram.ui.Opexgram;
import java.util.concurrent.ThreadPoolExecutor;

public final class un1 extends ol8 {
    public final /* synthetic */ ol8 a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public un1(ol8 ol8Var, ThreadPoolExecutor threadPoolExecutor) {
        this.a = ol8Var;
        this.b = threadPoolExecutor;
    }

    @Override // ol8
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // ol8
    public final void b(ir5 ir5Var) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(ir5Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
