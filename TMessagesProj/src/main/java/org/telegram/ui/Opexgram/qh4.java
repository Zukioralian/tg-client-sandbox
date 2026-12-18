package org.telegram.ui.Opexgram;

import android.content.Context;
import android.os.Vibrator;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Cells.NotificationsCheckCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

public final class qh4 extends UniversalFragment {
    public static final int b = "opexgram_haptics_enabled".hashCode();
    public static final int c = "opexgram_haptics_strength".hashCode();
    public final java.util.HashMap a = new java.util.HashMap();

    @Override
    public final View createView(Context context) {
        View createView = super.createView(context);
        this.actionBar.createMenu()
                .addItem(0, R.drawable.ic_ab_other)
                .addSubItem(1, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramHapticsReset));
        this.actionBar.setActionBarMenuOnItemClick(new ph4(this));
        this.listView.setSections();
        return createView;
    }

    public final void f() {
        if (getContext() == null) {
            return;
        }
        new AlertDialog.Builder(getContext(), getResourceProvider())
                .setTitle(LocaleController.getString(R.string.OpexgramHapticsResetTitle))
                .setMessage(LocaleController.getString(R.string.OpexgramHapticsResetMessage))
                .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                .setPositiveButton(LocaleController.getString(R.string.Reset), (dialog, which) -> {
                    nh4.h();
                    if (this.listView != null && this.listView.adapter != null) {
                        this.listView.adapter.update(true);
                    }
                })
                .makeRed(-1)
                .show();
    }

    @Override
    public final void fillItems(ArrayList arrayList, UniversalAdapter universalAdapter) {
        nh4.d();
        boolean z = nh4.h;
        boolean hasVibrator = false;
        try {
            Vibrator vibrator = AndroidUtilities.getVibrator();
            if (vibrator != null && vibrator.hasVibrator()) {
                hasVibrator = true;
            }
        } catch (Throwable unused) {
            hasVibrator = true;
        }
        arrayList.add(UItem.asCheck(b, LocaleController.getString(R.string.OpexgramHapticsEnable)).setChecked(z));
        if (z && hasVibrator) {
            String string = LocaleController.getString(R.string.OpexgramHapticsStrength);
            int round = Math.round(2.0f);
            int round2 = Math.round(40.0f);
            nh4.d();
            int round3 = Math.round(nh4.i / 5.0f);
            nh4.d();
            arrayList.add(bo4.a(
                    c,
                    string,
                    round,
                    round2,
                    1,
                    round3,
                    nh4.i != 100,
                    val -> (val * 5) + "%",
                    val -> nh4.k(val * 5),
                    () -> {
                        nh4.k(100);
                        if (this.listView != null && this.listView.adapter != null) {
                            this.listView.adapter.update(true);
                        }
                    }
            ));
        }
        arrayList.add(UItem.asShadow(LocaleController.getString(R.string.OpexgramHapticsEnableInfo)));
        if (!z) {
            return;
        }
        if (!hasVibrator) {
            arrayList.add(UItem.asShadow(LocaleController.getString(R.string.OpexgramHapticsNoVibrator)));
            return;
        }
        ArrayList arrayList2 = new ArrayList(nh4.b.values());
        byte b2 = -1;
        for (int i = 0; i < arrayList2.size(); i++) {
            lh4 lh4Var = (lh4) arrayList2.get(i);
            byte b3 = lh4Var.b;
            String str = lh4Var.a;
            if (b3 != b2) {
                if (b2 >= 0) {
                    arrayList.add(UItem.asShadow(null));
                }
                b2 = lh4Var.b;
                int i2;
                if (b2 == 1) {
                    i2 = R.string.OpexgramHapticsGroupMessages;
                } else if (b2 == 2) {
                    i2 = R.string.OpexgramHapticsGroupNavigation;
                } else if (b2 == 3) {
                    i2 = R.string.OpexgramHapticsGroupControls;
                } else if (b2 == 4) {
                    i2 = R.string.OpexgramHapticsGroupMedia;
                } else if (b2 == 5) {
                    i2 = R.string.OpexgramHapticsGroupStatus;
                } else {
                    i2 = R.string.OpexgramHapticsGroupInput;
                }
                arrayList.add(UItem.asHeader(LocaleController.getString(i2)));
            }
            this.a.put(str.hashCode(), str);
            int hashCode = str.hashCode();
            String string2 = LocaleController.getString(lh4Var.c);
            String string3 = LocaleController.getString(nh4.c(str).a);
            lh4 lh4Var2 = (lh4) nh4.b.get(str);
            boolean z2 = false;
            if (lh4Var2 != null) {
                nh4.d();
                z2 = nh4.j[lh4Var2.f];
            }
            arrayList.add(UItem.asButtonCheck(hashCode, string2, string3).setChecked(z2));
        }
        if (b2 >= 0) {
            arrayList.add(UItem.asShadow(null));
        }
        nh4.d();
        boolean z3 = nh4.h;
        if (z3 && nh4.i == 100) {
            boolean allDefault = true;
            for (lh4 lh4Var3 : nh4.b.values()) {
                int i3 = lh4Var3.f;
                if (!nh4.j[i3] || nh4.k[i3] != lh4Var3.d) {
                    allDefault = false;
                    break;
                }
            }
            if (allDefault) {
                return;
            }
        }
        arrayList.add(UItem.asButton(1, R.drawable.msg_reset, LocaleController.getString(R.string.OpexgramHapticsReset)).red());
        arrayList.add(UItem.asShadow(null));
    }

    @Override
    public final CharSequence getTitle() {
        return LocaleController.getString(R.string.OpexgramHaptics);
    }

    @Override
    public final void onClick(UItem uItem, View view, int i, float f, float f2) {
        int i2 = uItem.id;
        if (i2 == b) {
            nh4.d();
            nh4.i(!nh4.h);
            nh4.d();
            if (nh4.h) {
                kh4.e(view, wd2.E);
            }
            if (view instanceof TextCheckCell) {
                nh4.d();
                ((TextCheckCell) view).setChecked(nh4.h);
            }
            this.listView.adapter.update(true);
        } else if (i2 == 1) {
            f();
        } else {
            String str = (String) this.a.get(i2);
            if (str != null) {
                lh4 lh4Var = (lh4) nh4.b.get(str);
                boolean z = false;
                if (lh4Var != null) {
                    nh4.d();
                    z = nh4.j[lh4Var.f];
                }
                boolean z2 = !z;
                nh4.j(str, z2);
                uItem.checked = z2;
                if (!z) {
                    kh4.e(view, nh4.c(str));
                }
                if (view instanceof NotificationsCheckCell) {
                    ((NotificationsCheckCell) view).setChecked(z2);
                }
                this.listView.adapter.update(true);
            }
        }
    }

    @Override
    public final boolean onLongClick(UItem uItem, View view, int i, float f, float f2) {
        String str = (String) this.a.get(uItem.id);
        if (str != null && getContext() != null && this.listView != null) {
            wd2 c2 = nh4.c(str);
            ItemOptions makeOptions = kh5.b(this, this.listView, view);
            for (wd2 wd2Var : wd2.values()) {
                makeOptions.addChecked(c2 == wd2Var, LocaleController.getString(wd2Var.a), () -> {
                    nh4.l(str, wd2Var);
                    kh4.e(view, wd2Var);
                    if (this.listView != null && this.listView.adapter != null) {
                        this.listView.adapter.update(true);
                    }
                });
            }
            makeOptions.show();
            return true;
        }
        return false;
    }

    @Override
    public final void onPause() {
        super.onPause();
        nh4.f();
    }
}
