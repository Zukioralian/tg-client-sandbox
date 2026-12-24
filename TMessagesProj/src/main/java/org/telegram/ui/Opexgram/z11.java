package org.telegram.ui.Opexgram;
import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

public final class z11 implements y11, b21 {
    public static z11 g;
    public final /* synthetic */ byte a = 0;
    public Object b;
    public byte c;
    public boolean d;
    public Object e;
    public Object f;

    public z11(z11 z11Var) {
        ClipData clipData = (ClipData) z11Var.b;
        clipData.getClass();
        this.b = clipData;
        byte b = z11Var.c;
        if (b < 0) {
            Locale locale = Locale.US;
            bq2.j("source is out of range of [0, 5] (too low)");
            throw null;
        }
        if (b > 5) {
            Locale locale2 = Locale.US;
            bq2.j("source is out of range of [0, 5] (too high)");
            throw null;
        }
        this.c = b;
        this.d = z11Var.d;
        this.e = (Uri) z11Var.e;
        this.f = (Bundle) z11Var.f;
    }

    public static synchronized z11 g(Context context) {
        z11 z11Var;
        synchronized (z11.class) {
            z11Var = g;
            if (z11Var == null) {
                z11Var = new z11(context);
                g = z11Var;
            }
        }
        return z11Var;
    }

    @Override // b21
    public final int a() {
        return this.d ? 1 : 0;
    }

    @Override // b21
    public final ClipData b() {
        return (ClipData) this.b;
    }

    @Override // y11
    public final c21 build() {
        return new c21(new z11(this));
    }

    @Override // y11
    public final void c(Uri uri) {
        this.e = uri;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // y11
    public final void d(int i) {
        this.d = i != 0;
    }

    @Override // b21
    public final ContentInfo e() {
        return null;
    }

    @Override // b21
    public final int f() {
        return this.c;
    }

    public final int h() {
        byte b;
        synchronized (this.f) {
            b = this.c;
        }
        return b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(int i) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.e;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            wz3 wz3Var = (wz3) it.next();
            if (wz3Var.a.get() == null) {
                copyOnWriteArrayList.remove(wz3Var);
            }
        }
        synchronized (this.f) {
            if (this.d && this.c == i) {
                return;
            }
            this.d = true;
            this.c = (byte) (i);
            Iterator it2 = ((CopyOnWriteArrayList) this.e).iterator();
            while (it2.hasNext()) {
                wz3 wz3Var2 = (wz3) it2.next();
                wz3Var2.b.execute(new j43(wz3Var2, (byte) 18));
            }
        }
    }

    @Override // y11
    public final void setExtras(Bundle bundle) {
        this.f = bundle;
    }

    public final String toString() {
        String str;
        switch (this.a) {
            case 1:
                Uri uri = (Uri) this.e;
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.b).getDescription());
                sb.append(", source=");
                byte b = this.c;
                sb.append(b != 0 ? b != 1 ? b != 2 ? b != 3 ? b != 4 ? b != 5 ? String.valueOf((int) b) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                boolean z = this.d;
                sb.append(z ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(z ? 1 : 0));
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                return w80.m(sb, ((Bundle) this.f) != null ? ", hasExtras" : "", "}");
            default:
                return super.toString();
        }
    }

    public z11(Context context) {
        Executor a = dt.a();
        this.b = a;
        this.e = new CopyOnWriteArrayList();
        this.f = new Object();
        this.c = (byte) 0;
        a.execute(new xt3(this, context, (byte) 7));
    }

    public /* synthetic */ z11() {
    }
}
