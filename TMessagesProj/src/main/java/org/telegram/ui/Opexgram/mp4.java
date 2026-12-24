package org.telegram.ui.Opexgram;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class mp4 extends UniversalFragment {
    public static final int[] b = {
            R.string.OpexgramTextAnimationFast,
            R.string.OpexgramTextAnimationNormal,
            R.string.OpexgramTextAnimationSmooth,
            R.string.OpexgramTextAnimationSlow
    };
    public static final int[] c = {
            R.string.OpexgramTextAnimationCurveSoft,
            R.string.OpexgramTextAnimationCurveLinear,
            R.string.OpexgramTextAnimationCurveSmooth,
            R.string.OpexgramTextAnimationCurveOvershoot,
            R.string.OpexgramTextAnimationCurveElastic,
            R.string.OpexgramTextAnimationCurveBounce
    };
    public static final int[] d = {
            R.string.OpexgramTextAnimationStyleDust,
            R.string.OpexgramTextAnimationStyleSnow,
            R.string.OpexgramTextAnimationStyleSakura,
            R.string.OpexgramTextAnimationStyleLetters,
            R.string.OpexgramTextAnimationStyleFall
    };
    public static final int[] e = {
            R.string.OpexgramTextAnimationAmountFew,
            R.string.OpexgramTextAnimationAmountNormal,
            R.string.OpexgramTextAnimationAmountMany,
            R.string.OpexgramTextAnimationAmountMax
    };
    public static final int[] f = {
            R.string.OpexgramTextAnimationSmooth,
            R.string.OpexgramTextAnimationNormal,
            R.string.OpexgramTextAnimationFast,
            R.string.OpexgramTextAnimationVeryFast
    };
    public static final int[] h = {
            R.string.OpexgramTextAnimationShapeNormal,
            R.string.OpexgramTextAnimationShapeThin,
            R.string.OpexgramTextAnimationShapeBold,
            R.string.OpexgramTextAnimationShapeBlock,
            R.string.OpexgramTextAnimationShapeUnderline
    };
    public static final int[] l = {
            R.string.OpexgramTextAnimationScopeAll,
            R.string.OpexgramTextAnimationScopeMessage
    };
    public static final int[] n = {
            R.string.OpexgramTextAnimationColorTheme,
            R.string.OpexgramTextAnimationColorAccent,
            R.string.OpexgramTextAnimationColorRainbow
    };
    public kp4 a;

    public static UItem f(int i, int i2) {
        return UItem.asCheck(i, LocaleController.getString(i2)).setChecked(fp4.d(j(i)));
    }

    public static UItem g(int i, int i2) {
        return UItem.asButton(i, LocaleController.getString(i2), LocaleController.getString(i(i)[fp4.a(h(i))]));
    }

    public static String h(int i) {
        switch (i) {
            case 2:
                return "speed";
            case 3:
                return "curve";
            case 10:
                return "style";
            case 11:
                return "amount";
            case 15:
                return "caret_pace";
            case 16:
                return "caret_shape";
            case 17:
                return "caret_tint";
            case 22:
                return "scope";
            default:
                return null;
        }
    }

    public static int[] i(int i) {
        switch (i) {
            case 2:
                return b;
            case 3:
                return c;
            case 10:
                return d;
            case 11:
                return e;
            case 15:
                return f;
            case 16:
                return h;
            case 22:
                return l;
            default:
                return n;
        }
    }

    public static String j(int i) {
        switch (i) {
            case 1:
                return "enabled";
            case 4:
                return "blur";
            case 5:
                return "slide";
            case 6:
                return "scale";
            case 7:
                return "rotate";
            case 8:
                return "ghosts";
            case 9:
                return "particles";
            case 13:
                return "haptic";
            case 14:
                return "caret";
            case 18:
                return "blink";
            case 19:
                return "liquid";
            case 20:
                return "trail";
            case 21:
                return "selection";
            default:
                return null;
        }
    }

    @Override
    public final View createView(Context context) {
        FrameLayout frameLayout = (FrameLayout) super.createView(context);
        this.getActionBar().createMenu()
                .addItem(0, R.drawable.ic_ab_other)
                .addSubItem(1, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramTextAnimationReset));
        this.getActionBar().setActionBarMenuOnItemClick(new lp4(this));
        kp4 kp4Var = new kp4(context, getResourceProvider());
        this.a = kp4Var;
        frameLayout.addView(kp4Var, LayoutHelper.createFrame(-1, 120, 48));
        this.listView.setSections();
        this.listView.setClipToPadding(true);
        this.listView.setPadding(0, AndroidUtilities.dp(120.0f), 0, 0);
        return frameLayout;
    }

    @Override
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        boolean d2 = fp4.d("enabled");
        arrayList.add(UItem.asCheck(1, LocaleController.getString(R.string.OpexgramTextAnimationEnable)).setChecked(d2));
        if (d2) {
            arrayList.add(g(22, R.string.OpexgramTextAnimationScope));
            arrayList.add(g(2, R.string.Speed));
            arrayList.add(g(3, R.string.OpexgramTextAnimationCurve));
        }
        arrayList.add(UItem.asShadow(-1, LocaleController.getString(R.string.OpexgramTextAnimationInfo)));
        if (!d2) {
            return;
        }
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramTextAnimationAppear)));
        if (SharedConfig.getDevicePerformanceClass() != 0) {
            arrayList.add(f(4, R.string.OpexgramTextAnimationBlur));
        }
        arrayList.add(f(5, R.string.OpexgramTextAnimationSlide));
        arrayList.add(f(6, R.string.OpexgramTextAnimationScale));
        arrayList.add(f(7, R.string.OpexgramTextAnimationRotate));
        arrayList.add(UItem.asShadow(-2, null));
        boolean d3 = fp4.d("particles");
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramTextAnimationDeletion)));
        arrayList.add(f(8, R.string.OpexgramTextAnimationGhosts));
        arrayList.add(f(9, R.string.OpexgramTextAnimationParticles));
        if (d3) {
            arrayList.add(g(10, R.string.OpexgramTextAnimationStyle));
            arrayList.add(g(11, R.string.OpexgramTextAnimationAmount));
            arrayList.add(f(13, R.string.OpexgramTextAnimationHaptic));
        }
        arrayList.add(UItem.asShadow(-3, null));
        boolean d4 = fp4.d("caret");
        boolean d5 = fp4.d("selection");
        arrayList.add(UItem.asHeader(LocaleController.getString(R.string.OpexgramTextAnimationCursor)));
        arrayList.add(f(14, R.string.OpexgramTextAnimationCaret));
        if (d4) {
            arrayList.add(g(15, R.string.OpexgramTextAnimationCaretSpeed));
            arrayList.add(g(16, R.string.OpexgramTextAnimationShape));
        }
        if (d4 || d5) {
            arrayList.add(g(17, R.string.OpexgramTextAnimationColor));
        }
        if (d4) {
            arrayList.add(f(18, R.string.OpexgramTextAnimationBlink));
            arrayList.add(f(19, R.string.OpexgramTextAnimationLiquid));
            arrayList.add(f(20, R.string.OpexgramTextAnimationTrail));
        }
        arrayList.add(f(21, R.string.OpexgramTextAnimationSelection));
        arrayList.add(UItem.asShadow(-4, null));
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramTextAnimation);
    }

    @Override
    public final void onClick(UItem uItem, View view, int i, float f2, float f3) {
        String j = j(uItem.id);
        if (j != null) {
            boolean z = !fp4.d(j);
            int i2 = 0;
            while (true) {
                if (i2 >= fp4.d.length) {
                    i2 = -1;
                    break;
                } else if (fp4.d[i2].equals(j)) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 >= 0) {
                fp4.c();
                if (fp4.n[i2] != z) {
                    fp4.n[i2] = z;
                    fp4.b().putBoolean(j, z);
                    fp4.i.incrementAndGet();
                    AndroidUtilities.cancelRunOnUIThread(fp4.p);
                    AndroidUtilities.runOnUIThread(fp4.p, 250L);
                }
            }
            uItem.checked = z;
            if (view instanceof TextCheckCell) {
                ((TextCheckCell) view).setChecked(z);
            }
            int i3 = uItem.id;
            if (i3 == 1 || i3 == 9 || i3 == 14 || i3 == 21) {
                this.listView.adapter.update(true);
            }
        } else if (h(uItem.id) != null && getContext() != null && this.listView != null && view != null) {
            String h2 = h(uItem.id);
            int[] i4 = i(uItem.id);
            int a2 = fp4.a(h2);
            ItemOptions makeOptions = kh5.b(this, this.listView, view);
            for (int i5 = 0; i5 < i4.length; i5++) {
                int i6 = i5;
                makeOptions.addChecked(a2 == i5, LocaleController.getString(i4[i5]), () -> {
                    fp4.f(h2, i6);
                    if (this.listView != null && this.listView.adapter != null) {
                        this.listView.adapter.update(true);
                    }
                });
            }
            makeOptions.show();
        }
    }

    @Override
    public final void onFragmentDestroy() {
        kp4 kp4Var = this.a;
        if (kp4Var != null) {
            kp4Var.removeCallbacks(kp4Var.p);
            kp4Var.h.onDestroy();
        }
        super.onFragmentDestroy();
    }

    @Override
    public final boolean onLongClick(UItem uItem, View view, int i, float f2, float f3) {
        return false;
    }

    @Override
    public final void onPause() {
        super.onPause();
        kp4 kp4Var = this.a;
        if (kp4Var != null) {
            AndroidUtilities.hideKeyboard(kp4Var.l);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.listView != null) {
            this.listView.adapter.update(true);
        }
    }
}
