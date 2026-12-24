package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarMenuSubItem;
import org.telegram.ui.ActionBar.ActionBarPopupWindow;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.AnimatedEmojiSpan;
import org.telegram.ui.Components.blur3.drawable.BlurredBackgroundDrawable;

public final class wz1 {
    public boolean A;
    public gy5 B;
    public final int a;
    public final boolean b;
    public final LinearLayout c;
    public final ActionBarMenuSubItem[] d;
    public final int[] e;
    public final boolean[] f;
    public final boolean[] g;
    public final boolean[] h;
    public final boolean[] i;
    public final int[] j;
    public final Theme.ResourcesProvider l;
    public final ActionBarPopupWindow.ActionBarPopupWindowLayout m;
    public final int n;
    public final mn1 o;
    public final vz1 p;
    public final ActionBarPopupWindow.GapView q;
    public uz1 s;
    public boolean t;
    public boolean u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public float z;
    public final ArrayList k = new ArrayList();
    public final ArrayList r = new ArrayList();
    public float C = -1.0f;

    public wz1(int i, boolean z, LinearLayout linearLayout, ActionBarMenuSubItem[] actionBarMenuSubItemArr, Theme.ResourcesProvider resourcesProvider, ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout, mn1 mn1Var) {
        this.a = i;
        this.b = z;
        this.c = linearLayout;
        this.d = actionBarMenuSubItemArr;
        this.l = resourcesProvider;
        this.m = actionBarPopupWindowLayout;
        this.n = actionBarPopupWindowLayout != null ? actionBarPopupWindowLayout.getMinimumWidth() : 0;
        this.o = mn1Var;
        int length = actionBarMenuSubItemArr.length;
        this.e = new int[length];
        this.f = new boolean[length];
        this.g = new boolean[length];
        this.h = new boolean[length];
        this.i = new boolean[length];
        this.j = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            this.e[i2] = actionBarMenuSubItemArr[i2].getItemHeight();
        }
        Context context = linearLayout.getContext();
        vz1 vz1Var = new vz1(this, context);
        this.p = vz1Var;
        ActionBarPopupWindow.GapView gapView = new ActionBarPopupWindow.GapView(context, resourcesProvider);
        this.q = gapView;
        int indexOfChild = linearLayout.indexOfChild(actionBarMenuSubItemArr[0]);
        linearLayout.addView(vz1Var, indexOfChild, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.addView(gapView, indexOfChild + 1, new LinearLayout.LayoutParams(-1, AndroidUtilities.dp(8.0f)));
        int indexOfChild2 = linearLayout.indexOfChild(actionBarMenuSubItemArr[length - 1]);
        for (int i3 = indexOfChild + 2; i3 < indexOfChild2; i3++) {
            View childAt = linearLayout.getChildAt(i3);
            if (childAt instanceof ActionBarPopupWindow.GapView) {
                this.k.add(childAt);
            }
        }
    }

