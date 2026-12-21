package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.fido.common.Transport;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

public final class o55 extends x2 {
    public static final Parcelable.Creator<o55> CREATOR = new ke7((byte) 23);
    public final r55 a;
    public final u55 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final dq h;
    public final Integer l;
    public final mh6 n;
    public final ml p;
    public final wp r;
    public final String s;
    public final ResultReceiver t;

    public o55(r55 r55Var, u55 u55Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, dq dqVar, Integer num, mh6 mh6Var, String str, wp wpVar, String str2, ResultReceiver resultReceiver) {
        this.t = resultReceiver;
        if (str2 != null) {
            try {
                o55 b = b(new JSONObject(str2));
                this.a = b.a;
                this.b = b.b;
                this.c = b.c;
                this.d = b.d;
                this.e = b.e;
                this.f = b.f;
                this.h = b.h;
                this.l = b.l;
                this.n = b.n;
                this.p = b.p;
                this.r = b.r;
                this.s = str2;
                return;
            } catch (JSONException e) {
                throw new IllegalArgumentException(e);
            }
        }
        vy8.h(r55Var);
        this.a = r55Var;
        vy8.h(u55Var);
        this.b = u55Var;
        vy8.h(bArr);
        this.c = bArr;
        vy8.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = dqVar;
        this.l = num;
        this.n = mh6Var;
        if (str != null) {
            try {
                this.p = ml.a(str);
            } catch (ll e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.p = null;
        }
        this.r = wpVar;
        this.s = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o55 b(JSONObject jSONObject) {
        ArrayList arrayList;
        dq dqVar;
        wp wpVar;
        ml mlVar;
        int i;
        lh7 lh7Var;
        lh7 b;
        xm9 xm9Var;
        ip9 ip9Var;
        JSONArray jSONArray;
        String str;
        ArrayList arrayList2;
        JSONArray jSONArray2;
        String str2;
        dn7 dn7Var;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        r55 r55Var = new r55(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        u55 u55Var = new u55(jSONObject3.getString("name"), xv7.a(jSONObject3.getString("id")), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"));
        byte[] a = xv7.a(jSONObject.getString("challenge"));
        vy8.h(a);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
            try {
                dn7Var = new ln7(new q55(jSONObject4.getString(TeXSymbolParser.TYPE_ATTR), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                dn7Var = mk7.a;
            }
            if (dn7Var.b()) {
                arrayList3.add(dn7Var.a());
            }
        }
        Double valueOf = jSONObject.has("timeout") ? Double.valueOf(jSONObject.getDouble("timeout") / 1000.0d) : null;
        int i3 = 11;
        if (jSONObject.has("excludeCredentials")) {
            JSONArray jSONArray4 = jSONObject.getJSONArray("excludeCredentials");
            ArrayList arrayList4 = new ArrayList();
            int i4 = 0;
            while (i4 < jSONArray4.length()) {
                JSONObject jSONObject5 = jSONArray4.getJSONObject(i4);
                Parcelable.Creator<p55> creator = p55.CREATOR;
                String string = jSONObject5.getString(TeXSymbolParser.TYPE_ATTR);
                byte[] decode = Base64.decode(jSONObject5.getString(str3), i3);
                if (!jSONObject5.has("transports") || (jSONArray2 = jSONObject5.getJSONArray("transports")) == null) {
                    jSONArray = jSONArray4;
                    str = str3;
                    arrayList2 = null;
                } else {
                    HashSet hashSet = new HashSet(jSONArray2.length());
                    jSONArray = jSONArray4;
                    int i5 = 0;
                    while (i5 < jSONArray2.length()) {
                        String string2 = jSONArray2.getString(i5);
                        if (string2 == null || string2.isEmpty()) {
                            str2 = str3;
                        } else {
                            str2 = str3;
                            try {
                                hashSet.add(Transport.a(string2));
                            } catch (jn6 unused2) {
                                Log.w("Transport", "Ignoring unrecognized transport ".concat(string2));
                            }
                        }
                        i5++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList2 = new ArrayList(hashSet);
                }
                arrayList4.add(new p55(string, decode, arrayList2));
                i4++;
                jSONArray4 = jSONArray;
                str3 = str;
                i3 = 11;
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        if (jSONObject.has("authenticatorSelection")) {
            JSONObject jSONObject6 = jSONObject.getJSONObject("authenticatorSelection");
            dqVar = new dq(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        } else {
            dqVar = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            xt1 xt1Var = jSONObject7.has("fidoAppIdExtension") ? new xt1(jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
            if (jSONObject7.has("appid")) {
                xt1Var = new xt1(jSONObject7.getString("appid"));
            }
            xt1 xt1Var2 = xt1Var;
            if (!jSONObject7.has("prf")) {
                i = 0;
                if (jSONObject7.has("prfAlreadyHashed")) {
                    b = lh7.b(jSONObject7.getJSONObject("prfAlreadyHashed"), true);
                } else {
                    lh7Var = null;
                    if (jSONObject7.has("cableAuthenticationExtension")) {
                        xm9Var = null;
                    } else {
                        JSONArray jSONArray5 = jSONObject7.getJSONArray("cableAuthenticationExtension");
                        ArrayList arrayList5 = new ArrayList();
                        while (i < jSONArray5.length()) {
                            JSONObject jSONObject8 = jSONArray5.getJSONObject(i);
                            arrayList5.add(new ij9(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                            i++;
                        }
                        xm9Var = new xm9(arrayList5);
                    }
                    xs6 xs6Var = !jSONObject7.has("userVerificationMethodExtension") ? new xs6(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")) : null;
                    wr9 wr9Var = !jSONObject7.has("google_multiAssertionExtension") ? new wr9(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")) : null;
                    ef7 ef7Var = !jSONObject7.has("google_sessionIdExtension") ? new ef7(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId")) : null;
                    pf7 pf7Var = !jSONObject7.has("google_silentVerificationExtension") ? new pf7(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")) : null;
                    if (jSONObject7.has("devicePublicKeyExtension")) {
                        ip9Var = null;
                    } else {
                        jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                        ip9Var = new ip9();
                    }
                    wpVar = new wp(xt1Var2, xm9Var, xs6Var, wr9Var, ef7Var, pf7Var, ip9Var, !jSONObject7.has("google_tunnelServerIdExtension") ? new gg7(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new b92(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, lh7Var, !jSONObject7.has("txAuthSimple") ? new wj7(jSONObject7.getString("txAuthSimple")) : null, null);
                }
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i = 0;
                b = lh7.b(jSONObject7.getJSONObject("prf"), false);
            }
            lh7Var = b;
            if (jSONObject7.has("cableAuthenticationExtension")) {
            }
            if (!jSONObject7.has("userVerificationMethodExtension")) {
            }
            if (!jSONObject7.has("google_multiAssertionExtension")) {
            }
            if (!jSONObject7.has("google_sessionIdExtension")) {
            }
            if (!jSONObject7.has("google_silentVerificationExtension")) {
            }
            if (jSONObject7.has("devicePublicKeyExtension")) {
            }
            wpVar = new wp(xt1Var2, xm9Var, xs6Var, wr9Var, ef7Var, pf7Var, ip9Var, !jSONObject7.has("google_tunnelServerIdExtension") ? new gg7(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new b92(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, lh7Var, !jSONObject7.has("txAuthSimple") ? new wj7(jSONObject7.getString("txAuthSimple")) : null, null);
        } else {
            wpVar = null;
        }
        if (jSONObject.has("attestation")) {
            try {
                mlVar = ml.a(jSONObject.getString("attestation"));
            } catch (ll e) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e);
                mlVar = ml.NONE;
            }
        } else {
            mlVar = null;
        }
        return new o55(r55Var, u55Var, a, arrayList3, valueOf, arrayList, dqVar, null, null, mlVar == null ? null : mlVar.a, wpVar, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o55)) {
            return false;
        }
        o55 o55Var = (o55) obj;
        ArrayList arrayList = o55Var.f;
        ArrayList arrayList2 = o55Var.d;
        if (!rx8.a(this.a, o55Var.a) || !rx8.a(this.b, o55Var.b) || !Arrays.equals(this.c, o55Var.c) || !rx8.a(this.e, o55Var.e)) {
            return false;
        }
        ArrayList arrayList3 = this.d;
        if (!arrayList3.containsAll(arrayList2) || !arrayList2.containsAll(arrayList3)) {
            return false;
        }
        ArrayList arrayList4 = this.f;
        if (arrayList4 == null) {
            if (arrayList != null) {
                return false;
            }
        } else if (arrayList == null || !arrayList4.containsAll(arrayList) || !arrayList.containsAll(arrayList4)) {
            return false;
        }
        return rx8.a(this.h, o55Var.h) && rx8.a(this.l, o55Var.l) && rx8.a(this.n, o55Var.n) && rx8.a(this.p, o55Var.p) && rx8.a(this.r, o55Var.r) && rx8.a(this.s, o55Var.s);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.l, this.n, this.p, this.r, this.s});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = xv7.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.n);
        String valueOf7 = String.valueOf(this.p);
        String valueOf8 = String.valueOf(this.r);
        StringBuilder s = rq5.s("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        of4.v(s, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        s.append(this.e);
        s.append(", \n excludeList=");
        s.append(valueOf4);
        s.append(", \n authenticatorSelection=");
        s.append(valueOf5);
        s.append(", \n requestId=");
        s.append(this.l);
        s.append(", \n tokenBinding=");
        s.append(valueOf6);
        s.append(", \n attestationConveyancePreference=");
        s.append(valueOf7);
        s.append(", \n authenticationExtensions=");
        s.append(valueOf8);
        s.append("}");
        return s.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.k(parcel, 2, this.a, i);
        d09.k(parcel, 3, this.b, i);
        d09.c(parcel, 4, this.c);
        d09.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            d09.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        d09.p(parcel, 7, this.f);
        d09.k(parcel, 8, this.h, i);
        d09.i(parcel, 9, this.l);
        d09.k(parcel, 10, this.n, i);
        ml mlVar = this.p;
        d09.l(parcel, 11, mlVar == null ? null : mlVar.a);
        d09.k(parcel, 12, this.r, i);
        d09.l(parcel, 13, this.s);
        d09.k(parcel, 14, this.t, i);
        d09.s(parcel, r);
    }

    public o55(String str) {
        try {
            o55 b = b(new JSONObject(str));
            this.a = b.a;
            this.b = b.b;
            this.c = b.c;
            this.d = b.d;
            this.e = b.e;
            this.f = b.f;
            this.h = b.h;
            this.l = b.l;
            this.n = b.n;
            this.p = b.p;
            this.r = b.r;
            this.s = str;
        } catch (JSONException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
