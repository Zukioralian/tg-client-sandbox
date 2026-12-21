package org.telegram.ui.Opexgram;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.text.SpannableString;
import androidx.car.app.navigation.model.Maneuver;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.BirthdayController;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ArchivedStickersActivity;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.BoostsActivity;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AIEditorAlert;
import org.telegram.ui.Components.BlockingUpdateView;
import org.telegram.ui.Components.Premium.boosts.BoostViaGiftsBottomSheet;
import org.telegram.ui.Components.SectionsScrollView;
import org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable;
import org.telegram.ui.Stars.BotStarsController;
import org.telegram.ui.Stories.bots.BotPreviewsEditContainer;
import org.telegram.ui.bots.AffiliateProgramFragment;
import org.telegram.ui.web.BotWebViewContainer;
import org.telegram.utils.recorder.audio.AudioRecordingSession;

public final /* synthetic */ class m implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lm lmVar;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                AIEditorAlert.z0((AIEditorAlert) obj2, (TL_aicompose.TL_aiComposeTone) obj);
                break;
            case 1:
                AIEditorAlert.AiStyleAlert.n0((AIEditorAlert.AiStyleAlert) obj2, (TL_aicompose.TL_aiComposeTone) obj);
                break;
            case 2:
                ActionBar.g((ActionBar) obj2, (SectionsScrollView) obj);
                break;
            case 3:
                ActionBar.b((ActionBar) obj2, (RecyclerView) obj);
                break;
            case 4:
                ActionBarLayout.e((ActionBarLayout) obj2, (BaseFragment) obj);
                break;
            case 5:
                ActionBarLayout.i((BaseFragment) obj2, (BaseFragment) obj);
                break;
            case 6:
                AffiliateProgramFragment.F((AffiliateProgramFragment) obj2, (TLRPC.UserFull) obj);
                break;
            case 7:
                ArchivedStickersActivity.h((ArchivedStickersActivity) obj2, (TLRPC.TL_messages_archivedStickers) obj);
                break;
            case 8:
                ArticleViewer.q((ArticleViewer) obj2, (AnimatorSet) obj);
                break;
            case 9:
                ArticleViewer.g((ArticleViewer) obj2, (Browser.Progress) obj);
                break;
            case 10:
                ArticleViewer.BlockPreformattedCell.a((ArticleViewer.BlockPreformattedCell) obj2, (SpannableString) obj);
                break;
            case 11:
                ik ikVar = (ik) obj2;
                String str = (String) obj;
                HashMap hashMap = jk.b;
                String str2 = ikVar.a.a;
                if (hashMap.get(str2) == ikVar) {
                    hashMap.remove(str2);
                }
                if (str != null) {
                    jk.c.put(str2, str);
                }
                jk.j();
                break;
            case 12:
                vm.a = (AudioManager) ((Context) obj2).getSystemService("audio");
                ((az0) obj).e();
                break;
            case 13:
                AudioRecordingSession.m((AudioRecordingSession) obj2, (Throwable) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                AudioRecordingSession.i((AudioRecordingSession) obj2, (File) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                qo qoVar = ((po) obj2).b;
                String str3 = et6.a;
                xa1 xa1Var = ((sr1) qoVar).a.s;
                wc K = xa1Var.K();
                xa1Var.L(K, 1012, new ta1(K, (String) obj, (byte) 29));
                break;
            case 16:
                qo qoVar2 = ((po) obj2).b;
                String str4 = et6.a;
                ((sr1) qoVar2).a.F.L((bv0) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                gp gpVar = (gp) obj2;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
                if (gpVar.d != null && (lmVar = ((np) gpVar.b.b).h) != null && !audioDeviceInfo.equals(lmVar.i)) {
                    lmVar.i = audioDeviceInfo;
                    Context context = lmVar.a;
                    fm fmVar = lmVar.j;
                    List a = lmVar.a();
                    gb5 gb5Var = im.e;
                    lmVar.b(im.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), fmVar, audioDeviceInfo, a));
                    break;
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                gf gfVar = (gf) obj2;
                Object apply = ((qr1) obj).apply(gfVar.f);
                gfVar.f = apply;
                Runnable htVar = new ht(gfVar, apply, (byte) 1);
                cc6 cc6Var = (cc6) gfVar.c;
                if (cc6Var.a.getLooper().getThread().isAlive()) {
                    cc6Var.e(htVar);
                    break;
                }
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                BaseFragment.b((BaseFragment) obj2, (BlurredBackgroundDrawable) obj);
                break;
            case 20:
                BirthdayController.b((BirthdayController) obj2, (TLObject) obj);
                break;
            case 21:
                BlockingUpdateView.a((BlockingUpdateView) obj2, (TLObject) obj);
                break;
            case 22:
                BoostViaGiftsBottomSheet.q0((ChatActivity) obj2, (TL_stars.TL_starsGiveawayOption) obj);
                break;
            case 23:
                BoostViaGiftsBottomSheet.E0((BoostViaGiftsBottomSheet) obj2, (TL_stories.PrepaidGiveaway) obj);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                BoostsActivity.G((BoostsActivity) obj2, (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                BotPreviewsEditContainer.c((BotPreviewsEditContainer) obj2, (String) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                BotStarsController.ChannelConnectedBots.a((BotStarsController.ChannelConnectedBots) obj2, (TLObject) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                BotStarsController.ChannelSuggestedBots.b((BotStarsController.ChannelSuggestedBots) obj2, (TLObject) obj);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                BotWebViewContainer.F((BotWebViewContainer.BotWebViewProxy) obj2, (ArrayList) obj);
                break;
            default:
                BotWebViewContainer.c0((BotWebViewContainer) obj2, (String) obj);
                break;
        }
    }
}
