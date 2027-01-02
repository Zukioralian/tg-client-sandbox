package org.telegram.ui.Opexgram;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.car.app.navigation.model.Maneuver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.NotificationsController;
import org.telegram.messenger.R;
import org.telegram.messenger.SecureDocument;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AvatarDrawable;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.Paint.Brush;
import org.telegram.ui.Components.Paint.Painting;
import org.telegram.ui.Components.Paint.Shape;
import org.telegram.ui.Components.RLottieImageView;
import org.telegram.ui.Components.Text;
import org.telegram.ui.Components.TextHelper;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.Gifts.OnchainGiftOffers;
import org.telegram.ui.MessageAuthorView;
import org.telegram.ui.PassportActivity;
import org.telegram.ui.PaymentFormActivity;
import org.telegram.ui.PollItemMenu;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Stories.recorder.PaintView;
import org.telegram.ui.Wallet.GramWallet;

public final /* synthetic */ class ua3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ua3(int i, MessageObject messageObject, o52 o52Var) {
        this.a = (byte) 18;
        this.c = i;
        this.b = messageObject;
        this.d = o52Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        byte[] bArr = null;
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        int i4 = this.c;
        Object obj = this.d;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                MediaDataController.I0((MediaDataController) obj2, i4, (Utilities.Callback) obj);
                break;
            case 1:
                ((MediaDataController) obj2).opex_lambda$putPremiumPromoToCache$10((TLRPC.TL_help_premiumPromo) obj, i4);
                break;
            case 2:
                ((MediaDataController) obj2).opex_lambda$updateEmojiStatuses$236(i4, (TL_account.TL_emojiStatuses) obj);
                break;
            case 3:
                MediaDataController.r((MediaDataController) obj2, (TLRPC.StickerSet) obj, i4);
                break;
            case 4:
                MessageAuthorView.a((MessageAuthorView) obj2, (TLObject) obj, i4);
                break;
            case 5:
                mn3.a((BaseFragment) obj2, i4 + 1, (List) obj);
                break;
            case 6:
                ((MessagesController) obj2).opex_lambda$loadGlobalNotificationsSettings$213((TLObject) obj, i4);
                break;
            case 7:
                ((MessagesController) obj2).opex_lambda$migrateDialogs$227((TLRPC.messages_Dialogs) obj, i4);
                break;
            case 8:
                ((MessagesController) obj2).opex_lambda$checkCanOpenChat$478(i4, (BaseFragment) obj);
                break;
            case 9:
                ((MessagesController.DialogPhotos) obj2).applyPhotoCache(i4, (HashMap) obj);
                break;
            case 10:
                ((MessagesStorage) obj2).opex_lambda$broadcastScheduledMessagesChange$243((Long) obj, i4);
                break;
            case 11:
                ((MessagesStorage) obj2).opex_lambda$putDialogs$276((TLRPC.messages_Dialogs) obj, i4);
                break;
            case 12:
                ((MessagesStorage) obj2).opex_lambda$getNewsFeedCache$55(i4, (Utilities.Callback) obj);
                break;
            case 13:
                ((MessagesStorage) obj2).opex_lambda$markMessageAsSendError$230(i4, (TLRPC.Message) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                NativeInstance.d((NativeInstance) obj2, i4, (String) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                NotificationCenter.c((NotificationCenter) obj2, i4, (Object[]) obj);
                break;
            case 16:
                NotificationsController.w(((NotificationsController) obj2), (ArrayList) obj, i4);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                OnchainGiftOffers.k((Runnable) obj2, (GramWallet.PreparedMessage) obj, i4);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                o52 o52Var = (o52) obj;
                try {
                    bArr = e84.b(e84.d(i4, (MessageObject) obj2));
                } catch (Throwable th) {
                    FileLog.e(th, false);
                }
                AndroidUtilities.runOnUIThread(new xt3(o52Var, bArr, (byte) 28));
                break;
            case Maneuver.TYPE_ON_RAMP_U_TURN_LEFT /* 19 */:
                lb4.m(i4 + 1, (String) obj2, (Utilities.Callback) obj);
                break;
            case 20:
                jf4 jf4Var = (jf4) obj2;
                ((Utilities.Callback) obj).run(Integer.valueOf(i4));
                jf4Var.listView.adapter.update(true);
                jf4Var.f();
                break;
            case 21:
                showCommunity((BaseFragment) ((WeakReference<?>) obj2).get(), (TLObject) obj, i4);
                break;
            case 22:
                rl4 rl4Var = (rl4) obj2;
                switch (((be4) obj).a) {
                    case 4:
                        ql4.c();
                        if (i4 >= 0 && i4 < 3) {
                            i2 = i4;
                        }
                        if (ql4.e != i2) {
                            ql4.e = i2;
                            ql4.b().putInt("background", i2);
                            ql4.a();
                            break;
                        }
                        break;
                    case 5:
                        ql4.c();
                        boolean r6 = i4 == 1;
                        if (ql4.i != r6) {
                            ql4.i = r6;
                            ql4.b().putInt("selection_button", r6 ? 1 : 0);
                            ql4.a();
                            break;
                        }
                        break;
                    default:
                        ql4.c();
                        if (i4 >= 0 && i4 < 4) {
                            i3 = i4;
                        }
                        if (ql4.h != i3) {
                            ql4.h = i3;
                            ql4.b().putInt("mask", i3);
                            ql4.a();
                            break;
                        }
                        break;
                }
                UniversalRecyclerView universalRecyclerView = rl4Var.listView;
                if (universalRecyclerView != null) {
                    universalRecyclerView.adapter.update(true);
                    break;
                }
                break;
            case 23:
                mp4 mp4Var = (mp4) obj2;
                String str = (String) obj;
                for (int i8 = 0; i8 < fp4.f.length; i8++) {
                    if (fp4.f[i8].equals(str)) {
                        i = i8;
                        break;
                    }
                }
                if (i >= 0) {
                    fp4.c();
                    int max = Math.max(0, Math.min(fp4.g[i] - 1, i4));
                    int[] iArr = fp4.o;
                    if (iArr[i] != max) {
                        iArr[i] = max;
                        fp4.b().putInt(str, max);
                        fp4.i.incrementAndGet();
                        tf4 tf4Var = fp4.p;
                        AndroidUtilities.cancelRunOnUIThread(tf4Var);
                        AndroidUtilities.runOnUIThread(tf4Var, 250L);
                    }
                }
                mp4Var.listView.adapter.update(true);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                OpusDred.l(i4, (TLObject) obj2, (TLRPC.TL_error) obj);
                break;
            case Maneuver.TYPE_FORK_LEFT /* 25 */:
                PaintView.M((PaintView) obj2, (Brush.Shape) obj, i4);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                Painting.d((Painting) obj2, (Shape) obj, i4);
                break;
            case Maneuver.TYPE_MERGE_LEFT /* 27 */:
                PassportActivity.q((PassportActivity) obj2, (SecureDocument) obj, i4);
                break;
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                PaymentFormActivity.N((PaymentFormActivity) obj2, i4, (Intent) obj);
                break;
            default:
                PollItemMenu.b((PollItemMenu) obj2, (Utilities.Callback) obj, i4);
                break;
        }
    }

    private static void showCommunity(BaseFragment baseFragment, TLObject response, int account) {
        if (!pf4.a(baseFragment)) {
            pf4.a = false;
            return;
        }
        ArrayList<TLRPC.Peer> peers = new ArrayList<>();
        TL_chatlists.chatlist_ChatlistInvite invite = null;
        if (response instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
            TL_chatlists.TL_chatlists_chatlistInvite result = (TL_chatlists.TL_chatlists_chatlistInvite) response;
            if (result.peers.isEmpty()) {
                return;
            }
            invite = result;
            peers.addAll(result.peers);
            MessagesController.getInstance(account).putChats(result.chats, false);
            MessagesController.getInstance(account).putUsers(result.users, false);
        } else if (response instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
            TL_chatlists.TL_chatlists_chatlistInviteAlready result = (TL_chatlists.TL_chatlists_chatlistInviteAlready) response;
            if (result.missing_peers.isEmpty()) {
                rf4.b();
                return;
            }
            invite = result;
            peers.addAll(result.missing_peers);
            MessagesController.getInstance(account).putChats(result.chats, false);
            MessagesController.getInstance(account).putUsers(result.users, false);
        }
        if (!pf4.a(baseFragment)) {
            pf4.a = false;
            return;
        }
        Context context = baseFragment.getContext();
        Theme.ResourcesProvider resourceProvider = baseFragment.getResourceProvider();
        BottomSheet[] sheet = new BottomSheet[1];
        LinearLayout m = of4.m(context, 1);
        m.setPadding(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(18.0f), AndroidUtilities.dp(16.0f), AndroidUtilities.dp(8.0f));
        int currentAccount = baseFragment.getCurrentAccount();
        qf4 avatars = new qf4(context, resourceProvider);
        avatars.n = 0;
        avatars.p = null;
        ArrayList<TLObject> objects = new ArrayList<>();
        if (!peers.isEmpty()) {
            MessagesController messagesController = MessagesController.getInstance(currentAccount);
            for (TLRPC.Peer peer : peers) {
                long peerId = MessageObject.getPeerId(peer);
                TLObject object = DialogObject.isUserDialog(peerId) ? messagesController.getUser(peerId) : messagesController.getChat(-peerId);
                if (object != null) {
                    objects.add(object);
                }
            }
        }
        View header;
        if (objects.isEmpty()) {
            RLottieImageView animation = new RLottieImageView(context);
            animation.setScaleType(ImageView.ScaleType.CENTER);
            animation.setBackground(Theme.createCircleDrawable(AndroidUtilities.dp(96.0f), -3696085));
            animation.setAnimation(R.raw.folder_in, 56, 56);
            animation.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            animation.playAnimation();
            animation.setLayoutParams(LayoutHelper.createLinear(96, 96));
            header = animation;
        } else {
            int size = objects.size() > 4 ? 3 : objects.size();
            for (int i = 0; i < size; i++) {
                TLObject object = objects.get(i);
                avatars.d[i] = ia4.a(object);
                AvatarDrawable avatar = avatars.c[i];
                if (object instanceof TLRPC.User) {
                    avatar.setInfo(currentAccount, (TLRPC.User) object);
                } else {
                    avatar.setInfo(currentAccount, (TLRPC.Chat) object);
                }
                avatars.b[i].setForUserOrChat(object, avatar);
            }
            avatars.n = size;
            if (objects.size() > size) {
                avatars.p = new Text("+" + (objects.size() - size), 17.0f, AndroidUtilities.bold());
            }
            avatars.requestLayout();
            avatars.invalidate();
            header = avatars;
        }
        m.addView(header, LayoutHelper.createLinear(-2, -2, 1, 0, 0, 0, 16));
        TextView makeTextView = TextHelper.makeTextView(context, 20.0f, Theme.key_dialogTextBlack, true, resourceProvider);
        makeTextView.setGravity(17);
        makeTextView.setText(LocaleController.getString(R.string.OpexgramCommunityTitle));
        m.addView(makeTextView, LayoutHelper.createLinear(-1, -2, 16.0f, 0.0f, 16.0f, 6.0f));
        int i7 = Theme.key_dialogTextGray2;
        TextView makeTextView2 = TextHelper.makeTextView(context, 14.0f, i7, false, resourceProvider);
        makeTextView2.setGravity(17);
        makeTextView2.setText(LocaleController.getString(R.string.OpexgramCommunitySubtitle));
        m.addView(makeTextView2, LayoutHelper.createLinear(-1, -2, 16.0f, 0.0f, 16.0f, 22.0f));
        sf4.a(m, context, resourceProvider, R.drawable.msg_channel, LocaleController.getString(R.string.OpexgramCommunityFeature1Title), LocaleController.getString(R.string.OpexgramCommunityFeature1Text));
        sf4.a(m, context, resourceProvider, R.drawable.msg_fave, LocaleController.getString(R.string.OpexgramCommunityFeature2Title), LocaleController.getString(R.string.OpexgramCommunityFeature2Text));
        sf4.a(m, context, resourceProvider, R.drawable.msg_discussion, LocaleController.getString(R.string.OpexgramCommunityFeature3Title), LocaleController.getString(R.string.OpexgramCommunityFeature3Text));
        ButtonWithCounterView q = of4.q(context, resourceProvider);
        q.setText(LocaleController.getString(R.string.OpexgramCommunityOpen), false);
        q.setOnClickListener(new gb2(sheet, baseFragment, invite, (byte) 10));
        m.addView(q, LayoutHelper.createLinear(-1, 48, 7, 0, 12, 0, 4));
        TextView makeTextView3 = TextHelper.makeTextView(context, 14.0f, i7, true, resourceProvider);
        makeTextView3.setGravity(17);
        makeTextView3.setText(LocaleController.getString(R.string.OpexgramCommunityLater));
        makeTextView3.setBackground(Theme.createRadSelectorDrawable(Theme.getColor(Theme.key_listSelector, resourceProvider), 8.0f, 8.0f));
        makeTextView3.setOnClickListener(new b4(sheet, (byte) 3));
        m.addView(makeTextView3, LayoutHelper.createLinear(-1, 44, 7, 0, 4, 0, 2));
        BottomSheet.Builder builder = new BottomSheet.Builder(context, false, resourceProvider);
        builder.setCustomView(m);
        sheet[0] = builder.create();
        sheet[0].useBackgroundTopPadding = false;
        sheet[0].fixNavigationBar();
        if (baseFragment.showDialog(sheet[0]) == null) {
            pf4.a = false;
            return;
        }
        rf4.a();
        if (!rf4.e && !rf4.f) {
            rf4.d = System.currentTimeMillis() + 1728000000L + (long) (rf4.a.nextFloat() * 8.64E8f);
            rf4.c().edit().putLong("next_show", rf4.d).apply();
        }
    }

    public /* synthetic */ ua3(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.d = obj2;
    }

    public /* synthetic */ ua3(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = i;
    }
}
