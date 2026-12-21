package org.telegram.ui.Opexgram;
import java.util.concurrent.Callable;

public final /* synthetic */ class b79 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du5 b;

    public /* synthetic */ b79(du5 du5Var, byte b) {
        this.a = b;
        this.b = du5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
