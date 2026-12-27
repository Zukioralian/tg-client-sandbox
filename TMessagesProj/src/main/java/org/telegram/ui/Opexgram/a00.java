package org.telegram.ui.Opexgram;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.FileLoadOperation;
import org.telegram.messenger.GiftAuctionController;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.TopicsController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.ChatNotificationsPopupWrapper;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.Premium.boosts.BoostViaGiftsBottomSheet;
import org.telegram.ui.Gifts.AuctionBidSheet;

/* loaded from: classes.dex */
public final /* synthetic */ class a00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ a00(long j, long j2, Runnable runnable, ArrayList arrayList, TopicsController topicsController) {
        this.a = (byte) 8;
        this.d = topicsController;
        this.b = j;
        this.e = arrayList;
        this.c = j2;
        this.f = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                BoostViaGiftsBottomSheet.L0(this.b, this.c, (TL_stories.PrepaidGiveaway) obj2, (TL_stories.TL_prepaidStarsGiveaway) obj, (BoostViaGiftsBottomSheet) obj3);
                break;
            case 1:
                ChatNotificationsPopupWrapper.m((ItemOptions) obj3, this.b, this.c, (BaseFragment) obj2, (Theme.ResourcesProvider) obj);
                break;
            case 2:
                FileLoadOperation.z((FileLoadOperation) obj3, (long[]) obj2, this.b, this.c, (CountDownLatch) obj);
                break;
            case 3:
                GiftAuctionController.k((GiftAuctionController) obj3, (Utilities.Callback2) obj2, this.b, (AuctionBidSheet.Params) obj, this.c);
                break;
            case 4:
                MediaController.D((MediaController) obj3, (File) obj2, this.b, this.c, (Runnable) obj);
                break;
            case 5:
                long j = this.c;
                MediaDataController.m((MediaDataController) obj3, this.b, (ArrayList) obj2, (ArrayList) obj, j);
                break;
            case 6:
                MessagesStorage.f2((MessagesStorage) obj3, this.b, this.c, (AtomicReference) obj2, (CountDownLatch) obj);
                break;
            case 7:
                MessagesStorage.n3((MessagesStorage) obj3, this.b, this.c, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 8:
                TopicsController.a(this.b, this.c, (Runnable) obj, (ArrayList) obj2, (TopicsController) obj3);
                break;
            default:
                TopicsController.k((TopicsController) obj3, (TLObject) obj2, (TLRPC.TL_forumTopic) obj, this.b, this.c);
                break;
        }
    }

    public /* synthetic */ a00(Object obj, long j, long j2, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = j2;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ a00(Object obj, Serializable serializable, long j, long j2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = serializable;
        this.b = j;
        this.c = j2;
        this.f = obj2;
    }

    public /* synthetic */ a00(Object obj, TLObject tLObject, TLObject tLObject2, long j, long j2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = tLObject;
        this.f = tLObject2;
        this.b = j;
        this.c = j2;
    }

    public /* synthetic */ a00(GiftAuctionController giftAuctionController, Utilities.Callback2 callback2, long j, AuctionBidSheet.Params params, long j2) {
        this.a = (byte) 3;
        this.d = giftAuctionController;
        this.e = callback2;
        this.b = j;
        this.f = params;
        this.c = j2;
    }

    public /* synthetic */ a00(MediaDataController mediaDataController, long j, ArrayList arrayList, ArrayList arrayList2, long j2) {
        this.a = (byte) 5;
        this.d = mediaDataController;
        this.b = j;
        this.e = arrayList;
        this.f = arrayList2;
        this.c = j2;
    }
}
