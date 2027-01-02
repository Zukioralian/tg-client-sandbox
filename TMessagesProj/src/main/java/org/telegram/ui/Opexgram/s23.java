package org.telegram.ui.Opexgram;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.car.app.navigation.model.Maneuver;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.CancellationTokenSource;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_update.TL_updateServiceNotification;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Adapters.MentionsAdapter;
import org.telegram.ui.Cells.MemberRequestCell;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.MediaActivity;
import org.telegram.ui.Components.MemberRequestsBottomSheet;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Delegates.MemberRequestsDelegate;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.LogoutActivity;
import org.telegram.ui.ManageLinksActivity;
import org.telegram.ui.MessageSendPreview;
import org.telegram.ui.MessageStatisticActivity;

public final /* synthetic */ class s23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s23(wi3 wi3Var, rh3 rh3Var, Runnable runnable) {
        this.a = (byte) 16;
        this.b = wi3Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Exception e = null;
        rr5 rr5Var;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((LoginActivity.LoginActivitySmsView) obj2).opexSmsAuthorized((TLObject) obj);
                break;
            case 1:
                ((LoginActivity.LoginActivitySmsView) obj2).opexFinishSmsSuccess((Runnable) obj);
                break;
            case 2:
                ((LoginActivity.PhoneView) obj2).opexRequestPhonePermissions((ArrayList) obj);
                break;
            case 3:
                ((LoginActivity.PhoneView) obj2).opexShowFpnvProgress((CancellationTokenSource) obj);
                break;
            case 4:
                LogoutActivity.e((LogoutActivity) obj2, (AlertDialog) obj);
                break;
            case 5:
                ((View) obj2).setLayoutParams((FrameLayout.LayoutParams) obj);
                break;
            case 6:
                ManageLinksActivity.h((ManageLinksActivity) obj2, (TLRPC.TL_error) obj);
                break;
            case 7:
                ActionBar actionBar = (ActionBar) obj2;
                RecyclerView recyclerView = (RecyclerListView) obj;
                i73 i73Var = actionBar.md3;
                if (i73Var != null && i73Var.e && i73Var.i == recyclerView) {
                    Object parent = actionBar.getParent();
                    if (parent instanceof View) {
                        ((View) parent).invalidate();
                        break;
                    }
                }
                break;
            case 8:
                MediaActivity.m((MediaActivity) obj2, (boolean[]) obj);
                break;
            case 9:
                ((MediaController) obj2).opex_lambda$playEmojiSound$14((File) obj);
                break;
            case 10:
                MediaController.opex_lambda$playEmojiSound$15((AccountInstance) obj2, (TLRPC.TL_document) obj);
                break;
            case 11:
                ((MediaController) obj2).opex_lambda$startAudioAgain$6((MessageObject) obj);
                break;
            case 12:
                MediaDataController.opex_lambda$loadReplyMessagesForMessages$172((AtomicInteger) obj2, (Runnable) obj);
                break;
            case 13:
                MediaDataController.opex_lambda$fillWithAnimatedEmoji$230((boolean[]) obj2, (ic3) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                MediaDataController.Y0((MediaDataController) obj2, (TLRPC.StickerSet) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ((MediaDataController) obj2).opex_lambda$loadHints$147((TLRPC.TL_contacts_topPeers) obj);
                break;
            case 16:
                ((wi3) obj2).getClass();
                ((Runnable) obj).run();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                wi3 wi3Var = (wi3) obj2;
                ky4 ky4Var = (ky4) obj;
                pj3 pj3Var = wi3Var.h;
                wi3Var.t = ky4Var;
                ui3 ui3Var = new ui3(wi3Var, ky4Var);
                ky4Var.q(ui3Var);
                wi3Var.u = ui3Var;
                try { if (false) OpexgramThrow.declare(RemoteException.class);
                    pj3Var.k.m(0, ky4Var);
                } catch (RemoteException e$1) {
                    ak7.d("MediaSessionImpl", "Exception in using media1 API", e);
                }
                ((di3) pj3Var.o.b).a.setActive(true);
                wi3Var.s = new gy4(ky4Var.N(), 0, ky4Var.J0(), ky4Var.I0(), ky4Var.I0(), 0, ky4Var.getPlaybackParameters(), ky4Var.p0(), ky4Var.x0(), ky4Var.t(), ky4Var.L0(), 0, ky4Var.f0(18) ? ky4Var.Z() : he3.M, ky4Var.f0(22) ? ky4Var.v() : 1.0f, 1.0f, ky4Var.f0(21) ? ky4Var.x() : fm.i, 0, ky4Var.f0(28) ? ky4Var.a0() : n61.d, ky4Var.z(), ky4Var.f0(23) ? ky4Var.c() : 0, ky4Var.f0(23) && ky4Var.r0(), ky4Var.k(), 1, ky4Var.n0(), ky4Var.g(), ky4Var.isPlaying(), ky4Var.isLoading(), ky4Var.M0(), ky4Var.G0(), ky4Var.Q(), ky4Var.p(), ky4Var.f0(30) ? ky4Var.Y() : nm6.b, ky4Var.y0());
                wi3Var.f(ky4Var.i());
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                ResultReceiver resultReceiver = (ResultReceiver) obj;
                try { if (false) OpexgramThrow.declare(ExecutionException.class); if (false) OpexgramThrow.declare(InterruptedException.class);
                    rr5Var = (rr5) ((hj2) obj2).a;
                    wy8.l(rr5Var, "SessionResult must not be null");
                } catch (InterruptedException e2) {
                    e = e2;
                    ak7.g("MediaSessionLegacyStub", "Custom command failed", e);
                    rr5Var = new rr5(-1);
                } catch (CancellationException e3) {
                    ak7.g("MediaSessionLegacyStub", "Custom command cancelled", e3);
                    rr5Var = new rr5(1);
                } catch (ExecutionException e4) {
                    e = e4;
                    ak7.g("MediaSessionLegacyStub", "Custom command failed", e);
                    rr5Var = new rr5(-1);
                }
                resultReceiver.send(rr5Var.a, rr5Var.b);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                ((m01) obj2).accept((zk3) obj);
                break;
            case 20:
                MemberRequestsBottomSheet.o0((MemberRequestsBottomSheet) obj2, (EditTextBoldCursor) obj);
                break;
            case 21:
                MemberRequestsDelegate.c((MemberRequestsDelegate) obj2, (MemberRequestCell) obj);
                break;
            case 22:
                MentionsAdapter.l((MentionsAdapter) obj2, (String) obj);
                break;
            case 23:
                ArrayList arrayList = (ArrayList) obj2;
                we4 we4Var = (we4) obj;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    long longValue = ((Long) arrayList.get(i)).longValue();
                    if (longValue != 0 && !DialogObject.isEncryptedDialog(longValue)) {
                        arrayList2.add((Long) arrayList.get(i));
                    }
                }
                mn3.a(we4Var, 0, arrayList2);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((MessageObject) obj2).opex_lambda$loadAnimatedEmojiDocument$0((TLRPC.Document) obj);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                MessageSendPreview.c((MessageSendPreview) obj2, (EditText) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                MessageSendPreview.m((MessageSendPreview) obj2, (View) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                MessageStatisticActivity.o((MessageStatisticActivity) obj2, (TL_stats.TL_statsGraphError) obj);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((MessagesController) obj2).opex_lambda$processMessageIDUpdate$395((TL_update.TL_updateMessageID) obj);
                break;
            default:
                ((MessagesController) obj2).opex_lambda$processUpdateArray$414((TL_update.TL_updateServiceNotification) obj);
                break;
        }
    }

    public /* synthetic */ s23(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
