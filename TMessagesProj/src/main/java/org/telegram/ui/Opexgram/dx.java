package org.telegram.ui.Opexgram;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt.AuthenticationCallback;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

public class dx extends m12 {
    public final Handler a = new Handler(Looper.getMainLooper());
    public px b;

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(int i) {
        if (i == 3 || !this.b.o) {
            if (k()) {
                this.b.j = (byte) (i);
                if (i == 1) {
                    n(10, tm8.a(getContext(), 10));
                }
            }
            px pxVar = this.b;
            ni3 ni3Var = pxVar.g;
            if (ni3Var == null) {
                ni3Var = new ni3((byte) 13, false);
                pxVar.g = ni3Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) ni3Var.b;
            if (cancellationSignal != null) {
                try {
                    f90.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                ni3Var.b = null;
            }
            e90 e90Var = (e90) ni3Var.c;
            if (e90Var != null) {
                try {
                    e90Var.a();
                } catch (NullPointerException e2) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", e2);
                }
                ni3Var.c = null;
            }
        }
    }

    public final void h() {
        this.b.k = false;
        i();
        if (!this.b.m && isAdded()) {
            l22 parentFragmentManager = getParentFragmentManager();
            parentFragmentManager.getClass();
            xs xsVar = new xs(parentFragmentManager);
            xsVar.g(this);
            xsVar.d(true);
        }
        Context context = getContext();
        if (context != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT != 29 || str == null) {
                return;
            }
            for (String str2 : context.getResources().getStringArray(2130903046)) {
                if (str.equals(str2)) {
                    px pxVar = this.b;
                    pxVar.n = true;
                    this.a.postDelayed(new cx(pxVar, (byte) 1), 600L);
                    return;
                }
            }
        }
    }

    public final void i() {
        this.b.k = false;
        if (isAdded()) {
            l22 parentFragmentManager = getParentFragmentManager();
            dx1 dx1Var = (dx1) parentFragmentManager.A("androidx.biometric.FingerprintDialogFragment");
            if (dx1Var != null) {
                if (dx1Var.isAdded()) {
                    dx1Var.dismissAllowingStateLoss();
                    return;
                }
                xs xsVar = new xs(parentFragmentManager);
                xsVar.g(dx1Var);
                xsVar.d(true);
            }
        }
    }

    public final boolean j() {
        return Build.VERSION.SDK_INT <= 28 && rv7.b(this.b.c());
    }

    public final boolean k() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            r12 activity = getActivity();
            if (activity != null && this.b.e != null) {
                String str = Build.MANUFACTURER;
                String str2 = Build.MODEL;
                if (i == 28) {
                    if (str != null) {
                        for (String str3 : activity.getResources().getStringArray(2130903045)) {
                            if (str.equalsIgnoreCase(str3)) {
                                break;
                            }
                        }
                    }
                    String str4 = Build.MODEL;
                    if (str4 != null) {
                        for (String str5 : activity.getResources().getStringArray(2130903044)) {
                            if (!str4.startsWith(str5)) {
                            }
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT != 28) {
                return false;
            }
            Context context = getContext();
            return context == null || context.getPackageManager() == null || !iq4.a(context.getPackageManager());
        }
        return true;
    }

    public final void l() {
        r12 activity = getActivity();
        if (activity == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a = lq2.a(activity);
        if (a == null) {
            m(12, getString(2131689614));
            return;
        }
        px pxVar = this.b;
        kx kxVar = pxVar.d;
        CharSequence charSequence = kxVar != null ? (CharSequence) kxVar.d : null;
        pxVar.getClass();
        kx kxVar2 = this.b.d;
        Intent a2 = xw.a(a, charSequence, kxVar2 != null ? (String) kxVar2.a : null);
        if (a2 == null) {
            m(14, getString(2131689613));
            return;
        }
        this.b.m = true;
        if (k()) {
            i();
        }
        a2.setFlags(134742016);
        startActivityForResult(a2, 1);
    }

    public final void m(int i, CharSequence charSequence) {
        n(i, charSequence);
        h();
    }

    public final void n(int i, CharSequence charSequence) {
        px pxVar = this.b;
        if (pxVar.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!pxVar.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        pxVar.l = false;
        Executor executor = pxVar.b;
        if (executor == null) {
            executor = new bx((byte) 1);
        }
        executor.execute(new tw(this, i, charSequence, (byte) 0));
    }

    public final void o(ix ixVar) {
        px pxVar = this.b;
        if (pxVar.l) {
            boolean z = false;
            pxVar.l = false;
            Executor executor = pxVar.b;
            if (executor == null) {
                executor = new bx((byte) 1);
            }
            executor.execute(new gv7((Object) this, (Object) ixVar, z, (byte) 5));
        } else {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        h();
    }

    @Override // m12
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            this.b.m = false;
            if (i2 == -1) {
                o(new ix(null, 1));
            } else {
                m(10, getString(2131689615));
            }
        }
    }

    @Override // m12
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getActivity() == null) {
            return;
        }
        px pxVar = (px) new k95(getActivity()).x(px.class);
        this.b = pxVar;
        ay3 ay3Var = pxVar.p;
        if (ay3Var == null) {
            ay3Var = new ay3();
            pxVar.p = ay3Var;
        }
        byte b = 0;
        ay3Var.d(this, new vw(this, b));
        px pxVar2 = this.b;
        ay3 ay3Var2 = pxVar2.q;
        if (ay3Var2 == null) {
            ay3Var2 = new ay3();
            pxVar2.q = ay3Var2;
        }
        ay3Var2.d(this, new ww(this, b));
        px pxVar3 = this.b;
        ay3 ay3Var3 = pxVar3.r;
        if (ay3Var3 == null) {
            ay3Var3 = new ay3();
            pxVar3.r = ay3Var3;
        }
        ay3Var3.d(this, obj -> {
            CharSequence text = (CharSequence) obj;
            if (text != null) {
                if (k()) {
                    p(text);
                }
                px state = this.b;
                if (state.q == null) {
                    state.q = new ay3();
                }
                px.f(state.q, null);
            }
        });
        px pxVar4 = this.b;
        ay3 ay3Var4 = pxVar4.s;
        if (ay3Var4 == null) {
            ay3Var4 = new ay3();
            pxVar4.s = ay3Var4;
        }
        ay3Var4.d(this, new vg5((Object) this, (byte) 7));
        px pxVar5 = this.b;
        ay3 ay3Var5 = pxVar5.t;
        if (ay3Var5 == null) {
            ay3Var5 = new ay3();
            pxVar5.t = ay3Var5;
        }
        byte b2 = 1;
        ay3Var5.d(this, new vw(this, b2));
        px pxVar6 = this.b;
        ay3 ay3Var6 = pxVar6.v;
        if (ay3Var6 == null) {
            ay3Var6 = new ay3();
            pxVar6.v = ay3Var6;
        }
        ay3Var6.d(this, new ww(this, b2));
    }

    @Override // m12
    public final void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && rv7.b(this.b.c())) {
            px pxVar = this.b;
            pxVar.o = true;
            this.a.postDelayed(new cx(pxVar, (byte) 2), 250L);
        }
    }

    @Override // m12
    public final void onStop() {
        super.onStop();
        if (Build.VERSION.SDK_INT >= 29 || this.b.m) {
            return;
        }
        r12 activity = getActivity();
        if (activity == null || !activity.isChangingConfigurations()) {
            g(0);
        }
    }

    public final void p(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(2131689576);
        }
        this.b.d(2);
        px pxVar = this.b;
        ay3 ay3Var = pxVar.y;
        if (ay3Var == null) {
            ay3Var = new ay3();
            pxVar.y = ay3Var;
        }
        px.f(ay3Var, charSequence);
    }

    public final void q() {
        int i;
        CancellationSignal cancellationSignal;
        if (this.b.k) {
            return;
        }
        if (getContext() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        px pxVar = this.b;
        pxVar.k = true;
        pxVar.l = true;
        byte b = 13;
        boolean z = false;
        String str = null;
        di diVar = null;
        if (!k()) {
            BiometricPrompt.Builder d = yw.d(requireContext().getApplicationContext());
            px pxVar2 = this.b;
            kx kxVar = pxVar2.d;
            CharSequence charSequence = kxVar != null ? (CharSequence) kxVar.d : null;
            pxVar2.getClass();
            kx kxVar2 = this.b.d;
            String str2 = kxVar2 != null ? (String) kxVar2.a : null;
            if (charSequence != null) {
                yw.g(d, charSequence);
            }
            if (str2 != null) {
                yw.e(d, str2);
            }
            px pxVar3 = this.b;
            String str3 = pxVar3.i;
            if (str3 != null) {
                str = str3;
            } else {
                kx kxVar3 = pxVar3.d;
                if (kxVar3 != null && (str = (String) kxVar3.b) == null) {
                    str = "";
                }
            }
            if (!TextUtils.isEmpty(str)) {
                Executor executor = this.b.b;
                if (executor == null) {
                    executor = new bx((byte) 1);
                }
                px pxVar4 = this.b;
                ox oxVar = pxVar4.h;
                if (oxVar == null) {
                    oxVar = new ox(pxVar4);
                    pxVar4.h = oxVar;
                }
                yw.f(d, str, executor, oxVar);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 29) {
                kx kxVar4 = this.b.d;
                zw.a(d, true);
            }
            int c = this.b.c();
            if (i2 >= 30) {
                ax.a(d, c);
            } else if (i2 >= 29) {
                zw.b(d, rv7.b(c));
            }
            BiometricPrompt c2 = yw.c(d);
            Context context = getContext();
            BiometricPrompt.CryptoObject b2 = a28.b(this.b.e);
            px pxVar5 = this.b;
            ni3 ni3Var = pxVar5.g;
            if (ni3Var == null) {
                ni3Var = new ni3(b, z);
                pxVar5.g = ni3Var;
            }
            CancellationSignal cancellationSignal2 = (CancellationSignal) ni3Var.b;
            if (cancellationSignal2 == null) {
                cancellationSignal2 = f90.b();
                ni3Var.b = cancellationSignal2;
            }
            bx bxVar = new bx((byte) 0);
            px pxVar6 = this.b;
            up upVar = pxVar6.f;
            if (upVar == null) {
                upVar = new up(new nx(pxVar6));
                pxVar6.f = upVar;
            }
            BiometricPrompt.AuthenticationCallback biometricPrompt$AuthenticationCallback = upVar.a;
            if (biometricPrompt$AuthenticationCallback == null) {
                biometricPrompt$AuthenticationCallback = rp.a(upVar.c);
                upVar.a = biometricPrompt$AuthenticationCallback;
            }
            try {
                if (b2 == null) {
                    yw.b(c2, cancellationSignal2, bxVar, biometricPrompt$AuthenticationCallback);
                } else {
                    yw.a(c2, b2, cancellationSignal2, bxVar, biometricPrompt$AuthenticationCallback);
                }
                return;
            } catch (NullPointerException e) {
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e);
                m(1, context != null ? context.getString(2131689576) : "");
                return;
            }
        }
        Context applicationContext = requireContext().getApplicationContext();
        FingerprintManager c3 = fx1.c(applicationContext);
        if (c3 == null || !fx1.e(c3)) {
            i = 12;
        } else {
            FingerprintManager c4 = fx1.c(applicationContext);
            i = (c4 == null || !fx1.d(c4)) ? 11 : 0;
        }
        if (i != 0) {
            m(i, tm8.a(applicationContext, i));
            return;
        }
        if (isAdded()) {
            this.b.u = true;
            String str4 = Build.MODEL;
            if (Build.VERSION.SDK_INT == 28 && str4 != null) {
                for (String str5 : applicationContext.getResources().getStringArray(2130903047)) {
                    if (str4.startsWith(str5)) {
                        break;
                    }
                }
            }
            this.a.postDelayed(new uw(this, (byte) 1), 500L);
            new dx1().show(getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
            px pxVar7 = this.b;
            pxVar7.j = (byte) 0;
            jx jxVar = pxVar7.e;
            if (jxVar != null) {
                Cipher cipher = jxVar.b;
                if (cipher != null) {
                    diVar = new di(cipher);
                } else {
                    Signature signature = jxVar.a;
                    if (signature != null) {
                        diVar = new di(signature);
                    } else {
                        Mac mac = jxVar.c;
                        if (mac != null) {
                            diVar = new di(mac);
                        } else if (Build.VERSION.SDK_INT >= 30 && jxVar.d != null) {
                            Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                        }
                    }
                }
            }
            px pxVar8 = this.b;
            ni3 ni3Var2 = pxVar8.g;
            if (ni3Var2 == null) {
                ni3Var2 = new ni3(b, z);
                pxVar8.g = ni3Var2;
            }
            e90 e90Var = (e90) ni3Var2.c;
            if (e90Var == null) {
                e90Var = new e90();
                ni3Var2.c = e90Var;
            }
            px pxVar9 = this.b;
            up upVar2 = pxVar9.f;
            if (upVar2 == null) {
                upVar2 = new up(new nx(pxVar9));
                pxVar9.f = upVar2;
            }
            zd7 zd7Var = upVar2.b;
            if (zd7Var == null) {
                zd7Var = new zd7(upVar2);
                upVar2.b = zd7Var;
            }
            try {
                synchronized (e90Var) {
                    if (e90Var.c == null) {
                        CancellationSignal cancellationSignal3 = new CancellationSignal();
                        e90Var.c = cancellationSignal3;
                        if (e90Var.a) {
                            cancellationSignal3.cancel();
                        }
                    }
                    cancellationSignal = e90Var.c;
                }
                FingerprintManager c5 = fx1.c(applicationContext);
                if (c5 != null) {
                    fx1.a(c5, fx1.g(diVar), cancellationSignal, new ex1(zd7Var));
                }
            } catch (NullPointerException e2) {
                Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", e2);
                m(1, tm8.a(applicationContext, 1));
            }
        }
    }
}
