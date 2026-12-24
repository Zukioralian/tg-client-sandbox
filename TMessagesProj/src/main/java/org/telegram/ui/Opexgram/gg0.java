package org.telegram.ui.Opexgram;

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.TopicsController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.RequestDelegateTimestamp;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.ScrimOptions;
import org.telegram.ui.FilterCreateActivity;
import org.telegram.ui.NewsLinks;
import org.telegram.ui.Stars.StarGiftSheet;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.StoriesUtilities;

/* loaded from: classes4.dex */
public final /* synthetic */ class gg0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ gg0(Object obj, Object obj2, long j, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.h;
        Object obj3 = this.f;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ((ChatActivity) obj5).lambda$didLongPressFormattedDate$467((ItemOptions) obj4, this.b, (TLRPC.TL_messageEntityFormattedDate) obj, (ArrayList) obj3, (ScrimOptions) obj2);
                break;
            case 1:
                ((ConnectionsManager) obj5).lambda$sendRequestInternal$8((RequestDelegate) obj4, (TLObject) obj, (TLRPC.TL_error) obj3, (RequestDelegateTimestamp) obj2, this.b);
                break;
            case 2:
                FilterCreateActivity.FilterInvitesBottomSheet.lambda$show$0((BaseFragment) obj5, (TLObject) obj4, (MessagesController.DialogFilter) obj, (TLRPC.TL_error) obj3, (Runnable) obj2, this.b);
                break;
            case 3:
                ((NewsLinks) obj5).lambda$showDateMenu$23((ItemOptions) obj4, this.b, (TLRPC.TL_messageEntityFormattedDate) obj, (ArrayList) obj3, (ScrimOptions) obj2);
                break;
            case 4:
                ((StarGiftSheet) obj5).lambda$doUpgrade$151((TLObject) obj4, (String) obj, (TL_stars.InputSavedStarGift) obj3, (TLRPC.TL_error) obj2, this.b);
                break;
            case 5:
                ((StarsController) obj5).lambda$buyPremiumGift$116((boolean[]) obj4, this.b, this.e, (TLRPC.TL_textWithEntities) obj3, (Utilities.Callback2) obj2);
                break;
            case 6:
                ((StoriesUtilities.UserStoriesLoadOperation) obj5).lambda$load$2((TLObject) obj4, this.b, (View) obj, (StoriesUtilities.AvatarStoryParams) obj3, (MessagesController) obj2);
                break;
            default:
                ((TopicsController) obj5).lambda$reloadTopics$14((TLObject) obj4, this.b, (TLRPC.TL_messages_forumTopics) obj, (m33) obj3, (Runnable) obj2);
                break;
        }
    }

    public /* synthetic */ gg0(Object obj, Object obj2, Object obj3, TLObject tLObject, Object obj4, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = tLObject;
        this.h = obj4;
        this.b = j;
    }
}
