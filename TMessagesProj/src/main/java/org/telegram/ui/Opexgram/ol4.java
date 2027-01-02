package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.*;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.AnimatedEmojiDrawable;
import org.telegram.ui.Components.CubicBezierInterpolator;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;
import java.util.HashMap;

public final class ol4 extends UniversalFragment implements NotificationCenter.NotificationCenterDelegate {
    public ml4 a;
    public ll4 b;
    public boolean c;
    public boolean d;

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout = (FrameLayout) super.createView(context);
        this.getActionBar().createMenu()
                .addItem(0, R.drawable.ic_ab_other)
                .addSubItem(1, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramQuickReactionsReset));
        this.getActionBar().setActionBarMenuOnItemClick(new nl4(this));
        ml4 ml4Var = new ml4(context, this.currentAccount, getResourceProvider());
        this.a = ml4Var;
        frameLayout.addView(ml4Var, LayoutHelper.createFrame(-1, 108, 48));
        this.listView.setSections();
        this.listView.setClipToPadding(true);
        k(0);
        this.listView.listenReorder(new be2(this, (byte) 17));
        this.listView.allowReorder(true);
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == NotificationCenter.reactionsDidLoad && i2 == this.currentAccount) {
            if (this.listView != null) {
                this.listView.adapter.update(false);
            }
            ml4 ml4Var = this.a;
            if (ml4Var != null) {
                HashMap hashMap = ml4Var.h;
                for (Object obj : hashMap.keySet()) {
                    String str = (String) obj;
                    ((sl4) hashMap.get(str)).a(ml4Var.b, str);
                }
            }
            ll4 ll4Var = this.b;
            if (ll4Var != null) {
                ll4Var.a(false);
            }
        }
    }

    public final void f(int i) {
        this.d = true;
        this.b.animate().setListener(null).cancel();
        this.b.animate()
                .translationY(i)
                .withLayer()
                .setDuration(320L)
                .setInterpolator(CubicBezierInterpolator.EASE_OUT_QUINT)
                .setListener(new c5(this, (byte) 5))
                .start();
    }

    @Override
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        arrayList.add(UItem.asCheck(1, LocaleController.getString(R.string.OpexgramQuickReactionsEnable)).setChecked(jl4.e()));
        arrayList.add(UItem.asButtonCheck(
                3,
                LocaleController.getString(R.string.OpexgramBigReactions),
                LocaleController.getString(R.string.OpexgramBigReactionsInfo)
        ).setChecked(uf4.i("big_reactions", false)));
        arrayList.add(UItem.asShadow(LocaleController.getString(R.string.OpexgramQuickReactionsEnableInfo)));
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramQuickReactionsList)));
        universalAdapter.reorderSectionStart();
        ArrayList g = jl4.g();
        for (int i = 0; i < g.size(); i++) {
            String str = (String) g.get(i);
            int i2 = this.currentAccount;
            String str2 = null;
            if (il4.c(str)) {
                TLRPC.Document findDocument = AnimatedEmojiDrawable.findDocument(i2, il4.b(str));
                if (findDocument != null) {
                    str2 = MessageObject.findAnimatedEmojiEmoticon(findDocument, null);
                }
                if (android.text.TextUtils.isEmpty(str2)) {
                    str2 = LocaleController.getString(R.string.Emoji);
                }
            } else {
                TLGen_AvailableReaction a2 = il4.a(i2, str);
                if (a2 != null && !android.text.TextUtils.isEmpty(a2.title)) {
                    str2 = a2.title;
                } else {
                    str2 = str;
                }
            }
            int i3 = gl4.a;
            UItem ofFactory = UItem.ofFactory(gl4.class);
            ofFactory.id = str.hashCode();
            ofFactory.object = str;
            ofFactory.text = str2;
            arrayList.add(ofFactory);
        }
        universalAdapter.reorderSectionEnd();
        if (!this.c) {
            arrayList.add(UItem.asButton(2, R.drawable.msg_add, LocaleController.getString(R.string.OpexgramQuickReactionsAdd)).accent());
        }
        arrayList.add(UItem.asShadow(LocaleController.getString(R.string.OpexgramQuickReactionsInfo)));
    }

    public final void g() {
        if (this.b == null && getContext() != null && (this.fragmentView instanceof FrameLayout)) {
            ll4 ll4Var = new ll4(this, new zd7(this));
            this.b = ll4Var;
            ll4Var.setVisibility(4);
            this.b.setLayoutListener(() -> {
                if (this.c && !this.d) {
                    k(i());
                }
            });
            ((FrameLayout) this.fragmentView).addView(this.b, LayoutHelper.createFrame(-1, -2, 80));
        }
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramQuickReactions);
    }

    public final void h() {
        if (this.b != null && this.c) {
            this.c = false;
            if (this.listView != null) {
                this.listView.adapter.update(true);
            }
            k(0);
            f(i());
        }
    }

    public final int i() {
        ll4 ll4Var = this.b;
        if (ll4Var == null) {
            return 0;
        }
        int measuredHeight = ll4Var.getMeasuredHeight();
        if (measuredHeight > 0) {
            return measuredHeight;
        }
        return AndroidUtilities.dp(44.0f) + ((int) (AndroidUtilities.displaySize.y * 0.35f));
    }

    public final void j(String str) {
        synchronized (jl4.class) {
            jl4.d();
            if (!jl4.b.remove(str)) {
                return;
            }
            jl4.h();
        }
        m();
    }

    public final void k(int i) {
        if (this.listView != null) {
            this.listView.setPadding(0, AndroidUtilities.dp(108.0f), 0, i);
        }
    }

    public final void l(boolean z) {
        ml4 ml4Var = this.a;
        if (ml4Var != null) {
            ml4Var.b(z);
            this.a.a(!jl4.e(), z);
        }
    }

    public final void m() {
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
        l(true);
        ll4 ll4Var = this.b;
        if (ll4Var != null) {
            ll4Var.a(true);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.c) {
            if (z) {
                h();
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final void onClick(UItem uItem, View view, int i, float f, float f2) {
        Object obj = uItem.object;
        if (obj instanceof String) {
            j((String) obj);
            return;
        }
        int i2 = uItem.id;
        if (i2 == 1) {
            boolean e = jl4.e();
            boolean z = !e;
            synchronized (jl4.class) {
                jl4.d();
                if (jl4.c != z) {
                    jl4.c = z;
                    jl4.h();
                }
            }
            if (view instanceof TextCheckCell) {
                ((TextCheckCell) view).setChecked(z);
            }
            ml4 ml4Var = this.a;
            if (ml4Var != null) {
                ml4Var.a(e, true);
            }
        } else if (i2 == 2) {
            g();
            ll4 ll4Var = this.b;
            if (ll4Var != null && !this.c) {
                this.c = true;
                ll4Var.a(false);
                this.b.setVisibility(0);
                if (this.listView != null) {
                    this.listView.adapter.update(true);
                }
                int i3 = i();
                k(i3);
                this.b.setTranslationY(i3);
                f(0);
            }
        } else if (i2 == 3) {
            uf4.y("big_reactions", !uf4.i("big_reactions", false));
            uf4.e();
            if (view instanceof NotificationsCheckCell) {
                ((NotificationsCheckCell) view).setChecked(uf4.i("big_reactions", false));
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().addObserver(this, NotificationCenter.reactionsDidLoad);
        getMediaDataController().checkReactions();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().removeObserver(this, NotificationCenter.reactionsDidLoad);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        return false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
        l(false);
        ll4 ll4Var = this.b;
        if (ll4Var != null) {
            ll4Var.a(false);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            g();
        }
    }
}
