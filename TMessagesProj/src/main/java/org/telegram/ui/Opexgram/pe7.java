package org.telegram.ui.Opexgram;
import android.os.IInterface;
import android.os.Parcel;
import androidx.car.app.navigation.model.Maneuver;

public abstract class pe7 extends o87 implements IInterface {
    public pe7() {
        super("com.google.android.gms.wearable.internal.IWearableCallbacks", (byte) 12);
    }

    @Override // o87
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        switch (i) {
            case 2:
                throw s47.h(parcel);
            case 3:
                throw s47.h(parcel);
            case 4:
                throw s47.h(parcel);
            case 5:
                throw s47.h(parcel);
            case 6:
                throw s47.h(parcel);
            case 7:
                xm8 xm8Var = (xm8) oq7.a(parcel, xm8.CREATOR);
                oq7.b(parcel);
                r(xm8Var);
                break;
            case 8:
                throw s47.h(parcel);
            case 9:
                throw s47.h(parcel);
            case 10:
                throw s47.h(parcel);
            case 11:
                oq7.b(parcel);
                s();
                break;
            case 12:
                throw s47.h(parcel);
            case 13:
                throw s47.h(parcel);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                throw s47.h(parcel);
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                throw s47.h(parcel);
            case 16:
                throw s47.h(parcel);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                throw s47.h(parcel);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                throw s47.h(parcel);
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                throw s47.h(parcel);
            case 20:
                throw s47.h(parcel);
            case 21:
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
            case 31:
            case 32:
            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CW_WITH_ANGLE /* 33 */:
            default:
                return false;
            case 22:
                throw s47.h(parcel);
            case 23:
                throw s47.h(parcel);
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                throw s47.h(parcel);
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                throw s47.h(parcel);
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                throw s47.h(parcel);
            case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                throw s47.h(parcel);
            case 30:
                throw s47.h(parcel);
            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW /* 34 */:
                throw s47.h(parcel);
            case Maneuver.TYPE_ROUNDABOUT_ENTER_AND_EXIT_CCW_WITH_ANGLE /* 35 */:
                throw s47.h(parcel);
            case Maneuver.TYPE_STRAIGHT /* 36 */:
                throw s47.h(parcel);
            case Maneuver.TYPE_FERRY_BOAT /* 37 */:
                throw s47.h(parcel);
            case Maneuver.TYPE_FERRY_TRAIN /* 38 */:
                throw s47.h(parcel);
            case Maneuver.TYPE_DESTINATION /* 39 */:
                throw s47.h(parcel);
            case Maneuver.TYPE_DESTINATION_STRAIGHT /* 40 */:
                throw s47.h(parcel);
        }
        parcel2.writeNoException();
        return true;
    }

    public void r(xm8 xm8Var) {
        throw new UnsupportedOperationException();
    }

    public void s() {
        throw new UnsupportedOperationException();
    }
}
