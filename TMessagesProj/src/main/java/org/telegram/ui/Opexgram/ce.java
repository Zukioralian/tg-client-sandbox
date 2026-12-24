package org.telegram.ui.Opexgram;

import androidx.car.app.navigation.model.Maneuver;
import java.util.Map;
import java.util.function.ToIntFunction;
import org.telegram.messenger.GiftAuctionController;
import org.telegram.messenger.MessageObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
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
        int d;
        int c;
        int lambda$updateActiveAuctions$13;
        int lambda$addLocalization$0;
        int lambda$pairHtmlConcat$3;
        int i;
        int i2;
        int lambda$setSeenUsers$2;
        int lambda$load$3;
        int lambda$applyLocalFilter$4;
        int lambda$loadStarGifts$100;
        int lambda$loadStarGifts$101;
        int lambda$loadStarGifts$102;
        int lambda$loadStarGifts$104;
        int lambda$loadStarGifts$105;
        int lambda$loadStarGifts$106;
        int i3;
        int lambda$getAllStories$1;
        int lambda$unmergeCell$1;
        switch (this.a) {
            case 0:
                d = AnimatedLinearLayout.Holder.d((AnimatedLinearLayout.Holder) obj);
                return d;
            case 1:
                c = AnimatedLinearLayout.Holder.c((AnimatedLinearLayout.Holder) obj);
                return c;
            case 2:
                return ((MessageObject) obj).getId();
            case 3:
                lambda$updateActiveAuctions$13 = GiftAuctionController.lambda$updateActiveAuctions$13((GiftAuctionController.Auction) obj);
                return lambda$updateActiveAuctions$13;
            case 4:
                lambda$addLocalization$0 = Localization.Builder.lambda$addLocalization$0((Map.Entry) obj);
                return lambda$addLocalization$0;
            case 5:
                lambda$pairHtmlConcat$3 = MarkdownParser.lambda$pairHtmlConcat$3((wg2) obj);
                return lambda$pairHtmlConcat$3;
            case 6:
                return Integer.parseInt((String) obj);
            case 7:
                i = ((TLRPC.Message) obj).id;
                return i;
            case 8:
                i2 = ((TLRPC.Message) obj).id;
                return i2;
            case 9:
                lambda$setSeenUsers$2 = ReactedUsersListView.lambda$setSeenUsers$2((TLRPC.MessagePeerReaction) obj);
                return lambda$setSeenUsers$2;
            case 10:
                lambda$load$3 = ReactedUsersListView.lambda$load$3((TLRPC.MessagePeerReaction) obj);
                return lambda$load$3;
            case 11:
                lambda$applyLocalFilter$4 = SelfStoryViewsPage.ViewsModel.lambda$applyLocalFilter$4((TL_stories.StoryView) obj);
                return lambda$applyLocalFilter$4;
            case 12:
                lambda$loadStarGifts$100 = StarsController.lambda$loadStarGifts$100((TL_stars.StarGift) obj);
                return lambda$loadStarGifts$100;
            case 13:
                lambda$loadStarGifts$101 = StarsController.lambda$loadStarGifts$101((TL_stars.StarGift) obj);
                return lambda$loadStarGifts$101;
            case 14:
                lambda$loadStarGifts$102 = StarsController.lambda$loadStarGifts$102((TL_stars.StarGift) obj);
                return lambda$loadStarGifts$102;
            case 15:
                lambda$loadStarGifts$104 = StarsController.lambda$loadStarGifts$104((TL_stars.StarGift) obj);
                return lambda$loadStarGifts$104;
            case 16:
                lambda$loadStarGifts$105 = StarsController.lambda$loadStarGifts$105((TL_stars.StarGift) obj);
                return lambda$loadStarGifts$105;
            case 17:
                lambda$loadStarGifts$106 = StarsController.lambda$loadStarGifts$106((TL_stars.StarGift) obj);
                return lambda$loadStarGifts$106;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                i3 = ((TL_stories.StoryItem) obj).date;
                return i3;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                lambda$getAllStories$1 = StoriesStorage.lambda$getAllStories$1((TL_stories.PeerStories) obj);
                return lambda$getAllStories$1;
            default:
                lambda$unmergeCell$1 = TableModel.lambda$unmergeCell$1((Object[]) obj);
                return lambda$unmergeCell$1;
        }
    }
}
