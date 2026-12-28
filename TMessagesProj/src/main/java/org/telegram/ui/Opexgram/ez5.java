package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.ui.Stars.StarGiftSheet;

/* loaded from: classes4.dex */
public final /* synthetic */ class ez5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ StarGiftSheet b;

    public /* synthetic */ ez5(StarGiftSheet starGiftSheet, byte b) {
        this.a = b;
        this.b = starGiftSheet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        StarGiftSheet starGiftSheet = this.b;
        switch (b) {
            case 0:
                StarGiftSheet.E4(starGiftSheet);
                break;
            case 1:
                StarGiftSheet.b1(starGiftSheet);
                break;
            case 2:
                StarGiftSheet.M3(starGiftSheet);
                break;
            case 3:
                StarGiftSheet.v1(starGiftSheet);
                break;
            case 4:
                StarGiftSheet.g2(starGiftSheet);
                break;
            case 5:
                StarGiftSheet.B4(starGiftSheet);
                break;
            case 6:
                StarGiftSheet.K2(starGiftSheet);
                break;
            case 7:
                StarGiftSheet.q1(starGiftSheet);
                break;
            case 8:
                StarGiftSheet.u2(starGiftSheet);
                break;
            case 9:
                StarGiftSheet.T4(starGiftSheet);
                break;
            case 10:
                StarGiftSheet.T2(starGiftSheet);
                break;
            case 11:
                StarGiftSheet.r4(starGiftSheet);
                break;
            case 12:
                StarGiftSheet.w2(starGiftSheet);
                break;
            case 13:
                StarGiftSheet.l3(starGiftSheet);
                break;
            case 14:
                StarGiftSheet.J3(starGiftSheet);
                break;
            case 15:
                StarGiftSheet.H4(starGiftSheet);
                break;
            case 16:
                starGiftSheet.onBackPressed();
                break;
            case 17:
                StarGiftSheet.w0(starGiftSheet);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                StarGiftSheet.k2(starGiftSheet);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                StarGiftSheet.Q2(starGiftSheet);
                break;
            case 20:
                StarGiftSheet.W2(starGiftSheet);
                break;
            case 21:
                StarGiftSheet.p1(starGiftSheet);
                break;
            case 22:
                StarGiftSheet.G3(starGiftSheet);
                break;
            case 23:
                StarGiftSheet.i2(starGiftSheet);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                StarGiftSheet.p0(starGiftSheet);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                StarGiftSheet.k3(starGiftSheet);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                StarGiftSheet.Q0(starGiftSheet);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                StarGiftSheet.d3(starGiftSheet);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                StarGiftSheet.h2(starGiftSheet);
                break;
            default:
                StarGiftSheet.Z3(starGiftSheet);
                break;
        }
    }
}
