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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03c3  */
    /* JADX WARN: Type inference failed for: r6v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v27 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite;
        Dialog[] dialogArr;
        Dialog[] dialogArr2;
        boolean z;
        byte b = this.a;
        byte[] bArr = null;
        int i = -1;
        int i2 = 0;
        r6 = 0;
        int i3 = 0;
        i2 = 0;
        int i4 = this.c;
        Object obj = this.d;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((MediaDataController) obj2).lambda$loadStickers$93(i4, (Utilities.Callback) obj);
                break;
            case 1:
                ((MediaDataController) obj2).lambda$putPremiumPromoToCache$10((TLRPC.TL_help_premiumPromo) obj, i4);
                break;
            case 2:
                ((MediaDataController) obj2).lambda$updateEmojiStatuses$236(i4, (TL_account.TL_emojiStatuses) obj);
                break;
            case 3:
                ((MediaDataController) obj2).lambda$toggleStickerSetInternal$116((TLRPC.StickerSet) obj, i4);
                break;
            case 4:
                MessageAuthorView.a((MessageAuthorView) obj2, (TLObject) obj, i4);
                break;
            case 5:
                mn3.a((BaseFragment) obj2, i4 + 1, (List) obj);
                break;
            case 6:
                ((MessagesController) obj2).lambda$loadGlobalNotificationsSettings$213((TLObject) obj, i4);
                break;
            case 7:
                ((MessagesController) obj2).lambda$migrateDialogs$227((TLRPC.messages_Dialogs) obj, i4);
                break;
            case 8:
                ((MessagesController) obj2).lambda$checkCanOpenChat$478(i4, (BaseFragment) obj);
                break;
            case 9:
                ((MessagesController.DialogPhotos) obj2).lambda$loadCache$4(i4, (HashMap) obj);
                break;
            case 10:
                ((MessagesStorage) obj2).lambda$broadcastScheduledMessagesChange$243((Long) obj, i4);
                break;
            case 11:
                ((MessagesStorage) obj2).lambda$putDialogs$276((TLRPC.messages_Dialogs) obj, i4);
                break;
            case 12:
                ((MessagesStorage) obj2).lambda$getNewsFeedCache$55(i4, (Utilities.Callback) obj);
                break;
            case 13:
                ((MessagesStorage) obj2).lambda$markMessageAsSendError$230(i4, (TLRPC.Message) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                NativeInstance.d((NativeInstance) obj2, i4, (String) obj);
                break;
            case Maneuver.TYPE_ON_RAMP_NORMAL_LEFT /* 15 */:
                NotificationCenter.c((NotificationCenter) obj2, i4, (Object[]) obj);
                break;
            case 16:
                ((NotificationsController) obj2).lambda$processNewMessages$26((ArrayList) obj, i4);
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
                TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TLObject) obj;
                BaseFragment baseFragment = (BaseFragment) ((WeakReference) obj2).get();
                if (pf4.a(baseFragment)) {
                    ArrayList arrayList = new ArrayList();
                    if (tL_chatlists_chatlistInvite2 instanceof TL_chatlists.TL_chatlists_chatlistInvite) {
                        tL_chatlists_chatlistInvite = tL_chatlists_chatlistInvite2;
                        if (!tL_chatlists_chatlistInvite.peers.isEmpty()) {
                            arrayList.addAll(tL_chatlists_chatlistInvite.peers);
                            MessagesController.getInstance(i4).putChats(tL_chatlists_chatlistInvite.chats, false);
                            MessagesController.getInstance(i4).putUsers(tL_chatlists_chatlistInvite.users, false);
                        }
                    } else if (tL_chatlists_chatlistInvite2 instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        tL_chatlists_chatlistInvite = (TL_chatlists.TL_chatlists_chatlistInviteAlready) tL_chatlists_chatlistInvite2;
                        if (((TL_chatlists.TL_chatlists_chatlistInviteAlready) tL_chatlists_chatlistInvite).missing_peers.isEmpty()) {
                            rf4.b();
                            break;
                        } else {
                            arrayList.addAll(((TL_chatlists.TL_chatlists_chatlistInviteAlready) tL_chatlists_chatlistInvite).missing_peers);
                            MessagesController.getInstance(i4).putChats(((TL_chatlists.TL_chatlists_chatlistInviteAlready) tL_chatlists_chatlistInvite).chats, false);
                            MessagesController.getInstance(i4).putUsers(((TL_chatlists.TL_chatlists_chatlistInviteAlready) tL_chatlists_chatlistInvite).users, false);
                        }
                    } else {
                        tL_chatlists_chatlistInvite = null;
                    }
                    if (pf4.a(baseFragment)) {
                        Context context = baseFragment.getContext();
                        Theme.ResourcesProvider resourceProvider = baseFragment.getResourceProvider();
                        Dialog[] dialogArr3 = new BottomSheet[1];
                        LinearLayout m = of4.m(context, 1);
                        m.setPadding(AndroidUtilities.dp(16.0f), AndroidUtilities.dp(18.0f), AndroidUtilities.dp(16.0f), AndroidUtilities.dp(8.0f));
                        int currentAccount = baseFragment.getCurrentAccount();
                        RLottieImageView qf4Var = new qf4(context, resourceProvider);
                        ((qf4) qf4Var).n = 0;
                        ((qf4) qf4Var).p = null;
                        if (!arrayList.isEmpty()) {
                            ArrayList arrayList2 = new ArrayList();
                            MessagesController messagesController = MessagesController.getInstance(currentAccount);
                            int i5 = 0;
                            while (i5 < arrayList.size()) {
                                Dialog[] dialogArr4 = dialogArr3;
                                long peerId = MessageObject.getPeerId((TLRPC.Peer) arrayList.get(i5));
                                TLRPC.User user = DialogObject.isUserDialog(peerId) ? messagesController.getUser(Long.valueOf(peerId)) : messagesController.getChat(Long.valueOf(-peerId));
                                if (user != null) {
                                    arrayList2.add(user);
                                }
                                i5++;
                                dialogArr3 = dialogArr4;
                            }
                            dialogArr = dialogArr3;
                            if (!arrayList2.isEmpty()) {
                                int size = arrayList2.size() > 4 ? 3 : arrayList2.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    TLRPC.User user2 = (TLObject) arrayList2.get(i6);
                                    ((qf4) qf4Var).d[i6] = ia4.a(user2);
                                    boolean z2 = user2 instanceof TLRPC.User;
                                    AvatarDrawable[] avatarDrawableArr = ((qf4) qf4Var).c;
                                    if (z2) {
                                        avatarDrawableArr[i6].setInfo(currentAccount, user2);
                                    } else {
                                        avatarDrawableArr[i6].setInfo(currentAccount, (TLRPC.Chat) user2);
                                    }
                                    ((qf4) qf4Var).b[i6].setForUserOrChat(user2, avatarDrawableArr[i6]);
                                }
                                ((qf4) qf4Var).n = size;
                                if (arrayList2.size() > size) {
                                    ((qf4) qf4Var).p = new Text("+" + (arrayList2.size() - size), 17.0f, AndroidUtilities.bold());
                                }
                                qf4Var.requestLayout();
                                qf4Var.invalidate();
                                m.addView((View) qf4Var, LayoutHelper.createLinear(-2, -2, 1, 0, 0, 0, 16));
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
                                View q = of4.q(context, resourceProvider);
                                q.setText(LocaleController.getString(R.string.OpexgramCommunityOpen), false);
                                dialogArr2 = dialogArr;
                                q.setOnClickListener(new gb2(dialogArr2, baseFragment, tL_chatlists_chatlistInvite, (byte) 10));
                                m.addView(q, LayoutHelper.createLinear(-1, 48, 7, 0, 12, 0, 4));
                                TextView makeTextView3 = TextHelper.makeTextView(context, 14.0f, i7, true, resourceProvider);
                                makeTextView3.setGravity(17);
                                makeTextView3.setText(LocaleController.getString(R.string.OpexgramCommunityLater));
                                makeTextView3.setBackground(Theme.createRadSelectorDrawable(Theme.getColor(Theme.key_listSelector, resourceProvider), 8.0f, 8.0f));
                                makeTextView3.setOnClickListener(new b4(dialogArr2, (byte) 3));
                                m.addView(makeTextView3, LayoutHelper.createLinear(-1, 44, 7, 0, 4, 0, 2));
                                z = false;
                                BottomSheet.Builder builder = new BottomSheet.Builder(context, false, resourceProvider);
                                builder.setCustomView(m);
                                Dialog create = builder.create();
                                dialogArr2[0] = create;
                                ((BottomSheet) create).useBackgroundTopPadding = false;
                                create.fixNavigationBar();
                                if (baseFragment.showDialog(dialogArr2[0]) != null) {
                                    rf4.a();
                                    if (!rf4.e && !rf4.f) {
                                        rf4.d = System.currentTimeMillis() + 1728000000 + ((long) (rf4.a.nextFloat() * 8.64E8f));
                                        rf4.c().edit().putLong("next_show", rf4.d).apply();
                                        break;
                                    }
                                }
                            }
                        } else {
                            dialogArr = dialogArr3;
                        }
                        qf4Var = new RLottieImageView(context);
                        qf4Var.setScaleType(ImageView.ScaleType.CENTER);
                        qf4Var.setBackground(Theme.createCircleDrawable(AndroidUtilities.dp(96.0f), -3696085));
                        qf4Var.setAnimation(R.raw.folder_in, 56, 56);
                        qf4Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        qf4Var.playAnimation();
                        qf4Var.setLayoutParams(LayoutHelper.createLinear(96, 96));
                        m.addView((View) qf4Var, LayoutHelper.createLinear(-2, -2, 1, 0, 0, 0, 16));
                        TextView makeTextView4 = TextHelper.makeTextView(context, 20.0f, Theme.key_dialogTextBlack, true, resourceProvider);
                        makeTextView4.setGravity(17);
                        makeTextView4.setText(LocaleController.getString(R.string.OpexgramCommunityTitle));
                        m.addView(makeTextView4, LayoutHelper.createLinear(-1, -2, 16.0f, 0.0f, 16.0f, 6.0f));
                        int i72 = Theme.key_dialogTextGray2;
                        TextView makeTextView22 = TextHelper.makeTextView(context, 14.0f, i72, false, resourceProvider);
                        makeTextView22.setGravity(17);
                        makeTextView22.setText(LocaleController.getString(R.string.OpexgramCommunitySubtitle));
                        m.addView(makeTextView22, LayoutHelper.createLinear(-1, -2, 16.0f, 0.0f, 16.0f, 22.0f));
                        sf4.a(m, context, resourceProvider, R.drawable.msg_channel, LocaleController.getString(R.string.OpexgramCommunityFeature1Title), LocaleController.getString(R.string.OpexgramCommunityFeature1Text));
                        sf4.a(m, context, resourceProvider, R.drawable.msg_fave, LocaleController.getString(R.string.OpexgramCommunityFeature2Title), LocaleController.getString(R.string.OpexgramCommunityFeature2Text));
                        sf4.a(m, context, resourceProvider, R.drawable.msg_discussion, LocaleController.getString(R.string.OpexgramCommunityFeature3Title), LocaleController.getString(R.string.OpexgramCommunityFeature3Text));
                        View q2 = of4.q(context, resourceProvider);
                        q2.setText(LocaleController.getString(R.string.OpexgramCommunityOpen), false);
                        dialogArr2 = dialogArr;
                        q2.setOnClickListener(new gb2(dialogArr2, baseFragment, tL_chatlists_chatlistInvite, (byte) 10));
                        m.addView(q2, LayoutHelper.createLinear(-1, 48, 7, 0, 12, 0, 4));
                        TextView makeTextView32 = TextHelper.makeTextView(context, 14.0f, i72, true, resourceProvider);
                        makeTextView32.setGravity(17);
                        makeTextView32.setText(LocaleController.getString(R.string.OpexgramCommunityLater));
                        makeTextView32.setBackground(Theme.createRadSelectorDrawable(Theme.getColor(Theme.key_listSelector, resourceProvider), 8.0f, 8.0f));
                        makeTextView32.setOnClickListener(new b4(dialogArr2, (byte) 3));
                        m.addView(makeTextView32, LayoutHelper.createLinear(-1, 44, 7, 0, 4, 0, 2));
                        z = false;
                        BottomSheet.Builder builder2 = new BottomSheet.Builder(context, false, resourceProvider);
                        builder2.setCustomView(m);
                        Dialog create2 = builder2.create();
                        dialogArr2[0] = create2;
                        ((BottomSheet) create2).useBackgroundTopPadding = false;
                        create2.fixNavigationBar();
                        if (baseFragment.showDialog(dialogArr2[0]) != null) {
                        }
                    } else {
                        z = false;
                    }
                    pf4.a = z;
                    break;
                } else {
                    pf4.a = false;
                    break;
                }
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
                        int r6 = i4 == 1 ? 1 : 0;
                        if (ql4.i != r6) {
                            ql4.i = r6;
                            ql4.b().putInt("selection_button", r6);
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
                int i8 = 0;
                while (true) {
                    String[] strArr = fp4.f;
                    if (i8 < strArr.length) {
                        if (strArr[i8].equals(str)) {
                            i = i8;
                        } else {
                            i8++;
                        }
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
