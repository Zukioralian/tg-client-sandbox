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
                ChatActivity.M5(chatActivity, (MessageSuggestionParams) obj);
                break;
            case 1:
                ChatActivity.Y7(chatActivity, (Integer) obj);
                break;
            case 2:
                ChatActivity.M1(chatActivity, (Boolean) obj);
                break;
            case 3:
            case 12:
                chatActivity.showFieldPanelForSuggestionParams((MessageSuggestionParams) obj);
                break;
            case 4:
                chatActivity.openHashtagSearch((String) obj);
                break;
            case 5:
                ChatActivity.O0(chatActivity, (TL_stories.TL_premium_boostsStatus) obj);
                break;
            case 6:
                ChatActivity.p2(chatActivity, (Integer) obj);
                break;
            case 7:
                ChatActivity.K6(chatActivity, (View) obj);
                break;
            case 8:
                ChatActivity.H0(chatActivity, (Boolean) obj);
                break;
            case 9:
                ChatActivity.w7(chatActivity, (ChannelBoostsController.CanApplyBoost) obj);
                break;
            case 10:
                ChatActivity.p5(chatActivity, (Long) obj);
                break;
            case 11:
                ChatActivity.v8(chatActivity, (ActionBarMenuItem) obj);
                break;
            default:
                ChatActivity.uk(chatActivity, ((Integer) obj).intValue());
                break;
        }
    }
}
