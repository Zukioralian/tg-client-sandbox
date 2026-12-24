package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;

public final class q08 {
    public static final q08 b = new q08((byte) (0));
    public static final q08 c = new q08((byte) (1));
    public static final q08 d = new q08((byte) (2));
    public static final q08 e = new q08((byte) (3));
    public static final q08 f = new q08((byte) (4));
    public static final q08 g = new q08((byte) (5));
    public static final q08 h = new q08((byte) (6));
    public static final q08 i = new q08((byte) (7));
    public final /* synthetic */ byte a;

    public /* synthetic */ q08(byte b2) {
        this.a = b2;
    }

    public final boolean a(int i2) {
        switch (this.a) {
            case 0:
                switch (i2) {
                }
            case 1:
                switch (i2) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        break;
                    default:
                        switch (i2) {
                        }
                }
                break;
            case 2:
                if (s47.b(i2) != 0) {
                    break;
                }
                break;
            case 3:
                if ((i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? null : xt8.ALTERNATIVE_BILLING_ACTION : xt8.LOCAL_PURCHASES_UPDATED_ACTION : xt8.PURCHASES_UPDATED_ACTION : xt8.BROADCAST_ACTION_UNSPECIFIED) != null) {
                    break;
                }
                break;
            case 4:
                if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3) {
                    break;
                }
            case 5:
                switch (i2) {
                }
            case 6:
                switch (i2) {
                }
            default:
                if (i2 == 0 || i2 == 1) {
                    break;
                }
        }
        return true;
    }
}
