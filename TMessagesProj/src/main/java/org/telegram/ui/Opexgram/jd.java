package org.telegram.ui.Opexgram;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.Business.QuickRepliesActivity;
import org.telegram.ui.Cells.ChatActionCell;
import org.telegram.ui.Cells.FeedPromptCell;
import org.telegram.ui.Charts.BaseChartView;
import org.telegram.ui.Charts.PieChartView;
import org.telegram.ui.Charts.PieChartViewData;
import org.telegram.ui.Charts.view_data.ChartBottomSignatureData;
import org.telegram.ui.Charts.view_data.ChartHorizontalLinesData;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.ChatEditActivity;
import org.telegram.ui.Components.AudioPlayerAlert;
import org.telegram.ui.Components.ChatAttachAlert;
import org.telegram.ui.Components.EllipsizeSpanAnimator;
import org.telegram.ui.Components.Forum.ForumBubbleDrawable;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Paint.Views.ReactionWidgetEntityView;
import org.telegram.ui.Components.Reactions.CustomEmojiReactionsWindow;
import org.telegram.ui.Components.StorageDiagramView;
import org.telegram.ui.Components.VideoPlayer;
import org.telegram.ui.Components.voip.GroupCallMiniTextureView;
import org.telegram.ui.Components.voip.GroupCallRenderersContainer;
import org.telegram.ui.Components.voip.VoIPBackgroundProvider;
import org.telegram.ui.Components.voip.VoIPStatusTextView;
import org.telegram.ui.Components.voip.VoIpGradientLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.RecyclerListViewScroller;
import org.telegram.ui.Stars.SuperRipple;
import org.telegram.ui.Stories.DialogStoriesCell;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.recyclerview.ChatListItemAnimator;

public final /* synthetic */ class jd implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jd(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                AndroidUtilities.u((AndroidUtilities.IntColorCallback) obj2, (Window) obj, valueAnimator);
                break;
            case 1:
                AudioPlayerAlert.k1((AudioPlayerAlert) obj2, (m43) obj, valueAnimator);
                break;
            case 2:
                ((BaseChartView) obj2).opex_lambda$setMaxMinValue$2((ChartHorizontalLinesData) obj, valueAnimator);
                break;
            case 3:
                ((BaseChartView) obj2).opex_lambda$updateDates$3((ChartBottomSignatureData) obj, valueAnimator);
                break;
            case 4:
                ((ChatActivity) obj2).opex_lambda$onCustomTransitionAnimation$441((ChatActivity) obj, valueAnimator);
                break;
            case 5:
                ChatAttachAlert.l0((ChatAttachAlert) obj2, (ChatAttachAlert.AttachAlertLayout) obj, valueAnimator);
                break;
            case 6:
                ((ChatEditActivity) obj2).opex_lambda$updateHistoryShow$69((ArrayList) obj, valueAnimator);
                break;
            case 7:
                ChatListItemAnimator.j((ChatActionCell.TransitionParams) obj2, (ChatActionCell) obj, valueAnimator);
                break;
            case 8:
                CustomEmojiReactionsWindow.c((CustomEmojiReactionsWindow) obj2, (ArrayList) obj, valueAnimator);
                break;
            case 9:
                DialogStoriesCell.StoryCell.a((DialogStoriesCell.StoryCell) obj2, (View) obj, valueAnimator);
                break;
            case 10:
                EllipsizeSpanAnimator.a((EllipsizeSpanAnimator) obj2, (EllipsizeSpanAnimator.TextAlphaSpan) obj, valueAnimator);
                break;
            case 11:
                ((FeedPromptCell) obj2).opex_lambda$updateInPlace$7((HashSet) obj, valueAnimator);
                break;
            case 12:
                ((FeedPromptCell) obj2).opex_lambda$foldAway$2((kb) obj, valueAnimator);
                break;
            case PushListenerController.PUSH_TYPE_HUAWEI /* 13 */:
                ForumBubbleDrawable.a((ForumBubbleDrawable) obj2, (int[]) obj, valueAnimator);
                break;
            case 14:
                ((h52) obj).d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ((i52) obj2).a();
                break;
            case 15:
                GroupCallRenderersContainer.c((GroupCallRenderersContainer) obj2, (GroupCallMiniTextureView) obj, valueAnimator);
                break;
            case 16:
                ItemOptions.w((ItemOptions) obj2, (RectF) obj, valueAnimator);
                break;
            case 17:
                ActionBar actionBar = (ActionBar) obj;
                ((i73) obj2).g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable background = actionBar.getBackground();
                if (background == null || (background instanceof ColorDrawable)) {
                    actionBar.setBackgroundColor(actionBar.getBackgroundColor());
                    break;
                }
                break;
            case 18:
                MediaController.n((MediaController) obj2, (VideoPlayer) obj, valueAnimator);
                break;
            case 19:
                ((PhotoViewer) obj2).opex_lambda$checkChangedTextureView$4((View) obj, valueAnimator);
                break;
            case 20:
                ((PieChartView) obj2).opex_lambda$updateCharValues$0((PieChartViewData) obj, valueAnimator);
                break;
            case 21:
                ProfileStoriesView.a((ProfileStoriesView) obj2, (boolean[]) obj, valueAnimator);
                break;
            case 22:
                QuickRepliesActivity.opex_lambda$openRenameReplyAlert$2((TextView) obj2, (TextView) obj, valueAnimator);
                break;
            case 23:
                ReactionWidgetEntityView.O((ReactionWidgetEntityView) obj2, (boolean[]) obj, valueAnimator);
                break;
            case 24:
                ((RecyclerListViewScroller) obj2).opex_lambda$smoothScrollBy$0((int[]) obj, valueAnimator);
                break;
            case 25:
                StorageDiagramView.a((StorageDiagramView) obj2, (StorageDiagramView.ClearViewData[]) obj, valueAnimator);
                break;
            case 26:
                SuperRipple.a((SuperRipple) obj2, (SuperRipple.Effect) obj, valueAnimator);
                break;
            case 27:
                ((View) ((n67) ((a76) obj2).b).d.getParent()).invalidate();
                break;
            case 28:
                VoIPStatusTextView.a((View) obj2, (View) obj, valueAnimator);
                break;
            default:
                VoIpGradientLayout.c((VoIpGradientLayout) obj2, (VoIPBackgroundProvider) obj, valueAnimator);
                break;
        }
    }
}
