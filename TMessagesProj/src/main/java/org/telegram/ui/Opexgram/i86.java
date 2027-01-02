package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.ui.Stories.recorder.StoryRecorder;

/* loaded from: classes4.dex */
public final /* synthetic */ class i86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ StoryRecorder b;

    public /* synthetic */ i86(StoryRecorder storyRecorder, byte b) {
        this.a = b;
        this.b = storyRecorder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        StoryRecorder storyRecorder = this.b;
        switch (b) {
            case 0:
                storyRecorder.createCameraView();
                break;
            case 1:
                storyRecorder.opex_lambda$initViews$24();
                break;
            case 2:
                storyRecorder.opex_lambda$toggleTheme$118();
                break;
            case 3:
                storyRecorder.opex_lambda$uploadInternal$62();
                break;
            case 4:
                storyRecorder.opex_lambda$getThanosEffect$115();
                break;
            case 5:
                storyRecorder.onCloseDone();
                break;
            case 6:
                storyRecorder.opex_lambda$onResumeInternal$108();
                break;
            case 7:
                storyRecorder.opex_lambda$destroyCameraView$105();
                break;
            case 8:
                storyRecorder.opex_lambda$destroyCameraView$106();
                break;
            case 9:
                storyRecorder.opex_lambda$onNavigateStart$78();
                break;
            case 10:
                storyRecorder.opex_lambda$onNavigateStart$79();
                break;
            case 11:
                storyRecorder.opex_lambda$createPhotoPaintView$86();
                break;
            case 12:
                storyRecorder.opex_lambda$createPhotoPaintView$87();
                break;
            case 13:
                storyRecorder.opex_lambda$onCloseDone$4();
                break;
            case 14:
                storyRecorder.opex_lambda$createGalleryListView$72();
                break;
            case 15:
                storyRecorder.opex_lambda$initViews$13();
                break;
            case 16:
                storyRecorder.opex_lambda$initViews$14();
                break;
            case 17:
                storyRecorder.opex_lambda$initViews$33();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                storyRecorder.opex_lambda$initViews$6();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                storyRecorder.createFilterPhotoView();
                break;
            case 20:
                storyRecorder.invalidateBlur();
                break;
            case 21:
                storyRecorder.opex_lambda$initViews$8();
                break;
            case 22:
                storyRecorder.opex_lambda$initViews$9();
                break;
            case 23:
                storyRecorder.onOpenDone();
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                storyRecorder.opex_lambda$processDone$50();
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                storyRecorder.opex_lambda$initViews$41();
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                storyRecorder.opex_lambda$showZoomControls$67();
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                storyRecorder.opex_lambda$showZoomControls$68();
                break;
            default:
                storyRecorder.openPremium();
                break;
        }
    }
}
