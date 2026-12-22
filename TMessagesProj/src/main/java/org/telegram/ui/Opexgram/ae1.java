package org.telegram.ui.Opexgram;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class ae1 implements ThreadFactory {
    public final /* synthetic */ byte a;
    public final Object b;

    public ae1() {
        this.a = (byte) 0;
        this.b = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Thread thread = new Thread(runnable);
                thread.setName("arch_disk_io_" + ((AtomicInteger) obj).getAndIncrement());
                return thread;
            default:
                return ((ThreadFactory) obj).newThread(new yi5(runnable, (byte) 4));
        }
    }

    public /* synthetic */ ae1(ThreadFactory threadFactory) {
        this.a = (byte) 1;
        this.b = threadFactory;
    }
}
