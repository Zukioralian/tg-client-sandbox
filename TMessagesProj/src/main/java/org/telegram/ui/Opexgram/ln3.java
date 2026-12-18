package org.telegram.ui.Opexgram;

import android.app.Dialog;

import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;

public final class ln3 {
    public final BaseFragment a;
    public AlertDialog b;
    public boolean c;

    public ln3(BaseFragment baseFragment) {
        this.a = baseFragment;
    }

    public final void a(hn3 hn3Var) {
        if (!this.c) {
            BaseFragment baseFragment = this.a;
            if (baseFragment.getParentActivity() != null) {
                AlertDialog create = new AlertDialog.Builder(baseFragment.getParentActivity(), 2, baseFragment.getResourceProvider())
                        .setTopView(mn3.c(130, baseFragment))
                        .create();
                create.setTopHeight(150);
                create.setMessage(mn3.b(Math.max(0, hn3Var.d), hn3Var.b.size(), hn3Var.e));
                create.setCanceledOnTouchOutside(true);
                create.setCancelable(true);
                create.setPositiveButton(LocaleController.getString(R.string.Hide), (dialog, which) -> {
                    AlertDialog alertDialog = this.b;
                    this.b = null;
                    if (alertDialog != null) {
                        try {
                            alertDialog.dismiss();
                        } catch (Throwable unused) {
                        }
                    }
                });
                create.setNegativeButton(LocaleController.getString(R.string.Stop), (dialog, which) -> {
                    AlertDialog alertDialog = this.b;
                    this.b = null;
                    if (alertDialog != null) {
                        try {
                            alertDialog.dismiss();
                        } catch (Throwable unused) {
                        }
                    }
                    if (!hn3Var.h && !hn3Var.g) {
                        hn3Var.g = true;
                        if (hn3Var.i != 0) {
                            ConnectionsManager.getInstance(hn3Var.a).cancelRequest(hn3Var.i, true);
                            hn3Var.i = 0;
                        }
                        hn3Var.a();
                    }
                });
                create.setOnCancelListener(dialog -> {
                    AlertDialog alertDialog = this.b;
                    this.b = null;
                    if (alertDialog != null) {
                        try {
                            alertDialog.dismiss();
                        } catch (Throwable unused) {
                        }
                    }
                });
                this.b = create;
                if (baseFragment.showDialog(create) == null) {
                    try {
                        create.show();
                    } catch (Throwable unused) {
                        this.b = null;
                        return;
                    }
                }
                create.setProgress(hn3Var.d());
            }
        }
    }
}
