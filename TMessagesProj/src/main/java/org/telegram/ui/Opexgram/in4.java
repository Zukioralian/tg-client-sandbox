package org.telegram.ui.Opexgram;

import android.graphics.SurfaceTexture;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Business.QuickRepliesActivity;
import org.telegram.ui.Cells.UnconfirmedAuthHintCell;
import org.telegram.ui.Components.StickersAlert;
import org.telegram.ui.Components.TopicsSidePanel;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.RestrictedLanguagesSelectActivity;
import org.telegram.ui.RtmpStreamActivity;
import org.telegram.ui.SelectAnimatedEmojiDialog;

/* loaded from: classes3.dex */
public final /* synthetic */ class in4 implements Utilities.Callback {
    public final /* synthetic */ byte a;

    public /* synthetic */ in4(byte b) {
        this.a = b;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        switch (this.a) {
            case 0:
                ((BaseFragment) obj).presentFragment(new rl4());
                break;
            case 1:
                ((BaseFragment) obj).presentFragment(new cp4());
                break;
            case 2:
                ((BaseFragment) obj).presentFragment(new j84());
                break;
            case 3:
                ((BaseFragment) obj).presentFragment(new qe4());
                break;
            case 4:
                ((BaseFragment) obj).presentFragment(new qe4());
                break;
            case 5:
                ((BaseFragment) obj).presentFragment(new tk4());
                break;
            case 6:
                ((BaseFragment) obj).presentFragment(new tk4());
                break;
            case 7:
                ((BaseFragment) obj).presentFragment(new kj4());
                break;
            case 8:
                uf4.D(((Integer) obj).intValue());
                break;
            case 9:
                uf4.E(((Integer) obj).intValue());
                break;
            case 10:
                uf4.B(((Integer) obj).intValue());
                break;
            case 11:
                uf4.C(((Integer) obj).intValue());
                break;
            case 12:
                uf4.A(((Integer) obj).intValue());
                break;
            case 13:
                PhotoViewer.lambda$completeEmbedPipExpand$173((SurfaceTexture) obj);
                break;
            case 14:
                PhotoViewer.lambda$completePipExpand$174((SurfaceTexture) obj);
                break;
            case 15:
                ProfileActivity.lambda$checkCanSendStoryForPosting$53((Boolean) obj);
                break;
            case 16:
                QuickRepliesActivity.lambda$clearSelection$1((View) obj);
                break;
            case 17:
                RestrictedLanguagesSelectActivity.lambda$checkRestrictedLanguages$2((HashSet) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                RtmpStreamActivity.lambda$new$1((Boolean) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                SelectAnimatedEmojiDialog.lambda$setEnterAnimationInProgress$40((View) obj);
                break;
            case 20:
                SendMessagesHelper.lambda$sendCallback$42((String) obj);
                break;
            case 21:
                StickersAlert.lambda$disableEditMode$51((View) obj);
                break;
            case 22:
                StickersAlert.lambda$enableEditMode$49((View) obj);
                break;
            case 23:
                TopicsSidePanel.lambda$new$5((View) obj);
                break;
            default:
                UnconfirmedAuthHintCell.lambda$set$1((ArrayList) obj);
                break;
        }
    }
}
