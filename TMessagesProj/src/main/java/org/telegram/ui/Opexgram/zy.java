package org.telegram.ui.Opexgram;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BottomSheetTabs;
import org.telegram.ui.Business.ChatAttachAlertQuickRepliesLayout;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.EmbedBottomSheet;
import org.telegram.ui.Components.FiltersListBottomSheet;
import org.telegram.ui.Components.MentionsContainerView;
import org.telegram.ui.Components.Premium.boosts.BoostDialogs;
import org.telegram.ui.LinkEditActivity;
import org.telegram.ui.Stories.DialogStoriesCell;
import org.telegram.ui.Wallet.GramWalletWidget;

public final /* synthetic */ class zy implements Utilities.Callback {
    public final /* synthetic */ byte a;

    public /* synthetic */ zy(byte b) {
        this.a = b;
    }

    public final void run(Object obj) {
        String trim;
        switch (this.a) {
            case 0:
                BoostDialogs.m((TLRPC.TL_error) obj);
                break;
            case 1:
                BottomSheetTabs.a((Boolean) obj);
                break;
            case 2:
                ChatActivity.m5((View) obj);
                break;
            case 3:
                ChatActivity.F((View) obj);
                break;
            case 4:
                ChatAttachAlertQuickRepliesLayout.f((View) obj);
                break;
            case 5:
                ((View) obj).setDrawLine(false);
                break;
            case 6:
                DialogStoriesCell.l((View) obj);
                break;
            case 7:
                DialogStoriesCell.d((View) obj);
                break;
            case 8:
                DialogStoriesCell.c((View) obj);
                break;
            case 9:
                EmbedBottomSheet.p0((SurfaceTexture) obj);
                break;
            case 10:
                FiltersListBottomSheet.k0((View) obj);
                break;
            case 11:
                ((View) obj).invalidate();
                break;
            case 12:
                ((GramWalletWidget.Delegate) obj).badRequest();
                break;
            case 13:
                ((GramWalletWidget.Delegate) obj).rejected();
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ((GramWalletWidget.Delegate) obj).failed();
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                LinkEditActivity.j((Integer) obj);
                break;
            case 16:
                MentionsContainerView.e((View) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                String str = (String) obj;
                int o = p74.o();
                String c = TextUtils.isEmpty(str) ? p74.c(o) : str.trim();
                if (!c.equals(p74.f())) {
                    p74.e();
                }
                p74.p("endpoint".concat(p74.y(o)), c);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                String str2 = (String) obj;
                int o2 = p74.o();
                if (TextUtils.isEmpty(str2)) {
                    trim = o2 == 1 ? "gemini-3.6-flash" : "gpt-4o-mini";
                } else {
                    trim = str2.trim();
                }
                if (!trim.equals(p74.l())) {
                    p74.e();
                }
                p74.p("model".concat(p74.y(o2)), trim);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                p74.u((String) obj);
                break;
            case 20:
                String str3 = (String) obj;
                int I = p74.I();
                String a = str3 == null ? "" : str3.trim();
                String concat = "transcribe_endpoint".concat(p74.y(I));
                if (a.isEmpty() || a.equals(p74.x("endpoint".concat(p74.y(I)), p74.c(I)))) {
                    a = "";
                }
                p74.p(concat, a);
                p74.w(null);
                break;
            case 21:
                int I2 = p74.I();
                String b = p74.b((String) obj);
                String concat2 = "transcribe_key".concat(p74.y(I2));
                if (b.isEmpty() || b.equals(p74.b(p74.x("api_key".concat(p74.y(I2)), "")))) {
                    b = "";
                }
                p74.p(concat2, b);
                p74.w(null);
                break;
            case 22:
                v94.f((View) obj, true);
                break;
            case 23:
                String str4 = (String) obj;
                int I3 = p74.I();
                String concat3 = "transcribe_model".concat(p74.y(I3));
                if (TextUtils.isEmpty(str4)) {
                    str4 = p74.d(I3);
                }
                p74.p(concat3, str4);
                p74.w(null);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                NotificationsCheckCell notificationsCheckCell = (View) obj;
                if (notificationsCheckCell instanceof NotificationsCheckCell) {
                    notificationsCheckCell.setDrawLine(false);
                    break;
                }
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                TextCell textCell = (View) obj;
                if (textCell instanceof TextCell) {
                    textCell.setPrioritizeTitleOverValue(true);
                    break;
                }
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                TextCell textCell2 = (View) obj;
                if (textCell2 instanceof TextCell) {
                    TextCell textCell3 = textCell2;
                    textCell3.setPrioritizeTitleOverValue(true);
                    textCell3.setSubtitle((CharSequence) null);
                    break;
                }
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                TextCell textCell4 = (View) obj;
                if (textCell4 instanceof TextCell) {
                    TextCell textCell5 = textCell4;
                    textCell5.setPrioritizeTitleOverValue(true);
                    textCell5.setSubtitle((CharSequence) null);
                    break;
                }
                break;
            default:
                TextCell textCell6 = (View) obj;
                if (textCell6 instanceof TextCell) {
                    textCell6.setPrioritizeTitleOverValue(true);
                    break;
                }
                break;
        }
    }
}
