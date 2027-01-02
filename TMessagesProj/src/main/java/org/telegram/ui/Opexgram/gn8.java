package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;

public abstract class gn8 {
    public static void a(String str, boolean z) {
        try {
        if (!z) {
            throw wr4.a(str, null);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public static int b(int i) {
        if (i == 20) {
            return 63750;
        }
        if (i == 30) {
            return 2250000;
        }
        switch (i) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return t90.AUDIO_CONTENT_SAMPLING_RATE;
            case 12:
                return 7000;
            default:
                switch (i) {
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        return 3062500;
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        return 8000;
                    case 16:
                        return 256000;
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        return 336000;
                    case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }
}
