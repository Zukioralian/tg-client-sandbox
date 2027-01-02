package org.telegram.ui.Opexgram;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Stars.StarsIntroActivity;

import java.util.ArrayList;

public final class od4 extends UniversalFragment {
    public final ArrayList a = new ArrayList();
    public TL_stars.StarsAmount b;
    public String c = "";
    public boolean d;
    public boolean e;
    public boolean f;
    public int h;

    @Override
    public final View createView(Context context) {
        View view = super.createView(context);
        this.listView.setSections();
        this.listView.addOnScrollListener(new h73(this, (byte) 2));
        j();
        return view;
    }

    public final void f(TL_stars.StarsTransaction starsTransaction, long j) {
        if (getContext() == null) {
            return;
        }
        String shortName = DialogObject.getShortName(this.currentAccount, j);
        new AlertDialog.Builder(getContext(), getResourceProvider())
                .setTitle(LocaleController.getString(R.string.StarsSubscriptionCancel))
                .setMessage(AndroidUtilities.replaceTags(LocaleController.formatString(R.string.OpexgramBotCancelSubscriptionMessage, shortName)))
                .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                .setPositiveButton(LocaleController.getString(R.string.StarsSubscriptionCancel), new nd4(this, starsTransaction, j, (byte) 0))
                .makeRed(-1)
                .show();
    }

    @Override
    public final void fillItems(ArrayList items, UniversalAdapter adapter) {
        x93.s(R.string.StarsTransactionsAll, items);
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            items.add(StarsIntroActivity.StarsTransactionView.Factory.asTransaction((TL_stars.StarsTransaction) arrayList.get(i), true));
        }
        if (!this.e) {
            items.add(UItem.asFlicker(items.size(), 7));
        } else if (arrayList.isEmpty() && !this.f) {
            x93.D(R.string.OpexgramBotTransactionsEmpty, -1, items);
        }
        w80.q(R.string.OpexgramBotStarsInfo, items);
    }

    public final void g(TL_stars.StarsTransaction starsTransaction, long j) {
        if (getContext() == null) {
            return;
        }
        String shortName = DialogObject.getShortName(this.currentAccount, j);
        new AlertDialog.Builder(getContext(), getResourceProvider())
                .setTitle(LocaleController.getString(R.string.OpexgramBotRefundTitle))
                .setMessage(AndroidUtilities.replaceTags(LocaleController.formatString(R.string.OpexgramBotRefundMessage, shortName, LocaleController.formatPluralStringComma("Stars", (int) starsTransaction.amount.amount))))
                .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                .setPositiveButton(LocaleController.getString(R.string.OpexgramBotRefund), new nd4(this, starsTransaction, j, (byte) 1))
                .makeRed(-1)
                .show();
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramBotStarsTitle);
    }

    public final void h(long j, TLObject tlObject, TLRPC.TL_error error) {
        if (error != null) {
            BulletinFactory.of(this).showForError(error);
            return;
        }
        if (tlObject instanceof TLGen_Updates) {
            getMessagesController().processUpdates((TLGen_Updates) tlObject, false);
        }
        BulletinFactory of = BulletinFactory.of(this);
        x93.u(R.string.OpexgramBotRefundDone, new Object[]{DialogObject.getShortName(this.currentAccount, j)}, of, R.raw.done);
        this.a.clear();
        this.c = "";
        this.e = false;
        this.f = false;
        this.d = false;
        this.h++;
        i();
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
    }

    public final void i() {
        TLGen_InputPeer inputPeer;
        if (this.d || this.e) {
            return;
        }
        this.d = true;
        TLMethod_payments_getStarsTransactions req = new TLMethod_payments_getStarsTransactions();
        TLGen_User currentUser = UserConfig.getInstance(this.currentAccount).getCurrentUser();
        if (currentUser == null) {
            inputPeer = new TLGen_InputPeer_inputPeerSelf();
        } else {
            TLGen_InputPeer_inputPeerUser peerUser = new TLGen_InputPeer_inputPeerUser();
            peerUser.user_id = currentUser.id;
            peerUser.access_hash = currentUser.access_hash;
            inputPeer = peerUser;
        }
        req.peer = inputPeer;
        req.offset = this.c;
        getConnectionsManager().sendRequest(req, new bl0(this, this.h, (byte) 5));
    }

    public final void j() {
        if (this.actionBar == null || this.b == null) {
            return;
        }
        this.getActionBar().setSubtitle(TextUtils.concat(
                LocaleController.getString(R.string.StarsBalance),
                ": ",
                StarsIntroActivity.replaceStarsWithPlain("⭐️" + LocaleController.formatNumber(this.b.amount, ','), 0.6f)
        ));
    }

    @Override
    public final void onClick(UItem item, View view, int position, float x, float y) {
        Object obj = item.object;
        if (!(obj instanceof TL_stars.StarsTransaction) || getContext() == null) {
            return;
        }
        StarsIntroActivity.showTransactionSheet(
                getContext(),
                true,
                getUserConfig().getClientUserId(),
                this.currentAccount,
                (TL_stars.StarsTransaction) obj,
                getResourceProvider()
        );
    }

    @Override
    public final boolean onFragmentCreate() {
        i();
        return super.onFragmentCreate();
    }

    @Override
    public final boolean onLongClick(UItem item, View view, int position, float x, float y) {
        Object obj = item.object;
        if (!(obj instanceof TL_stars.StarsTransaction) || this.listView == null) {
            return false;
        }
        TL_stars.StarsTransaction tx = (TL_stars.StarsTransaction) obj;
        long j = 0;
        if (!tx.refund && !tx.pending && !tx.failed && tx.id != null && tx.amount != null && tx.amount.positive()) {
            TLGen_StarsTransactionPeer txPeer = tx.peer;
            if (txPeer instanceof TLGen_StarsTransactionPeer_starsTransactionPeer) {
                long peerDialogId = DialogObject.getPeerDialogId(txPeer.peer);
                if (peerDialogId > 0) {
                    j = peerDialogId;
                }
            }
        }
        if (j <= 0) {
            return false;
        }
        ItemOptions options = kh5.b(this, this.listView, view);
        if (tx.subscription_period > 0) {
            options.add(R.drawable.msg_cancel, LocaleController.getString(R.string.StarsSubscriptionCancel), true, new md4(this, tx, j, (byte) 0));
        }
        options.add(R.drawable.menu_refund, LocaleController.getString(R.string.OpexgramBotRefund), true, new md4(this, tx, j, (byte) 1));
        options.show();
        return true;
    }
}
