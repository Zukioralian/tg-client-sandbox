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
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC$TL_chatAdminRights;
import org.telegram.tgnet.TLRPC$TL_users_userFull;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;
import org.telegram.ui.Gifts.GiftSheet;
import org.telegram.ui.Stars.StarsIntroActivity;

public final class ld4 extends UniversalFragment implements NotificationCenter.NotificationCenterDelegate {
    public int a;
    public TL_bots.BotMenuButton b;
    public TLRPC$TL_chatAdminRights c;
    public TLRPC$TL_chatAdminRights d;
    public boolean e;
    public TL_stars.StarsAmount f;
    public long h;

    @Override // org.telegram.ui.Components.UniversalFragment
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.listView.setSections();
        return createView;
    }

    public final void didReceivedNotification(int i, int i2, Object... objArr) {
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

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00b6  */
    @Override // org.telegram.ui.Components.UniversalFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        String str;
        int i;
        String valueOf;
        int i2;
        String valueOf2;
        int i3;
        int i4;
        String valueOf3;
        int size;
        String string;
        x93.s(R.string.OpexgramBotChat, arrayList);
        int i5 = R.drawable.msg_list;
        String string2 = LocaleController.getString(R.string.OpexgramBotCommands);
        int i6 = this.a;
        UItem asButton = UItem.asButton(4, i5, string2, i6 < 0 ? LocaleController.getString(R.string.Loading) : String.valueOf(i6));
        byte b = 0;
        arrayList.add(asButton.onBind(new jd4(b)));
        int i7 = R.drawable.msg_bots;
        String string3 = LocaleController.getString(R.string.OpexgramBotMenuButton);
        TL_bots.TL_botMenuButton tL_botMenuButton = this.b;
        if (tL_botMenuButton != null) {
            if (tL_botMenuButton instanceof TL_bots.TL_botMenuButton) {
                String str2 = tL_botMenuButton.text;
                if (!TextUtils.isEmpty(str2)) {
                    str = str2.replace('\n', ' ');
                    if (str.length() > 22) {
                        str = str.substring(0, Character.isHighSurrogate(str.charAt(20)) ? 20 : 21).concat("\u2026");
                    }
                }
            } else {
                str = LocaleController.getString(R.string.OpexgramBotCommands);
            }
            arrayList.add(UItem.asButton(9, i7, string3, str).onBind(new jd4(b)));
            qc4 a = rc4.a(((BaseFragment) this).currentAccount);
            int size2 = (a == null && a.c) ? a.e.size() : -1;
            arrayList.add(UItem.asButton(10, R.drawable.msg_language, LocaleController.getString(R.string.OpexgramBotLanguages), size2 <= 0 ? String.valueOf(size2) : null).onBind(new jd4(b)));
            arrayList.add(UItem.asShadow((CharSequence) null));
            x93.s(R.string.OpexgramBotGroupsChannels, arrayList);
            int i8 = R.drawable.msg_groups;
            String string4 = LocaleController.getString(R.string.OpexgramBotGroupRights);
            TLRPC$TL_chatAdminRights tLRPC$TL_chatAdminRights = this.c;
            if (this.e) {
                valueOf = null;
            } else {
                if (tLRPC$TL_chatAdminRights == null) {
                    i = 0;
                } else {
                    i = 0;
                    for (int i9 : hd4.a) {
                        if (hd4.a(tLRPC$TL_chatAdminRights, i9)) {
                            i++;
                        }
                    }
                }
                valueOf = i > 0 ? String.valueOf(i) : LocaleController.getString(R.string.PasswordOff);
            }
            arrayList.add(UItem.asButton(11, i8, string4, valueOf).onBind(new jd4(b)));
            int i10 = R.drawable.msg_channel;
            String string5 = LocaleController.getString(R.string.OpexgramBotChannelRights);
            TLRPC$TL_chatAdminRights tLRPC$TL_chatAdminRights2 = this.d;
            if (this.e) {
                valueOf2 = null;
            } else {
                if (tLRPC$TL_chatAdminRights2 == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    for (int i11 : hd4.b) {
                        if (hd4.a(tLRPC$TL_chatAdminRights2, i11)) {
                            i2++;
                        }
                    }
                }
                valueOf2 = i2 > 0 ? String.valueOf(i2) : LocaleController.getString(R.string.PasswordOff);
            }
            arrayList.add(UItem.asButton(12, i10, string5, valueOf2).onBind(new jd4(b)));
            w80.q(R.string.OpexgramBotRightsInfo, arrayList);
            x93.s(R.string.OpexgramBotStars, arrayList);
            int i12 = R.drawable.msg_fave;
            String string6 = LocaleController.getString(R.string.StarsBalance);
            TL_stars.StarsAmount starsAmount = this.f;
            arrayList.add(UItem.asButton(13, i12, string6, starsAmount != null ? null : StarsIntroActivity.replaceStarsWithPlain("\u2b50\ufe0f" + LocaleController.formatNumber(starsAmount.amount, ','), 0.9f)).onBind(new jd4(b)));
            arrayList.add(UItem.asButton(6, R.drawable.menu_gift, LocaleController.getString(R.string.SendAGift)).onBind(new jd4(b)));
            w80.q(R.string.OpexgramBotGiftsInfo, arrayList);
            x93.s(R.string.OpexgramBotActivity, arrayList);
            int i13 = R.drawable.msg_log;
            String string7 = LocaleController.getString(R.string.OpexgramBotEvents);
            i3 = ((BaseFragment) this).currentAccount;
            if (jc4.c(i3)) {
                synchronized (jc4.a) {
                    i4 = jc4.b[i3];
                }
            } else {
                i4 = 0;
            }
            if (i4 <= 0) {
                valueOf3 = LocaleController.formatString(R.string.OpexgramBotEventsNew, Integer.valueOf(i4));
            } else {
                int b2 = jc4.b(((BaseFragment) this).currentAccount);
                valueOf3 = b2 > 0 ? String.valueOf(b2) : null;
            }
            arrayList.add(UItem.asButton(5, i13, string7, valueOf3).onBind(new jd4(b)));
            int i14 = R.drawable.msg_work;
            String string8 = LocaleController.getString(R.string.OpexgramBotBusiness);
            size = ec4.c(((BaseFragment) this).currentAccount).size();
            if (size <= 0) {
                string = String.valueOf(size);
            } else {
                TLRPC.User currentUser = getUserConfig().getCurrentUser();
                string = (currentUser == null || currentUser.bot_business) ? null : LocaleController.getString(R.string.PasswordOff);
            }
            arrayList.add(UItem.asButton(14, i14, string8, string).onBind(new jd4(b)));
            arrayList.add(UItem.asShadow((CharSequence) null));
        }
        str = null;
        arrayList.add(UItem.asButton(9, i7, string3, str).onBind(new jd4(b)));
        qc4 a2 = rc4.a(((BaseFragment) this).currentAccount);
        if (a2 == null) {
        }
        arrayList.add(UItem.asButton(10, R.drawable.msg_language, LocaleController.getString(R.string.OpexgramBotLanguages), size2 <= 0 ? String.valueOf(size2) : null).onBind(new jd4(b)));
        arrayList.add(UItem.asShadow((CharSequence) null));
        x93.s(R.string.OpexgramBotGroupsChannels, arrayList);
        int i82 = R.drawable.msg_groups;
        String string42 = LocaleController.getString(R.string.OpexgramBotGroupRights);
        TLRPC$TL_chatAdminRights tLRPC$TL_chatAdminRights3 = this.c;
        if (this.e) {
        }
        arrayList.add(UItem.asButton(11, i82, string42, valueOf).onBind(new jd4(b)));
        int i102 = R.drawable.msg_channel;
        String string52 = LocaleController.getString(R.string.OpexgramBotChannelRights);
        TLRPC$TL_chatAdminRights tLRPC$TL_chatAdminRights22 = this.d;
        if (this.e) {
        }
        arrayList.add(UItem.asButton(12, i102, string52, valueOf2).onBind(new jd4(b)));
        w80.q(R.string.OpexgramBotRightsInfo, arrayList);
        x93.s(R.string.OpexgramBotStars, arrayList);
        int i122 = R.drawable.msg_fave;
        String string62 = LocaleController.getString(R.string.StarsBalance);
        TL_stars.StarsAmount starsAmount2 = this.f;
        if (starsAmount2 != null) {
        }
        arrayList.add(UItem.asButton(13, i122, string62, starsAmount2 != null ? null : StarsIntroActivity.replaceStarsWithPlain("\u2b50\ufe0f" + LocaleController.formatNumber(starsAmount2.amount, ','), 0.9f)).onBind(new jd4(b)));
        arrayList.add(UItem.asButton(6, R.drawable.menu_gift, LocaleController.getString(R.string.SendAGift)).onBind(new jd4(b)));
        w80.q(R.string.OpexgramBotGiftsInfo, arrayList);
        x93.s(R.string.OpexgramBotActivity, arrayList);
        int i132 = R.drawable.msg_log;
        String string72 = LocaleController.getString(R.string.OpexgramBotEvents);
        i3 = ((BaseFragment) this).currentAccount;
        if (jc4.c(i3)) {
        }
        if (i4 <= 0) {
        }
        arrayList.add(UItem.asButton(5, i132, string72, valueOf3).onBind(new jd4(b)));
        int i142 = R.drawable.msg_work;
        String string82 = LocaleController.getString(R.string.OpexgramBotBusiness);
        size = ec4.c(((BaseFragment) this).currentAccount).size();
        if (size <= 0) {
        }
        arrayList.add(UItem.asButton(14, i142, string82, string).onBind(new jd4(b)));
        arrayList.add(UItem.asShadow((CharSequence) null));
    }

    public final void g(long j) {
        if (getContext() == null) {
            return;
        }
        new GiftSheet(getContext(), ((BaseFragment) this).currentAccount, j, (List) null, (Utilities.Callback) null).show();
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramBotSettings);
    }

    public final boolean onFragmentCreate() {
        getNotificationCenter().addObserver(this, NotificationCenter.botEventsUpdated);
        ec4.d(((BaseFragment) this).currentAccount);
        return super.onFragmentCreate();
    }

    public final void onFragmentDestroy() {
        getNotificationCenter().removeObserver(this, NotificationCenter.botEventsUpdated);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.Components.UniversalFragment
    public final boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }

    public final void onResume() {
        TLRPC.TL_inputPeerSelf tL_inputPeerSelf;
        super.onResume();
        final byte b = 2;
        getConnectionsManager().sendRequest(new tb4(), new RequestDelegate(this) { // from class: kd4
            public final /* synthetic */ ld4 b;

            {
                this.b = this;
            }

            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b2 = b;
                final ld4 ld4Var = this.b;
                switch (b2) {
                    case 0:
                        final byte b3 = 1;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b3;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b4) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        final byte b4 = 0;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b42) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    case 2:
                        final byte b5 = 2;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b42) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b6 = 3;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b6;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b42) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        TLObject getbotmenubutton = new TL_bots.getBotMenuButton();
        ((TL_bots.getBotMenuButton) getbotmenubutton).user_id = new TLRPC.TL_inputUserEmpty();
        final byte b2 = 3;
        getConnectionsManager().sendRequest(getbotmenubutton, new RequestDelegate(this) { // from class: kd4
            public final /* synthetic */ ld4 b;

            {
                this.b = this;
            }

            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b22 = b2;
                final ld4 ld4Var = this.b;
                switch (b22) {
                    case 0:
                        final byte b3 = 1;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b3;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b42) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        final byte b4 = 0;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b42) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    case 2:
                        final byte b5 = 2;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b42) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b6 = 3;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b6;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b42) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        TLObject tL_users_getFullUser = new TLRPC.TL_users_getFullUser();
        ((TLRPC.TL_users_getFullUser) tL_users_getFullUser).id = new TLRPC.TL_inputUserSelf();
        final byte b3 = 0;
        getConnectionsManager().sendRequest(tL_users_getFullUser, new RequestDelegate(this) { // from class: kd4
            public final /* synthetic */ ld4 b;

            {
                this.b = this;
            }

            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b22 = b3;
                final ld4 ld4Var = this.b;
                switch (b22) {
                    case 0:
                        final byte b32 = 1;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b32;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b42) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        final byte b4 = 0;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b4;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b42) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    case 2:
                        final byte b5 = 2;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b5;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b42) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b6 = 3;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b6;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b42) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        TLObject tL_payments_getStarsTransactions = new TL_stars.TL_payments_getStarsTransactions();
        TLRPC.User currentUser = UserConfig.getInstance(((BaseFragment) this).currentAccount).getCurrentUser();
        if (currentUser == null) {
            tL_inputPeerSelf = new TLRPC.TL_inputPeerSelf();
        } else {
            TLRPC.TL_inputPeerSelf tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
            ((TLRPC.InputPeer) tL_inputPeerUser).user_id = currentUser.id;
            ((TLRPC.InputPeer) tL_inputPeerUser).access_hash = currentUser.access_hash;
            tL_inputPeerSelf = tL_inputPeerUser;
        }
        ((TL_stars.TL_payments_getStarsTransactions) tL_payments_getStarsTransactions).peer = tL_inputPeerSelf;
        ((TL_stars.TL_payments_getStarsTransactions) tL_payments_getStarsTransactions).offset = "";
        final byte b4 = 1;
        ((TL_stars.TL_payments_getStarsTransactions) tL_payments_getStarsTransactions).limit = 1;
        getConnectionsManager().sendRequest(tL_payments_getStarsTransactions, new RequestDelegate(this) { // from class: kd4
            public final /* synthetic */ ld4 b;

            {
                this.b = this;
            }

            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b22 = b4;
                final ld4 ld4Var = this.b;
                switch (b22) {
                    case 0:
                        final byte b32 = 1;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b42 = b32;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b42) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    case 1:
                        final byte b42 = 0;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b422 = b42;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b422) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    case 2:
                        final byte b5 = 2;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b422 = b5;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b422) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                    default:
                        final byte b6 = 3;
                        AndroidUtilities.runOnUIThread(new Runnable() { // from class: id4
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b422 = b6;
                                TL_bots.BotMenuButton botMenuButton = tLObject;
                                ld4 ld4Var2 = ld4Var;
                                switch (b422) {
                                    case 0:
                                        if (botMenuButton instanceof TL_stars.StarsStatus) {
                                            ld4Var2.f = ((TL_stars.StarsStatus) botMenuButton).balance;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (botMenuButton instanceof TLRPC$TL_users_userFull) {
                                            ld4Var2.c = pb4.f(botMenuButton, false);
                                            ld4Var2.d = pb4.f(botMenuButton, true);
                                            ld4Var2.e = true;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (botMenuButton instanceof Vector) {
                                            ld4Var2.a = ((Vector) botMenuButton).objects.size();
                                        } else if (ld4Var2.a < 0) {
                                            ld4Var2.a = 0;
                                        }
                                        ld4Var2.f();
                                        break;
                                    default:
                                        if (botMenuButton instanceof TL_bots.BotMenuButton) {
                                            ld4Var2.b = botMenuButton;
                                            ld4Var2.f();
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        break;
                }
            }
        });
        f();
        long j = this.h;
        if (j != 0) {
            this.h = 0L;
            AndroidUtilities.runOnUIThread(new kj((Object) this, j, (byte) 19), 220L);
        }
    }
}
