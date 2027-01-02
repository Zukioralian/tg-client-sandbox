package org.telegram.ui.Opexgram;
import android.os.Looper;
import androidx.car.app.navigation.model.Maneuver;
import java.io.File;
import org.telegram.messenger.AutoDeleteMediaTask;
import org.telegram.messenger.FeedReports;
import org.telegram.messenger.FeedTelemetry;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_config;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.AutoDeletePopupWrapper;
import org.telegram.ui.Components.CaptionPhotoViewer;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.CreateBotAlert;
import org.telegram.ui.Components.EmojiView;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.Paint.Views.EntityView;
import org.telegram.ui.Components.Reactions.BackSpaceButtonView;
import org.telegram.ui.Components.chat.ChatListViewPaddingsAnimator;
import org.telegram.ui.Components.emojiview.FoundEmojiPacksRecyclerView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.Stars.BotStarsActivity;
import org.telegram.ui.Stars.GiftOfferSheet;
import org.telegram.ui.Stories.recorder.CaptionStory;
import org.telegram.ui.Stories.recorder.EmojiBottomSheet;

public final /* synthetic */ class v8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v8(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                AlertsCreator.L0(i, (LinkSpanDrawable.LinksTextView) obj);
                break;
            case 1:
                AlertsCreator.T1(i, (MessagesStorage.BooleanCallback) obj);
                break;
            case 2:
                ArticleViewer.b(i, (TLRPC.Chat) obj);
                break;
            case 3:
                ((tm) obj).b.onAudioFocusChange(i);
                break;
            case 4:
                qo qoVar = ((po) obj).b;
                String str = et6.a;
                gf gfVar = ((sr1) qoVar).a.C;
                qr1 qr1Var = new qr1(i);
                gfVar.getClass();
                wy8.p(Looper.myLooper() == ((cc6) gfVar.c).a.getLooper());
                gfVar.a++;
                gfVar.i(new m(gfVar, qr1Var, (byte) 18));
                gfVar.n(Integer.valueOf(i));
                break;
            case 5:
                AutoDeleteMediaTask.opex_lambda$run$1(i, (File) obj);
                break;
            case 6:
                AutoDeletePopupWrapper.j((AutoDeletePopupWrapper) obj, i);
                break;
            case 7:
                BackSpaceButtonView.b((BackSpaceButtonView) obj, i);
                break;
            case 8:
                BotStarsActivity.s((BotStarsActivity) obj, i);
                break;
            case 9:
                Browser.a((AlertDialog[]) obj, i);
                break;
            case 10:
                CaptionPhotoViewer.D((CaptionPhotoViewer) obj, i);
                break;
            case 11:
                CaptionStory.A((m90) obj, i);
                break;
            case 12:
                CaptionStory.B((m90) obj, i);
                break;
            case 13:
                ChatActivity.ChatActivityFragmentView.C((ChatActivity.ChatActivityFragmentView) obj, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ChatActivityEnterView.O1((ChatActivityEnterView) obj, i);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                FeedReports.event(i, (FeedTelemetry.Event) obj);
                break;
            case 16:
                ChatListViewPaddingsAnimator.a((ChatListViewPaddingsAnimator) obj, i);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                ConnectionsManager.opex_lambda$onUpdateConfig$22(i, (TLRPC.TL_config) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                CreateBotAlert.n((BottomSheet) obj, i);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                DialogsSearchAdapter.K((DialogsSearchAdapter) obj, i);
                break;
            case 20:
                DictationAsr.Session.a((DictationAsr.Session) obj, i);
                break;
            case 21:
                DictationLid.a((DictationLid.Result) obj, i);
                break;
            case 22:
                EmojiBottomSheet.m0((EmojiBottomSheet) obj, i);
                break;
            case 23:
                EmojiView.s((EmojiView) obj, i);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                EntityView.j((EntityView) obj, i);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                xa1 xa1Var = ((gs1) obj).I;
                wc G = xa1Var.G();
                xa1Var.L(G, 1034, new bw0(G, i, (byte) 29));
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                FeedReports.opex_lambda$sendAs$4(i, (int[]) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                ((FilesMigrationService) obj).opex_lambda$updateProgress$1(i);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                FoundEmojiPacksRecyclerView.t0((FoundEmojiPacksRecyclerView) obj, i);
                break;
            default:
                GiftOfferSheet.o0((GiftOfferSheet) obj, i);
                break;
        }
    }

    public /* synthetic */ v8(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
