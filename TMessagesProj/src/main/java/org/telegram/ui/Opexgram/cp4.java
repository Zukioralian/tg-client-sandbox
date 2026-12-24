package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;
import java.util.HashMap;

public final class cp4 extends UniversalFragment {
    public static final int c = "opexgram_swipe_enabled".hashCode();
    public static final int d = "opexgram_swipe_compact".hashCode();
    public static final int e = "opexgram_swipe_threshold".hashCode();
    public OpexgramSwipePreviewView a;
    public final HashMap b = new HashMap();

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout = (FrameLayout) super.createView(context);
        this.getActionBar().createMenu()
                .addItem(0, R.drawable.ic_ab_other)
                .addSubItem(1, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramSwipeActionsReset));
        this.getActionBar().setActionBarMenuOnItemClick(new bp4(this));
        OpexgramSwipePreviewView ap4Var = new OpexgramSwipePreviewView(context, this.currentAccount, getResourceProvider());
        this.a = ap4Var;
        frameLayout.addView(ap4Var, LayoutHelper.createFrame(-1, 180, 48));
        this.listView.setSections();
        this.listView.setClipToPadding(true);
        this.listView.setPadding(0, AndroidUtilities.dp(180.0f), 0, 0);
        this.listView.listenReorder(new be2(this, (byte) 19));
        this.listView.allowReorder(true);
        return frameLayout;
    }

    public final void f() {
        OpexgramSwipePreviewView ap4Var = this.a;
        if (ap4Var != null) {
            ap4Var.d();
        }
    }

    @Override
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        boolean b2 = yo4.b();
        arrayList.add(UItem.asCheck(c, LocaleController.getString(R.string.OpexgramSwipeActionsEnable)).setChecked(b2));
        if (!b2) {
            arrayList.add(UItem.asShadow(LocaleController.getString(R.string.OpexgramSwipeActionsInfo)));
            return;
        }
        arrayList.add(bo4.a(
                e,
                LocaleController.getString(R.string.OpexgramSwipeActionsThreshold),
                Math.round(5.0f),
                Math.round(25.0f),
                1,
                Math.round(yo4.l() / 10.0f),
                yo4.l() != 100,
                val -> (val * 10) + "%",
                val -> {
                    yo4.k(val * 10);
                    f();
                },
                () -> {
                    yo4.k(100);
                    f();
                    if (this.listView != null && this.listView.adapter != null) {
                        this.listView.adapter.update(true);
                    }
                }
        ));
        arrayList.add(UItem.asCheck(d, LocaleController.getString(R.string.OpexgramSwipeActionsCompact)).setChecked(yo4.a()));
        arrayList.add(UItem.asShadow(LocaleController.getString(R.string.OpexgramSwipeActionsInfo)));
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramSwipeActionsList)));
        universalAdapter.reorderSectionStart();
        ArrayList d2 = yo4.d();
        for (int i = 0; i < d2.size(); i++) {
            xo4 xo4Var = (xo4) d2.get(i);
            String str = xo4Var.a;
            this.b.put(str.hashCode(), str);
            arrayList.add(pj4.a(str.hashCode(), LocaleController.getString(xo4Var.b), xo4Var.c, 0, 0, yo4.f(str)));
        }
        universalAdapter.reorderSectionEnd();
        arrayList.add(UItem.asShadow(LocaleController.getString(R.string.OpexgramSwipeActionsListInfo)));
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramSwipeActions);
    }

    @Override
    public final void onClick(UItem uItem, View view, int i, float f, float f2) {
        int i2 = uItem.id;
        if (i2 == c) {
            synchronized (yo4.class) {
                yo4.c();
                yo4.e = !yo4.e;
                yo4.i();
            }
            if (view instanceof TextCheckCell) {
                ((TextCheckCell) view).setChecked(yo4.b());
            }
            this.listView.adapter.update(true);
            f();
        } else if (i2 == d) {
            yo4.m();
            if (view instanceof TextCheckCell) {
                ((TextCheckCell) view).setChecked(yo4.a());
            }
            f();
        } else {
            String str = (String) this.b.get(i2);
            if (str != null) {
                boolean z = !yo4.f(str);
                yo4.j(str, z);
                uItem.checked = z;
                if (view instanceof qj4) {
                    ((qj4) view).setChecked(z);
                }
                f();
            }
        }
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
        f();
    }
}
