package org.telegram.ui.Opexgram;
import android.content.Context;
import android.text.SpannableString;
import android.util.SparseArray;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeSet;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Business.ChatbotSheet;
import org.telegram.ui.Business.ChatbotsActivity;
import org.telegram.ui.Cells.EditTextCell;
import org.telegram.ui.Components.CreateBotAlert;
import org.telegram.ui.Components.CreateRtmpStreamBottomSheet;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.ContentPreviewViewer;
import org.telegram.ui.CountrySelectActivity;
import org.telegram.ui.CreateGroupCallSheet;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.community.CommunityPendingRequestsActivity;
import org.telegram.ui.community.CommunitySheet;
import org.telegram.ui.community.cells.CommunityPendingRequestCell;
import org.telegram.utils.code.highlight.CodeHighlighting;

public final /* synthetic */ class js0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ js0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        wt2 wt2Var = (wt2) this.b;
        a55 a55Var = (a55) this.c;
        synchronized (wt2Var) {
            if (wt2Var.b == null) {
                wt2Var.a.add(a55Var);
            } else {
                wt2Var.b.add(a55Var.get());
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        be4 be4Var;
        switch (this.a) {
            case 0:
                ChatbotSheet.q0((ChatbotSheet) this.b, (Runnable) this.c);
                return;
            case 1:
                ChatbotsActivity.l((ChatbotsActivity) this.b, (TLRPC.Updates) this.c);
                return;
            case 2:
                fu0 fu0Var = (fu0) this.b;
                View view = (View) this.c;
                eu0 eu0Var = fu0Var.a;
                if ((fu0Var.c & 2) != 0) {
                    boolean onLongPressRequestedAt = eu0Var.onLongPressRequestedAt(view, fu0Var.d, fu0Var.e);
                    int i = fu0Var.c;
                    if (!onLongPressRequestedAt) {
                        fu0Var.c = i | 8;
                        return;
                    }
                    fu0Var.c = i & (-3);
                    fu0Var.b = null;
                    float f = fu0Var.d;
                    float f2 = fu0Var.e;
                    fu0Var.f = f;
                    fu0Var.g = f2;
                    view.performHapticFeedback(0);
                    fu0Var.c = (fu0Var.c | 4) & (-11);
                    fu0Var.b = null;
                    return;
                }
                return;
            case 3:
                CodeHighlighting.h((Utilities.Callback) this.b, (SpannableString) this.c);
                return;
            case 4:
                CommunityPendingRequestsActivity.f((CommunityPendingRequestsActivity) this.b, (CommunityPendingRequestCell.Data) this.c);
                return;
            case 5:
                CommunitySheet.r0((CommunitySheet) this.b, (CommunityPendingRequestCell.Data) this.c);
                return;
            case 6:
                yp4 yp4Var = (yp4) this.b;
                a55 a55Var = (a55) this.c;
                if (yp4Var.b != yp4.d) {
                    le6.f("provide() can be called only once.");
                    return;
                }
                synchronized (yp4Var) {
                    be4Var = yp4Var.a;
                    yp4Var.a = null;
                    yp4Var.b = a55Var;
                }
                be4Var.getClass();
                return;
            case 7:
                a();
                return;
            case 8:
                ConferenceCall.k((ConferenceCall) this.b, (TLRPC.Updates) this.c);
                return;
            case 9:
                ((di) this.b).v((qz0) this.c);
                return;
            case 10:
                ConnectionsManager.opex_lambda$sendRequestInternal$7((RequestDelegate) this.b, (RequestDelegateTimestamp) this.c);
                return;
            case 11:
                ((ContactsController) this.b).opex_lambda$applyContactsUpdates$47((Long) this.c);
                return;
            case 12:
                ((ContactsController) this.b).opex_lambda$deleteContactsUndoable$54((HashMap) this.c);
                return;
            case 13:
                ((ContactsController) this.b).opex_lambda$deleteAllContacts$8((Runnable) this.c);
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ((ContactsController) this.b).opex_lambda$addContact$51((TLRPC.User) this.c);
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ((ContactsController) this.b).opex_lambda$migratePhoneBookToV7$12((SparseArray) this.c);
                return;
            case 16:
                ((ContactsController) this.b).opex_lambda$checkInviteText$2((TLRPC.TL_help_inviteText) this.c);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ContentPreviewViewer.d((RecyclerListView) this.b, this.c);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                CountrySelectActivity.CountrySearchAdapter.b((CountrySelectActivity.CountrySearchAdapter) this.b, (String) this.c);
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                CountrySelectActivity.CountrySearchAdapter.a((CountrySelectActivity.CountrySearchAdapter) this.b, (ArrayList) this.c);
                return;
            case 20:
                CreateBotAlert.o((BottomSheet) this.b, (Context) this.c);
                return;
            case 21:
                CreateBotAlert.b((EditTextCell) this.b, (TreeSet) this.c);
                return;
            case 22:
                CreateGroupCallSheet.m0((CreateGroupCallSheet) this.b, (TLRPC.Updates) this.c);
                return;
            case 23:
                ((a51) this.b).onResult((p41) this.c);
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                m41 m41Var = (m41) this.b;
                b41 b41Var = (b41) this.c;
                a51 a51Var = m41Var.f;
                if (a51Var != null) {
                    a51Var.onResult(b41Var);
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                ((a51) this.b).onError((u31) this.c);
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                CreateRtmpStreamBottomSheet.n0((CreateRtmpStreamBottomSheet) this.b, (TLObject) this.c);
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                CreateRtmpStreamBottomSheet.p0((CreateRtmpStreamBottomSheet) this.b, (ButtonWithCounterView) this.c);
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                j51 j51Var = (j51) this.b;
                j51Var.e().onError((e62) this.c);
                return;
            default:
                j51 j51Var2 = (j51) this.b;
                j51Var2.e().onResult((i62) this.c);
                return;
        }
    }
}
