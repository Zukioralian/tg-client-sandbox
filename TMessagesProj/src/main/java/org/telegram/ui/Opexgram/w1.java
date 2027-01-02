package org.telegram.ui.Opexgram;
import android.icu.util.ULocale;
import android.media.MediaCodec;
import android.os.Build;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

public abstract /* synthetic */ class w1 {
    public static /* synthetic */ ULocale a(String str) {
        return new ULocale(str);
    }

    public static /* synthetic */ MediaCodec.CryptoInfo.Pattern b() {
        return new MediaCodec.CryptoInfo.Pattern(0, 0);
    }

    public static void c(cf1 cf1Var) {
        if ((Build.VERSION.SDK_INT <= 23 || (Object) cf1Var != ForkJoinPool.commonPool()) && !cf1Var.a.isTerminated()) {
            cf1Var.shutdown();
            throw null;
        }
    }

    public static /* synthetic */ void d(qv3 qv3Var) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || (Object) qv3Var != ForkJoinPool.commonPool()) && !(isTerminated = qv3Var.isTerminated())) {
            qv3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try { if (false) OpexgramThrow.declare(InterruptedException.class);
                    isTerminated = qv3Var.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        qv3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void e(lw3 lw3Var) {
        boolean isTerminated;
        ExecutorService executorService = lw3Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || (Object) lw3Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            lw3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        lw3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void f(ow3 ow3Var) {
        boolean isTerminated;
        ExecutorService executorService = ow3Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || (Object) ow3Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            ow3Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        ow3Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static /* synthetic */ void g(ExecutorService executorService) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || executorService != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            executorService.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void h(jm9 jm9Var) {
        boolean isTerminated;
        ExecutorService executorService = jm9Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || (Object) jm9Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            jm9Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        jm9Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void i(zm9 zm9Var) {
        boolean isTerminated;
        ExecutorService executorService = zm9Var.a;
        if ((Build.VERSION.SDK_INT <= 23 || (Object) zm9Var != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            zm9Var.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        zm9Var.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static /* synthetic */ void j(ExecutorService executorService) {
        boolean isTerminated;
        if ((Build.VERSION.SDK_INT <= 23 || executorService != ForkJoinPool.commonPool()) && !(isTerminated = executorService.isTerminated())) {
            executorService.shutdown();
            boolean z = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
