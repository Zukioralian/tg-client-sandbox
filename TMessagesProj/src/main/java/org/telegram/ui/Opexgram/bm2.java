package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.car.app.navigation.model.Maneuver;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

public final class bm2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ bm2(byte b) {
        this.a = b;
    }

    public final f82 a(Context context, Looper looper, ny0 ny0Var, Object obj, l82 l82Var, m82 m82Var) {
        byte b = this.a;
        switch (b) {
            case 2:
                Object obj2 = ny0Var.f;
                Integer num = (Integer) ny0Var.h;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new zu5(context, looper, ny0Var, bundle, l82Var, m82Var);
            case 3:
                obj.getClass();
                throw new ClassCastException();
            case 4:
            case 5:
            case 6:
            case 8:
            case 11:
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
            default:
                switch (b) {
                    case 0:
                        context.getClass();
                        looper.getClass();
                        ny0Var.getClass();
                        ((se) obj).getClass();
                        return new oi2(352, ny0Var, l82Var, m82Var, context, looper);
                    case 1:
                        context.getClass();
                        looper.getClass();
                        ny0Var.getClass();
                        ((se) obj).getClass();
                        return new w97(429, ny0Var, l82Var, m82Var, context, looper);
                    case 2:
                    case 3:
                    case 7:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                    case 16:
                    case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                    case 4:
                        return new ed7(308, ny0Var, l82Var, m82Var, context, looper);
                    case 5:
                        return new ab7(449, ny0Var, l82Var, m82Var, context, looper);
                    case 6:
                        return new zc7(context, looper, ny0Var, (yd6) obj, l82Var, m82Var);
                    case 8:
                        return new id7(ny0Var, l82Var, m82Var, context, looper);
                    case 11:
                        return new ar9(126, ny0Var, l82Var, m82Var, context, looper);
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        return new gx7(ny0Var, l82Var, m82Var, context, looper);
                    case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                        return new wf7(19, ny0Var, l82Var, m82Var, context, looper);
                    case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                        return new qw7(457, ny0Var, l82Var, m82Var, context, looper);
                    case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                        context.getClass();
                        looper.getClass();
                        ny0Var.getClass();
                        ((se) obj).getClass();
                        return new r99(380, ny0Var, l82Var, m82Var, context, looper);
                }
            case 7:
                return new pd7(context, looper, ny0Var, (od7) obj, l82Var, m82Var);
            case 9:
                return new qd7(context, looper, ny0Var, (GoogleSignInOptions) obj, l82Var, m82Var);
            case 10:
                return new tw8(40, ny0Var, l82Var, m82Var, context, looper);
            case 12:
                i07 i07Var = (i07) obj;
                if (i07Var == null) {
                    i07Var = new i07(new sm());
                }
                return new lf7(i07Var.a, ny0Var, l82Var, m82Var, context, looper);
            case 13:
                na0 na0Var = (na0) obj;
                vy8.i(na0Var, "Setting the API options is required.");
                return new lr9(context, looper, ny0Var, na0Var.a, na0Var.c, na0Var.d, l82Var, m82Var);
            case 16:
                na0 na0Var2 = (na0) obj;
                vy8.i(na0Var2, "Setting the API options is required.");
                return new zq9(context, looper, ny0Var, na0Var2.a, na0Var2.b, na0Var2.c, l82Var, m82Var);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return new du8(ny0Var, l82Var, m82Var, context, looper);
            case 20:
                return new af9(161, ny0Var, l82Var, m82Var, context, looper);
            case 21:
                return new bg7(ny0Var, l82Var, m82Var, context, looper);
            case 22:
                return new lh9(148, ny0Var, l82Var, m82Var, context, looper);
        }
    }
}
