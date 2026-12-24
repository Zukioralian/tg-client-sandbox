package org.telegram.ui.Opexgram;
import java.util.concurrent.Executor;

public final /* synthetic */ class an7 implements Executor {
    public static final /* synthetic */ an7 b = new an7((byte) (0));
    public static final /* synthetic */ an7 c = new an7((byte) (1));
    public static final /* synthetic */ an7 d = new an7((byte) (2));
    public final /* synthetic */ byte a;

    public /* synthetic */ an7(byte b2) {
        this.a = b2;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.a) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
