package org.telegram.ui.Opexgram;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public final class tm7 {
    public final bk7 a;
    public boolean b;
    public long c;
    public long d;

    public tm7(bk7 bk7Var) {
        if (bk7Var != null) {
            this.a = bk7Var;
        } else {
            f67.j("ticker");
            throw null;
        }
    }

    public final void a() {
        if (this.b) {
            le6.f("This stopwatch is already running.");
        } else {
            this.b = true;
            this.d = this.a.a();
        }
    }

    public final String toString() {
        String str;
        long a = this.b ? (this.a.a() - this.d) + this.c : this.c;
        TimeUnit timeUnit = a / 86400000000000L > 0 ? TimeUnit.DAYS : a / 3600000000000L > 0 ? TimeUnit.HOURS : a / 60000000000L > 0 ? TimeUnit.MINUTES : a / 1000000000 > 0 ? TimeUnit.SECONDS : a / 1000000 > 0 ? TimeUnit.MILLISECONDS : a / 1000 > 0 ? TimeUnit.MICROSECONDS : TimeUnit.NANOSECONDS;
        String format = String.format(Locale.ROOT, "%.4g", Double.valueOf((double) a / TimeUnit.NANOSECONDS.convert(1L, timeUnit)));
        switch (timeUnit) {
            case NANOSECONDS:
                str = "ns";
                break;
            case MICROSECONDS:
                str = "μs";
                break;
            case MILLISECONDS:
                str = "ms";
                break;
            case SECONDS:
                str = "s";
                break;
            case MINUTES:
                str = "min";
                break;
            case HOURS:
                str = "h";
                break;
            case DAYS:
                str = "d";
                break;
            default:
                h12.d();
                return null;
        }
        return x93.j(format, " ", str);
    }
}
