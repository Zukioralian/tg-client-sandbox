package org.telegram.ui.Opexgram;
import android.media.MediaRoute2Info;
import android.os.Bundle;
import androidx.car.app.navigation.model.Maneuver;
import java.util.List;
import org.telegram.messenger.GenericProvider;
import org.telegram.messenger.MediaDataController;
import org.telegram.tgnet.TLRPC;

public final /* synthetic */ class wb3 implements GenericProvider, vi3, ok3, m01, mk3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ wb3(boolean z, lr5 lr5Var, Bundle bundle) {
        this.a = (byte) 11;
    }

    public static /* bridge */ /* synthetic */ MediaRoute2Info c(Object obj) {
        return (MediaRoute2Info) obj;
    }

    @Override // vi3
    public final void a(qh3 qh3Var, int i) {
        switch (this.a) {
            case 4:
                qh3Var.getClass();
                break;
            case 5:
                qh3Var.b(i);
                break;
            default:
                qh3Var.getClass();
                break;
        }
    }

    @Override // m01
    public final void accept(Object obj) {
        ky4 ky4Var = (ky4) obj;
        switch (this.a) {
            case 9:
                ky4Var.u0();
                break;
            case 10:
                ky4Var.W();
                break;
            case 11:
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
            case 21:
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
            default:
                ky4Var.M();
                break;
            case 12:
                ky4Var.w0();
                break;
            case 13:
                ky4Var.u();
                break;
            case 16:
                ky4Var.A();
                break;
            case 20:
                ky4Var.T();
                break;
            case 22:
                ky4Var.w();
                break;
            case 23:
                ky4Var.a();
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ky4Var.l();
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ky4Var.pause();
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ky4Var.D0();
                break;
        }
    }

    public final void b(ky4 ky4Var, rh3 rh3Var, List list) {
        switch (this.a) {
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ky4Var.o0(list);
                break;
            default:
                ky4Var.o0(list);
                break;
        }
    }

    @Override // ok3
    public final Object e(wi3 wi3Var, rh3 rh3Var, int i) {
        switch (this.a) {
            case 7:
                wi3Var.getClass();
                throw new ClassCastException();
            case 8:
                wi3Var.getClass();
                throw new ClassCastException();
            case 11:
                return wi3Var.m(rh3Var);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                wi3Var.getClass();
                throw new ClassCastException();
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                do9 do9Var = wi3Var.e;
                wi3Var.q(rh3Var);
                do9Var.getClass();
                return lo8.c(new rr5(-6));
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                wi3Var.getClass();
                throw new ClassCastException();
            case 21:
                wi3Var.getClass();
                throw new ClassCastException();
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                wi3Var.getClass();
                throw new ClassCastException();
            default:
                wi3Var.getClass();
                throw new ClassCastException();
        }
    }

    @Override // org.telegram.messenger.GenericProvider
    public final Object provide(Object obj) {
        TLRPC.MessageEntity opex_lambda$getEntities$184;
        TLRPC.MessageEntity opex_lambda$getEntities$185;
        Void r1 = (Void) obj;
        switch (this.a) {
            case 0:
                opex_lambda$getEntities$184 = MediaDataController.j3(r1);
                return opex_lambda$getEntities$184;
            default:
                opex_lambda$getEntities$185 = MediaDataController.opex_lambda$getEntities$185(r1);
                return opex_lambda$getEntities$185;
        }
    }

    public /* synthetic */ wb3(byte b, Object obj, String str) {
        this.a = b;
    }

    public /* synthetic */ wb3(Object obj, byte b) {
        this.a = b;
    }

    public /* synthetic */ wb3(String str, int i, int i2, be3 be3Var, byte b) {
        this.a = b;
    }

    public /* synthetic */ wb3(byte b) {
        this.a = b;
    }
}