    public static wz1 d(ActionBarMenuSubItem[] actionBarMenuSubItemArr, int i, Theme.ResourcesProvider resourcesProvider, ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout, int i2, boolean z, mn1 mn1Var) {
        if (actionBarMenuSubItemArr != null) {
            int length = actionBarMenuSubItemArr.length;
            LinearLayout linearLayout = null;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 < length) {
                    ActionBarMenuSubItem actionBarMenuSubItem = actionBarMenuSubItemArr[i3];
                    if (actionBarMenuSubItem != null) {
                        if (linearLayout == null) {
                            if (!(actionBarMenuSubItem.getParent() instanceof LinearLayout)) {
                                break;
                            }
                            linearLayout = (LinearLayout) actionBarMenuSubItem.getParent();
                        }
                        if (actionBarMenuSubItem.getParent() == linearLayout) {
                            i4++;
                        }
                    }
                    i3++;
                } else if (linearLayout != null && i4 >= 2) {
                    ActionBarMenuSubItem[] actionBarMenuSubItemArr2 = new ActionBarMenuSubItem[i4];
                    int i5 = 0;
                    for (ActionBarMenuSubItem actionBarMenuSubItem2 : actionBarMenuSubItemArr) {
                        if (actionBarMenuSubItem2 != null && actionBarMenuSubItem2.getParent() == linearLayout) {
                            actionBarMenuSubItemArr2[i5] = actionBarMenuSubItem2;
                            i5++;
                        }
                    }
                    wz1 wz1Var = new wz1(i, z, linearLayout, actionBarMenuSubItemArr2, resourcesProvider, actionBarPopupWindowLayout, mn1Var);
                    wz1Var.v = Math.max(2, (i2 - (AndroidUtilities.dp(2.0f) << 1)) / AndroidUtilities.dp(40.0f));
                    wz1Var.k();
                    return wz1Var;
                }
            }
        }
        return null;
    }

    public static void m(View view, boolean z) {
        int i = z ? 0 : 8;
        if (view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    public final void a() {
        ActionBarMenuSubItem[] viewArr;
        int[] iArr;
        uz1 uz1Var = this.s;
        if (uz1Var != null) {
            float f = this.z;
            if (uz1Var.p != f) {
                uz1Var.p = f;
                uz1Var.invalidate();
            }
        }
        ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout = this.m;
        if (actionBarPopupWindowLayout != null && this.a == 2) {
            BlurredBackgroundDrawable backgroundDrawable = (BlurredBackgroundDrawable) actionBarPopupWindowLayout.getBackgroundDrawable();
            if (backgroundDrawable instanceof BlurredBackgroundDrawable) {
                boolean z = this.t && i();
                if (z || this.C >= 0.0f) {
                    float f2 = eh5.f(AndroidUtilities.dp(12.0f));
                    if (z) {
                        f2 = AndroidUtilities.lerp(AndroidUtilities.dp(44.0f) / 2.0f, f2, this.z);
                    }
                    if (f2 != this.C) {
                        this.C = f2;
                        backgroundDrawable.setRadius(f2);
                        actionBarPopupWindowLayout.invalidate();
                    }
                }
            }
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            viewArr = this.d;
            int length = viewArr.length;
            iArr = this.j;
            if (i >= length) {
                break;
            }
            if (iArr[i] == 4) {
                i2++;
            }
            i++;
        }
        if (i2 != 0) {
            float min = i2 > 1 ? Math.min(0.08f, 0.3f / (i2 - 1)) : 0.0f;
            float f3 = 1.0f - ((i2 - 1) * min);
            float dp = AndroidUtilities.dp(6.0f);
            int i3 = 0;
            for (int i4 = 0; i4 < viewArr.length; i4++) {
                if (iArr[i4] == 4) {
                    float clamp = Utilities.clamp(yz4.e(min, i3, this.z, f3), 1.0f, 0.0f);
                    viewArr[i4].setAlpha(clamp);
                    viewArr[i4].setTranslationY((1.0f - clamp) * (-dp));
                    i3++;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x00d5, code lost:

        r13 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        vz1 vz1Var = this.p;
        LinearLayout linearLayout = this.c;
        int indexOfChild = linearLayout.indexOfChild(vz1Var);
        if (indexOfChild >= 0) {
            m(this.q, this.t && h(indexOfChild + 1, true) != null);
            ArrayList arrayList = this.k;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                View view = (View) arrayList.get(i);
                int indexOfChild2 = linearLayout.indexOfChild(view);
                if (indexOfChild2 >= 0) {
                    View j = j(indexOfChild2 - 1);
                    View h = h(indexOfChild2 + 1, false);
                    m(view, (j == null || (j instanceof ActionBarPopupWindow.GapView) || h == null || (h instanceof ActionBarPopupWindow.GapView)) ? false : true);
                }
            }
            this.w = j(indexOfChild + (-1)) == null;
            this.x = h(indexOfChild + 1, false) == null;
            ArrayList arrayList2 = this.r;
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((uz1) arrayList2.get(i2)).b();
            }
            uz1 uz1Var = this.s;
            if (uz1Var != null) {
                float f = this.z;
                if (uz1Var.p != f) {
                    uz1Var.p = f;
                    uz1Var.invalidate();
                }
            }
            int i3 = this.a;
            if (i3 == 1) {
                int size3 = arrayList2.size();
                uz1 uz1Var2 = null;
                uz1 uz1Var3 = null;
                for (int i4 = 0; i4 < size3; i4++) {
                    uz1 uz1Var4 = (uz1) arrayList2.get(i4);
                    if (uz1Var4.getVisibility() != 8) {
                        if (uz1Var2 == null) {
                            uz1Var2 = uz1Var4;
                        }
                        uz1Var3 = uz1Var4;
                    }
                }
                boolean z = LocaleController.isRTL;
                int size4 = arrayList2.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    uz1 uz1Var5 = (uz1) arrayList2.get(i5);
                    if (uz1Var5.getVisibility() != 8) {
                        boolean z2 = z ? false : false;
                        boolean z3 = !z ? uz1Var5 != uz1Var3 : uz1Var5 != uz1Var2;
                        boolean z4 = this.w;
                        int i6 = (z4 && z2) ? 1 : 0;
                        if (z4 && z3) {
                            i6 |= 2;
                        }
                        boolean z5 = this.x;
                        if (z5 && z3) {
                            i6 |= 4;
                        }
                        if (z5 && z2) {
                            i6 |= 8;
                        }
                        int i7 = i6;
                        int i8 = uz1Var5.l;
                        if (i7 != uz1Var5.n) {
                            uz1Var5.l = i8;
                            uz1Var5.n = i7;
                            if (uz1Var5.s.b) {
                                uz1Var5.setBackground(uz1Var5.a());
                            }
                        }
                    }
                }
            }
            int i9 = 0;
            while (true) {
                ActionBarMenuSubItem[] actionBarMenuSubItemArr = this.d;
                if (i9 >= actionBarMenuSubItemArr.length) {
                    break;
                }
                if (this.i[i9] && actionBarMenuSubItemArr[i9].getVisibility() == 0) {
                    int indexOfChild3 = linearLayout.indexOfChild(actionBarMenuSubItemArr[i9]);
                    actionBarMenuSubItemArr[i9].updateSelectorBackground(j(indexOfChild3 + (-1)) == null, h(indexOfChild3 + 1, false) == null);
                }
                i9++;
            }
            ActionBarPopupWindow.ActionBarPopupWindowLayout actionBarPopupWindowLayout = this.m;
            if (actionBarPopupWindowLayout == null || i3 != 2) {
                return;
            }
            int i10 = (this.t && i()) ? 0 : this.n;
            if (actionBarPopupWindowLayout.getMinimumWidth() != i10) {
                actionBarPopupWindowLayout.setMinimumWidth(i10);
            }
        }
    }

    public final void c(int i, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean[] zArr = this.i;
        if (zArr[i] != z) {
            ActionBarMenuSubItem[] actionBarMenuSubItemArr = this.d;
            ActionBarMenuSubItem actionBarMenuSubItem = actionBarMenuSubItemArr[i];
            if (actionBarMenuSubItem.getIconResId() == 0 || actionBarMenuSubItem.checkView != null) {
                return;
            }
            if (actionBarMenuSubItem.getRightIcon() == null || actionBarMenuSubItem.getRightIcon().getVisibility() == 8) {
                int[] iArr = this.e;
                if (iArr[i] == 48) {
                    zArr[i] = z;
                    ActionBarMenuSubItem actionBarMenuSubItem2 = actionBarMenuSubItemArr[i];
                    boolean z2 = LocaleController.isRTL;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) actionBarMenuSubItem2.imageView.getLayoutParams();
                    if (z) {
                        TextView textView = actionBarMenuSubItemArr[i].subtextView;
                        actionBarMenuSubItem2.setItemHeight((textView == null || textView.getVisibility() != 0) ? 40 : iArr[i]);
                        actionBarMenuSubItem2.textView.setTextSize(1, 15.0f);
                        layoutParams.width = AndroidUtilities.dp(20.0f);
                        layoutParams.height = AndroidUtilities.dp(20.0f);
                        layoutParams.gravity = (z2 ? 3 : 5) | 16;
                        actionBarMenuSubItem2.imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        int dp = AndroidUtilities.dp(32.0f);
                        AnimatedEmojiSpan.TextViewEmojis textViewEmojis = actionBarMenuSubItem2.textView;
                        if (z2) {
                            i6 = dp;
                            i5 = 0;
                        } else {
                            i5 = dp;
                            i6 = 0;
                        }
                        textViewEmojis.setPadding(i6, 0, i5, 0);
                        TextView textView2 = actionBarMenuSubItem2.subtextView;
                        if (textView2 != null) {
                            if (z2) {
                                i7 = dp;
                                dp = 0;
                            } else {
                                i7 = 0;
                            }
                            textView2.setPadding(i7, 0, dp, 0);
                        }
                    } else {
                        actionBarMenuSubItem2.setItemHeight(iArr[i]);
                        actionBarMenuSubItem2.textView.setTextSize(1, 16.0f);
                        layoutParams.width = -2;
                        layoutParams.height = AndroidUtilities.dp(40.0f);
                        layoutParams.gravity = (z2 ? 5 : 3) | 16;
                        actionBarMenuSubItem2.imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int dp2 = AndroidUtilities.dp(43.0f);
                        AnimatedEmojiSpan.TextViewEmojis textViewEmojis2 = actionBarMenuSubItem2.textView;
                        if (z2) {
                            i3 = dp2;
                            i2 = 0;
                        } else {
                            i2 = dp2;
                            i3 = 0;
                        }
                        textViewEmojis2.setPadding(i2, 0, i3, 0);
                        TextView textView3 = actionBarMenuSubItem2.subtextView;
                        if (textView3 != null) {
                            if (z2) {
                                i4 = 0;
                            } else {
                                i4 = dp2;
                                dp2 = 0;
                            }
                            textView3.setPadding(i4, 0, dp2, 0);
                        }
                    }
                    actionBarMenuSubItem2.imageView.setLayoutParams(layoutParams);
                    actionBarMenuSubItem2.requestLayout();
                }
            }
        }
    }

    public final int e() {
        vz1 vz1Var = this.p;
        LinearLayout linearLayout = this.c;
        int indexOfChild = linearLayout.indexOfChild(vz1Var) + 1;
        int indexOfChild2 = linearLayout.indexOfChild(this.d[r6.length - 1]);
        int i = 0;
        if (indexOfChild > 0 && indexOfChild2 >= indexOfChild) {
            while (indexOfChild <= indexOfChild2) {
                View childAt = linearLayout.getChildAt(indexOfChild);
                if (childAt.getVisibility() != 8) {
                    int measuredHeight = childAt.getMeasuredHeight() + i;
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        i = marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + measuredHeight;
                    } else {
                        i = measuredHeight;
                    }
                }
                indexOfChild++;
            }
        }
        return i;
    }

    public final void f() {
        this.A = false;
        boolean z = this.y;
        this.z = z ? 1.0f : 0.0f;
        if (!z) {
            for (int i = 0; i < this.d.length; i++) {
                if (this.j[i] == 4) {
                    l(i, true);
                }
            }
            b();
        }
        a();
        this.c.requestLayout();
        mn1 mn1Var = this.o;
        if (mn1Var != null) {
            mn1Var.run();
        }
    }

    public final boolean g(int i) {
        ActionBarMenuSubItem actionBarMenuSubItem = this.d[i];
        if (actionBarMenuSubItem.getIconResId() == 0) {
            return false;
        }
        TextView textView = actionBarMenuSubItem.subtextView;
        if ((textView == null || textView.getVisibility() != 0) && actionBarMenuSubItem.checkView == null) {
            return (actionBarMenuSubItem.getRightIcon() == null || actionBarMenuSubItem.getRightIcon().getVisibility() == 8) && actionBarMenuSubItem.openSwipeBackLayout == null && this.e[i] == 48;
        }
        return false;
    }

    public final View h(int i, boolean z) {
        LinearLayout linearLayout = this.c;
        int childCount = linearLayout.getChildCount();
        while (i < childCount) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt != this.q && childAt.getVisibility() == 0) {
                if (z && (childAt instanceof ActionBarPopupWindow.GapView)) {
                    return null;
                }
                return childAt;
            }
            i++;
        }
        return null;
    }

    public final boolean i() {
        int i;
        LinearLayout linearLayout = this.c;
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt != this.p && childAt != this.q && childAt.getVisibility() == 0 && !this.k.contains(childAt)) {
                if (childAt instanceof ActionBarMenuSubItem) {
                    int i3 = 0;
                    while (true) {
                        ActionBarMenuSubItem[] actionBarMenuSubItemArr = this.d;
                        if (i3 >= actionBarMenuSubItemArr.length) {
                            i = 0;
                            break;
                        }
                        if (actionBarMenuSubItemArr[i3] == childAt) {
                            i = this.j[i3];
                            break;
                        }
                        i3++;
                    }
                    if (i != 4) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final View j(int i) {
        while (i >= 0) {
            View childAt = this.c.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                return childAt;
            }
            i--;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.view.View, android.view.ViewGroup, vz1] */
    public final void k() {
        boolean[] zArr;
        boolean[] zArr2;
        int i;
        int[] iArr;
        int i2;
        uz1 uz1Var;
        int r3 = 0;
        ActionBarMenuSubItem[] viewArr = this.d;
        int length = viewArr.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            zArr = this.f;
            zArr2 = this.g;
            i = 1;
            if (i3 >= length) {
                break;
            }
            boolean z = this.h[i3] || viewArr[i3].getVisibility() == 0;
            zArr[i3] = z;
            boolean z2 = z && g(i3);
            zArr2[i3] = z2;
            if (z2) {
                i4++;
            } else if (z) {
                i5++;
            }
            i3++;
        }
        this.u = false;
        int i6 = this.a;
        if (i6 == 1) {
            i4 = Math.min(4, i4);
        } else {
            int i7 = this.v;
            if (i4 > i7 || i5 != 0) {
                i4 = Math.min(i4, i7 - 1);
                this.u = true;
            }
        }
        int i8 = 2;
        boolean z3 = i4 >= 2;
        this.t = z3;
        if (!z3) {
            this.u = false;
        }
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int i11 = 3;
            iArr = this.j;
            if (i9 >= length) {
                break;
            }
            if (!zArr[i9]) {
                i11 = 0;
            } else if (!this.t) {
                i11 = 1;
            } else if (zArr2[i9] && i10 < i4) {
                i10++;
                i11 = 2;
            } else if (i6 == 2) {
                i11 = 4;
            }
            iArr[i9] = i11;
            i9++;
        }
        if (!this.t && this.y) {
            this.y = false;
            this.A = false;
            gy5 gy5Var = this.B;
            if (gy5Var != null) {
                this.B = null;
                gy5Var.c();
            }
            this.z = 0.0f;
        }
        boolean z4 = this.y || this.z > 0.0f;
        for (int i12 = 0; i12 < length; i12++) {
            if (iArr[i12] != 4) {
                View view = viewArr[i12];
                if (view.getAlpha() != 1.0f) {
                    view.setAlpha(1.0f);
                }
                if (view.getTranslationY() != 0.0f) {
                    view.setTranslationY(0.0f);
                }
            }
            int i13 = iArr[i12];
            if (i13 == 1) {
                l(i12, false);
                c(i12, false);
            } else if (i13 == 2) {
                l(i12, true);
            } else if (i13 == 3) {
                l(i12, false);
                c(i12, true);
            } else if (i13 == 4) {
                l(i12, !z4);
                c(i12, true);
            }
        }
        boolean z5 = i6 == 1;
        boolean z6 = this.t;
        vz1 r5 = this.p;
        LinearLayout linearLayout = this.c;
        boolean z7 = this.b;
        ArrayList arrayList = this.r;
        if (z6) {
            int i14 = 0;
            i2 = 0;
            while (i14 < viewArr.length) {
                if (iArr[i14] != i8) {
                    r3 = i;
                } else {
                    if (i2 < arrayList.size()) {
                        uz1Var = (uz1) arrayList.get(i2);
                    } else {
                        uz1Var = new uz1(this, linearLayout.getContext(), z5);
                        if (z7) {
                            uz1Var.setOnClickListener(new wl(this));
                        }
                        arrayList.add(uz1Var);
                        r5.addView(uz1Var, arrayList.size() - i);
                    }
                    View view2 = viewArr[i14];
                    TextView textView = uz1Var.b;
                    uz1Var.d = view2;
                    int iconResId = view2.getIconResId();
                    if (iconResId != uz1Var.e) {
                        uz1Var.e = iconResId;
                        uz1Var.a.setImageResource(iconResId);
                    }
                    CharSequence text = ((ActionBarMenuSubItem) view2).textView.getText();
                    if (textView != null && !TextUtils.equals(textView.getText(), text)) {
                        textView.setText(text);
                    }
                    if (!TextUtils.equals(uz1Var.getContentDescription(), text)) {
                        uz1Var.setContentDescription(text);
                        if (!uz1Var.c && uz1Var.s.b && Build.VERSION.SDK_INT >= 26) {
                            uz1Var.setTooltipText(text);
                        }
                    }
                    uz1Var.b();
                    r3 = 1;
                    m(uz1Var, true);
                    i2++;
                }
                i14++;
                i = r3;
                i8 = 2;
            }
        } else {
            i2 = 0;
        }
        while (i2 < arrayList.size()) {
            uz1 uz1Var2 = (uz1) arrayList.get(i2);
            uz1Var2.d = null;
            m(uz1Var2, false);
            i2++;
        }
        if (this.u && this.s == null) {
            uz1 uz1Var3 = new uz1(this, linearLayout.getContext(), false);
            this.s = uz1Var3;
            uz1Var3.a.setImageResource(R.drawable.ic_ab_other);
            this.s.a.setRotation(90.0f);
            ImageView imageView = this.s.a;
            int i15 = Theme.key_actionBarDefaultSubmenuItemIcon;
            Theme.ResourcesProvider resourcesProvider = this.l;
            imageView.setColorFilter(new PorterDuffColorFilter(Theme.getColor(i15, resourcesProvider), PorterDuff.Mode.SRC_IN));
            this.s.f = Theme.getColor(Theme.key_actionBarDefaultSubmenuItem, resourcesProvider);
            String string = LocaleController.getString(R.string.AccDescrMoreOptions);
            this.s.setContentDescription(string);
            if (z7 && Build.VERSION.SDK_INT >= 26) {
                this.s.setTooltipText(string);
            }
            if (z7) {
                this.s.setOnClickListener(new gq0(this, (byte) 25));
            }
            r5.addView(this.s);
        }
        uz1 uz1Var4 = this.s;
        if (uz1Var4 != null) {
            m(uz1Var4, this.u);
            uz1 uz1Var5 = this.s;
            float f = this.z;
            if (uz1Var5.p != f) {
                uz1Var5.p = f;
                uz1Var5.invalidate();
            }
        }
        m(r5, this.t);
        b();
        a();
    }

    public final void l(int i, boolean z) {
        View view = this.d[i];
        boolean[] zArr = this.h;
        if (z) {
            if (view.getVisibility() != 8) {
                view.setVisibility(8);
            }
            zArr[i] = true;
        } else if (zArr[i]) {
            zArr[i] = false;
            view.setVisibility(0);
        }
    }

    public final boolean n() {
        ActionBarMenuSubItem[] viewArr;
        boolean z;
        boolean z2;
        int i = 0;
        while (true) {
            viewArr = this.d;
            if (i >= viewArr.length) {
                z = false;
                break;
            }
            int visibility = viewArr[i].getVisibility();
            if (this.h[i]) {
                if (visibility == 0) {
                    break;
                }
            } else if (visibility != 0) {
                z2 = false;
                if (z2 == this.f[i] || (z2 && g(i) != this.g[i])) {
                    break;
                    break;
                }
                i++;
            }
            z2 = true;
            if (z2 == this.f[i]) {
                break;
            }
            i++;
        }
        k();
        z = true;
        for (int i2 = 0; i2 < viewArr.length; i2++) {
            if (this.i[i2]) {
                TextView textView = ((ActionBarMenuSubItem) viewArr[i2]).subtextView;
                int i3 = (textView == null || textView.getVisibility() != 0) ? 40 : this.e[i2];
                if (viewArr[i2].getItemHeight() != i3) {
                    viewArr[i2].setItemHeight(i3);
                    viewArr[i2].requestLayout();
                    z = true;
                }
            }
        }
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            ((uz1) arrayList.get(i4)).b();
        }
        return z;
    }
}
