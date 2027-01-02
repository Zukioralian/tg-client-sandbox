package org.telegram.ui.Opexgram;

import android.graphics.Bitmap;
import androidx.car.app.navigation.model.Maneuver;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Stories.recorder.CollageLayout;
import org.telegram.ui.Stories.recorder.QRScanner;
import org.telegram.ui.Stories.recorder.StoryPrivacyBottomSheet;
import org.telegram.ui.Stories.recorder.StoryRecorder;

/* loaded from: classes4.dex */
public final /* synthetic */ class j86 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ StoryRecorder b;

    public /* synthetic */ j86(StoryRecorder storyRecorder, byte b) {
        this.a = b;
        this.b = storyRecorder;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        StoryRecorder storyRecorder = this.b;
        switch (b) {
            case 0:
                storyRecorder.opex_lambda$initViews$22((Float) obj);
                break;
            case 1:
                storyRecorder.opex_lambda$initViews$23((Float) obj);
                break;
            case 2:
                storyRecorder.opex_lambda$initViews$40((Bitmap) obj);
                break;
            case 3:
                storyRecorder.opex_lambda$createCameraView$101((QRScanner.Detected) obj);
                break;
            case 4:
                storyRecorder.opex_lambda$initViews$11((Integer) obj);
                break;
            case 5:
                storyRecorder.showPremiumPeriodBulletin(((Integer) obj).intValue());
                break;
            case 6:
                storyRecorder.opex_lambda$initViews$12((Boolean) obj);
                break;
            case 7:
                storyRecorder.opex_lambda$initViews$18((Runnable) obj);
                break;
            case 8:
                storyRecorder.opex_lambda$initViews$29((CollageLayout) obj);
                break;
            case 9:
                storyRecorder.opex_lambda$initViews$35((Utilities.Callback) obj);
                break;
            case 10:
                storyRecorder.opex_lambda$initViews$36((Integer) obj);
                break;
            case 11:
                storyRecorder.opex_lambda$initViews$37((Float) obj);
                break;
            case 12:
                storyRecorder.opex_lambda$initViews$43((Integer) obj);
                break;
            case 13:
                storyRecorder.opex_lambda$initViews$10((Integer) obj);
                break;
            case 14:
                storyRecorder.opex_lambda$processDone$44((StoryPrivacyBottomSheet.StoryPrivacy) obj);
                break;
            case 15:
                storyRecorder.opex_lambda$processDone$45((TLRPC.InputPeer) obj);
                break;
            case 16:
                storyRecorder.opex_lambda$processDone$46((HashSet) obj);
                break;
            case 17:
                storyRecorder.opex_lambda$processDone$49((Bitmap) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                storyRecorder.opex_lambda$startLive$52((StoryPrivacyBottomSheet.StoryPrivacy) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                storyRecorder.opex_lambda$startLive$53((TLRPC.InputPeer) obj);
                break;
            default:
                storyRecorder.opex_lambda$initViews$16((TLRPC.InputPeer) obj);
                break;
        }
    }
}
