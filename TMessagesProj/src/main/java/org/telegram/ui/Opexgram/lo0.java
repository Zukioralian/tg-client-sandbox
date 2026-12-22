package org.telegram.ui.Opexgram;
import android.app.Activity;
import android.view.View;
import java.util.Calendar;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;

public final /* synthetic */ class lo0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo0 b;

    public /* synthetic */ lo0(mo0 mo0Var, byte b) {
        this.a = b;
        this.b = mo0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int timeInMillis;
        byte b = this.a;
        mo0 mo0Var = this.b;
        switch (b) {
            case 0:
                int i = mo0Var.f;
                int i2 = mo0Var.h;
                int i3 = mo0Var.p;
                df4.b().edit().putInt("format", i).putInt("media_types", i2).putInt("size_limit_step", i3).putInt("message_limit_step", mo0Var.r).putInt("message_limit_custom", Math.max(0, mo0Var.s)).putBoolean("use_takeout", mo0Var.t).putInt("prefetch_depth", df4.b().getInt("prefetch_depth", 3)).apply();
                aq0 aq0Var = new aq0();
                aq0Var.a = 1;
                aq0Var.b = 1;
                long[] jArr = aq0.i;
                aq0Var.c = jArr[1];
                aq0Var.g = true;
                aq0Var.h = 1;
                aq0Var.a = mo0Var.f;
                aq0Var.b = mo0Var.h;
                aq0Var.c = Math.min(jArr[mo0Var.p], 4194304000L);
                int i4 = mo0Var.s;
                if (i4 <= 0) {
                    i4 = aq0.j[mo0Var.r];
                }
                aq0Var.d = Math.max(0, i4);
                int i5 = mo0Var.v;
                if (mo0Var.w == 0) {
                    timeInMillis = 0;
                } else {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(mo0Var.w * 1000);
                    calendar.add(5, 1);
                    timeInMillis = (int) (calendar.getTimeInMillis() / 1000);
                }
                aq0Var.e = i5;
                aq0Var.f = timeInMillis;
                aq0Var.g = mo0Var.t;
                aq0Var.h = Math.max(1, Math.min(5, df4.b().getInt("prefetch_depth", 3)));
                aq0 aq0Var2 = new aq0();
                aq0Var2.a = aq0Var.a;
                aq0Var2.b = aq0Var.b;
                aq0Var2.c = aq0Var.c;
                aq0Var2.d = aq0Var.d;
                aq0Var2.e = aq0Var.e;
                aq0Var2.f = aq0Var.f;
                aq0Var2.g = aq0Var.g;
                aq0Var2.h = aq0Var.h;
                mo0Var.dismiss();
                BaseFragment baseFragment = mo0Var.a;
                zp0 zp0Var = mo0Var.b;
                Activity parentActivity = baseFragment.getParentActivity();
                if (parentActivity != null) {
                    long d = ip0.d();
                    if (d >= 268435456) {
                        bq0.a(baseFragment, zp0Var, aq0Var2);
                        break;
                    } else {
                        new AlertDialog.Builder(parentActivity, baseFragment.getResourceProvider()).setTitle(LocaleController.getString(R.string.OpexgramExportChat)).setMessage(LocaleController.formatString(R.string.OpexgramExportNoSpace, ip0.c(d))).setNegativeButton(LocaleController.getString(R.string.Cancel), (AlertDialog.OnButtonClickListener) null).setPositiveButton(LocaleController.getString(R.string.OpexgramExportStart), new d9(baseFragment, zp0Var, aq0Var2, (byte) 19)).show();
                        break;
                    }
                }
                break;
            default:
                int i6 = mo0Var.h;
                if (i6 != 0) {
                    mo0Var.l = i6;
                    mo0Var.h = 0;
                } else {
                    mo0Var.h = mo0Var.l;
                }
                mo0Var.e.update(true);
                break;
        }
    }
}
