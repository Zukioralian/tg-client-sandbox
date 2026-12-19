package org.telegram.ui.Opexgram;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories$StoryItem;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ChatActivityEnterView;

public final class jp4 implements ChatActivityEnterView.ChatActivityEnterViewDelegate {
    public final void bottomPanelTranslationYChanged(float f) {
    }

    public final boolean checkCanRemoveRestrictionsByBoosts() {
        return false;
    }

    public final void didPressStreamingStop() {
    }

    public final void didPressSuggestionButton() {
    }

    public final int getContentViewHeight() {
        return 0;
    }

    public final TLRPC.Peer getDefaultSendAs() {
        return null;
    }

    public final ChatActivity.ReplyQuote getReplyQuote() {
        return null;
    }

    public final TL_stories$StoryItem getReplyToStory() {
        return null;
    }

    public final TLRPC.TL_channels_sendAsPeers getSendAsPeers() {
        return null;
    }

    public final boolean hasForwardingMessages() {
        return false;
    }

    public final boolean hasScheduledMessages() {
        return true;
    }

    public final boolean isVideoRecordingPaused() {
        return false;
    }

    public final int measureKeyboardHeight() {
        return 0;
    }

    public final void onContextMenuClose() {
    }

    public final void onContextMenuOpen() {
    }

    public final void onEditTextScroll() {
    }

    public final void onEmojiViewTabChanged() {
    }

    public final void onKeyboardRequested() {
    }

    public final void onTrendingStickersShowed(boolean z) {
    }

    public final boolean onceVoiceAvailable() {
        return false;
    }

    public final void openScheduledMessages() {
    }

    public final void prepareMessageSending() {
    }

    public final void scrollToSendingMessage() {
    }

    public final boolean setDefaultSendAs(long j, long j2) {
        return false;
    }

    public final void needStartRecordAudio(int i) {
    }

    public final void onMessageEditEnd(boolean z) {
    }

    public final void onStickersTab(boolean z) {
    }

    public final void onSwitchRecordMode(boolean z) {
    }

    public final void onTextSpansChanged(CharSequence charSequence) {
    }

    public final void onWindowSizeChanged(int i) {
    }

    public final void didPressAttachButton() {
    }

    public final void needSendTyping() {
    }

    public final void needShowMediaBanHint() {
    }

    public final void onAttachButtonHidden() {
    }

    public final void onAttachButtonShow() {
    }

    public final void onAudioVideoInterfaceUpdated() {
    }

    public final void onPreAudioVideoRecord() {
    }

    public final void onSendLongClick() {
    }

    public final void onStickersExpandedChange() {
    }

    public final void toggleVideoRecordingPause() {
    }

    public final void needChangeVideoPreviewState(int i, float f) {
    }

    public final void onTextSelectionChanged(int i, int i2) {
    }

    public final void onTextChanged(CharSequence charSequence, boolean z, boolean z2) {
    }

    public final void onUpdateSlowModeButton(View view, boolean z, CharSequence charSequence) {
    }

    public final void onMessageSend(CharSequence charSequence, boolean z, int i, int i2, long j) {
    }

    public final void needStartRecordVideo(int i, boolean z, int i2, int i3, int i4, long j, long j2) {
    }
}
