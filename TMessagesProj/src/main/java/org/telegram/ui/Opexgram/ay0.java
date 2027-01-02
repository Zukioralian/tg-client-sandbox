package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

public final class ay0 extends m6 {
    public final /* synthetic */ fy0 i;

    public ay0(fy0 fy0Var) {
        this.i = fy0Var;
    }

    @Override // m6
    public final void b(int i, f6 f6Var, Object obj) {
        Exception e = null;
        Bundle bundle;
        int i2;
        fy0 fy0Var = this.i;
        zd7 b = f6Var.b(fy0Var, obj);
        if (b != null) {
            new Handler(Looper.getMainLooper()).post(new fn2((Object) this, i, (Object) b, (byte) 2));
            return;
        }
        Intent a = f6Var.a(fy0Var, obj);
        if (a.getExtras() != null && a.getExtras().getClassLoader() == null) {
            a.setExtrasClassLoader(fy0Var.getClassLoader());
        }
        if (a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundle = a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(a.getAction())) {
            String[] stringArrayExtra = a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            a6.v(fy0Var, stringArrayExtra, i);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(a.getAction())) {
            fy0Var.startActivityForResult(a, i, bundle2);
            return;
        }
        xl2 xl2Var = (xl2) a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try { if (false) OpexgramThrow.declare(IntentSender.SendIntentException.class);
            i2 = i;
            try { if (false) OpexgramThrow.declare(IntentSender.SendIntentException.class);
                fy0Var.startIntentSenderForResult(xl2Var.a, i2, xl2Var.b, xl2Var.c, xl2Var.d, 0, bundle2);
            } catch (IntentSender.SendIntentException e$1) {
                e = e$1;
                new Handler(Looper.getMainLooper()).post(new fn2((Object) this, i2, (Object) e, (byte) 3));
            }
        } catch (IntentSender.SendIntentException e2) {
            e = e2;
            i2 = i;
        }
    }
}
