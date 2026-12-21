package org.telegram.ui.Opexgram;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import androidx.car.app.navigation.model.Maneuver;

public final class ww implements q44 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dx b;

    public /* synthetic */ ww(dx dxVar, byte b) {
        this.a = b;
        this.b = dxVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    @Override // q44
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L(Object obj) {
        ay3 ay3Var;
        byte b = this.a;
        dx dxVar = this.b;
        switch (b) {
            case 0:
                sw swVar = (sw) obj;
                if (swVar != null) {
                    int i = swVar.a;
                    CharSequence charSequence = swVar.b;
                    switch (i) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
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
                        case 6:
                        default:
                            i = 8;
                            break;
                    }
                    Context context = dxVar.getContext();
                    int i2 = Build.VERSION.SDK_INT;
                    int i3 = 0;
                    if (i2 < 29 && ((i == 7 || i == 9) && context != null)) {
                        KeyguardManager a = lq2.a(context);
                        if ((a == null ? false : lq2.b(a)) && rv7.b(dxVar.b.c())) {
                            dxVar.l();
                            px pxVar = dxVar.b;
                            ay3Var = pxVar.q;
                            if (ay3Var == null) {
                                ay3Var = new ay3();
                                pxVar.q = ay3Var;
                            }
                            px.f(ay3Var, null);
                            break;
                        }
                    }
                    if (dxVar.k()) {
                        if (charSequence == null) {
                            charSequence = tm8.a(dxVar.getContext(), i);
                        }
                        px pxVar2 = dxVar.b;
                        if (i == 5) {
                            byte b2 = pxVar2.j;
                            if (b2 == 0 || b2 == 3) {
                                dxVar.n(i, charSequence);
                            }
                            dxVar.h();
                        } else {
                            if (pxVar2.u) {
                                dxVar.m(i, charSequence);
                            } else {
                                dxVar.p(charSequence);
                                Handler handler = dxVar.a;
                                tw twVar = new tw(dxVar, i, charSequence, (byte) 1);
                                Context context2 = dxVar.getContext();
                                if (context2 != null) {
                                    String str = Build.MODEL;
                                    if (i2 == 28 && str != null) {
                                        for (String str2 : context2.getResources().getStringArray(2130903047)) {
                                            if (str.startsWith(str2)) {
                                                handler.postDelayed(twVar, i3);
                                            }
                                        }
                                    }
                                }
                                i3 = 2000;
                                handler.postDelayed(twVar, i3);
                            }
                            dxVar.b.u = true;
                        }
                    } else {
                        if (charSequence == null) {
                            charSequence = dxVar.getString(2131689576) + " " + i;
                        }
                        dxVar.m(i, charSequence);
                    }
                    px pxVar3 = dxVar.b;
                    ay3Var = pxVar3.q;
                    if (ay3Var == null) {
                    }
                    px.f(ay3Var, null);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    dxVar.g(1);
                    dxVar.h();
                    px pxVar4 = dxVar.b;
                    ay3 ay3Var2 = pxVar4.v;
                    if (ay3Var2 == null) {
                        ay3Var2 = new ay3();
                        pxVar4.v = ay3Var2;
                    }
                    px.f(ay3Var2, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
