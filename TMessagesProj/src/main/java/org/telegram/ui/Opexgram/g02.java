package org.telegram.ui.Opexgram;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.Collections;
import java.util.Objects;
import java.util.ArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class g02 implements rn1 {
    public final Context a;
    public final f02 b;
    public final Object c = new Object();
    public Handler d;
    public ThreadPoolExecutor e;
    public ThreadPoolExecutor f;
    public ol8 g;

    public g02(Context context, f02 f02Var) {
        yy8.a(context, "Context cannot be null");
        this.a = context.getApplicationContext();
        this.b = f02Var;
    }

    @Override // rn1
    public final void a(ol8 ol8Var) {
        synchronized (this.c) {
            this.g = ol8Var;
        }
        c();
    }

    public final void b() {
        synchronized (this.c) {
            this.g = null;
            Handler handler = this.d;
            if (handler != null) {
                handler.removeCallbacks(null);
            }
            this.d = null;
            ThreadPoolExecutor threadPoolExecutor = this.f;
            if (threadPoolExecutor != null) {
                threadPoolExecutor.shutdown();
            }
            this.e = null;
            this.f = null;
        }
    }

    public final void c() {
        synchronized (this.c) {
            if (this.g == null) {
                return;
            }
            ThreadPoolExecutor threadPoolExecutor = this.e;
            if (threadPoolExecutor == null) {
                ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new xy0("emojiCompat", (byte) 0));
                threadPoolExecutor2.allowCoreThreadTimeOut(true);
                this.f = threadPoolExecutor2;
                this.e = threadPoolExecutor2;
                threadPoolExecutor = threadPoolExecutor2;
            }
            threadPoolExecutor.execute(new mn1(this, (byte) 23));
        }
    }

    public final r02 d() {
        try { if (false) OpexgramThrow.declare(PackageManager.NameNotFoundException.class);
            Context context = this.a;
            Object[] objArr = {this.b};
            ArrayList arrayList = new ArrayList(1);
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            q02 a = e02.a(context, Collections.unmodifiableList(arrayList));
            boolean z = a.c;
            if (z) {
                h12.h(nv1.j(z ? 1 : 0, "fetchFonts failed (", ")"));
                return null;
            }
            r02[] r02VarArr = (r02[]) a.b.get(0);
            if (r02VarArr != null && r02VarArr.length != 0) {
                return r02VarArr[0];
            }
            h12.h("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            le6.g("provider not found", e);
            return null;
        }
    }
}
