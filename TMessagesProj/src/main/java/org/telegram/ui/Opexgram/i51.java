package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.telegram.messenger.DispatchQueue;
import org.telegram.messenger.DispatchQueuePoolBackground;
import org.telegram.messenger.DownloadController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.Components.DialogsBotsAdapter;
import org.telegram.ui.Components.Premium.GLIcon.DiamondSurfaceView;
import org.telegram.ui.Components.Reactions.AddReactionsSpan;
import org.telegram.ui.Components.Reactions.CustomEmojiReactionsWindow;
import org.telegram.ui.Components.Reactions.CustomReactionEditText;
import org.telegram.ui.Components.ReactionsContainerLayout;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Dictation.DictationAi;
import org.telegram.ui.Dictation.DictationAudio;
import org.telegram.ui.Dictation.DictationController;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.Dictation.DictationRecognizer;

public final /* synthetic */ class i51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i51(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((j51) obj2).e().onError(((ca5) obj).a);
                return;
            case 1:
                ((a51) obj2).onError(obj);
                return;
            case 2:
                p41 p41Var = (p41) obj;
                a51 a51Var = ((q51) obj2).f;
                if (a51Var != null) {
                    a51Var.onResult(p41Var);
                    return;
                } else {
                    em2.c("callback");
                    throw null;
                }
            case 3:
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24((a51) obj2, (Exception) obj);
                return;
            case 4:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12((a51) obj2, (ca5) obj);
                return;
            case 5:
                CustomEmojiReactionsWindow.f((CustomEmojiReactionsWindow) obj2, (ReactionsContainerLayout) obj);
                return;
            case 6:
                CustomReactionEditText.D((CustomReactionEditText) obj2, (AddReactionsSpan) obj);
                return;
            case 7:
                e71 e71Var = (e71) obj2;
                Runnable runnable = (Runnable) obj;
                Process.setThreadPriority(e71Var.c);
                StrictMode.ThreadPolicy threadPolicy = e71Var.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                runnable.run();
                return;
            case 8:
                ub1 ub1Var = (ub1) obj2;
                t02 t02Var = (t02) obj;
                vb1 vb1Var = ub1Var.d;
                if (vb1Var.w == 0 || ub1Var.c) {
                    return;
                }
                Looper looper = vb1Var.E;
                looper.getClass();
                ub1Var.b = vb1Var.b(looper, ub1Var.a, t02Var, false);
                vb1Var.t.add(ub1Var);
                return;
            case 9:
                jc1 jc1Var = (jc1) obj2;
                Uri uri = (Uri) obj;
                jc1Var.p = false;
                if (jc1Var.a.equals(jc1Var.t.z) || jc1Var.s) {
                    jc1Var.b(uri);
                    return;
                }
                return;
            case 10:
                ((rv6) ((se1) ((ni3) obj2).c).i).onVideoSizeChanged((uv6) obj);
                return;
            case 11:
                Callable callable = (Callable) obj2;
                ef1 ef1Var = (ef1) ((j53) obj).b;
                try {
                    ef1Var.k(callable.call());
                    return;
                } catch (Exception e) {
                    ef1Var.l(e);
                    return;
                }
            case 12:
                DialogsActivity.n0((DialogsActivity) obj2, (TLRPC.TL_attachMenuBot) obj);
                return;
            case 13:
                DialogsActivity.G((DialogsActivity) obj2, (String) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                DialogsActivity.I0((DialogsActivity) obj2, (BottomSheet[]) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                DialogsActivity.Q1((DialogsActivity) obj2, (ArrayList) obj);
                return;
            case 16:
                DialogsBotsAdapter.PopularBots.e((DialogsBotsAdapter.PopularBots) obj2, (TLObject) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                DialogsSearchAdapter.n((DialogsSearchAdapter) obj2, (View) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                DialogsSearchAdapter.v((DialogsSearchAdapter) obj2, (TLObject) obj);
                return;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                DialogsSearchAdapter.j((DialogsSearchAdapter) obj2, (StringBuilder) obj);
                return;
            case 20:
                DiamondSurfaceView.e((DiamondSurfaceView) obj2, (ArrayList) obj);
                return;
            case 21:
                DictationAi.c((DictationAi.Result) obj2, (TLRPC.TL_composedMessageWithAI) obj);
                return;
            case 22:
                DictationAudio.a((DictationAudio) obj2, (DictationAudio.LevelListener) obj);
                return;
            case 23:
                DictationController.F((DictationController) obj2, (DictationAi.Style) obj);
                return;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                DictationController.c((DictationController) obj2, (DictationRecognizer) obj);
                return;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                DictationController.I((Utilities.Callback) obj2, (DictationAi.Style) obj);
                return;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                DictationLid.g((byte[]) obj2, (Utilities.Callback) obj);
                return;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                DictationRecognizer.k((DictationRecognizer) obj2, (Runnable) obj);
                return;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((DispatchQueuePoolBackground) obj2).lambda$execute$0((DispatchQueue) obj);
                return;
            default:
                ((DownloadController) obj2).lambda$loadAutoDownloadConfig$1((TLObject) obj);
                return;
        }
    }
}
