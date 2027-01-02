package org.telegram.ui.Opexgram;

import org.telegram.messenger.DialogObject;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.Components.BulletinFactory;

import java.util.ArrayList;
import java.util.List;

public final class hn3 {
    public static volatile hn3 p;
    public final int a;
    public final ArrayList b;
    public ln3 c;
    public int d = -1;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public int i;
    public long j;
    public TLGen_InputPeer k;
    public int l;
    public boolean m;
    public int n = -1;
    public int o;

    public hn3(int i, List list, ln3 ln3Var) {
        this.a = i;
        this.b = new ArrayList(list);
        this.c = ln3Var;
    }

    public final void a() {
        if (!this.h) {
            this.h = true;
            if (p == this) {
                p = null;
            }
            ln3 ln3Var = this.c;
            int i = this.e;
            int i2 = this.f;
            boolean z = this.g;
            ln3Var.c = true;
            AlertDialog alertDialog = ln3Var.b;
            ln3Var.b = null;
            if (alertDialog != null) {
                try {
                    alertDialog.dismiss();
                } catch (Throwable unused) {
                }
            }
            BaseFragment baseFragment = ln3Var.a;
            int i3 = mn3.a;
            BulletinFactory bulletinFactory = null;
            try {
                if (baseFragment.getParentActivity() != null && baseFragment.getFragmentView() != null) {
                    bulletinFactory = BulletinFactory.of(baseFragment);
                } else {
                    bulletinFactory = BulletinFactory.global();
                }
            } catch (Throwable unused2) {
            }
            if (bulletinFactory != null) {
                if (i > 0) {
                    String formatPluralString = LocaleController.formatPluralString("MessagesDeletedHint", i);
                    int i4 = R.raw.ic_delete;
                    if (i2 > 0) {
                        bulletinFactory.createSimpleBulletin(i4, formatPluralString, LocaleController.getString(R.string.OpexgramDeleteMyMessagesFailed)).show();
                    } else {
                        bulletinFactory.createSimpleBulletin(i4, formatPluralString).show();
                    }
                } else if (!z) {
                    int i5 = i2 > 0 ? R.string.OpexgramDeleteMyMessagesFailed : R.string.OpexgramDeleteMyMessagesEmpty;
                    bulletinFactory.createSimpleBulletin(R.raw.info, LocaleController.getString(i5)).show();
                }
            }
        }
    }

    public final void b() {
        TLObject req;
        if (!this.g) {
            if (this.m) {
                TLMethod_messages_search search = new TLMethod_messages_search();
                search.peer = this.k;
                search.q = "";
                search.from_id = new TLGen_InputPeer_inputPeerSelf();
                search.filter = new TLGen_MessagesFilter_inputMessagesFilterEmpty();
                search.offset_id = this.l;
                search.limit = 100;
                req = search;
            } else {
                TLMethod_messages_getHistory getHistory = new TLMethod_messages_getHistory();
                getHistory.peer = this.k;
                getHistory.offset_id = this.l;
                getHistory.limit = 100;
                req = getHistory;
            }
            this.i = ConnectionsManager.getInstance(this.a).sendRequest(req, new gn3(this, (byte) 0));
        }
    }

    public final void c() {
        if (!this.g) {
            while (true) {
                int i = this.d + 1;
                this.d = i;
                if (i >= this.b.size()) {
                    a();
                    return;
                }
                long longValue = ((Long) this.b.get(this.d)).longValue();
                this.j = longValue;
                this.l = 0;
                this.m = true;
                this.n = -1;
                this.o = 0;
                TLGen_InputPeer inputPeer = DialogObject.isEncryptedDialog(longValue) ? null : MessagesController.getInstance(this.a).getInputPeer(this.j);
                this.k = inputPeer;
                if (inputPeer == null) {
                    this.f++;
                } else {
                    b();
                    return;
                }
            }
        }
    }

    public final int d() {
        int size = this.b.size();
        if (size <= 0) {
            return 0;
        }
        float min = this.n > 0 ? Math.min(1.0f, ((float) this.o) / this.n) : 0.0f;
        return Math.max(0, Math.min(100, Math.round((((float) Math.max(0, this.d)) + min) / size * 100.0f)));
    }
}
