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
        ((BaseFragment) this).actionBar.createMenu().addItem(0, R.drawable.ic_ab_other).addSubItem(1, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramRoundingReset));
        ((BaseFragment) this).actionBar.setActionBarMenuOnItemClick(new km4(this));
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
        Object[] objArr = 0;
        if (f2 == 4) {
            String[] strArr2 = new String[5];
            System.arraycopy(strArr, 0, strArr2, 0, 4);
            strArr2[4] = LocaleController.getString(R.string.OpexgramRoundingPresetCustom);
            strArr = strArr2;
        }
        final Object[] objArr2 = objArr == true ? 1 : 0;
        arrayList.add(ii4.a(hashCode, string, strArr, f2, new Utilities.Callback(this) { // from class: hm4
            public final /* synthetic */ lm4 b;

            {
                this.b = this;
            }

            public final void run(Object obj) {
                byte b = objArr2;
                lm4 lm4Var = this.b;
                switch (b) {
                    case 0:
                        Integer num = (Integer) obj;
                        if (num.intValue() != 4) {
                            xl4.c(num.intValue());
                            lm4Var.i();
                            lm4Var.h();
                            break;
                        }
                        break;
                    case 1:
                        xl4.s(((Integer) obj).intValue());
                        lm4Var.i();
                        break;
                    default:
                        TextCell textCell = (View) obj;
                        if (textCell instanceof TextCell) {
                            textCell.valueTextView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, lm4Var.getResourceProvider()));
                            break;
                        }
                        break;
                }
            }
        }));
        xl4.h();
        boolean z2 = xl4.h;
        int hashCode2 = "global".hashCode();
        String string2 = LocaleController.getString(R.string.OpexgramRoundingGlobal);
        int l = xl4.l(z2 ? 1 : 0);
        xl4.h();
        final byte b = 1;
        arrayList.add(bo4.a(hashCode2, string2, 0, l, 1, xl4.i, false, new m7(this), new Utilities.Callback(this) { // from class: hm4
            public final /* synthetic */ lm4 b;

            {
                this.b = this;
            }

            public final void run(Object obj) {
                byte b2 = b;
                lm4 lm4Var = this.b;
                switch (b2) {
                    case 0:
                        Integer num = (Integer) obj;
                        if (num.intValue() != 4) {
                            xl4.c(num.intValue());
                            lm4Var.i();
                            lm4Var.h();
                            break;
                        }
                        break;
                    case 1:
                        xl4.s(((Integer) obj).intValue());
                        lm4Var.i();
                        break;
                    default:
                        TextCell textCell = (View) obj;
                        if (textCell instanceof TextCell) {
                            textCell.valueTextView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, lm4Var.getResourceProvider()));
                            break;
                        }
                        break;
                }
            }
        }, new im4(this, (byte) 0)));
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
                    final byte b2 = 2;
                    asButton.onBind(new Utilities.Callback(this) { // from class: hm4
                        public final /* synthetic */ lm4 b;

                        {
                            this.b = this;
                        }

                        public final void run(Object obj) {
                            byte b22 = b2;
                            lm4 lm4Var = this.b;
                            switch (b22) {
                                case 0:
                                    Integer num = (Integer) obj;
                                    if (num.intValue() != 4) {
                                        xl4.c(num.intValue());
                                        lm4Var.i();
                                        lm4Var.h();
                                        break;
                                    }
                                    break;
                                case 1:
                                    xl4.s(((Integer) obj).intValue());
                                    lm4Var.i();
                                    break;
                                default:
                                    TextCell textCell = (View) obj;
                                    if (textCell instanceof TextCell) {
                                        textCell.valueTextView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, lm4Var.getResourceProvider()));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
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
            if (rawY >= iArr[1] && rawY <= this.b.getHeight() + r0) {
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
        final byte b = 1;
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
        final byte b2 = 0;
        if (uItem.id == "mode".hashCode()) {
            if (getContext() == null || this.listView == null || view == null) {
                return;
            }
            xl4.h();
            boolean z = xl4.h;
            ItemOptions b3 = kh5.b(this, this.listView, view);
            for (int i3 = 0; i3 < 2; i3++) {
                final int i4 = f[i3];
                b3.addChecked(z == i4, LocaleController.getString(i4 == 1 ? R.string.OpexgramRoundingModeAbsolute : R.string.OpexgramRoundingModeScale), new Runnable(this) { // from class: jm4
                    public final /* synthetic */ lm4 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Type inference failed for: r3v0 */
                    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r3v18 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        int i5 = i4;
                        lm4 lm4Var = this.b;
                        switch (b4) {
                            case 0:
                                xl4.h();
                                if (xl4.h != (i5 != 0)) {
                                    int[] iArr = xl4.k;
                                    xl4.h();
                                    boolean r3 = i5 == 1;
                                    boolean z2 = xl4.h;
                                    if (z2 != r3) {
                                        int l = xl4.l(z2 ? 1 : 0);
                                        int l2 = xl4.l(r3 ? 1 : 0);
                                        xl4.h = r3;
                                        float f4 = l;
                                        xl4.i = Math.round((xl4.i * l2) / f4);
                                        for (int i6 = 0; i6 < 6; i6++) {
                                            iArr[i6] = Math.round((iArr[i6] * l2) / f4);
                                        }
                                        xl4.i = xl4.e(xl4.i);
                                        SharedPreferences.Editor g = xl4.g();
                                        g.putInt("mode", xl4.h ? 1 : 0);
                                        g.putInt("global", xl4.i);
                                        for (int i7 = 0; i7 < 6; i7++) {
                                            iArr[i7] = xl4.e(iArr[i7]);
                                            g.putInt("cat_value_" + i7, iArr[i7]);
                                        }
                                        xl4.d();
                                    }
                                    lm4Var.i();
                                    lm4Var.h();
                                    break;
                                }
                                break;
                            default:
                                xl4.r(i5);
                                lm4Var.i();
                                break;
                        }
                    }
                });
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
                a.setMinWidth(280).setDimAlpha(0).addView(do4Var).addGap().addChecked(k, LocaleController.getString(R.string.OpexgramRoundingFollowShape), new Runnable(this) { // from class: jm4
                    public final /* synthetic */ lm4 b;

                    {
                        this.b = this;
                    }

                    /* JADX WARN: Type inference failed for: r3v0 */
                    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
                    /* JADX WARN: Type inference failed for: r3v18 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b;
                        int i52 = i7;
                        lm4 lm4Var = this.b;
                        switch (b4) {
                            case 0:
                                xl4.h();
                                if (xl4.h != (i52 != 0)) {
                                    int[] iArr2 = xl4.k;
                                    xl4.h();
                                    boolean r3 = i52 == 1;
                                    boolean z22 = xl4.h;
                                    if (z22 != r3) {
                                        int l = xl4.l(z22 ? 1 : 0);
                                        int l2 = xl4.l(r3 ? 1 : 0);
                                        xl4.h = r3;
                                        float f4 = l;
                                        xl4.i = Math.round((xl4.i * l2) / f4);
                                        for (int i62 = 0; i62 < 6; i62++) {
                                            iArr2[i62] = Math.round((iArr2[i62] * l2) / f4);
                                        }
                                        xl4.i = xl4.e(xl4.i);
                                        SharedPreferences.Editor g = xl4.g();
                                        g.putInt("mode", xl4.h ? 1 : 0);
                                        g.putInt("global", xl4.i);
                                        for (int i72 = 0; i72 < 6; i72++) {
                                            iArr2[i72] = xl4.e(iArr2[i72]);
                                            g.putInt("cat_value_" + i72, iArr2[i72]);
                                        }
                                        xl4.d();
                                    }
                                    lm4Var.i();
                                    lm4Var.h();
                                    break;
                                }
                                break;
                            default:
                                xl4.r(i52);
                                lm4Var.i();
                                break;
                        }
                    }
                });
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
