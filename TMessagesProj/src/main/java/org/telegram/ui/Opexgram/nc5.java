package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.SvgHelper;
import org.telegram.messenger.simbinding.SimBindController;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.Paint.Views.StickerMakerView;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.Components.StickersDialogs;
import org.telegram.ui.Components.TextPaintImageReceiverSpan;
import org.telegram.ui.Components.TopicsTabsView;
import org.telegram.ui.Components.voip.RtmpStreamPipContent;
import org.telegram.ui.ReportBottomSheet;
import org.telegram.ui.StakedDiceSheet;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.StealthModeAlert;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.recorder.StoryRecorder;
import org.telegram.ui.ThemePreviewActivity;
import org.telegram.ui.TopicsFragment;

/* loaded from: classes3.dex */
public final /* synthetic */ class nc5 implements Runnable {
    public final /* synthetic */ byte a;

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ReportBottomSheet.lambda$open$6();
                break;
            case 1:
                break;
            case 2:
                RtmpStreamPipContent.update();
                break;
            case 3:
                RtmpStreamPipContent.lambda$notifyVisibility$1();
                break;
            case 4:
                ShareAlert.lambda$showPremiumBlockedToast$21();
                break;
            case 5:
                SharedConfig.saveConfig();
                break;
            case 6:
                SharedConfig.lambda$checkSaveToGalleryFiles$5();
                break;
            case 7:
                SharedConfig.lambda$checkSdCard$2();
                break;
            case 8:
                SharedConfig.lambda$checkSdCard$0();
                break;
            case 9:
                SimBindController.lambda$ensureSimListener$7();
                break;
            case 10:
                SimBindController.lambda$dispatchSimEvent$8();
                break;
            case 11:
                StakedDiceSheet.lambda$new$5();
                break;
            case 12:
                StarGiftSheet.lambda$initTONTransfer$200();
                break;
            case 13:
                StarGiftSheet.lambda$deleteGift$118();
                break;
            case 14:
                StarGiftSheet.CraftTopView.lambda$playAnimation$10();
                break;
            case 15:
                StarsController.lambda$showStarsTopupInternal$24();
                break;
            case 16:
                StarsController.lambda$showStarsTopupInternal$25();
                break;
            case 17:
                StealthModeAlert.lambda$new$1();
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                StickerMakerView.lambda$afterUploadingMedia$16();
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                StickersDialogs.lambda$showDeleteForEveryOneDialog$5();
                break;
            case 20:
                StoriesController.lambda$processAllStoriesResponse$9();
                break;
            case 21:
                StoriesController.StoriesList.lambda$updatePinnedOrder$16();
                break;
            case 22:
                StoriesController.StoriesList.lambda$updatePinned$14();
                break;
            case 23:
                StoryRecorder.lambda$initViews$30();
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                SvgHelper.SvgDrawable.shiftRunnable = null;
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                TextPaintImageReceiverSpan.lambda$new$2();
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                ThemePreviewActivity.lambda$applyWallpaperBackground$22();
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                Theme.setChangingWallpaper(false);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                TopicsFragment.lambda$onDialogAnimationFinished$11();
                break;
            default:
                TopicsTabsView.lambda$showTopicOptions$16();
                break;
        }
    }

    public /* synthetic */ nc5(byte b) {
        this.a = b;
    }
}
