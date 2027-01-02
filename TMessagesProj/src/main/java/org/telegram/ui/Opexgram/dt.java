package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public abstract class dt {
    public static ExecutorService a;
    public static final int[] b = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, t90.AUDIO_CONTENT_SAMPLING_RATE, 12000, 11025, 8000, 7350};
    public static final int[] c = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static synchronized Executor a() {
        ExecutorService executorService;
        synchronized (dt.class) {
            executorService = a;
            if (executorService == null) {
                String str = et6.a;
                executorService = Executors.newSingleThreadExecutor(new xy0("ExoPlayer:BackgroundExecutor", (byte) 1));
                a = executorService;
            }
        }
        return executorService;
    }

    public static int b(cb0 cb0Var) {
        try {
        int f = cb0Var.f(4);
        if (f == 15) {
            if (cb0Var.b() >= 24) {
                return cb0Var.f(24);
            }
            throw wr4.a("AAC header insufficient data", null);
        }
        if (f < 13) {
            return b[f];
        }
        throw wr4.a("AAC header wrong Sampling Frequency Index", null);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static n0 c(cb0 cb0Var, boolean z) {
        try {
        int f = cb0Var.f(5);
        if (f == 31) {
            f = cb0Var.f(6) + 32;
        }
        int b2 = b(cb0Var);
        int f2 = cb0Var.f(4);
        String o = rq5.o(f, "mp4a.40.");
        if (f == 5 || f == 29) {
            b2 = b(cb0Var);
            int f3 = cb0Var.f(5);
            if (f3 == 31) {
                f3 = cb0Var.f(6) + 32;
            }
            f = f3;
            if (f == 22) {
                f2 = cb0Var.f(4);
            }
        }
        if (z) {
            if (f != 1 && f != 2 && f != 3 && f != 4 && f != 6 && f != 7 && f != 17) {
                switch (f) {
                    case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw wr4.d("Unsupported audio object type: " + f);
                }
            }
            if (cb0Var.e()) {
                ak7.f("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (cb0Var.e()) {
                cb0Var.n(14);
            }
            boolean e = cb0Var.e();
            if (f2 == 0) {
                f67.c();
                return null;
            }
            if (f == 6 || f == 20) {
                cb0Var.n(3);
            }
            if (e) {
                if (f == 22) {
                    cb0Var.n(16);
                }
                if (f == 17 || f == 19 || f == 20 || f == 23) {
                    cb0Var.n(3);
                }
                cb0Var.n(1);
            }
            switch (f) {
                case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                    int f4 = cb0Var.f(2);
                    if (f4 == 2 || f4 == 3) {
                        throw wr4.d("Unsupported epConfig: " + f4);
                    }
            }
        }
        int i = c[f2];
        if (i == -1) {
            throw wr4.a(null, null);
        }
        n0 n0Var = new n0();
        n0Var.a = b2;
        n0Var.b = i;
        n0Var.c = o;
        return n0Var;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
