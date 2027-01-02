package org.telegram.ui.Opexgram;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class aq extends cq {
    public static final Parcelable.Creator<aq> CREATOR = new vn8((byte) 20);
    public final jk8 a;
    public final jk8 b;
    public final jk8 c;
    public final String[] d;

    public aq(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        vy8.h(bArr);
        jk8 o = jk8.o(bArr.length, bArr);
        vy8.h(bArr2);
        jk8 o2 = jk8.o(bArr2.length, bArr2);
        vy8.h(bArr3);
        jk8 o3 = jk8.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        vy8.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #11 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        Exception e = null;
        long j = 0;
        long j2 = 0;
        mp8 mp8Var = null;
        byte[] bArr;
        String[] strArr = this.d;
        jk8 jk8Var = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", xv7.b(this.b.p()));
            jSONObject.put("attestationObject", xv7.b(jk8Var.p()));
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < strArr.length; i++) {
                if (strArr[i].equals("cable")) {
                    jSONArray.put(i, "hybrid");
                } else {
                    jSONArray.put(i, strArr[i]);
                }
            }
            try {
                jSONObject.put("transports", jSONArray);
                try { if (false) OpexgramThrow.declare(jo8.class); if (false) OpexgramThrow.declare(cp8.class);
                    try { if (false) OpexgramThrow.declare(cp8.class);
                        mp8 mp8Var2 = (mp8) ((xo8) mp8.d(jk8Var.p()).b(xo8.class)).b.get(new bp8("authData"));
                        if (mp8Var2 == null) {
                            try { if (false) OpexgramThrow.declare(cp8.class);
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (cp8 e1) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        jk8 jk8Var2 = ((xn8) mp8Var2.b(xn8.class)).a;
                        byte[] bArr2 = jk8Var2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, jk8Var2.k()).asReadOnlyBuffer();
                        try {
                            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + 32);
                            if ((asReadOnlyBuffer.get() & 64) == 0) {
                                try {
                                    throw new IllegalArgumentException("authData does not include credential data");
                                } catch (IllegalArgumentException e2) {
                                    e = e2;
                                    throw new IllegalArgumentException("ill-formed authenticator data", e);
                                }
                            }
                            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + 4);
                            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + 16);
                            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + asReadOnlyBuffer.getShort());
                            try { if (false) OpexgramThrow.declare(jo8.class);
                                try { if (false) OpexgramThrow.declare(cp8.class);
                                    int position = asReadOnlyBuffer.position();
                                    int n = jk8.n(position, bArr2.length, jk8Var2.k());
                                    cq8 cq8Var = new cq8((n == 0 ? jk8.c : new sj8(bArr2, position, n)).m());
                                    try {
                                        mp8 a = s89.a(cq8Var);
                                        try { if (false) OpexgramThrow.declare(IOException.class);
                                            cq8Var.close();
                                        } catch (IOException unused) {
                                        }
                                        bt7 bt7Var = ((xo8) a.b(xo8.class)).b;
                                        mp8 mp8Var3 = (mp8) bt7Var.get(new oo8(3L));
                                        mp8 mp8Var4 = (mp8) bt7Var.get(new oo8(1L));
                                        if (mp8Var3 == null || mp8Var4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try { if (false) OpexgramThrow.declare(cp8.class);
                                            j = ((oo8) mp8Var3.b(oo8.class)).a;
                                            j2 = ((oo8) mp8Var4.b(oo8.class)).a;
                                        } catch (cp8 e3) {
                                            e = e3;
                                        }
                                        try { if (false) OpexgramThrow.declare(cp8.class);
                                            if (j2 != 1) {
                                                if (j2 != 2) {
                                                    bArr = null;
                                                    jSONObject.put("authenticatorData", xv7.b(jk8Var2.p()));
                                                    jSONObject.put("publicKeyAlgorithm", j);
                                                    if (bArr != null) {
                                                        jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                    }
                                                    return jSONObject;
                                                }
                                                j2 = 2;
                                            }
                                            if (mp8Var == null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j3 = ((oo8) mp8Var.b(oo8.class)).a;
                                            if (j2 == 2 && j3 == 1) {
                                                mp8 mp8Var5 = (mp8) bt7Var.get(new oo8(-2L));
                                                mp8 mp8Var6 = (mp8) bt7Var.get(new oo8(-3L));
                                                if (mp8Var5 == null || mp8Var6 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                jk8 jk8Var3 = ((xn8) mp8Var5.b(xn8.class)).a;
                                                jk8 jk8Var4 = ((xn8) mp8Var6.b(xn8.class)).a;
                                                if (jk8Var3.b.length != 32 || jk8Var4.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = j89.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), jk8Var3.p(), jk8Var4.p());
                                            } else if (j2 == 1 && j3 == 6) {
                                                mp8 mp8Var7 = (mp8) bt7Var.get(new oo8(-2L));
                                                if (mp8Var7 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                jk8 jk8Var5 = ((xn8) mp8Var7.b(xn8.class)).a;
                                                if (jk8Var5.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = j89.a(Base64.decode("MCowBQYDK2VwAyEA", 0), jk8Var5.p());
                                            } else {
                                                bArr = null;
                                            }
                                            jSONObject.put("authenticatorData", xv7.b(jk8Var2.p()));
                                            jSONObject.put("publicKeyAlgorithm", j);
                                            if (bArr != null) {
                                            }
                                            return jSONObject;
                                        } catch (cp8 e4) {
                                            e = e4;
                                            throw new IllegalArgumentException("COSE key ill-formed", e);
                                        }
                                    } catch (Throwable th) {
                                        try { if (false) OpexgramThrow.declare(IOException.class);
                                            try { if (false) OpexgramThrow.declare(cp8.class);
                                                cq8Var.close();
                                            } catch (cp8 e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (IOException unused2) {
                                        }
                                        try { if (false) OpexgramThrow.declare(jo8.class);
                                            throw th;
                                        } catch (jo8 e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (cp8 e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (jo8 e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (cp8 e10) {
                        e = e10;
                    }
                } catch (cp8 e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (jo8 e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                le6.g("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }

        return null;
        }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aq)) {
            return false;
        }
        aq aqVar = (aq) obj;
        return rx8.a(this.a, aqVar.a) && rx8.a(this.b, aqVar.b) && rx8.a(this.c, aqVar.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        pw3 pw3Var = new pw3(getClass().getSimpleName(), (byte) 19);
        og8 og8Var = fh8.d;
        byte[] p = this.a.p();
        pw3Var.x(og8Var.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        pw3Var.x(og8Var.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        pw3Var.x(og8Var.c(p3.length, p3), "attestationObject");
        pw3Var.x(Arrays.toString(this.d), "transports");
        return pw3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = d09.r(parcel, 20293);
        d09.c(parcel, 2, this.a.p());
        d09.c(parcel, 3, this.b.p());
        d09.c(parcel, 4, this.c.p());
        d09.m(parcel, 5, this.d);
        d09.s(parcel, r);
    }
}
