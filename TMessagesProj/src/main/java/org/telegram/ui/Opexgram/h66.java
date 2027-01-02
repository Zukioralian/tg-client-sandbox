package org.telegram.ui.Opexgram;
import android.graphics.drawable.Drawable;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.TelegramMediaSession;
import org.telegram.messenger.TranslateController;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.messenger.voip.render.TextureViewRenderer;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextSelectionHelper;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.Paint.Views.StickerMakerView;
import org.telegram.ui.Components.Paint.Views.TextPaintView;
import org.telegram.ui.Components.StorageDiagramView;
import org.telegram.ui.Components.SuggestEmojiView;
import org.telegram.ui.Components.SwipeGestureSettingsView;
import org.telegram.ui.Components.TextSelectionHint;
import org.telegram.ui.Components.ThemeSmallPreviewView;
import org.telegram.ui.Components.Tooltip;
import org.telegram.ui.Components.TopicSeparator.Cell;
import org.telegram.ui.Components.TranslateAlert3;
import org.telegram.ui.Components.TranslateButton;
import org.telegram.ui.Components.TypingDotsDrawable;
import org.telegram.ui.Stories.StoriesIntro;
import org.telegram.ui.Stories.StoryContainsEmojiButton;
import org.telegram.ui.Stories.StoryMediaAreasView;
import org.telegram.ui.Stories.recorder.DraftsController;
import org.telegram.ui.Stories.recorder.StoryPrivacyBottomSheet;
import org.telegram.ui.Stories.recorder.StoryRecorder;
import org.telegram.ui.TON.TONIntroActivity;
import org.telegram.ui.TopicCreateFragment;
import org.telegram.ui.Wallet.TransactionCell;

public final /* synthetic */ class h66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h66(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                StickerMakerView.opex_lambda$afterUploadingMedia$23((StickerMakerView.StickerUploader) obj);
                break;
            case 1:
                ((StorageDiagramView) obj).onAvatarClick();
                break;
            case 2:
                ((DraftsController) obj).cleanup();
                break;
            case 3:
                StoriesIntro.a((StoriesIntro) obj);
                break;
            case 4:
                ((LinkSpanDrawable.LinkCollector) obj).clear();
                break;
            case 5:
                ((StoryContainsEmojiButton) obj).requestLayout();
                break;
            case 6:
                StoryMediaAreasView.a((StoryMediaAreasView) obj);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                StoryMediaAreasView.AreaView.a((StoryMediaAreasView.AreaView) obj);
                break;
            case 8:
                StoryPrivacyBottomSheet.SearchUsersCell.SpansContainer.a((StoryPrivacyBottomSheet.SearchUsersCell.SpansContainer) obj);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                ((StoryRecorder.WindowView) obj).cancelGestures();
                break;
            case 10:
                ((SuggestEmojiView) obj).update();
                break;
            case 11:
                ((OpexgramSwipeOverlay) obj).n();
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ((SwipeGestureSettingsView) obj).opex_lambda$swapIcons$2();
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                TONIntroActivity.F((TONIntroActivity) obj);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                TelegramMediaSession.c((TelegramMediaSession) obj);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                ((TextPaintView) obj).opex_lambda$beginEditing$0();
                break;
            case 16:
                TextSelectionHelper.a((TextSelectionHelper) obj);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                ((TextSelectionHint) obj).hideInternal();
                break;
            case 18:
                ((CountDownLatch) obj).countDown();
                break;
            case 19:
                TextureViewRenderer.TextureEglRenderer.k((TextureViewRenderer.TextureEglRenderer) obj);
                break;
            case 20:
                Theme.f((Drawable) obj);
                break;
            case 21:
                ((ThemeSmallPreviewView) obj).opex_lambda$playEmojiAnimation$5();
                break;
            case 22:
                ((Tooltip) obj).opex_lambda$new$0();
                break;
            case 23:
                TopicCreateFragment.g((TopicCreateFragment) obj);
                break;
            case 24:
                ((Cell) obj).opex_lambda$new$0();
                break;
            case 25:
                TransactionCell.a((TransactionCell) obj);
                break;
            case 26:
                ((TranslateAlert3.Text) obj).opex_lambda$set$0();
                break;
            case 27:
                ((TranslateButton) obj).opex_lambda$onMenuClick$7();
                break;
            case 28:
                TranslateController.c((TranslateController) obj);
                break;
            default:
                ((TypingDotsDrawable) obj).checkUpdate();
                break;
        }
    }
}
