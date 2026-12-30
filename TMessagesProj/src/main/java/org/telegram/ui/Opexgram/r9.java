package org.telegram.ui.Opexgram;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.net.Uri;
import android.util.Pair;
import android.view.View;
import android.widget.TextView;
import java.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.LocationController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.SendMessagesHelper;
import org.telegram.messenger.Utilities.Callback;
import org.telegram.messenger.utils.EphemeralMessagesHelper;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Adapters.BaseLocationAdapter;
import org.telegram.ui.Adapters.DialogsSearchAdapter;
import org.telegram.ui.Adapters.SearchAdapter;
import org.telegram.ui.ArticleViewer;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.DeleteMessagesBottomSheet;
import org.telegram.ui.Components.JoinGroupAlert;
import org.telegram.ui.Components.Premium.GiftPremiumBottomSheet;
import org.telegram.ui.Components.SlotsDrawable;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LinkManager;
import org.telegram.ui.LoginActivity;
import org.telegram.ui.bots.ChannelAffiliateProgramsFragment;
import org.telegram.ui.bots.SetupEmojiStatusSheet;
import org.telegram.utils.gallery.GallerySnapshot;
import org.telegram.utils.gallery.GalleryStore;

public final /* synthetic */ class r9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ r9(SendMessagesHelper sendMessagesHelper, TLRPC.TL_messages_forwardMessages tL_messages_forwardMessages, ArrayList arrayList, bq5 bq5Var, int i) {
        this.a = (byte) 27;
        this.c = sendMessagesHelper;
        this.e = tL_messages_forwardMessages;
        this.d = arrayList;
        this.f = bq5Var;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.TL_invoice tL_invoice;
        byte b = this.a;
        int i = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                AlertsCreator.lambda$checkRestrictedInviteUsers$100(i, (TLRPC.Chat) obj4, (ArrayList) obj3, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 1:
                AlertsCreator.lambda$performAskAQuestion$48((SharedPreferences) obj4, (TLRPC.TL_help_support) obj3, (AlertDialog) obj2, i, (BaseFragment) obj);
                break;
            case 2:
                AlertsCreator.lambda$createDeleteMessagesAlert$230((AlertDialog[]) obj4, (int[]) obj3, i, (Runnable) obj2, (BaseFragment) obj);
                break;
            case 3:
                ArticleViewer.I((ArticleViewer) obj4, (ArrayList) obj3, (HashMap) obj2, (String) obj, i);
                break;
            case 4:
                BaseLocationAdapter.b((BaseLocationAdapter) obj4, (Locale) obj3, (String) obj2, (Locale) obj, i);
                break;
            case 5:
                ChannelAffiliateProgramsFragment.W((long[]) obj4, i, (BackupImageView) obj3, (BackupImageView) obj2, (TextView) obj);
                break;
            case 6:
                ChatActivity.F8(i, (Boolean) obj3, (TLRPC.WebPage) obj2, (TL_account.getWebPagePreview) obj, (ChatActivity) obj4);
                break;
            case Instance.NET_TYPE_ETHERNET /* 7 */:
                updateCountdown((AlertDialog) obj4, (TextView) obj3, (iz0) obj2, (String) obj, i - 1);
                break;
            case 8:
                ((DeleteMessagesBottomSheet) obj4).lambda$updateParticipantMessageCounts$6((TLObject) obj3, (TLRPC.InputPeer) obj2, i, (int[]) obj);
                break;
            case Instance.NET_TYPE_OTHER_LOW_SPEED /* 9 */:
                DialogsSearchAdapter.h((DialogsSearchAdapter) obj4, i, (ArrayList) obj3, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 10:
                GalleryStore.b((GalleryStore) obj4, i, (GallerySnapshot) obj3, (GalleryStore.Listener[]) obj2, (int[]) obj);
                break;
            case 11:
                GiftSheet.r0((GiftSheet) obj4, (Context) obj3, i, (TL_stars.StarGift) obj2, (Utilities.Callback) obj);
                break;
            case VoIPService.STATE_EXCHANGING_KEYS /* 12 */:
                ((JoinGroupAlert) obj4).lambda$new$10((TLRPC.TL_error) obj3, (TLRPC.Updates) obj2, i, (TLRPC.TL_messages_importChatInvite) obj);
                break;
            case VoIPService.STATE_WAITING /* 13 */:
                LaunchActivity.P1((LaunchActivity) obj4, (TLObject) obj3, (Uri) obj2, i, (AlertDialog) obj);
                break;
            case VoIPService.STATE_REQUESTING /* 14 */:
                LaunchActivity.w1((LaunchActivity) obj4, (Runnable) obj3, (TLRPC.TL_error) obj2, (TLRPC.Updates) obj, i);
                break;
            case VoIPService.STATE_WAITING_INCOMING /* 15 */:
                LaunchActivity.w((LaunchActivity) obj4, (TLObject) obj3, i, (String) obj2, (Runnable) obj);
                break;
            case 16:
                LinkManager.l((LinkManager) obj4, (String) obj3, (String) obj2, (String) obj, i);
                break;
            case VoIPService.STATE_BUSY /* 17 */:
                LocationController.D((Locale) obj4, (Location) obj3, i, (Locale) obj2, (LocationController.LocationFetchCallback) obj);
                break;
            case 18:
                LoginActivity.LoginPayView.s((LoginActivity.LoginPayView) obj4, (String) obj3, (String) obj2, (String) obj, i);
                break;
            case 19:
                Pair pair = (Pair) obj3;
                ((fl3) obj4).b.i.F(((Integer) pair.first).intValue(), (uk3) pair.second, (my2) obj2, (de3) obj, this.b);
                break;
            case 20:
                MessagesController.G0((MessagesController) obj4, (EphemeralMessagesHelper.EphemeralUpdates.StructBuilder) obj3, (ConcurrentHashMap) obj2, (ConcurrentHashMap) obj, i);
                break;
            case 21:
                MessagesStorage.y((MessagesStorage) obj4, (String) obj3, i, (Object[]) obj2, (CountDownLatch) obj);
                break;
            case 22:
                MessagesStorage.c2((MessagesStorage) obj4, i, (ArrayList) obj3, (TL_feed.FeedPosition) obj2, (TL_feed.FeedPosition) obj);
                break;
            case 23:
                MessagesStorage.y4((MessagesStorage) obj4, (String) obj3, (TLObject) obj2, i, (String) obj);
                break;
            case 24:
                NotificationCenter.a((NotificationCenter) obj4, (View) obj3, (View.OnAttachStateChangeListener) obj2, (w14) obj, i);
                break;
            case 25:
                TLObject tLObject = (TLObject) obj4;
                long[] jArr = (long[]) obj3;
                int[] iArr = (int[]) obj2;
                dd4 dd4Var = (dd4) obj;
                ArrayList arrayList = dd4Var.d;
                if ((tLObject instanceof TLRPC.PaymentForm) && (tL_invoice = ((TLRPC.PaymentForm) tLObject).invoice) != null) {
                    ArrayList<TLRPC.TL_labeledPrice> arrayList2 = tL_invoice.prices;
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.TL_labeledPrice tL_labeledPrice = arrayList2.get(i2);
                        i2++;
                        jArr[i] = jArr[i] + tL_labeledPrice.amount;
                    }
                }
                int i3 = iArr[0] - 1;
                iArr[0] = i3;
                if (i3 <= 0) {
                    arrayList.clear();
                    boolean z = true;
                    for (int i4 = 0; i4 < 3; i4++) {
                        if (jArr[i4] <= 0) {
                            z = false;
                        } else {
                            TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = new TLRPC.TL_premiumGiftCodeOption();
                            tL_premiumGiftCodeOption.users = 1;
                            tL_premiumGiftCodeOption.months = PREMIUM_GIFT_MONTHS[i4];
                            tL_premiumGiftCodeOption.currency = "XTR";
                            tL_premiumGiftCodeOption.amount = jArr[i4];
                            arrayList.add(tL_premiumGiftCodeOption);
                        }
                    }
                    finishPremiumGiftOptions(dd4Var, z);
                    break;
                }
                break;
            case 26:
                SearchAdapter.a((SearchAdapter) obj4, i, (ArrayList) obj3, (ArrayList) obj2, (ArrayList) obj);
                break;
            case 27:
                SendMessagesHelper.Y0((SendMessagesHelper) obj4, (TLRPC.TL_messages_forwardMessages) obj2, (ArrayList) obj3, (bq5) obj, i);
                break;
            case 28:
                SetupEmojiStatusSheet.l((TLObject) obj4, (boolean[]) obj3, (Utilities.Callback) obj2, i, (TL_account.updateEmojiStatus) obj);
                break;
            default:
                ((SlotsDrawable) obj4).lambda$setBaseDice$4((TLRPC.TL_messages_stickerSet) obj3, i, (MessageObject) obj2, (ChatMessageCell) obj);
                break;
        }
    }

    private static final int[] PREMIUM_GIFT_MONTHS = {3, 6, 12};

    private static void updateCountdown(AlertDialog dialog, TextView button, iz0 span, String text, int remaining) {
        if (!dialog.isShowing()) {
            return;
        }
        if (remaining <= 0) {
            button.setText(text);
            button.setEnabled(true);
            return;
        }
        span.a.setText(String.valueOf(remaining));
        AndroidUtilities.runOnUIThread(new r9(dialog, button, span, text, remaining, (byte) 7), 1000L);
    }

    private static void finishPremiumGiftOptions(dd4 state, boolean valid) {
        state.a = false;
        state.b = valid;
        ArrayList<TLRPC.TL_premiumGiftCodeOption> options = state.d;
        state.c = options.isEmpty();
        ArrayList<Utilities.Callback> callbacks = new ArrayList<>(state.e);
        state.e.clear();
        for (Utilities.Callback callback : callbacks) {
            ArrayList<GiftPremiumBottomSheet.GiftTier> tiers = new ArrayList<>();
            long maxPricePerMonth = 0;
            for (TLRPC.TL_premiumGiftCodeOption option : options) {
                GiftPremiumBottomSheet.GiftTier tier = new GiftPremiumBottomSheet.GiftTier(option, option);
                maxPricePerMonth = Math.max(maxPricePerMonth, tier.getPricePerMonth());
                tiers.add(tier);
            }
            for (GiftPremiumBottomSheet.GiftTier tier : tiers) {
                tier.setPricePerMonthRegular(maxPricePerMonth);
            }
            callback.run(tiers);
        }
    }

    public /* synthetic */ r9(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ r9(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ r9(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public /* synthetic */ r9(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }

    public /* synthetic */ r9(int i, TLRPC.Chat chat, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 0;
        this.b = i;
        this.c = chat;
        this.d = arrayList;
        this.e = arrayList2;
        this.f = arrayList3;
    }
}
