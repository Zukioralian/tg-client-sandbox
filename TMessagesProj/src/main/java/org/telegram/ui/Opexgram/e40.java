package org.telegram.ui.Opexgram;
import org.telegram.tgnet.tl.TL_iv;
import android.text.SpannableStringBuilder;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.broadcast.BroadcastController;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv.pageTableCell;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Cells.TextSelectionHelper;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.chat.ChatActivityMessageMetricsView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.Stories.LiveCommentsView;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.iv.TableModel;
import org.telegram.utils.gallery.GalleryAlbum;
import org.telegram.utils.pip.MosaicLayout;

public final /* synthetic */ class e40 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int opex_lambda$variants$0;
        int sortTopMessages;
        int opex_lambda$stableOrder$0;
        int opex_lambda$new$23;
        int opex_lambda$mergeCells$0;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                return BroadcastController.d((BroadcastController) obj3, (Integer) obj, (Integer) obj2);
            case 1:
                return ChatActivityMessageMetricsView.c((ChatActivityMessageMetricsView) obj3, (MessageObject.GroupedMessages) obj, (MessageObject.GroupedMessages) obj2);
            case 2:
                return ChatAttachAlertPhotoLayout.c((List) obj3, (GalleryAlbum) obj, (GalleryAlbum) obj2);
            case 3:
                opex_lambda$variants$0 = DictationAsr.Model.opex_lambda$variants$0((String[]) obj3, (String) obj, (String) obj2);
                return opex_lambda$variants$0;
            case 4:
                sortTopMessages = ((LiveCommentsView) obj3).sortTopMessages((LiveCommentsView.TopSender) obj, (LiveCommentsView.TopSender) obj2);
                return sortTopMessages;
            case 5:
                a93 a93Var = (a93) obj3;
                return a93Var.a(obj2) - a93Var.a(obj);
            case 6:
                opex_lambda$stableOrder$0 = MosaicLayout.opex_lambda$stableOrder$0((int[]) obj3, (Integer) obj, (Integer) obj2);
                return opex_lambda$stableOrder$0;
            case 7:
                IdentityHashMap identityHashMap = (IdentityHashMap) obj3;
                return Integer.compare(((Integer) identityHashMap.get((UItem) obj)).intValue(), ((Integer) identityHashMap.get((UItem) obj2)).intValue());
            case 8:
                return ProfileActivity.SearchAdapter.p((ProfileActivity.SearchAdapter) obj3, obj, obj2);
            case 9:
                double[] dArr = ((b56) obj3).a;
                return Double.compare(dArr[((Integer) obj2).intValue()], dArr[((Integer) obj).intValue()]);
            case 10:
                return StickersActivity.i((StickersActivity) obj3, (TLRPC.TL_messages_stickerSet) obj, (TLRPC.TL_messages_stickerSet) obj2);
            case 11:
                opex_lambda$new$23 = ((StoriesController) obj3).opex_lambda$new$23((TL_stories.PeerStories) obj, (TL_stories.PeerStories) obj2);
                return opex_lambda$new$23;
            case 12:
                opex_lambda$mergeCells$0 = ((TableModel) obj3).opex_lambda$mergeCells$0((TL_iv.pageTableCell) obj, (TL_iv.pageTableCell) obj2);
                return opex_lambda$mergeCells$0;
            default:
                return TextSelectionHelper.ArticleTextSelectionHelper.J((SpannableStringBuilder) obj3, (TextSelectionHelper.ReplaceCopyTextSpannable) obj, (TextSelectionHelper.ReplaceCopyTextSpannable) obj2);
        }
    }
}
