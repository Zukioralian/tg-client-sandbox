package org.telegram.ui.Opexgram;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.os.Build;
import android.text.TextUtils;
import java.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class r32 implements fr1 {
    public static final h12 d = new h12((byte) 4);
    public final UUID a;
    public final MediaDrm b;
    public int c;

    public r32(UUID uuid) throws hs6, android.media.UnsupportedSchemeException {
        uuid.getClass();
        UUID uuid2 = u60.c;
        wy8.f("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.a = uuid;
        MediaDrm mediaDrm = new MediaDrm((Build.VERSION.SDK_INT >= 27 || !uuid.equals(u60.d)) ? uuid : uuid2);
        this.b = mediaDrm;
        this.c = 1;
        if (u60.e.equals(uuid)) {
            HashSet hashSet = ae3.a;
            if ("ASUS_Z00AD".equals(Build.MODEL)) {
                mediaDrm.setPropertyString("securityLevel", "L3");
            }
        }
    }

    @Override // fr1
    public final Map a(byte[] bArr) {
        return this.b.queryKeyStatus(bArr);
    }

    @Override // fr1
    public final er1 c() {
        MediaDrm.ProvisionRequest provisionRequest = this.b.getProvisionRequest();
        return new er1(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // fr1
    public final void d(final j53 j53Var) {
        this.b.setOnEventListener((mediaDrm, bArr, i, i2, bArr2) -> {
            bl blVar = ((vb1) j53Var.b).I;
            blVar.getClass();
            blVar.obtainMessage(i, bArr).sendToTarget();
        });
    }

    @Override // fr1
    public final p32 e(byte[] bArr) {
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i < 27 && Objects.equals(uuid, u60.d)) {
            uuid = u60.c;
        }
        return new p32(uuid, bArr);
    }

    @Override // fr1
    public final byte[] f() {
        try {
        return this.b.openSession();

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // fr1
    public final void h(byte[] bArr, byte[] bArr2) {
        this.b.restoreKeys(bArr, bArr2);
    }

    @Override // fr1
    public final void i(byte[] bArr) {
        this.b.closeSession(bArr);
    }

    @Override // fr1
    public final byte[] j(byte[] bArr, byte[] bArr2) {
        try {
        if (u60.d.equals(this.a) && Build.VERSION.SDK_INT < 27) {
            try {
                JSONObject jSONObject = new JSONObject(et6.r(bArr2));
                StringBuilder sb = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (i != 0) {
                        sb.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    sb.append("{\"k\":\"");
                    sb.append(jSONObject2.getString("k").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kid\":\"");
                    sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kty\":\"");
                    sb.append(jSONObject2.getString("kty"));
                    sb.append("\"}");
                }
                sb.append("]}");
                bArr2 = sb.toString().getBytes(StandardCharsets.UTF_8);
            } catch (JSONException e) {
                ak7.d("ClearKeyUtil", "Failed to adjust response data: ".concat(et6.r(bArr2)), e);
            }
        }
        return this.b.provideKeyResponse(bArr, bArr2);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // fr1
    public final void k(byte[] bArr) {
        try {
        this.b.provideProvisionResponse(bArr);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    /* JADX WARN: Code restructure failed: missing block: B:40:0x019e, code lost:

        if ("AFTT".equals(r5) == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01a4, code lost:

        if (r5 == null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0235, code lost:

        if (java.util.Objects.equals(r3, "aidl-1") == false) goto L103;
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0248  */
    @Override // fr1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dr1 l(byte[] bArr, List list, int i, HashMap hashMap) {
        try {
        byte[] bArr2;
        String str;
        String str2;
        al1 al1Var;
        byte[] bArr3;
        l55 b;
        UUID uuid = this.a;
        al1 al1Var2 = null;
        if (list != null) {
            if (u60.e.equals(uuid)) {
                if (Build.VERSION.SDK_INT >= 28 && list.size() > 1) {
                    al1 al1Var3 = (al1) list.get(0);
                    int i2 = 0;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        al1 al1Var4 = (al1) list.get(i3);
                        byte[] bArr4 = al1Var4.e;
                        bArr4.getClass();
                        if (Objects.equals(al1Var4.d, al1Var3.d) && Objects.equals(al1Var4.c, al1Var3.c) && lz8.b(bArr4) != null) {
                            i2 += bArr4.length;
                        }
                    }
                    byte[] bArr5 = new byte[i2];
                    int i4 = 0;
                    for (int i5 = 0; i5 < list.size(); i5++) {
                        byte[] bArr6 = ((al1) list.get(i5)).e;
                        bArr6.getClass();
                        int length = bArr6.length;
                        System.arraycopy(bArr6, 0, bArr5, i4, length);
                        i4 += length;
                    }
                    al1Var = new al1(al1Var3.b, al1Var3.c, al1Var3.d, bArr5);
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= list.size()) {
                        al1Var = (al1) list.get(0);
                        break;
                    }
                    al1 al1Var5 = (al1) list.get(i6);
                    byte[] bArr7 = al1Var5.e;
                    bArr7.getClass();
                    l55 b2 = lz8.b(bArr7);
                    if ((b2 == null ? (short) -1 : b2.a) == 1) {
                        al1Var = al1Var5;
                        break;
                    }
                    i6++;
                }
            } else {
                al1Var = (al1) list.get(0);
            }
            byte[] bArr8 = al1Var.e;
            bArr8.getClass();
            UUID uuid2 = u60.f;
            if (uuid2.equals(uuid)) {
                byte[] c = lz8.c(uuid, bArr8);
                if (c != null) {
                    bArr8 = c;
                }
                sr4 sr4Var = new sr4(bArr8);
                int o = sr4Var.o();
                short q = sr4Var.q();
                short q2 = sr4Var.q();
                if (q == 1 && q2 == 1) {
                    short q3 = sr4Var.q();
                    Charset charset = StandardCharsets.UTF_16LE;
                    String y = sr4Var.y(q3, charset);
                    if (!y.contains("<LA_URL>")) {
                        int indexOf = y.indexOf("</DATA>");
                        if (indexOf == -1) {
                            ak7.f("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
                        }
                        String str3 = y.substring(0, indexOf) + "<LA_URL>https://x</LA_URL>" + y.substring(indexOf);
                        int i7 = o + 52;
                        ByteBuffer allocate = ByteBuffer.allocate(i7);
                        allocate.order(ByteOrder.LITTLE_ENDIAN);
                        allocate.putInt(i7);
                        allocate.putShort(q);
                        allocate.putShort(q2);
                        allocate.putShort((short) (str3.length() << 1));
                        allocate.put(str3.getBytes(charset));
                        bArr8 = allocate.array();
                    }
                } else {
                    ak7.e("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
                }
                bArr8 = lz8.a(uuid2, null, bArr8);
            }
            int i8 = Build.VERSION.SDK_INT;
            if (i8 < 27 && Objects.equals(uuid, u60.d) && (b = lz8.b(bArr8)) != null) {
                bArr8 = lz8.a(u60.c, (UUID[]) b.d, b.b);
            }
            HashSet hashSet = ae3.a;
            if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
                String str4 = Build.MODEL;
                if (!"AFTB".equals(str4)) {
                    if (!"AFTS".equals(str4)) {
                        if (!"AFTM".equals(str4)) {
                        }
                    }
                }
                bArr3 = lz8.c(uuid, bArr8);
            }
            bArr3 = bArr8;
            String str5 = al1Var.d;
            str = (i8 < 26 && u60.d.equals(uuid) && ("video/mp4".equals(str5) || "audio/mp4".equals(str5))) ? "cenc" : str5;
            bArr2 = bArr3;
            al1Var2 = al1Var;
        } else {
            bArr2 = null;
            str = null;
        }
        MediaDrm mediaDrm = this.b;
        MediaDrm.KeyRequest keyRequest = mediaDrm.getKeyRequest(bArr, bArr2, str, i, hashMap);
        byte[] data = keyRequest.getData();
        if (u60.d.equals(uuid) && Build.VERSION.SDK_INT < 27) {
            data = et6.r(data).replace('+', '-').replace('/', '_').getBytes(StandardCharsets.UTF_8);
        }
        String defaultUrl = keyRequest.getDefaultUrl();
        if (!"<LA_URL>https://x</LA_URL>".equals(defaultUrl)) {
            if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(defaultUrl)) {
                String propertyString = mediaDrm.getPropertyString("version");
                if (!Objects.equals(propertyString, "1.2")) {
                }
            }
            if (TextUtils.isEmpty(defaultUrl) && al1Var2 != null) {
                str2 = al1Var2.c;
                if (!TextUtils.isEmpty(str2)) {
                    defaultUrl = str2;
                }
            }
            keyRequest.getRequestType();
            return new dr1(defaultUrl, data);
        }
        defaultUrl = "";
        if (TextUtils.isEmpty(defaultUrl)) {
            str2 = al1Var2.c;
            if (!TextUtils.isEmpty(str2)) {
            }
        }
        keyRequest.getRequestType();
        return new dr1(defaultUrl, data);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // fr1
    public final int m() {
        return 2;
    }

    @Override // fr1
    public final void n(byte[] bArr, ey4 ey4Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                om.g(this.b, bArr, ey4Var);
            } catch (UnsupportedOperationException unused) {
                ak7.f("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // fr1
    public final boolean o(String str, byte[] bArr) {
        try {
        Throwable th = null;
        MediaCrypto mediaCrypto = null;
        boolean equals;
        int i = Build.VERSION.SDK_INT;
        UUID uuid = this.a;
        if (i >= 31) {
            boolean equals2 = uuid.equals(u60.e);
            MediaDrm mediaDrm = this.b;
            if (equals2) {
                if (i < 37) {
                    String propertyString = mediaDrm.getPropertyString("version");
                    if (propertyString.startsWith("v5.") || propertyString.startsWith("14.") || propertyString.startsWith("15.") || propertyString.startsWith("16.0")) {
                        equals = false;
                    }
                }
                equals = true;
            } else {
                equals = uuid.equals(u60.d);
            }
            if (equals) {
                return om.e(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
            }
        }
        MediaCrypto mediaCrypto2 = null;
        try { if (false) OpexgramThrow.declare(MediaCryptoException.class);
            try {
                mediaCrypto = new MediaCrypto((i >= 27 || !Objects.equals(uuid, u60.d)) ? uuid : u60.c, bArr);
            } catch (Throwable th$1) {
                th = th$1;
            }
        } catch (MediaCryptoException unused) {
        }
        try { if (false) OpexgramThrow.declare(MediaCryptoException.class);
            boolean requiresSecureDecoderComponent = mediaCrypto.requiresSecureDecoderComponent(str);
            mediaCrypto.release();
            return requiresSecureDecoderComponent;
        } catch (MediaCryptoException unused2) {
            mediaCrypto2 = mediaCrypto;
            boolean z = !uuid.equals(u60.d);
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            return z;
        } catch (Throwable th2) {
            th = th2;
            mediaCrypto2 = mediaCrypto;
            if (mediaCrypto2 != null) {
                mediaCrypto2.release();
            }
            throw th;
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // fr1
    public final synchronized void release() {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            this.b.release();
        }
    }
}
