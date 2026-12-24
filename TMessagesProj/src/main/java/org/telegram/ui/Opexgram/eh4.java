package org.telegram.ui.Opexgram;

import org.telegram.messenger.R;
import android.R;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.Cells.ChatMessageCell;

public final class eh4 {
    public final View a;
    public final int[] b;
    public final int c;
    public final dh4 d = new dh4(this, (byte) 1);
    public ja0 e;
    public d52 f;
    public float g;
    public boolean h;

    public eh4(View view, int[] iArr, int i) {
        this.a = view;
        this.b = iArr;
        this.c = i;
    }

    public final void a() {
        View rootView = this.a.getRootView();
        WeakHashMap weakHashMap = d52.K;
        d52 d52Var = (d52) weakHashMap.get(rootView);
        if (d52Var == null) {
            d52Var = new d52(rootView);
            weakHashMap.put(rootView, d52Var);
        }
        int i = p74.i();
        int[] iArr = d52Var.d;
        View view = (View) d52Var.a.get();
        if (view != null) {
            d52Var.w++;
            d52Var.B = false;
            d52Var.y = 0.0f;
            d52Var.D = 0L;
            d52Var.A = i;
            if (i == 2 && d52Var.q == null) {
                d52Var.q = new wv0((byte) 4);
            }
            d52Var.s = this.c;
            System.arraycopy(this.b, 0, iArr, 0, iArr.length);
            int[] iArr2 = d52Var.e;
            wv0 wv0Var = d52Var.q;
            if (wv0Var != null) {
                int i2 = d52Var.s;
                a52 a52Var = (a52) wv0Var.a;
                if (a52Var != null) {
                    a52Var.a(i2, iArr);
                } else {
                    int i3 = 0;
                    while (true) {
                        RadialGradient[] radialGradientArr = (RadialGradient[]) wv0Var.d;
                        if (i3 >= radialGradientArr.length) {
                            break;
                        }
                        int i4 = iArr[i3];
                        radialGradientArr[i3] = new RadialGradient(0.0f, 0.0f, 1.0f, new int[]{i4, cw0.o(i4, 96), 0}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP);
                        i3++;
                    }
                    wv0Var.e = new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_IN);
                }
            }
            c52 c52Var = d52Var.b;
            if (c52Var != null) {
                c52Var.a(d52Var.s, iArr);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                iArr2[iArr.length] = iArr[0];
                if (d52Var.t > 0 && d52Var.u > 0) {
                    d52Var.b();
                }
            }
            if (!d52Var.F) {
                d52Var.F = true;
                d52Var.x = 0.0f;
                d52Var.E = 0L;
                d52Var.C = SystemClock.uptimeMillis();
                d52Var.t = 0;
                d52Var.u = 0;
                view.removeCallbacks(d52Var.n);
                view.getOverlay().add(d52Var);
                view.getViewTreeObserver().addOnGlobalLayoutListener(d52Var.o);
                d52Var.a();
                d52Var.H = d52Var.G;
            }
            d52Var.invalidateSelf();
            this.f = d52Var;
            float f = this.g;
            if (f > 0.0f) {
                d52Var.y = Utilities.clamp(f, 1.0f, 0.0f);
                d52Var.invalidateSelf();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0204  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, View view) {
        int[] iArr;
        View view2;
        float f;
        float clamp;
        float f2;
        float clamp2;
        float f3;
        float f4;
        f52 f52Var;
        ArrayList arrayList;
        int[] iArr2;
        View view3;
        View findViewById;
        View view4 = view;
        if (c(false)) {
            if (i == 0) {
                iArr = this.b;
            } else {
                float[] fArr = new float[3];
                Color.colorToHSV(i, fArr);
                float f5 = fArr[0];
                float clamp3 = Utilities.clamp(fArr[1], 0.85f, 0.7f);
                float max = Math.max(fArr[2], 0.95f);
                int[] iArr3 = new int[4];
                for (int i2 = 0; i2 < 4; i2++) {
                    fArr[0] = ((fh4.b[i2] + f5) + 360.0f) % 360.0f;
                    fArr[1] = clamp3;
                    fArr[2] = Utilities.clamp(fh4.c[i2] + max, 1.0f, 0.65f);
                    iArr3[i2] = Color.HSVToColor(fArr);
                }
                iArr = iArr3;
            }
            RectF rectF = fh4.g;
            if (view4 != null && view4.isAttachedToWindow() && fh4.a()) {
                View rootView = view4.getRootView();
                Activity findActivity = AndroidUtilities.findActivity(view4.getContext());
                Window window = findActivity == null ? null : findActivity.getWindow();
                if (window != null && window.getDecorView() == rootView && (findViewById = rootView.findViewById(R.id.content)) != null && findViewById.getWidth() > 0 && findViewById.getHeight() > 0) {
                    rootView = findViewById;
                }
                int width = rootView.getWidth();
                int height = rootView.getHeight();
                if (width <= 0 || height <= 0) {
                    return;
                }
                if (view4 instanceof ChatMessageCell) {
                    ChatMessageCell chatMessageCell = (ChatMessageCell) view4;
                    float backgroundDrawableLeft = chatMessageCell.getBackgroundDrawableLeft();
                    float backgroundDrawableRight = chatMessageCell.getBackgroundDrawableRight();
                    float backgroundDrawableTop = chatMessageCell.getBackgroundDrawableTop();
                    float backgroundDrawableBottom = chatMessageCell.getBackgroundDrawableBottom();
                    if (backgroundDrawableRight > backgroundDrawableLeft && backgroundDrawableBottom > backgroundDrawableTop) {
                        rectF.set(backgroundDrawableLeft, backgroundDrawableTop, backgroundDrawableRight, backgroundDrawableBottom);
                        int[] iArr4 = fh4.d;
                        view4.getLocationInWindow(iArr4);
                        int i3 = iArr4[0];
                        int i4 = iArr4[1];
                        rootView.getLocationInWindow(iArr4);
                        float f6 = i3;
                        f = width;
                        clamp = Utilities.clamp((rectF.left + f6) - iArr4[0], f, 0.0f);
                        float f7 = i4;
                        f2 = height;
                        float clamp4 = Utilities.clamp((rectF.top + f7) - iArr4[1], f2, 0.0f);
                        clamp2 = Utilities.clamp((rectF.right + f6) - iArr4[0], f, 0.0f);
                        float clamp5 = Utilities.clamp((rectF.bottom + f7) - iArr4[1], f2, 0.0f);
                        if (clamp2 > clamp || clamp5 <= clamp4 || (clamp2 - clamp >= 0.92f * f && clamp5 - clamp4 >= 0.6f * f2)) {
                            f3 = f / 2.0f;
                            f4 = f2 / 2.0f;
                        } else {
                            f3 = (clamp + clamp2) / 2.0f;
                            f4 = (clamp4 + clamp5) / 2.0f;
                        }
                        if (Build.VERSION.SDK_INT >= 33 || SharedConfig.getDevicePerformanceClass() == 0 || !i52.b(rootView, f3, f4, iArr)) {
                            WeakHashMap weakHashMap = f52.j;
                            f52Var = (f52) weakHashMap.get(rootView);
                            if (f52Var == null) {
                                f52Var = new f52(rootView);
                                weakHashMap.put(rootView, f52Var);
                            }
                            arrayList = f52Var.b;
                            iArr2 = f52Var.e;
                            view3 = (View) f52Var.a.get();
                            if (view3 != null && view3.getWidth() > 0 && view3.getHeight() > 0 && arrayList.size() < 4) {
                                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                                iArr2[iArr.length] = iArr[0];
                                f52Var.g = new SweepGradient(0.0f, 0.0f, iArr2, (float[]) null);
                                float width2 = view3.getWidth();
                                float height2 = view3.getHeight();
                                float max2 = Math.max(f3, width2 - f3);
                                float max3 = Math.max(f4, height2 - f4);
                                float sqrt = (float) Math.sqrt((max3 * max3) + (max2 * max2));
                                arrayList.add(new e52(f3, f4, sqrt, SystemClock.uptimeMillis(), (long) Utilities.clamp((sqrt / (AndroidUtilities.density * 900.0f)) * 1000.0f, 1500.0f, 700.0f)));
                                if (!f52Var.h) {
                                    f52Var.h = true;
                                    view3.removeCallbacks(f52Var.f);
                                    f52Var.setBounds(0, 0, view3.getWidth(), view3.getHeight());
                                    view3.getOverlay().add(f52Var);
                                }
                                f52Var.invalidateSelf();
                            }
                        }
                        kh4.c(null, "ai_answer");
                    }
                }
                View view5 = view4;
                while (true) {
                    if (view5 == null) {
                        view2 = null;
                        break;
                    } else if (view5 instanceof ActionBar) {
                        view2 = (ActionBar) view5;
                        break;
                    } else {
                        Object parent = view5.getParent();
                        view5 = parent instanceof View ? (View) parent : null;
                    }
                }
                if (view2 == null || !view2.getGlassShape(rectF)) {
                    rectF.set(0.0f, 0.0f, view4.getWidth(), view4.getHeight());
                } else {
                    view4 = view2;
                }
                int[] iArr42 = fh4.d;
                view4.getLocationInWindow(iArr42);
                int i32 = iArr42[0];
                int i42 = iArr42[1];
                rootView.getLocationInWindow(iArr42);
                float f62 = i32;
                f = width;
                clamp = Utilities.clamp((rectF.left + f62) - iArr42[0], f, 0.0f);
                float f72 = i42;
                f2 = height;
                float clamp42 = Utilities.clamp((rectF.top + f72) - iArr42[1], f2, 0.0f);
                clamp2 = Utilities.clamp((rectF.right + f62) - iArr42[0], f, 0.0f);
                float clamp52 = Utilities.clamp((rectF.bottom + f72) - iArr42[1], f2, 0.0f);
                if (clamp2 > clamp) {
                }
                f3 = f / 2.0f;
                f4 = f2 / 2.0f;
                if (Build.VERSION.SDK_INT >= 33) {
                }
                WeakHashMap weakHashMap2 = f52.j;
                f52Var = (f52) weakHashMap2.get(rootView);
                if (f52Var == null) {
                }
                arrayList = f52Var.b;
                iArr2 = f52Var.e;
                view3 = (View) f52Var.a.get();
                if (view3 != null) {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                    iArr2[iArr.length] = iArr[0];
                    f52Var.g = new SweepGradient(0.0f, 0.0f, iArr2, (float[]) null);
                    float width22 = view3.getWidth();
                    float height22 = view3.getHeight();
                    float max22 = Math.max(f3, width22 - f3);
                    float max32 = Math.max(f4, height22 - f4);
                    float sqrt2 = (float) Math.sqrt((max32 * max32) + (max22 * max22));
                    arrayList.add(new e52(f3, f4, sqrt2, SystemClock.uptimeMillis(), (long) Utilities.clamp((sqrt2 / (AndroidUtilities.density * 900.0f)) * 1000.0f, 1500.0f, 700.0f)));
                    if (!f52Var.h) {
                    }
                    f52Var.invalidateSelf();
                }
                kh4.c(null, "ai_answer");
            }
        }
    }

    public final boolean c(boolean z) {
        if (this.h) {
            return false;
        }
        this.h = true;
        AndroidUtilities.cancelRunOnUIThread(this.d);
        d(z);
        return true;
    }

    public final void d(boolean z) {
        ja0 ja0Var = this.e;
        if (ja0Var != null) {
            this.a.removeOnAttachStateChangeListener(ja0Var);
            this.e = null;
        }
        d52 d52Var = this.f;
        if (d52Var != null) {
            int i = d52Var.w;
            if (i > 0) {
                i--;
                d52Var.w = i;
            }
            if (i == 0) {
                if (z) {
                    d52Var.B = true;
                    d52Var.z = Math.max(d52Var.x, 0.01f);
                } else {
                    d52Var.D = SystemClock.uptimeMillis();
                }
            }
            d52Var.invalidateSelf();
            this.f = null;
        }
    }
}
