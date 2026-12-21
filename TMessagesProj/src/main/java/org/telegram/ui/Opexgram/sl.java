package org.telegram.ui.Opexgram;
import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeBind;
import org.telegram.ui.AutoDeleteMessagesActivity;
import org.telegram.ui.Components.AutoDeletePopupWrapper;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder;
import org.telegram.ui.Components.blur3.drawable.color.impl.BlurredBackgroundProviderImpl;
import org.telegram.ui.Gifts.AuctionBidSheet;

public final /* synthetic */ class sl implements AlertDialog.OnButtonClickListener, lx2, ThemeBind.ViewColorGetter, ThemeBind.ViewColorSetter, BlurredBackgroundProviderBuilder.ColorProvider {
    public final /* synthetic */ byte a;

    public /* synthetic */ sl(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    public final int get(View view) {
        return AutoDeletePopupWrapper.a((ActionBarMenuSubItem) view);
    }

    public final int getColor(Theme.ResourcesProvider resourcesProvider, boolean z) {
        switch (this.a) {
            case 11:
                return BlurredBackgroundProviderImpl.d(resourcesProvider, z);
            case 12:
                return BlurredBackgroundProviderImpl.a(resourcesProvider, z);
            case 13:
                return BlurredBackgroundProviderImpl.e(resourcesProvider, z);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return BlurredBackgroundProviderImpl.k(resourcesProvider, z);
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return BlurredBackgroundProviderImpl.s(resourcesProvider, z);
            case 16:
                return BlurredBackgroundProviderImpl.j(resourcesProvider, z);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return BlurredBackgroundProviderImpl.m(resourcesProvider, z);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                return BlurredBackgroundProviderImpl.c(resourcesProvider, z);
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return BlurredBackgroundProviderImpl.t(resourcesProvider, z);
            case 20:
                return BlurredBackgroundProviderImpl.i(resourcesProvider, z);
            case 21:
                return BlurredBackgroundProviderImpl.q(resourcesProvider, z);
            case 22:
                return BlurredBackgroundProviderImpl.p(resourcesProvider, z);
            case 23:
                return BlurredBackgroundProviderImpl.l(resourcesProvider, z);
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                return BlurredBackgroundProviderImpl.r(resourcesProvider, z);
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                return BlurredBackgroundProviderImpl.b(resourcesProvider, z);
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return BlurredBackgroundProviderImpl.y(resourcesProvider, z);
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                return BlurredBackgroundProviderImpl.u(resourcesProvider, z);
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return BlurredBackgroundProviderImpl.x(resourcesProvider, z);
            default:
                return BlurredBackgroundProviderImpl.h(resourcesProvider, z);
        }
    }

    public final void invoke(Object obj) {
        long j;
        vo voVar;
        switch (this.a) {
            case 3:
                ab1 ab1Var = (ab1) obj;
                eb1 eb1Var = ab1Var.a;
                if (ab1Var == eb1Var.l && eb1Var.p != null) {
                    cb1 cb1Var = eb1Var.r;
                    int i = cb1Var.d;
                    if (i != -1) {
                        long j2 = cb1Var.e.f / i;
                        lp lpVar = eb1Var.v;
                        lpVar.getClass();
                        j = et6.Z(lpVar.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    eb1Var.p.u(eb1Var.r.e.f, et6.i0(j), SystemClock.elapsedRealtime() - eb1Var.b0);
                    break;
                }
                break;
            case 4:
                vo voVar2 = ((ab1) obj).a.p;
                if (voVar2 != null) {
                    voVar2.j(new dc9((byte) 13));
                    break;
                }
                break;
            case 5:
                ab1 ab1Var2 = (ab1) obj;
                eb1 eb1Var2 = ab1Var2.a;
                if (ab1Var2 == eb1Var2.l && (voVar = eb1Var2.p) != null && eb1Var2.T) {
                    voVar.G();
                    break;
                }
                break;
            case 6:
                ab1 ab1Var3 = (ab1) obj;
                eb1 eb1Var3 = ab1Var3.a;
                if (ab1Var3 == eb1Var3.l && eb1Var3.R) {
                    eb1Var3.S = true;
                    break;
                }
                break;
            default:
                vo voVar3 = ((za1) obj).a.p;
                if (voVar3 != null) {
                    voVar3.z();
                    break;
                }
                break;
        }
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        switch (this.a) {
            case 0:
                AuctionBidSheet.m0(alertDialog, i);
                break;
            default:
                AutoDeleteMessagesActivity.g(alertDialog, i);
                break;
        }
    }

    public final void set(View view, int i) {
        AutoDeletePopupWrapper.f((ActionBarMenuSubItem) view, i);
    }
}
