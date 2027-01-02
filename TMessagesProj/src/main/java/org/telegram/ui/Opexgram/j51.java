package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

public final class j51 extends l51 {
    public final Context e;
    public a51 f;
    public Executor g;
    public CancellationSignal h;
    public final l41 i;

    public j51(Context context) {
        context.getClass();
        this.e = context;
        this.i = new l41(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016f A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0176 A[Catch: JSONException -> 0x0190, all -> 0x0199, TryCatch #2 {JSONException -> 0x0190, blocks: (B:62:0x00fe, B:64:0x0105, B:66:0x010c, B:67:0x0119, B:69:0x011d, B:70:0x0122, B:73:0x0128, B:74:0x012d, B:76:0x0131, B:79:0x013b, B:82:0x016f, B:83:0x0172, B:85:0x0176, B:88:0x0180, B:90:0x0142, B:99:0x0165, B:100:0x016c), top: B:61:0x00fe, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i62 d(av5 av5Var) {
        try {
        x61 x61Var;
        cq bqVar;
        xp xpVar;
        String jSONObject;
        m55 m55Var = av5Var.n;
        String str = av5Var.h;
        String str2 = av5Var.a;
        String str3 = av5Var.f;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            x61Var = new x61(str3, bundle, (byte) 2);
        } else {
            boolean z = false;
            JSONObject jSONObject2 = null;
            if (str != null) {
                str2.getClass();
                String str4 = av5Var.b;
                if (str4 == null) {
                    str4 = null;
                }
                String str5 = av5Var.c;
                if (str5 == null) {
                    str5 = null;
                }
                String str6 = av5Var.d;
                if (str6 == null) {
                    str6 = null;
                }
                String str7 = av5Var.l;
                if (str7 == null) {
                    str7 = null;
                }
                Uri uri = av5Var.e;
                if (uri == null) {
                    uri = null;
                }
                str2.getClass();
                str.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID", str2);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN", str);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME", str4);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME", str6);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME", str5);
                bundle2.putString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER", str7);
                bundle2.putParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", uri);
                p82 p82Var = new p82("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", bundle2, (byte) 0);
                if (str2.length() <= 0) {
                    bq2.j("id should not be empty");
                    throw null;
                }
                if (str.length() <= 0) {
                    bq2.j("idToken should not be empty");
                    throw null;
                }
                x61Var = p82Var;
            } else if (m55Var != null) {
                bq bqVar2 = m55Var.f;
                zp zpVar = m55Var.e;
                aq aqVar = m55Var.d;
                LinkedHashMap linkedHashMap = n55.a;
                JSONObject jSONObject3 = new JSONObject();
                if (aqVar != null) {
                    bqVar = aqVar;
                } else if (zpVar != null) {
                    bqVar = zpVar;
                } else {
                    if (bqVar2 == null) {
                        le6.f("No response set.");
                        return null;
                    }
                    bqVar = bqVar2;
                }
                if (bqVar instanceof bq) {
                    bq bqVar3 = (bq) bqVar;
                    wp1 wp1Var = bqVar3.a;
                    wp1Var.getClass();
                    String str8 = bqVar3.b;
                    o0 o0Var = (o0) n55.a.get(wp1Var);
                    if (o0Var == null) {
                        throw new l62(new o0((byte) 26), yz4.j("unknown fido gms exception - ", str8));
                    }
                    if (wp1Var != wp1.NOT_ALLOWED_ERR || str8 == null || q96.b(0, "Unable to get sync account", str8, false) < 0) {
                        throw new l62(o0Var, str8);
                    }
                    throw new c62("Passkey retrieval was cancelled by the user.");
                }
                if (bqVar instanceof zp) {
                    try {
                        jk8 jk8Var = m55Var.c;
                        try {
                            JSONObject jSONObject4 = new JSONObject();
                            if (jk8Var != null && jk8Var.p().length > 0) {
                                jSONObject4.put("rawId", xv7.b(jk8Var.p()));
                            }
                            String str9 = m55Var.l;
                            if (str9 != null) {
                                jSONObject4.put("authenticatorAttachment", str9);
                            }
                            String str10 = m55Var.b;
                            if (str10 != null && bqVar2 == null) {
                                jSONObject4.put(TeXSymbolParser.TYPE_ATTR, str10);
                            }
                            String str11 = m55Var.a;
                            if (str11 != null) {
                                jSONObject4.put("id", str11);
                            }
                            String str12 = "response";
                            if (zpVar != null) {
                                jSONObject2 = zpVar.b();
                            } else if (aqVar != null) {
                                jSONObject2 = aqVar.b();
                            } else {
                                if (bqVar2 != null) {
                                    try {
                                        jSONObject2 = new JSONObject();
                                        jSONObject2.put("code", (int) bqVar2.a.a);
                                        String str13 = bqVar2.b;
                                        if (str13 != null) {
                                            jSONObject2.put("message", str13);
                                        }
                                        str12 = "error";
                                    } catch (JSONException e) {
                                        throw new RuntimeException("Error encoding AuthenticatorErrorResponse to JSON object", e);
                                    }
                                }
                                if (jSONObject2 != null) {
                                    jSONObject4.put(str12, jSONObject2);
                                }
                                xpVar = m55Var.h;
                                if (xpVar == null) {
                                    jSONObject4.put("clientExtensionResults", xpVar.b());
                                } else if (z) {
                                    jSONObject4.put("clientExtensionResults", new JSONObject());
                                }
                                jSONObject = jSONObject4.toString();
                                jSONObject.getClass();
                            }
                            z = true;
                            if (jSONObject2 != null) {
                            }
                            xpVar = m55Var.h;
                            if (xpVar == null) {
                            }
                            jSONObject = jSONObject4.toString();
                            jSONObject.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new e62("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 2);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(bqVar.getClass().getName()));
                    jSONObject = jSONObject3.toString();
                    jSONObject.getClass();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", jSONObject);
                x61Var = new x61(jSONObject, bundle3, (byte) 3);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
                x61Var = null;
            }
        }
        if (x61Var != null) {
            return new i62(x61Var);
        }
        throw new e62("When attempting to convert get response, null credential found", (byte) 2);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    public final a51 e() {
        a51 a51Var = this.f;
        if (a51Var != null) {
            return a51Var;
        }
        em2.c("callback");
        throw null;
    }

    public final Executor f() {
        Executor executor = this.g;
        if (executor != null) {
            return executor;
        }
        em2.c("executor");
        throw null;
    }

    public final void g(h62 h62Var, CancellationSignal cancellationSignal, Executor executor, a51 a51Var) {
        try {
        h62Var.getClass();
        a51Var.getClass();
        executor.getClass();
        this.h = cancellationSignal;
        this.f = a51Var;
        this.g = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (y51.a(cancellationSignal)) {
            return;
        }
        Context context = this.e;
        context.getClass();
        byte b = 0;
        ov ovVar = new ov(false);
        lv lvVar = new lv(false, null, null, true, null, null, false);
        nv nvVar = new nv(false, null, null);
        mv mvVar = new mv(null, false);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        long j = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        Iterator it = h62Var.a.iterator();
        nv nvVar2 = nvVar;
        mv mvVar2 = mvVar;
        boolean z = false;
        while (true) {
            byte b2 = 1;
            if (!it.hasNext()) {
                boolean z2 = j > 241217000 ? h62Var.b : false;
                hd7 a = pq8.a(context);
                new lv(false, null, null, true, null, null, false);
                pv pvVar = new pv(ovVar, lvVar, a.l, false, 0, nvVar2, mvVar2, z2);
                rd6 b3 = sd6.b();
                b3.c = new nt1[]{new nt1("auth_api_credentials_begin_sign_in", 8L)};
                b3.a = new j95(a, pvVar, (byte) 11);
                b3.b = false;
                b3.d = (char) 1553;
                a.e(0, b3.a()).addOnSuccessListener(new rs0(new g51(cancellationSignal, this, b), (byte) 6)).addOnFailureListener(new x01(this, cancellationSignal, b2));
                return;
            }
            d51 d51Var = (d51) it.next();
            if ((d51Var instanceof m62) && !z) {
                if (j >= 231815000) {
                    LinkedHashMap linkedHashMap = n55.a;
                    mvVar2 = new mv(((m62) d51Var).e, true);
                } else {
                    LinkedHashMap linkedHashMap2 = n55.a;
                    JSONObject jSONObject = new JSONObject(((m62) d51Var).e);
                    String optString = jSONObject.optString("rpId", "");
                    optString.getClass();
                    if (optString.length() == 0) {
                        throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
                    }
                    nvVar2 = new nv(true, mz8.a(jSONObject), optString);
                }
                z = true;
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
