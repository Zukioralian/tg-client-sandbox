package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import com.google.android.gms.fido.common.Transport;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

public final class q51 extends l51 {
    public final Context e;
    public a51 f;
    public Executor g;
    public CancellationSignal h;
    public final l41 i;

    public q51(Context context) {
        context.getClass();
        this.e = context;
        this.i = new l41(this, new Handler(Looper.getMainLooper()), (byte) 2);
    }

    public static p41 e(m55 m55Var) {
        JSONObject jSONObject;
        try {
            bq bqVar = m55Var.f;
            jk8 jk8Var = m55Var.c;
            try {
                JSONObject jSONObject2 = new JSONObject();
                if (jk8Var != null && jk8Var.p().length > 0) {
                    jSONObject2.put("rawId", xv7.b(jk8Var.p()));
                }
                String str = m55Var.l;
                if (str != null) {
                    jSONObject2.put("authenticatorAttachment", str);
                }
                String str2 = m55Var.b;
                if (str2 != null && bqVar == null) {
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, str2);
                }
                String str3 = m55Var.a;
                if (str3 != null) {
                    jSONObject2.put("id", str3);
                }
                String str4 = "response";
                zp zpVar = m55Var.e;
                boolean z = true;
                if (zpVar != null) {
                    jSONObject = zpVar.b();
                } else {
                    aq aqVar = m55Var.d;
                    if (aqVar != null) {
                        jSONObject = aqVar.b();
                    } else {
                        z = false;
                        if (bqVar != null) {
                            try {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("code", (int) bqVar.a.a);
                                String str5 = bqVar.b;
                                if (str5 != null) {
                                    jSONObject3.put("message", str5);
                                }
                                str4 = "error";
                                jSONObject = jSONObject3;
                            } catch (JSONException e) {
                                throw new RuntimeException("Error encoding AuthenticatorErrorResponse to JSON object", e);
                            }
                        } else {
                            jSONObject = null;
                        }
                    }
                }
                if (jSONObject != null) {
                    jSONObject2.put(str4, jSONObject);
                }
                xp xpVar = m55Var.h;
                if (xpVar != null) {
                    jSONObject2.put("clientExtensionResults", xpVar.b());
                } else if (z) {
                    jSONObject2.put("clientExtensionResults", new JSONObject());
                }
                String jSONObject4 = jSONObject2.toString();
                jSONObject4.getClass();
                Bundle bundle = new Bundle();
                bundle.putString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON", jSONObject4);
                return new p41(jSONObject4, bundle);
            } catch (JSONException e2) {
                throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
            }
        } catch (Throwable th) {
            throw new t31("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final o55 d(o41 o41Var) {
        wp wpVar;
        dq dqVar;
        wp wpVar2;
        JSONArray jSONArray;
        String str;
        ArrayList arrayList;
        long j;
        LinkedHashMap linkedHashMap = n55.a;
        String str2 = o41Var.d;
        Context context = this.e;
        context.getClass();
        if (j82.e.c(context, k82.a) == 0) {
            PackageManager packageManager = context.getPackageManager();
            packageManager.getClass();
            if (Build.VERSION.SDK_INT >= 28) {
                PackageInfo packageInfo = packageManager.getPackageInfo("com.google.android.gms", 0);
                packageInfo.getClass();
                j = bf.p(packageInfo);
            } else {
                j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
            }
            if (j > 241217000) {
                return new o55(str2);
            }
        }
        JSONObject jSONObject = new JSONObject(str2);
        byte[] a = mz8.a(jSONObject);
        JSONObject jSONObject2 = jSONObject.getJSONObject("user");
        String str3 = "id";
        String string = jSONObject2.getString("id");
        string.getClass();
        int i = 11;
        byte[] decode = Base64.decode(string, 11);
        decode.getClass();
        String string2 = jSONObject2.getString("name");
        String string3 = jSONObject2.getString("displayName");
        String optString = jSONObject2.optString("icon", "");
        string3.getClass();
        if (string3.length() == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing displayName or they are unexpectedly empty");
        }
        if (decode.length == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing user id or they are unexpectedly empty");
        }
        string2.getClass();
        if (string2.length() == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing user name or they are unexpectedly empty");
        }
        u55 u55Var = new u55(string2, decode, optString, string3);
        JSONObject jSONObject3 = jSONObject.getJSONObject("rp");
        String string4 = jSONObject3.getString("id");
        String optString2 = jSONObject3.optString("name", "");
        String optString3 = jSONObject3.optString("icon", "");
        optString3.getClass();
        if (optString3.length() == 0) {
            optString3 = null;
        }
        optString2.getClass();
        if (optString2.length() == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions rp name is missing or unexpectedly empty");
        }
        string4.getClass();
        if (string4.length() == 0) {
            throw new JSONException("PublicKeyCredentialCreationOptions rp ID is missing or unexpectedly empty");
        }
        r55 r55Var = new r55(string4, optString2, optString3);
        JSONArray jSONArray2 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList2 = new ArrayList();
        int length = jSONArray2.length();
        int i2 = 0;
        while (i2 < length) {
            JSONObject jSONObject4 = jSONArray2.getJSONObject(i2);
            LinkedHashMap linkedHashMap2 = n55.a;
            int i3 = i2;
            int i4 = (int) jSONObject4.getLong("alg");
            String optString4 = jSONObject4.optString(TeXSymbolParser.TYPE_ATTR, "");
            optString4.getClass();
            if (optString4.length() == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions PublicKeyCredentialParameter type missing or unexpectedly empty");
            }
            try {
                y60.a(i4);
                arrayList2.add(new q55(optString4, i4));
            } catch (Throwable unused) {
            }
            i2 = i3 + 1;
        }
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap3 = n55.a;
        if (jSONObject.has("excludeCredentials")) {
            JSONArray jSONArray3 = jSONObject.getJSONArray("excludeCredentials");
            int length2 = jSONArray3.length();
            int i5 = 0;
            while (i5 < length2) {
                JSONObject jSONObject5 = jSONArray3.getJSONObject(i5);
                LinkedHashMap linkedHashMap4 = n55.a;
                String string5 = jSONObject5.getString(str3);
                string5.getClass();
                byte[] decode2 = Base64.decode(string5, i);
                decode2.getClass();
                String string6 = jSONObject5.getString(TeXSymbolParser.TYPE_ATTR);
                string6.getClass();
                if (string6.length() == 0) {
                    throw new JSONException("PublicKeyCredentialDescriptor type value is not found or unexpectedly empty");
                }
                if (decode2.length == 0) {
                    throw new JSONException("PublicKeyCredentialDescriptor id value is not found or unexpectedly empty");
                }
                if (jSONObject5.has("transports")) {
                    jSONArray = jSONArray3;
                    arrayList = new ArrayList();
                    JSONArray jSONArray4 = jSONObject5.getJSONArray("transports");
                    int length3 = jSONArray4.length();
                    str = str3;
                    int i6 = 0;
                    while (i6 < length3) {
                        try {
                            int i7 = i6;
                            arrayList.add(a(jSONArray4.getString(i6)));
                            i6 = i7 + 1;
                        } catch (jn6 e) {
                            throw new n41(new o0((byte) 4), e.getMessage());
                        }
                    }
                } else {
                    jSONArray = jSONArray3;
                    str = str3;
                    arrayList = null;
                }
                arrayList3.add(new p55(string6, decode2, arrayList));
                i5++;
                jSONArray3 = jSONArray;
                str3 = str;
                i = 11;
            }
        }
        LinkedHashMap linkedHashMap5 = n55.a;
        String optString5 = jSONObject.optString("attestation", "none");
        optString5.getClass();
        ml a2 = ml.a(optString5.length() != 0 ? optString5 : "none");
        Double valueOf = jSONObject.has("timeout") ? Double.valueOf(jSONObject.getLong("timeout") / 1000.0d) : null;
        if (jSONObject.has("authenticatorSelection")) {
            JSONObject jSONObject6 = jSONObject.getJSONObject("authenticatorSelection");
            boolean optBoolean = jSONObject6.optBoolean("requireResidentKey", false);
            String optString6 = jSONObject6.optString("residentKey", "");
            optString6.getClass();
            wd5 a3 = optString6.length() > 0 ? wd5.a(optString6) : null;
            Boolean valueOf2 = Boolean.valueOf(optBoolean);
            String optString7 = jSONObject6.optString("authenticatorAttachment", "");
            optString7.getClass();
            kl a4 = optString7.length() > 0 ? kl.a(optString7) : null;
            wpVar = null;
            dqVar = new dq(a4 == null ? null : a4.a, valueOf2, null, a3 == null ? null : a3.a);
        } else {
            wpVar = null;
            dqVar = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            String optString8 = jSONObject7.optString("appid", "");
            optString8.getClass();
            wpVar2 = new wp(optString8.length() > 0 ? new xt1(optString8) : wpVar, null, jSONObject7.optBoolean("uvm", false) ? new xs6(true) : wpVar, null, null, null, null, null, jSONObject7.optBoolean("thirdPartyPayment", false) ? new b92(true) : wpVar, null, null, null);
        } else {
            wpVar2 = wpVar;
        }
        return new o55(r55Var, u55Var, a, arrayList2, valueOf, arrayList3, dqVar, null, null, a2.a, wpVar2, null, null);
    }

    private static Transport a(String str) throws jn6 {
        if ("hybrid".equals(str)) {
            return Transport.HYBRID;
        }
        if ("internal".equals(str)) {
            return Transport.INTERNAL;
        }
        if ("nfc".equals(str)) {
            return Transport.NFC;
        }
        if ("usb".equals(str)) {
            return Transport.USB;
        }
        if ("ble".equals(str)) {
            return Transport.BLUETOOTH_LOW_ENERGY;
        }
        if ("bt".equals(str)) {
            return Transport.BLUETOOTH_CLASSIC;
        }
        throw new jn6("Transport " + str + " not supported");
    }
}
