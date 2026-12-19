package org.telegram.ui.Opexgram;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.view.View;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextSettingsCell;
import org.telegram.ui.Components.UniversalRecyclerView;

public final /* synthetic */ class re4 implements Utilities.Callback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ we4 b;

    public /* synthetic */ re4(we4 we4Var, byte b) {
        this.a = b;
        this.b = we4Var;
    }

    private final void a(Object obj) {
        we4 we4Var = this.b;
        int intValue = ((Integer) obj).intValue();
        SharedPreferences sharedPreferences = xe4.a;
        synchronized (xe4.class) {
            xe4.d();
            int b = xe4.b(intValue, 5, 100);
            if (xe4.g != b) {
                xe4.g = b;
                xe4.g().putInt("contrast", b).apply();
            }
        }
        t43.a();
        if (we4Var.listView != null) {
            for (int i = 0; i < we4Var.listView.getChildCount(); i++) {
                ze4 childAt = we4Var.listView.getChildAt(i);
                if (childAt instanceof ze4) {
                    childAt.invalidate();
                }
            }
        }
    }

    public final void run(Object obj) {
        int i;
        UniversalRecyclerView universalRecyclerView;
        switch (this.a) {
            case 0:
                a(obj);
                return;
            case 1:
                we4 we4Var = this.b;
                TextSettingsCell textSettingsCell = (View) obj;
                if (we4Var.a) {
                    i = Theme.key_windowBackgroundWhiteValueText;
                } else {
                    SharedPreferences sharedPreferences = p74.a;
                    i = !TextUtils.isEmpty(p74.x("test_error".concat(p74.y(p74.o())), "")) ? Theme.key_text_RedRegular : p74.z() ? Theme.key_windowBackgroundWhiteGreenText : Theme.key_windowBackgroundWhiteValueText;
                }
                if (textSettingsCell instanceof TextSettingsCell) {
                    textSettingsCell.setTextValueColor(Theme.getColor(i, we4Var.getResourceProvider()));
                    return;
                }
                return;
            case 2:
                this.b.o(((Integer) obj).intValue());
                return;
            case 3:
                we4 we4Var2 = this.b;
                SharedConfig.setFoldersStyle(((Integer) obj).intValue());
                UniversalRecyclerView universalRecyclerView2 = we4Var2.listView;
                if (universalRecyclerView2 != null) {
                    universalRecyclerView2.adapter.update(false);
                }
                if (we4Var2.getParentLayout() != null) {
                    we4Var2.getParentLayout().rebuildAllFragmentViews(false, false);
                    return;
                }
                return;
            case 4:
                we4 we4Var3 = this.b;
                int intValue = ((Integer) obj).intValue();
                AtomicLong atomicLong = uf4.a;
                uf4.z(uf4.b(intValue, 1, 7), "section_gap");
                UniversalRecyclerView universalRecyclerView3 = we4Var3.listView;
                if (universalRecyclerView3 != null) {
                    universalRecyclerView3.invalidateItemDecorations();
                    return;
                }
                return;
            case 5:
                we4 we4Var4 = this.b;
                int intValue2 = ((Integer) obj).intValue();
                ga4.a();
                boolean z = ga4.f;
                if (intValue2 == 0) {
                    ga4.d(false);
                } else {
                    while (r4 < 5) {
                        ga4.f(r4, intValue2);
                        r4++;
                    }
                    ga4.d(true);
                }
                UniversalRecyclerView universalRecyclerView4 = we4Var4.listView;
                if (universalRecyclerView4 != null) {
                    universalRecyclerView4.adapter.update(true);
                }
                ga4.a();
                if (z != ga4.f) {
                    we4Var4.m();
                    return;
                }
                return;
            case 6:
                we4 we4Var5 = this.b;
                int intValue3 = ((Integer) obj).intValue();
                if (intValue3 == 0) {
                    nh4.i(false);
                } else if (intValue3 >= 1) {
                    int[] iArr = nh4.a;
                    if (intValue3 < iArr.length) {
                        nh4.i(true);
                        int i2 = iArr[intValue3];
                        nh4.d();
                        int max = Math.max(10, Math.min(200, i2));
                        if (nh4.i != max) {
                            nh4.i = max;
                            nh4.b().putInt("strength", max);
                            nh4.a();
                        }
                    }
                } else {
                    int[] iArr2 = nh4.a;
                }
                nh4.f();
                nh4.d();
                if (nh4.h && (universalRecyclerView = we4Var5.listView) != null) {
                    kh4.e(universalRecyclerView, wd2.t);
                }
                UniversalRecyclerView universalRecyclerView5 = we4Var5.listView;
                if (universalRecyclerView5 != null) {
                    universalRecyclerView5.adapter.update(true);
                    return;
                }
                return;
            case 7:
                we4 we4Var6 = this.b;
                int intValue4 = ((Integer) obj).intValue();
                xl4.h();
                if (!xl4.g) {
                    xl4.q(true);
                }
                xl4.s(intValue4);
                we4Var6.e = true;
                return;
            case 8:
                we4 we4Var7 = this.b;
                int intValue5 = ((Integer) obj).intValue();
                xl4.h();
                if (!xl4.g) {
                    xl4.q(true);
                }
                xl4.c(intValue5);
                we4Var7.e = true;
                return;
            case 9:
                we4 we4Var8 = this.b;
                int intValue6 = ((Integer) obj).intValue() * 10;
                AtomicLong atomicLong2 = uf4.a;
                uf4.z(uf4.b(intValue6, 50, 150), "sticker_size");
                uf4.e();
                View i3 = we4Var8.i(46);
                if (i3 instanceof oj4) {
                    ((oj4) i3).a();
                    return;
                }
                return;
            case 10:
                we4 we4Var9 = this.b;
                int intValue7 = ((Integer) obj).intValue() * 10;
                AtomicLong atomicLong3 = uf4.a;
                uf4.z(uf4.b(intValue7, 50, 130), "gif_size");
                uf4.e();
                View i4 = we4Var9.i(46);
                if (i4 instanceof oj4) {
                    ((oj4) i4).a();
                    return;
                }
                return;
            default:
                we4 we4Var10 = this.b;
                int intValue8 = ((Integer) obj).intValue();
                if (intValue8 != xe4.i()) {
                    boolean z2 = intValue8 != 0;
                    synchronized (xe4.class) {
                        xe4.d();
                        if (xe4.c != z2) {
                            xe4.c = z2;
                            xe4.g().putBoolean("enabled", z2).apply();
                        }
                    }
                    if (intValue8 != 0) {
                        xe4.h(intValue8 == 2 ? 1 : 0);
                    }
                    UniversalRecyclerView universalRecyclerView6 = we4Var10.listView;
                    if (universalRecyclerView6 != null) {
                        universalRecyclerView6.adapter.update(true);
                    }
                    we4Var10.m();
                    return;
                }
                return;
        }
    }
}
