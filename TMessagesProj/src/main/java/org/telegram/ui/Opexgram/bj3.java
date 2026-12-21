package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final /* synthetic */ class bj3 implements oj3 {
    public final /* synthetic */ pj3 a;
    public final /* synthetic */ hd3 b;
    public final /* synthetic */ int c;

    public /* synthetic */ bj3(pj3 pj3Var, hd3 hd3Var, int i) {
        this.a = pj3Var;
        this.b = hd3Var;
        this.c = i;
    }

    @Override // oj3
    public final void a(rh3 rh3Var) {
        byte[] bArr;
        hd3 hd3Var = this.b;
        if (TextUtils.isEmpty(hd3Var.a)) {
            ak7.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = yt2.a;
        String str = hd3Var.a;
        nd3 nd3Var = new nd3();
        qd3 qd3Var = new qd3();
        List list = Collections.EMPTY_LIST;
        qj2 qj2Var = sj2.b;
        gb5 gb5Var = gb5.e;
        sd3 sd3Var = new sd3();
        vd3 vd3Var = vd3.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        di diVar = new di((byte) 27, false);
        diVar.b = hd3Var.n;
        vd3 vd3Var2 = new vd3(diVar);
        CharSequence charSequence = hd3Var.b;
        fe3 fe3Var = new fe3();
        fe3Var.f = hd3Var.c;
        fe3Var.g = hd3Var.d;
        fe3Var.n = hd3Var.h;
        fe3Var.i = yt2.c(null);
        Bitmap bitmap = hd3Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (hd3Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                        hd3Var.f = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                    } finally {
                    }
                } catch (IOException e) {
                    ak7.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = hd3Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            fe3Var.b(bArr, 3);
        }
        Bundle bundle = hd3Var.l;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : null;
        boolean z = true;
        if (bundle2 != null && bundle2.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            long j = bundle2.getLong("android.media.extra.BT_FOLDER_TYPE");
            if (j != 0) {
                if (j == 1) {
                    i2 = 1;
                } else if (j == 2) {
                    i2 = 2;
                } else if (j != 3) {
                    if (j == 4) {
                        i2 = 4;
                    } else if (j == 5) {
                        i2 = 5;
                    } else if (j == 6) {
                        i2 = 6;
                    }
                }
                fe3Var.q = Integer.valueOf(i2);
                bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            fe3Var.q = Integer.valueOf(i2);
            bundle2.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        fe3Var.r = Boolean.FALSE;
        if (bundle2 != null && bundle2.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            fe3Var.I = Integer.valueOf((int) bundle2.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle2.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle2 != null && bundle2.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle2.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            fe3Var.K = sj2.q(sj2.q(stringArrayList));
        }
        if (bundle2 == null || !bundle2.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            fe3Var.a = charSequence;
        } else {
            fe3Var.a = bundle2.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            fe3Var.e = charSequence;
            bundle2.remove("androidx.media3.mediadescriptioncompat.title");
        }
        if (bundle2 != null && !bundle2.isEmpty()) {
            fe3Var.J = bundle2;
        }
        fe3Var.s = Boolean.TRUE;
        he3 he3Var = new he3(fe3Var);
        if (qd3Var.b != null && qd3Var.a == null) {
            z = false;
        }
        wy8.p(z);
        zd3 zd3Var = new zd3(str2, new pd3(nd3Var), null, new td3(sd3Var), he3Var, vd3Var2);
        pj3 pj3Var = this.a;
        hx2 k = pj3Var.i.k(rh3Var, sj2.u(zd3Var));
        k.a(new z42(k, new gg(pj3Var, rh3Var, this.c), (byte) 0), new zr0(pj3Var, (byte) 4));
    }
}
