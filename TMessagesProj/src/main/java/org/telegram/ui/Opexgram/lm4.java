package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class lm4 extends UniversalFragment {
    public static final int[] d = {0, 1, 2, 3, 4, 5};
    public static final int[] e = {R.string.OpexgramRoundingAvatars, R.string.OpexgramRoundingFields, R.string.OpexgramRoundingInput, R.string.OpexgramRoundingHeader, R.string.OpexgramRoundingSheets, R.string.OpexgramRoundingButtons};
    public static final int[] f = {0, 1};
    public final int[] a = new int[2];
    public gh5 b;
    public boolean c;

    public static int f(int i) {
        return ("cat_" + i).hashCode();
    }

    public static String g(int i) {
        xl4.h();
        if (xl4.h) {
            return LocaleController.formatString(R.string.OpexgramValueDp, Integer.valueOf(i));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        return x93.l(sb, -225427674240552L);
    }

    @Override // org.telegram.ui.UniversalFragment
    public final View createView(Context context) {
        FrameLayout frameLayout = (FrameLayout) super.createView(context);
        ((BaseFragment) this).getActionBar().createMenu().addItem(0, R.drawable.ic_ab_other).addSubItem(1, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramRoundingReset));
        ((BaseFragment) this).getActionBar().setActionBarMenuOnItemClick(new km4(this));
        gh5 gh5Var = new gh5(context, getResourceProvider());
        this.b = gh5Var;
        frameLayout.addView(gh5Var, LayoutHelper.createFrame(-1, 184, 48));
        this.listView.setSections();
        this.listView.setClipToPadding(true);
        this.listView.setPadding(0, AndroidUtilities.dp(184.0f), 0, 0);
        return frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.UniversalFragment
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        xl4.h();
        boolean z = xl4.g;
        arrayList.add(UItem.asCheck("enabled".hashCode(), LocaleController.getString(R.string.OpexgramRoundingEnabled)).setChecked(z));
        if (!z) {
            arrayList.add(UItem.asShadow(-1, (CharSequence) null));
            return;
        }
        int f2 = xl4.f();
        int hashCode = "preset".hashCode();
        String string = LocaleController.getString(R.string.OpexgramRoundingPreset);
        String[] strArr = {LocaleController.getString(R.string.OpexgramRoundingPresetSquare), LocaleController.getString(R.string.OpexgramRoundingPresetSoft), LocaleController.getString(R.string.OpexgramRoundingPresetSquircle), LocaleController.getString(R.string.OpexgramRoundingPresetRound)};
        int i = 0;
        if (f2 == 4) {
            String[] strArr2 = new String[5];
            System.arraycopy(strArr, 0, strArr2, 0, 4);
            strArr2[4] = LocaleController.getString(R.string.OpexgramRoundingPresetCustom);
            strArr = strArr2;
        }
        arrayList.add(ii4.a(hashCode, string, strArr, f2, new hm4(this, (byte) 0)));
        xl4.h();
        boolean z2 = xl4.h;
        int hashCode2 = "global".hashCode();
        String string2 = LocaleController.getString(R.string.OpexgramRoundingGlobal);
        int l = xl4.l(z2 ? 1 : 0);
        xl4.h();
        arrayList.add(bo4.a(hashCode2, string2, 0, l, 1, xl4.i, false, new m7(this), new hm4(this, (byte) 1), new im4(this, (byte) 0)));
        arrayList.add(UItem.asButton("mode".hashCode(), LocaleController.getString(R.string.OpexgramRoundingMode), LocaleController.getString(z2 ? R.string.OpexgramRoundingModeAbsolute : R.string.OpexgramRoundingModeScale)));
        w80.q(R.string.OpexgramRoundingPresetInfo, arrayList);
        x93.s(R.string.OpexgramRoundingCategories, arrayList);
        aa4 aa4Var = eh5.a;
        int[] iArr = ca4.k;
        ga4.a();
        boolean z3 = ga4.f;
        while (true) {
            int[] iArr2 = d;
            if (i >= 6) {
                break;
            }
            if (!z3 || iArr2[i] != 0) {
                int i2 = iArr2[i];
                int i3 = e[i];
                boolean k = xl4.k(i2);
                UItem asButton = UItem.asButton(f(i2), LocaleController.getString(i3), g(xl4.j(i2)));
                asButton.object = Boolean.valueOf(!k);
                if (k) {
                    asButton.onBind(new hm4(this, (byte) 2));
                }
                arrayList.add(asButton);
            }
            i++;
        }
        w80.q(z3 ? R.string.OpexgramRoundingCategoriesShapedInfo : R.string.OpexgramRoundingCategoriesInfo, arrayList);
    }

    @Override // org.telegram.ui.UniversalFragment
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramRounding);
    }

    public final void h() {
        this.listView.adapter.update(true);
        j();
    }

    public final void i() {
        this.c = true;
        gh5 gh5Var = this.b;
        if (gh5Var != null) {
            gh5Var.invalidate();
        }
    }

    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        gh5 gh5Var = this.b;
        if (gh5Var != null && motionEvent != null && gh5Var.isShown()) {
            gh5 gh5Var2 = this.b;
            int[] iArr = this.a;
            gh5Var2.getLocationOnScreen(iArr);
            float rawY = motionEvent.getRawY();
            if (rawY >= iArr[1] && rawY <= this.b.getHeight() + iArr[1]) {
                return false;
            }
        }
        return true;
    }

    public final void j() {
        if (this.c) {
            this.c = false;
            if (getParentLayout() != null) {
                getParentLayout().rebuildAllFragmentViews(false, false);
            }
            NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.reloadInterface, new Object[0]);
        }
    }

    @Override // org.telegram.ui.UniversalFragment
    public final void onClick(UItem uItem, View view, int i, float f2, float f3) {
        if (uItem.id == "enabled".hashCode()) {
            xl4.h();
            xl4.q(!xl4.g);
            if (view instanceof TextCheckCell) {
                xl4.h();
                ((TextCheckCell) view).setChecked(xl4.g);
            }
            i();
            h();
            return;
        }
        int i2 = 2;
        if (uItem.id == "mode".hashCode()) {
            if (getContext() == null || this.listView == null || view == null) {
                return;
            }
            xl4.h();
            boolean z = xl4.h;
            ItemOptions b3 = kh5.b(this, this.listView, view);
            for (int i3 = 0; i3 < 2; i3++) {
                final int i4 = f[i3];
                b3.addChecked((z ? 1 : 0) == i4, LocaleController.getString(i4 == 1 ? R.string.OpexgramRoundingModeAbsolute : R.string.OpexgramRoundingModeScale), new jm4(this, i4, (byte) 0));
            }
            b3.show();
            return;
        }
        for (int i5 = 0; i5 < 6; i5++) {
            int i6 = uItem.id;
            int[] iArr = d;
            if (i6 == f(iArr[i5])) {
                final int i7 = iArr[i5];
                int i8 = e[i5];
                if (getContext() == null || this.listView == null || view == null) {
                    return;
                }
                xl4.h();
                boolean z2 = xl4.h;
                boolean k = xl4.k(i7);
                do4 do4Var = new do4(getContext(), getResourceProvider());
                do4Var.a(LocaleController.getString(i8), 0, xl4.l(z2 ? 1 : 0), 1, xl4.j(i7), k, new m7(this), new w00(this, i7, (byte) 5), null, false);
                ItemOptions a = kh5.a(ItemOptions.makeOptions(this, view), this.listView, view, new im4(this, (byte) 1));
                a.setMinWidth(280).setDimAlpha(0).addView(do4Var).addGap().addChecked(k, LocaleController.getString(R.string.OpexgramRoundingFollowShape), new jm4(this, i7, (byte) 1));
                gh5 gh5Var = this.b;
                if (gh5Var != null) {
                    gh5Var.removeCallbacks(gh5Var.T);
                    if (i7 == 0 || i7 == 1) {
                        i2 = 1;
                    } else if (i7 != 4) {
                        i2 = 0;
                    }
                    gh5Var.f(i2);
                    gh5Var.P = i7;
                    gh5Var.Q = true;
                    gh5Var.invalidate();
                }
                a.show();
                return;
            }
        }
    }

    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        gh5 gh5Var = this.b;
        if (gh5Var != null) {
            gh5Var.removeCallbacks(gh5Var.T);
        }
    }

    @Override // org.telegram.ui.UniversalFragment
    public final boolean onLongClick(UItem uItem, View view, int i, float f2, float f3) {
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = d[i2];
            if (uItem.id == f(i3) && !xl4.k(i3)) {
                xl4.r(i3);
                i();
                this.listView.adapter.update(true);
                j();
                return true;
            }
        }
        return false;
    }

    public final void onPause() {
        super.onPause();
        xl4.i();
        j();
    }

    public final void onResume() {
        super.onResume();
        UniversalRecyclerView universalRecyclerView = this.listView;
        if (universalRecyclerView != null) {
            universalRecyclerView.adapter.update(true);
        }
    }
}
