package org.telegram.ui.Opexgram;
import android.util.Pair;
import android.view.MenuItem;
import androidx.car.app.navigation.model.Maneuver;
import java.util.Comparator;
import org.telegram.messenger.ContactsController;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.FeedTelemetry;
import org.telegram.messenger.FileLoadOperation;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.FloatingToolbar;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.Adapters.MentionsAdapter;
import org.telegram.ui.Components.MarkdownParser;
import org.telegram.ui.DialogsActivity;
import org.telegram.ui.InviteContactsActivity;
import org.telegram.ui.MainTabsActivity;
import org.telegram.ui.Stories.DialogStoriesCell;
import org.telegram.ui.Stories.LiveCommentsView;
import org.telegram.ui.Wallet.GramWallet;
import org.telegram.utils.gallery.GalleryItem;
import org.telegram.utils.gallery.GalleryMerge;

public final /* synthetic */ class me1 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ me1(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        cq4 cq4Var;
        cq4 a;
        int lambda$sortEmoji$3;
        int lambda$union$0;
        int lambda$removePart$2;
        int lambda$finish$0;
        int lambda$sortPlaylist$12;
        int lambda$increaseInlineRating$150;
        int lambda$increaseWebappRating$151;
        int lambda$increasePeerRaiting$155;
        int lambda$getTextStyleRunsSafe$180;
        int lambda$getTextStyleRunsLegacy$181;
        int lambda$static$160;
        int lambda$addEntitiesToText$2;
        int lambda$handleFoundWords$3;
        switch (this.a) {
            case 0:
                ne1 ne1Var = (ne1) obj;
                ne1 ne1Var2 = (ne1) obj2;
                boolean z = ne1Var.e;
                int i = ne1Var.p;
                if (z && ne1Var.l) {
                    a = oe1.l;
                    cq4Var = a;
                } else {
                    cq4 cq4Var2 = oe1.l;
                    cq4Var = cq4Var2;
                    a = cq4Var2.a();
                }
                boolean z2 = ne1Var.f.F;
                nx0 nx0Var = nx0.a;
                if (z2) {
                    nx0Var = nx0Var.b(Integer.valueOf(i), Integer.valueOf(ne1Var2.p), cq4Var.a());
                }
                nx0 b = nx0Var.c(ne1Var.K, ne1Var2.K).b(Integer.valueOf(ne1Var.r), Integer.valueOf(ne1Var2.r), a);
                if (ne1Var.G && ne1Var.I) {
                    b = b.a(ne1Var.J, ne1Var2.J);
                }
                return b.c(ne1Var.H, ne1Var2.H).b(Integer.valueOf(i), Integer.valueOf(ne1Var2.p), a).e();
            case 1:
                return DialogStoriesCell.q((DialogStoriesCell.StoryCell) obj, (DialogStoriesCell.StoryCell) obj2);
            case 2:
                return DialogsActivity.h((Integer) obj, (Integer) obj2);
            case 3:
                return DialogsSearchAdapter.C((DialogsSearchAdapter.RecentSearchObject) obj, (DialogsSearchAdapter.RecentSearchObject) obj2);
            case 4:
                lambda$sortEmoji$3 = Emoji.lambda$sortEmoji$3((String) obj, (String) obj2);
                return lambda$sortEmoji$3;
            case 5:
                lambda$union$0 = FeedTelemetry.Reads.lambda$union$0((float[]) obj, (float[]) obj2);
                return lambda$union$0;
            case 6:
                lambda$removePart$2 = FileLoadOperation.lambda$removePart$2((FileLoadOperation.Range) obj, (FileLoadOperation.Range) obj2);
                return lambda$removePart$2;
            case 7:
                return FloatingToolbar.b((MenuItem) obj, (MenuItem) obj2);
            case 8:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    byte b2 = bArr[i2];
                    byte b3 = bArr2[i2];
                    if (b2 != b3) {
                        return b2 - b3;
                    }
                }
                return 0;
            case 9:
                return GalleryItem.compareOrder((GalleryItem) obj, (GalleryItem) obj2);
            case 10:
                return GalleryMerge.a((GalleryItem) obj, (GalleryItem) obj2);
            case 11:
                return GramWallet.G0((GramWallet.PreviousWallet) obj, (GramWallet.PreviousWallet) obj2);
            case 12:
                return GramWallet.TransactionsList.c((TL_wallet.walletTransaction) obj, (TL_wallet.walletTransaction) obj2);
            case 13:
                return ((kf2) obj).a.compareTo(((kf2) obj2).a);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return InviteContactsActivity.g((ContactsController.Contact) obj, (ContactsController.Contact) obj2);
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                return LiveCommentsView.y((TL_phone.groupCallDonor) obj, (TL_phone.groupCallDonor) obj2);
            case 16:
                return LiveCommentsView.LiveCommentView.a((Pair) obj, (Pair) obj2);
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                return MainTabsActivity.m((Integer) obj, (Integer) obj2);
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                lambda$finish$0 = MarkdownParser.BlockVisitor.lambda$finish$0((vg2) obj, (vg2) obj2);
                return lambda$finish$0;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                lambda$sortPlaylist$12 = MediaController.lambda$sortPlaylist$12((MessageObject) obj, (MessageObject) obj2);
                return lambda$sortPlaylist$12;
            case 20:
                lambda$increaseInlineRating$150 = MediaDataController.lambda$increaseInlineRating$150((TLRPC.TL_topPeer) obj, (TLRPC.TL_topPeer) obj2);
                return lambda$increaseInlineRating$150;
            case 21:
                lambda$increaseWebappRating$151 = MediaDataController.lambda$increaseWebappRating$151((TLRPC.TL_topPeer) obj, (TLRPC.TL_topPeer) obj2);
                return lambda$increaseWebappRating$151;
            case 22:
                lambda$increasePeerRaiting$155 = MediaDataController.lambda$increasePeerRaiting$155((TLRPC.TL_topPeer) obj, (TLRPC.TL_topPeer) obj2);
                return lambda$increasePeerRaiting$155;
            case 23:
                lambda$getTextStyleRunsSafe$180 = MediaDataController.lambda$getTextStyleRunsSafe$180((TLRPC.MessageEntity) obj, (TLRPC.MessageEntity) obj2);
                return lambda$getTextStyleRunsSafe$180;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                lambda$getTextStyleRunsLegacy$181 = MediaDataController.lambda$getTextStyleRunsLegacy$181((TLRPC.MessageEntity) obj, (TLRPC.MessageEntity) obj2);
                return lambda$getTextStyleRunsLegacy$181;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                lambda$static$160 = MediaDataController.lambda$static$160((TLRPC.MessageEntity) obj, (TLRPC.MessageEntity) obj2);
                return lambda$static$160;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                return MentionsAdapter.e((TLRPC.TL_topPeer) obj, (TLRPC.TL_topPeer) obj2);
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                lambda$addEntitiesToText$2 = MessageObject.lambda$addEntitiesToText$2((TLRPC.MessageEntity) obj, (TLRPC.MessageEntity) obj2);
                return lambda$addEntitiesToText$2;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                lambda$handleFoundWords$3 = MessageObject.lambda$handleFoundWords$3((String) obj, (String) obj2);
                return lambda$handleFoundWords$3;
            default:
                return MessageObject.GroupedMessages.a((MessageObject.GroupedMessagePosition) obj, (MessageObject.GroupedMessagePosition) obj2);
        }
    }
}
