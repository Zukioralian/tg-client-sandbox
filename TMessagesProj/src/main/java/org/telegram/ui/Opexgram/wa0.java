package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

public final class wa0 implements ln6 {
    public final w72 a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final pu0 e;
    public final pu0 f;

    public wa0(Context context, pu0 pu0Var, pu0 pu0Var2) {
        pp2 pp2Var = new pp2();
        fq fqVar = fq.a;
        pp2Var.a(jv.class, fqVar);
        pp2Var.a(dr.class, fqVar);
        iq iqVar = iq.a;
        pp2Var.a(t03.class, iqVar);
        pp2Var.a(or.class, iqVar);
        gq gqVar = gq.a;
        pp2Var.a(iu0.class, gqVar);
        pp2Var.a(er.class, gqVar);
        eq eqVar = eq.a;
        pp2Var.a(cd.class, eqVar);
        pp2Var.a(br.class, eqVar);
        hq hqVar = hq.a;
        pp2Var.a(q03.class, hqVar);
        pp2Var.a(nr.class, hqVar);
        jq jqVar = jq.a;
        pp2Var.a(uz3.class, jqVar);
        pp2Var.a(qr.class, jqVar);
        pp2Var.d = true;
        this.a = new w72((Object) pp2Var, (byte) 18);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(w60.c);
        this.e = pu0Var2;
        this.f = pu0Var;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(yz4.j("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a8, code lost:

        if (((sz3) sz3.a.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hr a(hr hrVar) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.b.getActiveNetworkInfo();
        ag c = hrVar.c();
        int i = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) c.f;
        if (hashMap2 == null) {
            le6.f("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap2.put("sdk-version", String.valueOf(i));
        c.a("model", Build.MODEL);
        c.a("hardware", Build.HARDWARE);
        c.a("device", Build.DEVICE);
        c.a("product", Build.PRODUCT);
        c.a("os-uild", Build.ID);
        c.a("manufacturer", Build.MANUFACTURER);
        c.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap hashMap3 = (HashMap) c.f;
        if (hashMap3 == null) {
            le6.f("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i2 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = tz3.a;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) c.f;
        if (hashMap4 == null) {
            le6.f("Property \"autoMetadata\" has not been set");
            return null;
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = sz3.a;
                subtype = 100;
            }
            hashMap = (HashMap) c.f;
            if (hashMap != null) {
                le6.f("Property \"autoMetadata\" has not been set");
                return null;
            }
            hashMap.put("mobile-subtype", String.valueOf(subtype));
            c.a("country", Locale.getDefault().getCountry());
            c.a("locale", Locale.getDefault().getLanguage());
            Context context = this.c;
            c.a("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
            try {
                i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                yt8.b("CctTransportBackend", "Unable to find version code for package", e);
            }
            c.a("application_build", Integer.toString(i2));
            return c.d();
        }
        SparseArray sparseArray3 = sz3.a;
        subtype = 0;
        hashMap = (HashMap) c.f;
        if (hashMap != null) {
        }
    }
}
