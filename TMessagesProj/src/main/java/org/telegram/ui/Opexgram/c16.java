package org.telegram.ui.Opexgram;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC.TL_error;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_stories.TL_stories_allStories;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.StickerSetCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.Paint.Views.StickerMakerView;
import org.telegram.ui.Components.StickersDialogs;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Stars.StarReactionsOverlay;
import org.telegram.ui.Stars.StarsController;
import org.telegram.ui.Stars.StarsIntroActivity;
import org.telegram.ui.Stars.StarsReactionsSheet;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.Stories.StoriesController;
import org.telegram.ui.Stories.StoriesStorage;
import org.telegram.ui.Stories.StoriesUtilities;
import org.telegram.ui.Stories.StoryCaptionView;
import org.telegram.ui.Stories.recorder.StoryCaptions;
import org.telegram.ui.Stories.recorder.StoryEntry;
import org.telegram.ui.Stories.recorder.StoryLinkSheet;
import org.webrtc.PeerConnectionFactory;

public final /* synthetic */ class c16 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c16(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri build;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((StarReactionsOverlay) obj2).lambda$new$1((ChatActivity) obj);
                break;
            case 1:
                StarsController.j1((StarsController) obj2, (TLRPC.Updates) obj);
                break;
            case 2:
                StarsController.GiftsList.b((StarsController.GiftsList) obj2, (TLObject) obj);
                break;
            case 3:
                StarsIntroActivity.lambda$showTransactionSheet$65((BottomSheet[]) obj2, (Theme.ResourcesProvider) obj);
                break;
            case 4:
                StarsIntroActivity.lambda$setGiftImage$33((Runnable) obj2, (Runnable) obj);
                break;
            case 5:
                ((StarsReactionsSheet) obj2).lambda$new$5((StarsController.PendingPaidReactions) obj);
                break;
            case 6:
                c66 c66Var = (c66) obj;
                j53 j53Var = ((e66) ((k95) obj2).b).e;
                j53Var.getClass();
                hf2 hf2Var = (hf2) j53Var.b;
                wy8.p(hf2Var.k);
                sj2 sj2Var = c66Var.e;
                HashSet hashSet = hf2Var.h;
                int i = 0;
                qj2 s = sj2Var.s(0);
                while (s.hasNext()) {
                    a66 a66Var = (a66) s.next();
                    String str = a66Var.a;
                    b66 b66Var = a66Var.c;
                    String str2 = a66Var.b;
                    if (hashSet.contains(str) && !hashSet.contains(str2)) {
                        pj2 pj2Var = new pj2(4);
                        pj2 pj2Var2 = new pj2(4);
                        sj2 sj2Var2 = hf2Var.d;
                        wj2 wj2Var = b66Var.c;
                        int size = sj2Var2.size();
                        int i2 = i;
                        while (i2 < size) {
                            Object obj3 = sj2Var2.get(i2);
                            i2++;
                            eg2 eg2Var = (eg2) obj3;
                            Uri uri = (Uri) eg2Var.b.get(str);
                            String str3 = eg2Var.a.b;
                            uri.getClass();
                            if (wj2Var.containsKey(str3)) {
                                build = (Uri) wj2Var.get(str3);
                                build.getClass();
                            } else {
                                build = hf2.b(uri, b66Var).build();
                            }
                            if (build != null) {
                                pj2Var.c(build);
                                pj2Var2.c(uri);
                            }
                        }
                        hf2.d(a66Var, hf2Var.e, pj2Var, pj2Var2);
                        hf2.d(a66Var, hf2Var.f, pj2Var, pj2Var2);
                        hf2.d(a66Var, hf2Var.g, pj2Var, pj2Var2);
                        hashSet.add(str2);
                        w72 w72Var = hf2Var.b;
                        gb5 f = pj2Var.f();
                        gb5 f2 = pj2Var2.f();
                        HashMap hashMap = ((lc1) w72Var.b).d;
                        wy8.p(f.d == f2.d);
                        for (int i3 = 0; i3 < f.d; i3++) {
                            kc1 kc1Var = (kc1) hashMap.get(f2.get(i3));
                            kc1Var.getClass();
                            Uri uri2 = (Uri) f.get(i3);
                            kc1Var.a.b.put(str2, uri2);
                            HashMap hashMap2 = kc1Var.b;
                            jc1 jc1Var = (jc1) hashMap2.get(uri2);
                            if (jc1Var == null) {
                                hashMap2.put(uri2, new jc1(kc1Var.d, uri2, str2));
                            } else {
                                jc1Var.b.add(str2);
                            }
                            hashMap.put(uri2, kc1Var);
                        }
                        i = 0;
                    }
                }
                hf2Var.m = c66Var.d;
                hf2Var.e(-9223372036854775807L);
                break;
            case 7:
                StickerMakerView.m((StickerMakerView) obj2, (ArrayList) obj);
                break;
            case 8:
                StickerSetCell.b((StickerSetCell) obj2, (TLRPC.Document) obj);
                break;
            case 9:
                StickersActivity.s((StickersActivity) obj2, (StickerSetCell) obj);
                break;
            case 10:
                StickersDialogs.m((TLRPC.TL_messages_stickerSet) obj2, (TLRPC.Document) obj);
                break;
            case 11:
                StoriesController.SearchStoriesList.t((StoriesController.SearchStoriesList) obj2, (TLObject) obj);
                break;
            case 12:
                StoriesController.StoriesCollections.a((StoriesController.StoriesCollections) obj2, (List) obj);
                break;
            case 13:
                StoriesController.StoriesCollections.f((StoriesController.StoriesCollections) obj2, (TLObject) obj);
                break;
            case 14:
                StoriesController.StoriesList.h((StoriesController.StoriesList) obj2, (Utilities.Callback) obj);
                break;
            case 15:
                StoriesController.UploadingStory.f((StoriesController.UploadingStory) obj2, (TL_stories.TL_updateStory) obj);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                StoriesController.UploadingStory.a((StoriesController.UploadingStory) obj2, (TLRPC.TL_error) obj);
                break;
            case 17:
                StoriesController.UploadingStory.e((StoriesController.UploadingStory) obj2, (File) obj);
                break;
            case 18:
                ((StoriesStorage) obj2).lambda$processUpdate$9((TL_stories.TL_updateStory) obj);
                break;
            case 19:
                ((StoriesStorage) obj2).lambda$fillMessagesWithStories$13((ArrayList) obj);
                break;
            case 20:
                ((Utilities.Callback) obj2).run((LongSparseIntArray) obj);
                break;
            case 21:
                ((Utilities.Callback) obj2).run((TL_stories.TL_stories_allStories) obj);
                break;
            case 22:
                StoriesUtilities.lambda$ensureStoryFileLoaded$0((StoriesUtilities.EnsureStoryFileLoadedObject) obj2, (Runnable) obj);
                break;
            case 23:
                StoriesUtilities.lambda$ensureStoryFileLoaded$1((Runnable[]) obj2, (StoriesUtilities.EnsureStoryFileLoadedObject) obj);
                break;
            case 24:
                StoriesUtilities.AvatarStoryParams.a((StoriesUtilities.AvatarStoryParams) obj2, (View) obj);
                break;
            case 25:
                StoryCaptionView.StoryCaptionTextView.TextState.e((StoryCaptionView.StoryCaptionTextView.TextState) obj2, (LinkSpanDrawable) obj);
                break;
            case 26:
                ((StoryCaptions) obj2).lambda$new$0((DictationAsr.Route) obj);
                break;
            case 27:
                ((StoryEntry) obj2).lambda$checkStickers$14((TLObject) obj);
                break;
            case 28:
                ((StoryLinkSheet) obj2).lambda$new$5((TLObject) obj);
                break;
            default:
                ((StoryLinkSheet) obj2).lambda$new$0("https://", (TextView) obj);
                break;
        }
    }
}
