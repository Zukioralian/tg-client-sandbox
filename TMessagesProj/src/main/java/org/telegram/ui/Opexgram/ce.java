package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import java.util.Map;
import java.util.function.ToIntFunction;
import org.telegram.messenger.GiftAuctionController;
import org.telegram.messenger.MessageObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.*;
import org.telegram.ui.Components.AnimatedLinearLayout;
import org.telegram.ui.Components.MarkdownParser;
import org.telegram.ui.Components.ReactedUsersListView;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stories.SelfStoryViewsPage;
import org.telegram.ui.Stories.StoriesStorage;
import org.telegram.ui.iv.TableModel;
import org.telegram.utils.localization.Localization;

/* loaded from: classes4.dex */
public final /* synthetic */ class ce implements ToIntFunction {
    public final /* synthetic */ byte a;

    public /* synthetic */ ce(byte b) {
        this.a = b;
    }

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        int i;
        int i2;
        int i3;
        switch (this.a) {
            case 0:
                return AnimatedLinearLayout.c((AnimatedLinearLayout.Holder) obj);
            case 1:
                return AnimatedLinearLayout.a((AnimatedLinearLayout.Holder) obj);
            case 2:
                return ((MessageObject) obj).getId();
            case 3:
                return GiftAuctionController.d((GiftAuctionController.Auction) obj);
            case 4:
                return Localization.Builder.a((Map.Entry<?, ?>) obj);
            case 5:
                return MarkdownParser.a((wg2) obj);
            case 6:
                return Integer.parseInt((String) obj);
            case 7:
                i = ((TLRPC.Message) obj).id;
                return i;
            case 8:
                i2 = ((TLRPC.Message) obj).id;
                return i2;
            case 9:
                return ReactedUsersListView.a((TLGen_MessagePeerReaction) obj);
            case 10:
                return ReactedUsersListView.g((TLGen_MessagePeerReaction) obj);
            case 11:
                return SelfStoryViewsPage.ViewsModel.a((TLGen_StoryView) obj);
            case 12:
                return StarsController.y0((TL_stars.StarGift) obj);
            case 13:
                return StarsController.e0((TL_stars.StarGift) obj);
            case 14:
                return StarsController.A((TL_stars.StarGift) obj);
            case 15:
                return StarsController.j0((TL_stars.StarGift) obj);
            case 16:
                return StarsController.S0((TL_stars.StarGift) obj);
            case 17:
                return StarsController.v((TL_stars.StarGift) obj);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                i3 = ((TL_stories.StoryItem) obj).date;
                return i3;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                return StoriesStorage.o((TLGen_PeerStories) obj);
            default:
                return TableModel.a((Object[]) obj);
        }
    }
}
