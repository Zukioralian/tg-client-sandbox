package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Arrays;

public final class wt1 extends i82 implements w42, v85, ls5 {
    public static final ve l = new ve("Fido.FIDO2_API", new bm2((byte) 22), new ue());
    public static final ve m = new ve("IdentityCredentials.API", new bm2((byte) 0), new ue());
    public static final ve n = new ve("ClientNotification.API", new bm2((byte) 5), new ue());
    public static final ve o = new ve("ClientTelemetry.API", new bm2((byte) 6), new ue());
    public static final ve p = new ve("ModuleInstall.API", new bm2((byte) 4), new ue());
    public static final ve q = new ve("SmsRetriever.API", new bm2((byte) 11), new ue());
    public static final ve r = new ve("LocationServices.API", new bm2((byte) 14), new ue());
    public static final ve s = new ve("RecaptchaBase.API", new bm2((byte) 19), new ue());
    public static final ve t = new ve("CloudMessaging.API", new bm2((byte) 17), new ue());
    public static final ve u = new ve("CastApi.API", new bm2((byte) 20), new ue());

    public wt1(Context context, h82 h82Var) {
        super(context, q37.a, p37.a, h82Var);
    }

    public wt1(Context context, ve veVar, te teVar, h82 h82Var) {
        super(context, veVar, teVar, h82Var);
    }

    public wt1(Context context, ve veVar, te teVar, b99 b99Var) {
        super(context, veVar, teVar, b99Var);
    }

    public final Task f(wp4... wp4VarArr) {
        byte b = 1;
        vy8.a("Please provide at least one OptionalModuleApi.", wp4VarArr.length > 0);
        for (wp4 wp4Var : wp4VarArr) {
            vy8.i(wp4Var, "Requested API must not be null.");
        }
        af b2 = af.b(Arrays.asList(wp4VarArr), false);
        if (b2.a.isEmpty()) {
            return Tasks.forResult(new aw3(true, 0));
        }
        rd6 b3 = sd6.b();
        b3.c = new nt1[]{en7.a};
        b3.d = (char) 27301;
        b3.b = false;
        b3.a = new vc7(this, b2, b);
        return e(0, b3.a());
    }

    public final Task g(GetCredentialRequest getCredentialRequest) {
        rd6 b = sd6.b();
        b.c = new nt1[]{tn7.a};
        b.a = new a76((Object) getCredentialRequest, (byte) 13);
        b.d = (char) 32701;
        Task e = e(0, b.a());
        e.getClass();
        return e;
    }

    public final Task h(xd6 xd6Var) {
        rd6 b = sd6.b();
        b.c = new nt1[]{cn7.a};
        b.b = false;
        b.a = new vn5((Object) xd6Var, (byte) 8);
        return e(2, b.a());
    }

    public final Task i(LocationRequest locationRequest, vz2 vz2Var, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            vy8.i(looper, "invalid null looper");
        }
        kx2 i = vg5.i(looper, vz2Var, vz2.class.getSimpleName());
        zk zkVar = new zk(this, i);
        by5 by5Var = new by5(zkVar, locationRequest, (byte) 14);
        db5 db5Var = new db5();
        db5Var.e = true;
        db5Var.a = by5Var;
        db5Var.b = zkVar;
        db5Var.c = i;
        db5Var.f = (short) 2436;
        return b(db5Var.a());
    }

    public final Task j(String[] strArr) {
        rd6 b = sd6.b();
        b.a = new b07(strArr);
        b.c = new nt1[]{qn7.b};
        b.b = false;
        b.d = (char) 8425;
        return e(0, b.a());
    }
}
