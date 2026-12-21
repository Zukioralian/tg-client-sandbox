package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;

public final class ad5 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public /* synthetic */ ad5(za9 za9Var, by5 by5Var, String str) {
        this.a = (byte) 8;
        this.b = za9Var;
        this.c = by5Var;
        this.d = str;
    }

    private final void a() {
        sb5 sb5Var;
        fo7 fo7Var = (fo7) this.b;
        HashMap hashMap = fo7Var.c.D;
        String str = (String) this.c;
        synchronized (hashMap) {
            sb5Var = (sb5) fo7Var.c.D.get(str);
        }
        if (sb5Var != null) {
            sb5Var.o((String) this.d);
        } else {
            mo7.H.b("Discarded message for unknown namespace '%s'", str);
        }
    }

    private final void b() {
        int i;
        Task c;
        wu0 wu0Var = (wu0) this.c;
        Intent intent = wu0Var.a;
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("message_id");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            c = Tasks.forResult(null);
        } else {
            Bundle bundle = new Bundle();
            Intent intent2 = wu0Var.a;
            String stringExtra2 = intent2.getStringExtra("google.message_id");
            if (stringExtra2 == null) {
                stringExtra2 = intent2.getStringExtra("message_id");
            }
            bundle.putString("google.message_id", stringExtra2);
            Intent intent3 = wu0Var.a;
            Integer valueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
            if (valueOf != null) {
                bundle.putInt("google.product_id", valueOf.intValue());
            }
            Context context = (Context) this.b;
            bundle.putBoolean("supports_message_handled", true);
            jq9 b = jq9.b(context);
            synchronized (b) {
                i = b.a;
                b.a = i + 1;
            }
            c = b.c(new al9(i, 2, bundle, (byte) 0));
        }
        c.addOnCompleteListener(an7.d, new a76(this.d, (byte) 10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:

        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        String str;
        lp9 lp9Var;
        za9 za9Var = (za9) this.b;
        by5 by5Var = (by5) this.c;
        ov8 ov8Var = ov8.INPUT_IMAGE_CONSTRUCTION;
        String str2 = (String) this.d;
        nv8 nv8Var = (nv8) by5Var.b;
        nv8Var.b = ov8Var;
        i69 i69Var = (i69) nv8Var.a;
        if (i69Var != null) {
            str = i69Var.d;
            int i = y28.a;
            if (str != null) {
            }
        }
        str = "NA";
        i29 i29Var = new i29();
        i29Var.a = za9Var.a;
        i29Var.b = za9Var.b;
        synchronized (za9.class) {
            lp9Var = za9.j;
            if (lp9Var == null) {
                gz2 a = o08.a(Resources.getSystem().getConfiguration());
                Object[] objArr = new Object[4];
                int i2 = 0;
                int i3 = 0;
                while (i2 < a.a.size()) {
                    Locale locale = a.a.get(i2);
                    d4 d4Var = kw0.a;
                    String languageTag = locale.toLanguageTag();
                    languageTag.getClass();
                    int i4 = i3 + 1;
                    int length = objArr.length;
                    if (length < i4) {
                        int i5 = length + (length >> 1) + 1;
                        if (i5 < i4) {
                            i5 = Integer.highestOneBit(i3) << 1;
                        }
                        if (i5 < 0) {
                            i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        objArr = Arrays.copyOf(objArr, i5);
                    }
                    objArr[i3] = languageTag;
                    i2++;
                    i3 = i4;
                }
                oc9 oc9Var = bh9.f;
                lp9Var = i3 == 0 ? lp9.n : new lp9(i3, objArr);
                za9.j = lp9Var;
            }
        }
        i29Var.k = lp9Var;
        i29Var.g = Boolean.TRUE;
        i29Var.d = str;
        i29Var.c = str2;
        i29Var.e = za9Var.f.isSuccessful() ? (String) za9Var.f.getResult() : za9Var.d.a();
        i29Var.i = 10;
        i29Var.j = Integer.valueOf(za9Var.h);
        by5Var.c = i29Var;
        za9Var.c.a(by5Var);
    }

    @Override // java.lang.Runnable
    public final void run() {
        sb5 sb5Var;
        Object obj = null;
        switch (this.a) {
            case 0:
                try {
                    obj = ((i02) this.b).call();
                } catch (Exception unused) {
                }
                ((Handler) this.d).post(new z42((j02) this.c, obj, (byte) 7));
                return;
            case 1:
                tu5 tu5Var = (tu5) this.d;
                tu5Var.d.c.remove((String) this.b);
                zd5 zd5Var = (zd5) this.c;
                if (zd5Var.a instanceof p2) {
                    return;
                }
                try {
                    zd5Var.get();
                    return;
                } catch (Exception e) {
                    tu5Var.c.l(e);
                    return;
                }
            case 2:
                yv yvVar = (yv) this.b;
                l01 l01Var = (l01) this.c;
                k01 k01Var = (k01) this.d;
                kw kwVar = et7.i;
                yvVar.x(24, 4, kwVar);
                l01Var.c(kwVar, k01Var.a);
                return;
            case 3:
                ku2 ku2Var = (ku2) this.b;
                uq7 uq7Var = (uq7) this.d;
                if (uq7Var.a > 0) {
                    Bundle bundle = (Bundle) uq7Var.c;
                    ku2Var.onCreate(bundle != null ? bundle.getBundle((String) this.c) : null);
                }
                if (uq7Var.a >= 2) {
                    ku2Var.onStart();
                }
                if (uq7Var.a >= 3) {
                    ku2Var.onResume();
                }
                if (uq7Var.a >= 4) {
                    ku2Var.onStop();
                }
                if (uq7Var.a >= 5) {
                    ku2Var.onDestroy();
                    return;
                }
                return;
            case 4:
                a();
                return;
            case 5:
                super/*yv*/.c((zd7) this.c, (g0) this.d);
                return;
            case 6:
                super/*yv*/.a((k01) this.c, (l01) this.d);
                return;
            case 7:
                b();
                return;
            case 8:
                c();
                return;
            case 9:
                ve7 ve7Var = (ve7) this.b;
                bf8 bf8Var = (bf8) this.c;
                m78 m78Var = (m78) this.d;
                Task<byte[]> onRequest = ve7Var.c.onRequest(bf8Var.d, bf8Var.b, bf8Var.c);
                if (onRequest == null) {
                    ve7.s(m78Var, false, null);
                    return;
                } else {
                    onRequest.addOnCompleteListener(new k95((Object) m78Var, (byte) 22));
                    return;
                }
            default:
                synchronized (((zq9) this.b).I) {
                    sb5Var = (sb5) ((zq9) this.b).I.get((String) this.c);
                }
                if (sb5Var != null) {
                    sb5Var.o((String) this.d);
                    return;
                } else {
                    zq9.X.b("Discarded message for unknown namespace '%s'", (String) this.c);
                    return;
                }
        }
    }

    public /* synthetic */ ad5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ ad5(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ ad5() {
        this.a = (byte) 0;
    }
}
