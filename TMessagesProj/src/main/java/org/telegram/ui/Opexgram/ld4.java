package org.telegram.ui.Opexgram;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.Stars.StarsIntroActivity;

public final class ld4 extends UniversalFragment implements NotificationCenter.NotificationCenterDelegate {
    public int a = -1;
    public TLGen_BotMenuButton b;
    public TLRPC.TL_chatAdminRights c;
    public TLRPC.TL_chatAdminRights d;
    public boolean e;
    public TL_stars.StarsAmount f;
    public long h;

    @Override
    public View createView(Context context) {
        View createView = super.createView(context);
        this.listView.setSections();
        return createView;
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == NotificationCenter.botEventsUpdated) {
            f();
        }
    }

    public final void f() {
        UniversalRecyclerView universalRecyclerView = this.listView;
        if (universalRecyclerView == null) {
            return;
        }
        universalRecyclerView.adapter.update(true);
    }

    @Override
    public void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        x93.s(R.string.OpexgramBotChat, arrayList);

        String commands = this.a >= 0 ? String.valueOf(this.a) : LocaleController.getString(R.string.Loading);
        arrayList.add(UItem.asButton(4, R.drawable.msg_list, LocaleController.getString(R.string.OpexgramBotCommands), commands).onBind(new jd4((byte) 0)));

        String menuButton = null;
        TLGen_BotMenuButton botMenuButton = this.b;
        if (botMenuButton != null) {
            if (botMenuButton instanceof TLGen_BotMenuButton_botMenuButton) {
                String text = ((TLGen_BotMenuButton_botMenuButton) botMenuButton).text;
                if (!TextUtils.isEmpty(text)) {
                    menuButton = text.replace('\n', ' ');
                    if (menuButton.length() > 22) {
                        menuButton = menuButton.substring(0, Character.isHighSurrogate(menuButton.charAt(20)) ? 20 : 21).concat("…");
                    }
                }
            } else {
                menuButton = LocaleController.getString(R.string.OpexgramBotCommands);
            }
        }
        arrayList.add(UItem.asButton(9, R.drawable.msg_bots, LocaleController.getString(R.string.OpexgramBotMenuButton), menuButton).onBind(new jd4((byte) 0)));

        qc4 a = rc4.a(this.currentAccount);
        int languages = (a != null && a.c) ? a.e.size() : -1;
        arrayList.add(UItem.asButton(10, R.drawable.msg_language, LocaleController.getString(R.string.OpexgramBotLanguages), languages > 0 ? String.valueOf(languages) : null).onBind(new jd4((byte) 0)));
        arrayList.add(UItem.asShadow((CharSequence) null));

        x93.s(R.string.OpexgramBotGroupsChannels, arrayList);

        String groupValue = null;
        if (this.e) {
            int count = 0;
            TLRPC.TL_chatAdminRights groupRights = this.c;
            if (groupRights != null) {
                for (int right : hd4.a) {
                    if (hd4.a(groupRights, right)) {
                        count++;
                    }
                }
            }
            groupValue = count > 0 ? String.valueOf(count) : LocaleController.getString(R.string.PasswordOff);
        }
        arrayList.add(UItem.asButton(11, R.drawable.msg_groups, LocaleController.getString(R.string.OpexgramBotGroupRights), groupValue).onBind(new jd4((byte) 0)));

        String channelValue = null;
        if (this.e) {
            int count = 0;
            TLRPC.TL_chatAdminRights channelRights = this.d;
            if (channelRights != null) {
                for (int right : hd4.b) {
                    if (hd4.a(channelRights, right)) {
                        count++;
                    }
                }
            }
            channelValue = count > 0 ? String.valueOf(count) : LocaleController.getString(R.string.PasswordOff);
        }
        arrayList.add(UItem.asButton(12, R.drawable.msg_channel, LocaleController.getString(R.string.OpexgramBotChannelRights), channelValue).onBind(new jd4((byte) 0)));

        w80.q(R.string.OpexgramBotRightsInfo, arrayList);
        x93.s(R.string.OpexgramBotStars, arrayList);

        CharSequence starsValue = null;
        if (this.f != null) {
            starsValue = StarsIntroActivity.replaceStarsWithPlain("⭐️" + LocaleController.formatNumber(this.f.amount, ','), 0.9f);
        }
        arrayList.add(UItem.asButton(13, R.drawable.msg_fave, LocaleController.getString(R.string.StarsBalance), starsValue).onBind(new jd4((byte) 0)));

        arrayList.add(UItem.asButton(6, R.drawable.menu_gift, LocaleController.getString(R.string.SendAGift)).onBind(new jd4((byte) 0)));
        w80.q(R.string.OpexgramBotGiftsInfo, arrayList);

        x93.s(R.string.OpexgramBotActivity, arrayList);

        int events = 0;
        if (!jc4.c(this.currentAccount)) {
            synchronized (jc4.a) {
                events = jc4.b[this.currentAccount];
            }
        }
        CharSequence eventsValue;
        if (events > 0) {
            eventsValue = LocaleController.formatString(R.string.OpexgramBotEventsNew, Integer.valueOf(events));
        } else {
            int pending = jc4.b(this.currentAccount);
            eventsValue = pending > 0 ? String.valueOf(pending) : null;
        }
        arrayList.add(UItem.asButton(5, R.drawable.msg_log, LocaleController.getString(R.string.OpexgramBotEvents), eventsValue).onBind(new jd4((byte) 0)));

        List business = ec4.c(this.currentAccount);
        CharSequence businessValue;
        if (business.size() > 0) {
            businessValue = String.valueOf(business.size());
        } else {
            TLGen_User user = UserConfig.getInstance(this.currentAccount).getCurrentUser();
            businessValue = (user != null && !user.bot_business) ? LocaleController.getString(R.string.PasswordOff) : null;
        }
        arrayList.add(UItem.asButton(14, R.drawable.msg_work, LocaleController.getString(R.string.OpexgramBotBusiness), businessValue).onBind(new jd4((byte) 0)));
        arrayList.add(UItem.asShadow((CharSequence) null));
    }

    public final void g(long j) {
        if (getContext() == null) {
            return;
        }
        new GiftSheet(getContext(), this.currentAccount, j, null, null).show();
    }

    @Override
    public CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramBotSettings);
    }

    @Override
    public boolean onFragmentCreate() {
        getNotificationCenter().addObserver(this, NotificationCenter.botEventsUpdated);
        ec4.d(this.currentAccount);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        getNotificationCenter().removeObserver(this, NotificationCenter.botEventsUpdated);
        super.onFragmentDestroy();
    }

    @Override
    public boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }

    @Override
    public void onResume() {
        super.onResume();
        getConnectionsManager().sendRequest(new tb4(), new kd4(this, (byte) 2));

        TLMethod_bots_getBotMenuButton getBotMenuButton = new TLMethod_bots_getBotMenuButton();
        getBotMenuButton.user_id = new TLGen_InputUser_inputUserEmpty();
        getConnectionsManager().sendRequest(getBotMenuButton, new kd4(this, (byte) 3));

        TLMethod_users_getFullUser getFullUser = new TLMethod_users_getFullUser();
        getFullUser.id = new TLGen_InputUser_inputUserSelf();
        getConnectionsManager().sendRequest(getFullUser, new kd4(this, (byte) 0));

        TLMethod_payments_getStarsTransactions getStarsTransactions = new TLMethod_payments_getStarsTransactions();
        TLGen_User currentUser = UserConfig.getInstance(this.currentAccount).getCurrentUser();
        if (currentUser == null) {
            getStarsTransactions.peer = new TLGen_InputPeer_inputPeerSelf();
        } else {
            TLGen_InputPeer_inputPeerUser peer = new TLGen_InputPeer_inputPeerUser();
            peer.user_id = currentUser.id;
            peer.access_hash = currentUser.access_hash;
            getStarsTransactions.peer = peer;
        }
        getStarsTransactions.offset = li7.a(-223499233924648L);
        getStarsTransactions.limit = 1;
        getConnectionsManager().sendRequest(getStarsTransactions, new kd4(this, (byte) 1));

        f();
        long old = this.h;
        if (old != 0) {
            this.h = 0;
            AndroidUtilities.runOnUIThread(new kj(this, old, (byte) 19), 220L);
        }
    }
}
