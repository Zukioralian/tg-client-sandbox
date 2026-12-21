package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.os.Build;
import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.AccountInstance;
import org.telegram.messenger.utils.CountdownTimer;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.Adapters.DialogsAdapter;
import org.telegram.ui.Cells.ActiveGiftAuctionsHintCell;
import org.telegram.ui.Cells.DialogsHintCell;
import org.telegram.ui.Cells.EditEmojiTextCell;
import org.telegram.ui.Cells.UnconfirmedAuthHintCell;
import org.telegram.ui.Components.DialogsActivityStatusLayout;
import org.telegram.ui.Components.DialogsChannelsAdapter;
import org.telegram.ui.Components.EditTextEmoji;
import org.telegram.ui.Components.poll.sheets.CountrySelectBottomSheet;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.Dictation.DictationAi;
import org.telegram.ui.EditWidgetActivity;
import org.telegram.ui.EmojiAnimationsOverlay;
import org.telegram.ui.Stories.DialogStoriesCell;
import org.telegram.ui.Stories.recorder.CropInlineEditor;
import org.telegram.ui.Stories.recorder.DraftSavedHint;
import org.webrtc.EglBase;
import org.webrtc.EglBase10Impl;
import org.webrtc.EglBase14Impl;
import org.webrtc.EglRenderer;

public final /* synthetic */ class i31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i31(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lx5 lx5Var;
        gs1 gs1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                CountdownTimer.a((CountdownTimer) obj);
                break;
            case 1:
                CountrySelectBottomSheet.u0((CountrySelectBottomSheet) obj);
                break;
            case 2:
                ((j51) obj).e().onError(new e62("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 3:
                CropInlineEditor.c((CropInlineEditor) obj);
                break;
            case 4:
                ((ValueAnimator) obj).start();
                break;
            case 5:
                xa1 xa1Var = (xa1) obj;
                wc G = xa1Var.G();
                xa1Var.L(G, 1028, new ta1(G, (byte) 7));
                xa1Var.f.d();
                break;
            case 6:
                eb1 eb1Var = (eb1) obj;
                if (eb1Var.f0 >= 300000) {
                    eb1Var.p.l();
                    eb1Var.f0 = 0L;
                    break;
                }
                break;
            case 7:
                ub1 ub1Var = (ub1) obj;
                if (!ub1Var.c) {
                    dl1 dl1Var = ub1Var.b;
                    if (dl1Var != null) {
                        dl1Var.c(ub1Var.a);
                    }
                    ub1Var.d.t.remove(ub1Var);
                    ub1Var.c = true;
                    break;
                }
                break;
            case 8:
                ((sb1) obj).c(null);
                break;
            case 9:
                oe1 oe1Var = (oe1) obj;
                if (oe1Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (lx5Var = oe1Var.i) != null && lx5Var.b && (gs1Var = oe1Var.a) != null) {
                    gs1Var.h.c(10, null).b();
                    break;
                }
                break;
            case 10:
                ((se1) obj).i.h();
                break;
            case 11:
                DialogStoriesCell.StoryCell.c((DialogStoriesCell.StoryCell) obj);
                break;
            case 12:
                DialogsActivity.h1((BottomSheet[]) obj);
                break;
            case 13:
                DialogsActivity.Z((AccountInstance) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                ((DialogsHintCell) obj).updateColors();
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                ((UnconfirmedAuthHintCell) obj).updateColors();
                break;
            case 16:
                ((ActiveGiftAuctionsHintCell) obj).updateColors();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                DialogsActivityStatusLayout.a((DialogsActivityStatusLayout) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                DialogsAdapter.DialogsPreloader.a((DialogsAdapter.DialogsPreloader) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                DialogsChannelsAdapter.g((DialogsChannelsAdapter) obj);
                break;
            case 20:
                DictationAi.a((DictationAi.Result) obj);
                break;
            case 21:
                DraftSavedHint.a((DraftSavedHint) obj);
                break;
            case 22:
                EditEmojiTextCell.a((EditEmojiTextCell) obj);
                break;
            case 23:
                ((EditTextEmoji) obj).clearHostKeyboardWait();
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                ((EditWidgetActivity) obj).removeSelfFromStack();
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                EglBase10Impl.EglConnection.b((EglBase10Impl.EglConnection) obj);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                EglBase14Impl.EglConnection.a((EglBase14Impl.EglConnection) obj);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                EglRenderer.h((EglRenderer) obj);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                ((EglBase.EglConnection) obj).release();
                break;
            default:
                EmojiAnimationsOverlay.d((EmojiAnimationsOverlay) obj);
                break;
        }
    }
}
