package org.telegram.ui.Opexgram;
import org.telegram.messenger.BotInlineKeyboard;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.BotInlineKeyboard.ButtonCustom;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tlgen.*;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Cells.TextSelectionHelper;
import org.telegram.ui.Components.AnimatedEmojiSpan;
import org.telegram.ui.Components.chat.ChatActivityDraftMessageMeasureController;
import org.telegram.ui.PinchToZoomHelper;

public final class j75 implements ChatMessageCell.ChatMessageCellDelegate {
    public final /* synthetic */ r75 a;

    public j75(r75 r75Var) {
        this.a = r75Var;
    }

    public final boolean allowAddPollOptions() {
        return false;
    }

    public final boolean canDrawOutboundsContent() {
        return true;
    }

    public final boolean canPerformActions() {
        return false;
    }

    public final boolean canPerformReply() {
        return false;
    }

    public final boolean canSaveRichDocument(ChatMessageCell chatMessageCell) {
        return false;
    }

    public final boolean canToggleRichMessageCheckbox(ChatMessageCell chatMessageCell) {
        return false;
    }

    public final void didLongPress(ChatMessageCell chatMessageCell, float f, float f2) {
    }

    public final void didLongPressBotButton(ChatMessageCell chatMessageCell, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    public final boolean didLongPressChannelAvatar(ChatMessageCell chatMessageCell, TLGen_Chat chat, int i, float f, float f2) {
        return false;
    }

    public final void didLongPressCustomBotButton(ChatMessageCell chatMessageCell, BotInlineKeyboard.ButtonCustom botInlineKeyboard$ButtonCustom) {
    }

    public final boolean didLongPressPollOption(ChatMessageCell chatMessageCell, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final boolean didLongPressToDoButton(ChatMessageCell chatMessageCell, TLGen_TodoItem todoItem) {
        return false;
    }

    public final boolean didLongPressUserAvatar(ChatMessageCell chatMessageCell, TLGen_User user, float f, float f2) {
        return false;
    }

    public final void didPressAboutRevenueSharingAds() {
    }

    public final void didPressAddPollOptionButton(ChatMessageCell chatMessageCell) {
    }

    public final void didPressAdmin(ChatMessageCell chatMessageCell) {
    }

    public final boolean didPressAnimatedEmoji(ChatMessageCell chatMessageCell, AnimatedEmojiSpan animatedEmojiSpan) {
        return false;
    }

    public final void didPressAppUpdateButton() {
    }

    public final void didPressBoostCounter(ChatMessageCell chatMessageCell) {
    }

    public final void didPressBotButton(ChatMessageCell chatMessageCell, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    public final void didPressCancelSendButton(ChatMessageCell chatMessageCell) {
    }

    public final void didPressChannelAvatar(ChatMessageCell chatMessageCell, TLGen_Chat chat, int i, float f, float f2, boolean z) {
    }

    public final void didPressChannelRecommendation(ChatMessageCell chatMessageCell, TLObject tLObject, boolean z) {
    }

    public final void didPressChannelRecommendationsClose(ChatMessageCell chatMessageCell) {
    }

    public final void didPressCodeCopy(ChatMessageCell chatMessageCell, MessageObject.TextLayoutBlock textLayoutBlock) {
    }

    public final void didPressCommentButton(ChatMessageCell chatMessageCell) {
    }

    public final void didPressCustomBotButton(ChatMessageCell chatMessageCell, BotInlineKeyboard.ButtonCustom botInlineKeyboard$ButtonCustom) {
    }

    public final void didPressEffect(ChatMessageCell chatMessageCell) {
    }

    public final void didPressExtendedMediaPreview(ChatMessageCell chatMessageCell, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    public final void didPressFactCheck(ChatMessageCell chatMessageCell) {
    }

    public final void didPressFactCheckWhat(ChatMessageCell chatMessageCell, int i, int i2) {
    }

    public final void didPressGiveawayChatButton(ChatMessageCell chatMessageCell, int i) {
    }

    public final void didPressGroupImage(ChatMessageCell chatMessageCell, ImageReceiver imageReceiver, TLGen_MessageExtendedMedia messageExtendedMedia, float f, float f2) {
    }

    public final void didPressHiddenForward(ChatMessageCell chatMessageCell) {
    }

    public final void didPressHint(ChatMessageCell chatMessageCell, int i) {
    }

    public final void didPressImage(ChatMessageCell chatMessageCell, float f, float f2, boolean z) {
    }

    public final void didPressInstantButton(ChatMessageCell chatMessageCell, int i) {
    }

    public final void didPressMoreChannelRecommendations(ChatMessageCell chatMessageCell) {
    }

    public final void didPressOther(ChatMessageCell chatMessageCell, float f, float f2) {
    }

    public final void didPressPollMedia(ChatMessageCell chatMessageCell, ImageReceiver imageReceiver, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, float f, float f2, int i) {
    }

    public final void didPressReaction(ChatMessageCell chatMessageCell, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    public final void didPressReplyMessage(ChatMessageCell chatMessageCell, int i, float f, float f2, boolean z) {
    }

    public final void didPressRevealSensitiveContent(ChatMessageCell chatMessageCell) {
    }

    public final void didPressRichCodeCopy(ChatMessageCell chatMessageCell, String str, String str2) {
    }

    public final void didPressRichDocumentOptions(ChatMessageCell chatMessageCell, TLRPC.Document document, RectF rectF) {
    }

    public final void didPressShowMore(ChatMessageCell chatMessageCell) {
    }

    public final void didPressSideButton(ChatMessageCell chatMessageCell) {
    }

    public final void didPressSponsoredClose(ChatMessageCell chatMessageCell) {
    }

    public final void didPressSponsoredInfo(ChatMessageCell chatMessageCell, float f, float f2) {
    }

    public final void didPressSummarize(ChatMessageCell chatMessageCell, boolean z) {
    }

    public final void didPressTime(ChatMessageCell chatMessageCell) {
    }

    public final boolean didPressToDoButton(ChatMessageCell chatMessageCell, TLGen_TodoItem todoItem, boolean z) {
        return false;
    }

    public final void didPressUrl(ChatMessageCell chatMessageCell, CharacterStyle characterStyle, boolean z) {
    }

    public final void didPressUserAvatar(ChatMessageCell chatMessageCell, TLGen_User user, float f, float f2, boolean z) {
    }

    public final void didPressUserStatus(ChatMessageCell chatMessageCell, TLGen_User user, TLRPC.Document document, String str) {
    }

    public final void didPressViaBot(ChatMessageCell chatMessageCell, String str) {
    }

    public final void didPressViaBotNotInline(ChatMessageCell chatMessageCell, long j) {
    }

    public final void didPressVoteButtons(ChatMessageCell chatMessageCell, ArrayList arrayList, int i, int i2, int i3) {
    }

    public final /* synthetic */ void didPressWebPage(ChatMessageCell chatMessageCell, TLGen_WebPage webPage, String str, boolean z) {
        w80.a(chatMessageCell, str);
    }

    public final void didQuickShareEnd(ChatMessageCell chatMessageCell, float f, float f2) {
    }

    public final void didQuickShareMove(ChatMessageCell chatMessageCell, float f, float f2) {
    }

    public final void didQuickShareStart(ChatMessageCell chatMessageCell, float f, float f2) {
    }

    public final void didStartVideoStream(MessageObject messageObject) {
    }

    public final void didTogglePollPreview(ChatMessageCell chatMessageCell) {
    }

    public final void didToggleRichMessageCheckbox(ChatMessageCell chatMessageCell, boolean z, Runnable runnable) {
    }

    public final /* synthetic */ boolean doNotShowLoadingReply(MessageObject messageObject) {
        return w80.b(messageObject);
    }

    public final void drawPollMode(Canvas canvas, ChatMessageCell chatMessageCell) {
    }

    public final void forceUpdate(ChatMessageCell chatMessageCell, boolean z) {
    }

    public final void forceUpdateNoAnimation(ChatMessageCell chatMessageCell, boolean z) {
    }

    public final int getAddPollOptionInputFieldHeight(ChatMessageCell chatMessageCell) {
        return 0;
    }

    public final String getAdminRank(long j) {
        r75 r75Var = this.a;
        long a = r75Var.a();
        if (a == 0) {
            return null;
        }
        return MessagesController.getInstance(r75Var.c).getAdminRank(a, j);
    }

    public final int getChatMode() {
        return 0;
    }

    public final ChatActivityDraftMessageMeasureController getDraftMessageMeasureController() {
        return null;
    }

    public final PinchToZoomHelper getPinchToZoomHelper() {
        return null;
    }

    public final String getProgressLoadingBotButtonUrl(ChatMessageCell chatMessageCell) {
        return null;
    }

    public final CharacterStyle getProgressLoadingLink(ChatMessageCell chatMessageCell) {
        return null;
    }

    public final TextSelectionHelper.ChatListTextSelectionHelper getTextSelectionHelper() {
        return null;
    }

    public final boolean hasSelectedMessages() {
        return false;
    }

    public final boolean isAdmin(long j) {
        r75 r75Var = this.a;
        long a = r75Var.a();
        return a != 0 && MessagesController.getInstance(r75Var.c).isAdmin(a, j);
    }

    public final boolean isLandscape() {
        Point point = AndroidUtilities.displaySize;
        return point.x > point.y;
    }

    public final boolean isOwner(long j) {
        r75 r75Var = this.a;
        long a = r75Var.a();
        return a != 0 && MessagesController.getInstance(r75Var.c).isOwner(a, j);
    }

    public final boolean isProgressLoading(ChatMessageCell chatMessageCell, int i) {
        return false;
    }

    public final boolean isReplyOrSelf() {
        return false;
    }

    public final boolean keyboardIsOpened() {
        return false;
    }

    public final void needOpenWebView(MessageObject messageObject, String str, String str2, String str3, String str4, int i, int i2) {
    }

    public final boolean needPlayMessage(ChatMessageCell chatMessageCell, MessageObject messageObject, boolean z) {
        return false;
    }

    public final void needReloadPolls() {
    }

    public final void needShowPremiumBulletin(int i) {
    }

    public final boolean onAccessibilityAction(int i, Bundle bundle) {
        return false;
    }

    public final void onDiceFinished() {
    }

    public final boolean openArticlePhoto(ChatMessageCell chatMessageCell, TL_iv.PageBlock pageBlock) {
        return false;
    }

    public final void setShouldNotRepeatSticker(MessageObject messageObject) {
    }

    public final boolean shouldDrawThreadProgress(ChatMessageCell chatMessageCell, boolean z) {
        return false;
    }

    public final boolean shouldRepeatSticker(MessageObject messageObject) {
        return false;
    }

    public final void videoTimerReached() {
    }

    public final void forceUpdate(ChatMessageCell chatMessageCell, boolean z, boolean z2) {
    }

    public final void forceUpdateNoAnimation(ChatMessageCell chatMessageCell, boolean z, boolean z2) {
    }
}
