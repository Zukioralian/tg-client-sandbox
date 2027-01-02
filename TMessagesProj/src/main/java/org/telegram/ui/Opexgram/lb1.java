package org.telegram.ui.Opexgram;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

public final class lb1 implements s81 {
    public final Context a;
    public final ArrayList b;
    public final s81 c;
    public du1 d;
    public tk e;
    public u11 f;
    public s81 h;
    public tq6 l;
    public k81 n;
    public k85 p;
    public s81 r;

    public lb1(Context context, s81 s81Var) {
        this.a = context.getApplicationContext();
        s81Var.getClass();
        this.c = s81Var;
        this.b = new ArrayList();
    }

    public static void i(s81 s81Var, um6 um6Var) {
        if (s81Var != null) {
            s81Var.addTransferListener(um6Var);
        }
    }

    @Override // s81
    public final void addTransferListener(um6 um6Var) {
        um6Var.getClass();
        this.c.addTransferListener(um6Var);
        this.b.add(um6Var);
        i(this.d, um6Var);
        i(this.e, um6Var);
        i(this.f, um6Var);
        i(this.h, um6Var);
        i(this.l, um6Var);
        i(this.n, um6Var);
        i(this.p, um6Var);
    }

    public final void b(s81 s81Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return;
            }
            s81Var.addTransferListener((um6) arrayList.get(i));
            i++;
        }
    }

    @Override // s81
    public final void close() {
        try {
        s81 s81Var = this.r;
        if (s81Var != null) {
            try {
                s81Var.close();
            } finally {
                this.r = null;
            }
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // s81
    public final Map getResponseHeaders() {
        s81 s81Var = this.r;
        return s81Var == null ? Collections.EMPTY_MAP : s81Var.getResponseHeaders();
    }

    @Override // s81
    public final Uri getUri() {
        s81 s81Var = this.r;
        if (s81Var == null) {
            return null;
        }
        return s81Var.getUri();
    }

    @Override // s81
    public final long open(y81 y81Var) {
        try {
        s81 s81Var;
        wy8.p(this.r == null);
        Uri uri = y81Var.a;
        String scheme = uri.getScheme();
        String str = et6.a;
        String scheme2 = uri.getScheme();
        boolean isEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.a;
        if (isEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    du1 du1Var = new du1(false);
                    this.d = du1Var;
                    b(du1Var);
                }
                s81Var = this.d;
                this.r = s81Var;
            } else {
                if (this.e == null) {
                    tk tkVar = new tk(context);
                    this.e = tkVar;
                    b(tkVar);
                }
                s81Var = this.e;
                this.r = s81Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.e == null) {
                tk tkVar2 = new tk(context);
                this.e = tkVar2;
                b(tkVar2);
            }
            s81Var = this.e;
            this.r = s81Var;
        } else if ("content".equals(scheme)) {
            if (this.f == null) {
                u11 u11Var = new u11(context);
                this.f = u11Var;
                b(u11Var);
            }
            s81Var = this.f;
            this.r = s81Var;
        } else {
            boolean equals = "rtmp".equals(scheme);
            s81 s81Var2 = this.c;
            if (equals) {
                s81Var = this.h;
                if (s81Var == null) {
                    try {
                        s81 s81Var3 = (s81) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.h = s81Var3;
                        b(s81Var3);
                    } catch (ClassNotFoundException unused) {
                        ak7.f("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        le6.g("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    s81 s81Var4 = this.h;
                    if (s81Var4 == null) {
                        this.h = s81Var2;
                    } else {
                        s81Var2 = s81Var4;
                    }
                    s81Var = s81Var2;
                }
                this.r = s81Var;
            } else if ("udp".equals(scheme)) {
                if (this.l == null) {
                    tq6 tq6Var = new tq6();
                    this.l = tq6Var;
                    b(tq6Var);
                }
                s81Var = this.l;
                this.r = s81Var;
            } else if ("data".equals(scheme)) {
                if (this.n == null) {
                    k81 k81Var = new k81(false);
                    this.n = k81Var;
                    b(k81Var);
                }
                s81Var = this.n;
                this.r = s81Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.p == null) {
                    k85 k85Var = new k85(context);
                    this.p = k85Var;
                    b(k85Var);
                }
                s81Var = this.p;
                this.r = s81Var;
            } else {
                this.r = s81Var2;
                s81Var = s81Var2;
            }
        }
        return s81Var.open(y81Var);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    @Override // j81
    public final int read(byte[] bArr, int i, int i2) {
        try {
        s81 s81Var = this.r;
        s81Var.getClass();
        return s81Var.read(bArr, i, i2);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}
}
