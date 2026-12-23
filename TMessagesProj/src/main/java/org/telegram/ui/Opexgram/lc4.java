package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;

import org.telegram.messenger.UserObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class lc4 extends UniversalFragment implements NotificationCenter.NotificationCenterDelegate {
    public List a;

    private static void bindEventAction(View view) {
        if (view instanceof TextCell) {
            TextCell cell = (TextCell) view;
            cell.setPrioritizeTitleOverValue(true);
            cell.setSubtitle((CharSequence) null);
        }
    }

    public static Bundle f(long j) {
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            return bundle;
        }
        bundle.putLong("chat_id", -j);
        return bundle;
    }

    public final View createView(Context context) {
        View createView = super.createView(context);
        ((UniversalFragment) this).listView.setSections();
        return createView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == NotificationCenter.botEventsUpdated) {
            this.a = jc4.d(this.currentAccount);
            jc4.e(this.currentAccount);
            UniversalRecyclerView universalRecyclerView = ((UniversalFragment) this).listView;
            if (universalRecyclerView != null) {
                universalRecyclerView.adapter.update(true);
                ((UniversalFragment) this).listView.adapter.notifyDataSetChanged();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        int i;
        String string;
        TLRPC.User user;
        x93.s(R.string.OpexgramBotEventsLog, arrayList);
        if (this.a.isEmpty()) {
            arrayList.add(UItem.asButton(-1, LocaleController.getString(R.string.OpexgramBotEventsEmpty)).onBind(lc4::bindEventAction));
            w80.q(R.string.OpexgramBotEventsInfo, arrayList);
            return;
        }
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            ic4 ic4Var = (ic4) this.a.get(i2);
            int i3 = i2 + 100;
            byte b = ic4Var.a;
            switch (b) {
                case 0:
                    i = R.drawable.menu_feature_hands;
                    break;
                case 1:
                case 2:
                    i = R.drawable.msg_search;
                    break;
                case 3:
                    i = R.drawable.msg_block;
                    break;
                case 4:
                    i = R.drawable.msg_bot;
                    break;
                case 5:
                    i = R.drawable.msg_addcontact;
                    break;
                case 6:
                case 7:
                    i = R.drawable.msg_payment_card;
                    break;
                case 8:
                default:
                    i = R.drawable.msg_info;
                    break;
                case 9:
                    i = R.drawable.filled_limit_boost;
                    break;
            }
            long j = ic4Var.c;
            switch (b) {
                case 0:
                    string = LocaleController.getString(R.string.OpexgramBotEventCallback);
                    break;
                case 1:
                    string = LocaleController.getString(R.string.OpexgramBotEventInlineQuery);
                    break;
                case 2:
                    string = LocaleController.getString(R.string.OpexgramBotEventInlineSent);
                    break;
                case 3:
                    string = LocaleController.getString(R.string.OpexgramBotEventStopped);
                    break;
                case 4:
                    string = LocaleController.getString(R.string.OpexgramBotEventStarted);
                    break;
                case 5:
                    string = LocaleController.getString(R.string.OpexgramBotEventJoinRequest);
                    break;
                case 6:
                    string = LocaleController.getString(R.string.OpexgramBotEventPrecheckout);
                    break;
                case 7:
                    string = LocaleController.getString(R.string.OpexgramBotEventShipping);
                    break;
                case 8:
                    string = LocaleController.getString(R.string.OpexgramBotEventBusiness);
                    break;
                case 9:
                    string = LocaleController.getString(R.string.OpexgramBotEventBoost);
                    break;
                default:
                    string = LocaleController.getString(R.string.OpexgramBotEventSubscription);
                    break;
            }
            if (j != 0 && (user = MessagesController.getInstance(this.currentAccount).getUser(Long.valueOf(j))) != null) {
                StringBuilder n = nv1.n(string);
                n.append(" \u00b7 ");
                n.append(UserObject.getFirstName(user));
                string = n.toString();
            }
            arrayList.add(UItem.asButton(i3, i, string, LocaleController.getInstance().getFormatterDay().format(ic4Var.b * 1000)).onBind(new kc4(this, ic4Var)));
        }
        w80.q(R.string.OpexgramBotEventsInfo, arrayList);
        arrayList.add(UItem.asButton(-2, R.drawable.msg_delete, LocaleController.getString(R.string.OpexgramBotEventsClear)).red().onBind(lc4::bindEventAction));
        arrayList.add(UItem.asShadow((CharSequence) null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g() {
        int i = this.currentAccount;
        if (jc4.c(i)) {
            return;
        }
        ArrayList arrayList = jc4.a;
        synchronized (arrayList) {
            ((ArrayList) arrayList.get(i)).clear();
            jc4.b[i] = 0;
        }
        AndroidUtilities.runOnUIThread(new g30(i, (byte) 11));
    }

    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramBotEvents);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onClick(UItem uItem, View view, int i, float f, float f2) {
        int i2;
        int i3 = uItem.id;
        if (i3 == -2) {
            new AlertDialog.Builder(getContext(), getResourceProvider()).setTitle(LocaleController.getString(R.string.OpexgramBotEventsClearTitle)).setMessage(LocaleController.getString(R.string.OpexgramBotEventsClearMessage)).setNegativeButton(LocaleController.getString(R.string.Cancel), null).setPositiveButton(LocaleController.getString(R.string.OpexgramClear), new xx3(this, (byte) 12)).makeRed(-1).show();
            return;
        }
        if (i3 < 100 || (i2 = i3 - 100) >= this.a.size()) {
            return;
        }
        long j = ((ic4) this.a.get(i2)).d;
        if (j == 0 || !getMessagesController().checkCanOpenChat(f(j), this)) {
            return;
        }
        presentFragment(new ChatActivity(f(j)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onFragmentCreate() {
        this.a = jc4.d(this.currentAccount);
        jc4.e(this.currentAccount);
        getNotificationCenter().addObserver(this, NotificationCenter.botEventsUpdated);
        return super/*org.telegram.ui.BaseFragment*/.onFragmentCreate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onFragmentDestroy() {
        getNotificationCenter().removeObserver(this, NotificationCenter.botEventsUpdated);
        super/*org.telegram.ui.BaseFragment*/.onFragmentDestroy();
    }

    public final boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }
}
