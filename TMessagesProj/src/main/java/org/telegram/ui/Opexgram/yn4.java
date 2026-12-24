package org.telegram.ui.Opexgram;
import android.content.Context;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

public final class yn4 extends th4 {
    public static final int[] z;
    public final HorizontalScrollView l;
    public final wn4[] n;
    public final dn4 p;
    public int r;
    public int s;
    public Utilities.Callback t;
    public boolean v;
    public int w;
    public int x;
    public int y;

    static {
        int[] iArr = ga4.d;
        int[] iArr2 = new int[iArr.length + 1];
        iArr2[0] = 0;
        System.arraycopy(iArr, 0, iArr2, 1, iArr.length);
        z = iArr2;
    }

    public yn4(Context context, int i, Theme.ResourcesProvider resourcesProvider) {
        super(context, resourcesProvider);
        int[] iArr = z;
        this.n = new wn4[iArr.length];
        this.s = Integer.MIN_VALUE;
        this.v = true;
        this.p = new dn4(this, i, new e74(this, (byte) 22));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.l = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        int i2 = 0;
        while (true) {
            if (i2 >= iArr.length) {
                break;
            }
            this.n[i2] = new wn4(this, context, iArr[i2]);
            this.n[i2].setOnClickListener(new e7(this, i2, (byte) 21));
            linearLayout.addView(this.n[i2], LayoutHelper.createLinear(56, 56, 0.0f, 0.0f, i2 == iArr.length - 1 ? 0.0f : 8.0f, 0.0f));
            i2++;
        }
        this.l.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(this.l, LayoutHelper.createLinear(-1, 56, 0.0f, 2.0f, 0.0f, 14.0f));
        int dp = AndroidUtilities.dp(this.e ? (byte) 12 : (byte) 21);
        this.l.setPadding(dp, 0, dp, 0);
        updateColors();
    }

    @Override // th4
    public final void b() {
        int dp = AndroidUtilities.dp(this.e ? 12 : 21);
        this.l.setPadding(dp, 0, dp, 0);
    }

    public final void e() {
        int i = 0;
        while (true) {
            int[] iArr = z;
            if (i >= iArr.length) {
                i = -1;
                break;
            } else if (iArr[i] == this.s) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            HorizontalScrollView horizontalScrollView = this.l;
            if (horizontalScrollView.getWidth() != 0) {
                wn4 wn4Var = this.n[i];
                int left = (wn4Var.getLeft() + horizontalScrollView.getPaddingLeft()) - horizontalScrollView.getScrollX();
                int width = wn4Var.getWidth() + left;
                int paddingLeft = horizontalScrollView.getPaddingLeft();
                int width2 = horizontalScrollView.getWidth() - horizontalScrollView.getPaddingRight();
                if (left < paddingLeft) {
                    horizontalScrollView.smoothScrollBy(left - paddingLeft, 0);
                } else if (width > width2) {
                    horizontalScrollView.smoothScrollBy(width - width2, 0);
                }
            }
        }
    }

    @Override // th4, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.p.b.onAttachedToWindow();
    }

    @Override // th4, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.p.b.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        super.onLayout(z2, i, i2, i3, i4);
        if (this.v) {
            HorizontalScrollView horizontalScrollView = this.l;
            if (horizontalScrollView.getWidth() > 0) {
                this.v = false;
                int i5 = 0;
                while (true) {
                    int[] iArr = z;
                    if (i5 >= iArr.length) {
                        i5 = -1;
                        break;
                    } else if (iArr[i5] == this.s) {
                        break;
                    } else {
                        i5++;
                    }
                }
                if (i5 < 0 || horizontalScrollView.getWidth() == 0) {
                    return;
                }
                wn4 wn4Var = this.n[i5];
                horizontalScrollView.scrollTo(((wn4Var.getWidth() / 2) + (wn4Var.getLeft() + horizontalScrollView.getPaddingLeft())) - (horizontalScrollView.getWidth() / 2), 0);
            }
        }
    }

    public final void updateColors() {
        int i = Theme.key_switchTrack;
        Theme.ResourcesProvider resourcesProvider = this.a;
        this.w = Theme.multAlpha(Theme.getColor(i, resourcesProvider), 0.12f);
        this.x = Theme.multAlpha(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider), 0.15f);
        int color = Theme.getColor(Theme.key_windowBackgroundWhiteBlueIcon, resourcesProvider);
        LongSparseArray longSparseArray = uh4.a;
        this.y = cw0.o(color, 255);
        dn4 dn4Var = this.p;
        TLRPC.User user = dn4Var.e;
        if (user != null) {
            dn4Var.c.setInfo(dn4Var.a, user);
        }
        dn4Var.k = null;
        dn4Var.f = null;
        for (wn4 wn4Var : this.n) {
            if (wn4Var != null) {
                wn4Var.invalidate();
            }
        }
    }
}
