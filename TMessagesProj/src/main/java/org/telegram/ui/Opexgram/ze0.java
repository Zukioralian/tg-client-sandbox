package org.telegram.ui.Opexgram;

import android.view.View;
import org.telegram.messenger.ChannelBoostsController;
import org.telegram.messenger.MessageSuggestionParams;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ChatActivity;

/* loaded from: classes3.dex */
public final /* synthetic */ class ze0 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivity b;

    public /* synthetic */ ze0(ChatActivity chatActivity, byte b) {
        this.a = b;
        this.b = chatActivity;
    }

    @Override // org.telegram.messenger.Utilities.Callback
    public final void run(Object obj) {
        byte b = this.a;
        ChatActivity chatActivity = this.b;
        switch (b) {
            case 0:
                chatActivity.lambda$showSuggestionOfferForEditMessage$403((MessageSuggestionParams) obj);
                break;
            case 1:
                chatActivity.lambda$opexgramPageUp$142((Integer) obj);
                break;
            case 2:
                chatActivity.lambda$createView$78((Boolean) obj);
                break;
            case 3:
            case 12:
                chatActivity.showFieldPanelForSuggestionParams((MessageSuggestionParams) obj);
                break;
            case 4:
                chatActivity.lambda$openHashtagSearch$414((String) obj);
                break;
            case 5:
                chatActivity.lambda$didReceivedNotification4$211((TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 6:
                chatActivity.lambda$opexgramJumpToStart$143((Integer) obj);
                break;
            case 7:
                chatActivity.lambda$createTopicsTabs$107((View) obj);
                break;
            case 8:
                chatActivity.lambda$processSelectedOption$361((Boolean) obj);
                break;
            case 9:
                chatActivity.lambda$didReceivedNotification4$210((ChannelBoostsController.CanApplyBoost) obj);
                break;
            case 10:
                chatActivity.lambda$createView$36((Long) obj);
                break;
            case 11:
                chatActivity.lambda$createView$31((ActionBarMenuItem) obj);
                break;
            default:
                chatActivity.processSelectedOption(((Integer) obj).intValue());
                break;
        }
    }
}
