package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;
import java.util.HashMap;

public final class zj4 extends UniversalFragment {
    public static final int[] l = {0, 1, 2};
    public static final int[] n = {0, 1, 2, 3, 4, 5};
    public static final int[] p = {
            R.string.OpexgramMessageMenuGroupReply,
            R.string.OpexgramMessageMenuGroupCopy,
            R.string.OpexgramMessageMenuGroupManage,
            R.string.OpexgramMessageMenuGroupAi,
            R.string.OpexgramMessageMenuGroupSave,
            R.string.OpexgramMessageMenuGroupOther
    };
    public wj4 a;
    public int[] b;
    public int c;
    public int d;
    public float e;
    public float f;
    public final HashMap h = new HashMap();

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout = (FrameLayout) super.createView(context);
        this.getActionBar().createMenu()
                .addItem(0, R.drawable.ic_ab_other)
                .addSubItem(1, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramMessageMenuReset));
        this.getActionBar().setActionBarMenuOnItemClick(new xj4(this));
        wj4 wj4Var = new wj4(context, getResourceProvider());
        this.a = wj4Var;
        frameLayout.addView(wj4Var, LayoutHelper.createFrame(-1, -2, 48));
        this.listView.setSections();
        this.listView.setClipToPadding(true);
        this.listView.setPadding(0, this.a.getPreviewHeight(), 0, 0);
        this.a.setHeightListener(new j53(this, (byte) 24));
        this.listView.listenReorder(new be2(this, (byte) 16));
        this.listView.allowReorder(true);
        return frameLayout;
    }

    public final int f(int i) {
        int childCount = this.listView.getChildCount();
        if (i == 0 || childCount == 0) {
            return 0;
        }
        View childAt = this.listView.getChildAt(childCount / 2);
        int top = childAt.getTop();
        this.listView.scrollBy(0, i);
        if (childAt.getParent() == this.listView) {
            return childAt.getTop() - top;
        }
        return -i;
    }

    @Override
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        arrayList.add(UItem.asHeader(dp4.b(LocaleController.getString(R.string.OpexgramMessageFocusHeader))));
        UItem asCheck = UItem.asCheck(1, LocaleController.getString(R.string.OpexgramMessageFocus));
        rj4.c();
        arrayList.add(asCheck.setChecked(rj4.e));
        UItem asCheck2 = UItem.asCheck(2, LocaleController.getString(R.string.OpexgramMessageFocusBlur));
        rj4.c();
        arrayList.add(asCheck2.setChecked(rj4.f));
        rj4.c();
        if (rj4.e) {
            String string = LocaleController.getString(R.string.OpexgramMessageFocusStyle);
            rj4.c();
            int i = rj4.g;
            int i2 = i == 0 ? R.string.OpexgramMessageFocusStyleList : (i == 2 ? R.string.OpexgramMessageFocusStyleCapsule : R.string.OpexgramMessageFocusStyleTiles);
            arrayList.add(UItem.asButton(3, string, LocaleController.getString(i2)));
        }
        arrayList.add(UItem.asShadow(LocaleController.getString(R.string.OpexgramMessageFocusInfo)));
        ArrayList c2 = uj4.c();
        for (int i3 = 0; i3 < 6; i3++) {
            arrayList.add(UItem.asHeader(LocaleController.getString(p[i3])));
            universalAdapter.reorderSectionStart();
            for (int i4 = 0; i4 < c2.size(); i4++) {
                sj4 sj4Var = (sj4) c2.get(i4);
                String str = sj4Var.b;
                if (sj4Var.a == n[i3]) {
                    this.h.put(str.hashCode(), str);
                    arrayList.add(pj4.a(str.hashCode(), LocaleController.getString(sj4Var.c), sj4Var.d, 0, 0, uj4.f(str)));
                }
            }
            universalAdapter.reorderSectionEnd();
            arrayList.add(UItem.asShadow(i3 == 0 ? LocaleController.getString(R.string.OpexgramMessageMenuInfo) : null));
        }
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramMessageMenu);
    }

    @Override
    public final void onClick(UItem uItem, View view, int i, float f, float f2) {
        int i2 = uItem.id;
        if (i2 == 3) {
            if (getContext() != null && this.listView != null && view != null) {
                rj4.c();
                int i3 = rj4.g;
                ItemOptions makeOptions = kh5.b(this, this.listView, view);
                for (int i4 = 0; i4 < 3; i4++) {
                    int i5 = l[i4];
                    int i6 = i5 == 0 ? R.string.OpexgramMessageFocusStyleList : (i5 == 2 ? R.string.OpexgramMessageFocusStyleCapsule : R.string.OpexgramMessageFocusStyleTiles);
                    makeOptions.addChecked(i3 == i5, LocaleController.getString(i6), () -> {
                        rj4.d(i5);
                        if (this.a != null) {
                            this.a.a(null, true);
                        }
                        if (this.listView != null && this.listView.adapter != null) {
                            this.listView.adapter.update(true);
                        }
                    });
                }
                makeOptions.show();
            }
        } else if (i2 == 1) {
            rj4.c();
            boolean z = !rj4.e;
            rj4.c();
            if (rj4.e != z) {
                rj4.e = z;
                rj4.b().putBoolean("lift", z);
                rj4.a();
            }
            uItem.checked = z;
            if (view instanceof TextCheckCell) {
                ((TextCheckCell) view).setChecked(z);
            }
            this.a.a(null, true);
            this.listView.adapter.update(true);
        } else if (i2 == 2) {
            rj4.c();
            boolean z2 = !rj4.f;
            rj4.c();
            if (rj4.f != z2) {
                rj4.f = z2;
                rj4.b().putBoolean("blur", z2);
                rj4.a();
            }
            uItem.checked = z2;
            if (view instanceof TextCheckCell) {
                ((TextCheckCell) view).setChecked(z2);
            }
        } else {
            String str = (String) this.h.get(i2);
            if (str != null) {
                boolean f3 = uj4.f(str);
                boolean z3 = !f3;
                synchronized (uj4.class) {
                    uj4.b();
                    if (uj4.a.containsKey(str)) {
                        if (!f3) {
                            if (uj4.d.remove(str)) {
                                uj4.i();
                            }
                        } else if (uj4.d.add(str)) {
                            uj4.i();
                        }
                    }
                }
                uItem.checked = z3;
                if (view instanceof qj4) {
                    ((qj4) view).setChecked(z3);
                }
                this.a.a(!f3 ? str : null, true);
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
        wj4 wj4Var = this.a;
        if (wj4Var != null) {
            wj4Var.a(null, false);
        }
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2 && this.b != null && this.listView != null) {
            int[] iArr = this.b;
            this.b = null;
            int i = 0;
            int i2 = -1;
            int i3 = 0;
            while (i < iArr.length) {
                i3 = iArr[i];
                i2 = this.listView.findPositionByItemId(i3);
                if (i2 >= 0) {
                    break;
                }
                i++;
            }
            if (i2 >= 0) {
                this.listView.layoutManager.scrollToPositionWithOffset(i2, AndroidUtilities.dp(60.0f));
                ViewTreeObserver viewTreeObserver = this.listView.getViewTreeObserver();
                viewTreeObserver.addOnPreDrawListener(new yj4(this, viewTreeObserver, i3));
            }
        }
    }
}
