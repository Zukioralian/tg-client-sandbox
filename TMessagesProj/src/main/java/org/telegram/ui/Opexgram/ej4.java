package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;

public final class ej4 {
    public static final long[] T = {80, 240, 700, 1500};
    public static Handler U;
    public static Canvas V;
    public long A;
    public boolean B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public boolean M;
    public String N;
    public final m32 O;
    public final zi4 P;
    public final zi4 Q;
    public final zi4 R;
    public final e74 S;
    public final dj4 a;
    public final bj4 b = new bj4();
    public final Paint c = new Paint(3);
    public final Rect d = new Rect();
    public final RectF e = new RectF();
    public final RectF f = new RectF();
    public final w72 g = new w72(2);
    public final w72 h = new w72(3);
    public final cj4 i;
    public ArrayList j;
    public aj4 k;
    public aj4 l;
    public aj4 m;
    public aj4 n;
    public aj4 o;
    public aj4 p;
    public long q;
    public short r;
    public float s;
    public boolean t;
    public float u;
    public long v;
    public float w;
    public float x;
    public float y;
    public boolean z;

    public ej4(dj4 dj4Var) {
        cj4 cj4Var = new cj4();
        cj4Var.g = -1;
        this.i = cj4Var;
        this.s = 1.0f;
        this.x = 1.0f;
        this.A = fj4.d.get();
        this.O = new m32(this, (byte) 2);
        this.P = new zi4(this, (byte) 0);
        this.Q = new zi4(this, (byte) 1);
        this.R = new zi4(this, (byte) 2);
        this.S = new e74(this, (byte) 15);
        this.a = dj4Var;
        this.B = n();
    }

    public static String B(String str, Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return null;
        }
        return str + ':' + bitmap.getWidth() + 'x' + bitmap.getHeight() + ':' + System.identityHashCode(bitmap);
    }

    public static Handler D() {
        Handler handler = U;
        if (handler != null) {
            return handler;
        }
        HandlerThread handlerThread = new HandlerThread("opexgramGlow", 10);
        handlerThread.start();
        Handler handler2 = new Handler(handlerThread.getLooper());
        U = handler2;
        return handler2;
    }

    public static int h(int i, int i2) {
        return Math.max(8, Math.round(Math.min(1.0f, 96.0f / Math.max(i, i2)) * i2));
    }

    public static int i(int i, int i2) {
        return Math.max(8, Math.round(Math.min(1.0f, 96.0f / Math.max(i, i2)) * i));
    }

    public static float s(Bitmap bitmap, int i) {
        float height;
        int width;
        if (i == 90 || i == 270) {
            height = bitmap.getHeight();
            width = bitmap.getWidth();
        } else {
            height = bitmap.getWidth();
            width = bitmap.getHeight();
        }
        return height / width;
    }

    public final boolean A() {
        dj4 dj4Var = this.a;
        if (dj4Var.isMusic() || !dj4Var.isAvailable()) {
            return false;
        }
        if (dj4Var.isSideVideo()) {
            fj4.b();
            return fj4.i;
        }
        fj4.b();
        return fj4.h;
    }

    public final void C() {
        long j = fj4.d.get();
        if (j != this.A) {
            this.A = j;
            boolean n = n();
            if (n == this.B) {
                return;
            }
            this.B = n;
            if (!n) {
                f();
                return;
            }
            this.N = null;
            this.E = false;
            this.D = 0;
            zi4 zi4Var = this.R;
            AndroidUtilities.cancelRunOnUIThread(zi4Var);
            AndroidUtilities.runOnUIThread(zi4Var);
        }
    }

    public final boolean a(long j) {
        long j2 = 0;
        if (this.n != null) {
            float clamp01 = Utilities.clamp01((j - this.v) / 360.0f);
            this.x = clamp01;
            if (clamp01 >= 1.0f) {
                w(this.n);
                this.n = null;
            } else {
                t(0L);
            }
        }
        if (this.k != null) {
            if (this.s < 1.0f) {
                long j3 = this.q;
                if (j3 == 0) {
                    this.q = j;
                    j3 = j;
                }
                long j4 = this.r;
                float clamp012 = j4 <= 0 ? 1.0f : Utilities.clamp01((j - j3) / j4);
                float f = this.u;
                this.s = ((1.0f - f) * (this.t ? clamp012 : rq5.D(clamp012, 2.0f, 3.0f, clamp012 * clamp012))) + f;
                if (clamp012 >= 1.0f) {
                    w(this.l);
                    this.l = null;
                    aj4 aj4Var = this.m;
                    if (aj4Var != null) {
                        this.m = null;
                        z(aj4Var, j);
                    }
                }
            }
            if (this.s < 1.0f) {
                if (this.l != null && this.M) {
                    j2 = 32;
                }
                t(j2);
            }
        } else if (this.n == null) {
            return false;
        }
        return true;
    }

    public final int b(Bitmap bitmap) {
        return Math.max(2, Math.round(Math.max(bitmap.getWidth(), bitmap.getHeight()) * (this.a.isMusic() ? 0.215f : 0.22f)));
    }

    public final boolean c(int i) {
        if (this.L || i != this.C || this.H) {
            return false;
        }
        boolean isVideo = this.a.isVideo();
        if (isVideo != this.M) {
            this.M = isVideo;
            this.N = null;
        }
        if (!n()) {
            return false;
        }
        if (!isVideo) {
            return d(i);
        }
        if (e(i)) {
            return true;
        }
        return !this.F && d(i);
    }

    public final boolean d(final int i) {
        dj4 dj4Var = null;
        Bitmap photoBitmap;
        final String B;
        if (!this.L && i == this.C && !this.H && (B = B(dj4Var.getPhotoKey(), (photoBitmap = (dj4Var = this.a).getPhotoBitmap()))) != null) {
            if (B.equals(this.N)) {
                this.E = true;
                return true;
            }
            int photoOrientation = dj4Var.getPhotoOrientation();
            final Bitmap m = m(photoBitmap, photoOrientation, dj4Var.getPhotoInvert());
            if (m != null) {
                final Bitmap p = p(m);
                if (p == null) {
                    this.g.Z(m);
                    return false;
                }
                this.H = true;
                this.I = i;
                final float s = s(photoBitmap, photoOrientation);
                final int identityHashCode = System.identityHashCode(photoBitmap);
                D().post(new Runnable() { // from class: wi4
                    @Override // java.lang.Runnable
                    public final void run() {
                        ej4.this.u(i, B, identityHashCode, m, p, s, true, false, false, false);
                    }
                });
                return true;
            }
        }
        return false;
    }

    public final boolean e(final int i) {
        if (!this.L && i == this.C && !this.H) {
            dj4 dj4Var = this.a;
            SurfaceView videoSurfaceView = dj4Var.getVideoSurfaceView();
            int i2 = Build.VERSION.SDK_INT;
            w72 w72Var = this.g;
            if (i2 < 24 || videoSurfaceView == null || !videoSurfaceView.isAttachedToWindow() || videoSurfaceView.getWidth() <= 0 || videoSurfaceView.getHeight() <= 0 || !videoSurfaceView.getHolder().getSurface().isValid()) {
                TextureView videoTextureView = dj4Var.getVideoTextureView();
                if (videoTextureView != null && videoTextureView.isAvailable() && videoTextureView.isAttachedToWindow() && videoTextureView.getWidth() > 0 && videoTextureView.getHeight() > 0) {
                    int width = videoTextureView.getWidth();
                    int height = videoTextureView.getHeight();
                    final Bitmap S = w72Var.S(i(width, height), h(width, height));
                    if (S != null) {
                        try {
                            videoTextureView.getBitmap(S);
                            final Bitmap p = p(S);
                            if (p == null) {
                                w72Var.Z(S);
                                return false;
                            }
                            this.H = true;
                            this.I = i;
                            final float f = width / height;
                            D().post(new Runnable() { // from class: vi4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ej4.this.u(i, null, 0, S, p, f, true, true, true, false);
                                }
                            });
                            return true;
                        } catch (Throwable th) {
                            FileLog.e(th);
                            w72Var.Z(S);
                        }
                    }
                }
            } else {
                int width2 = videoSurfaceView.getWidth();
                int height2 = videoSurfaceView.getHeight();
                final Bitmap S2 = w72Var.S(i(width2, height2), h(width2, height2));
                if (S2 != null) {
                    final Bitmap p2 = p(S2);
                    if (p2 == null) {
                        w72Var.Z(S2);
                        return false;
                    }
                    final float f2 = width2 / height2;
                    this.H = true;
                    this.I = i;
                    try {
                        PixelCopy.request(videoSurfaceView, S2, new PixelCopy.OnPixelCopyFinishedListener() { // from class: yi4
                            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                            public final void onPixelCopyFinished(int i3) {
                                ej4.this.u(i, null, 0, S2, p2, f2, i3 == 0, false, true, false);
                            }
                        }, D());
                        return true;
                    } catch (Throwable th2) {
                        FileLog.e(th2);
                        this.H = false;
                        w72Var.Z(S2);
                        if (p2 != S2) {
                            this.h.Z(p2);
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void f() {
        this.C++;
        this.J++;
        this.H = false;
        this.K = false;
        this.D = 0;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.N = null;
        this.y = 0.0f;
        AndroidUtilities.cancelRunOnUIThread(this.P);
        AndroidUtilities.cancelRunOnUIThread(this.Q);
        AndroidUtilities.cancelRunOnUIThread(this.R);
        AndroidUtilities.cancelRunOnUIThread(this.S);
        if (this.z) {
            this.z = false;
            Choreographer.getInstance().removeFrameCallback(this.O);
        }
        g();
        o();
    }

    public final void g() {
        w(this.k);
        w(this.l);
        w(this.m);
        w(this.n);
        w(this.o);
        this.k = null;
        this.l = null;
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = 0L;
        this.r = (short) 0;
        this.u = 0.0f;
        this.s = 1.0f;
        this.x = 1.0f;
    }

    public final void j(Canvas canvas) {
        if (this.L) {
            return;
        }
        C();
        if (n() && a(SystemClock.uptimeMillis())) {
            int width = canvas.getWidth();
            int height = canvas.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            bj4 bj4Var = this.b;
            bj4Var.c(1.3f, 0.75f);
            bj4Var.a.setXfermode(null);
            aj4 aj4Var = this.n;
            if (aj4Var != null) {
                this.b.b(canvas, aj4Var.a, width, height, (1.0f - this.x) * this.w * 0.62f);
            }
            if (this.k != null) {
                float f = this.s;
                aj4 aj4Var2 = this.l;
                if (aj4Var2 != null && f < 1.0f) {
                    this.b.b(canvas, aj4Var2.a, width, height, ((1.0f - f) * 0.62f) / Math.max(1.0E-4f, 1.0f - (0.62f * f)));
                }
                this.b.b(canvas, this.k.a, width, height, f * 0.62f);
            }
        }
    }

    public final void k(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        if (this.L || f <= 0.0f || f2 <= 0.0f || f5 <= 0.0f) {
            return;
        }
        C();
        float clamp = Utilities.clamp(f3, f7, f6);
        float f8 = f3 - clamp;
        dj4 dj4Var = this.a;
        float clamp01 = dj4Var.getSideImage() == null ? 0.0f : Utilities.clamp01(Math.abs(f8) / (AndroidUtilities.dp(15.0f) + f));
        this.y = clamp01;
        aj4 aj4Var = null;
        if (clamp01 > 0.0f && A()) {
            ImageReceiver sideImage = dj4Var.getSideImage();
            Bitmap bitmap = sideImage == null ? null : sideImage.getBitmap();
            if (bitmap != null && !bitmap.isRecycled()) {
                int identityHashCode = System.identityHashCode(bitmap);
                aj4Var = this.o;
                if ((aj4Var == null || aj4Var.e != identityHashCode) && ((aj4Var = this.k) == null || aj4Var.e != identityHashCode)) {
                    if (!this.K) {
                        e74 e74Var = this.S;
                        AndroidUtilities.cancelRunOnUIThread(e74Var);
                        AndroidUtilities.runOnUIThread(e74Var);
                    }
                    aj4Var = this.o;
                }
            }
        }
        aj4 aj4Var2 = aj4Var;
        boolean z = false;
        boolean z2 = aj4Var2 != null;
        this.p = aj4Var2;
        if (n() || z2) {
            if (n() && a(SystemClock.uptimeMillis())) {
                z = true;
            }
            if (z || z2) {
                float[] fArr = fj4.b;
                fj4.b();
                float clamp012 = fArr[fj4.j] * Utilities.clamp01(dj4Var.getBackgroundAlpha());
                if (clamp012 > 0.0f) {
                    float[] fArr2 = fj4.c;
                    fj4.b();
                    float f9 = fArr2[fj4.j];
                    bj4 bj4Var = this.b;
                    bj4Var.c(f9, 1.0f);
                    bj4Var.a.setXfermode(bj4Var.c);
                    canvas.save();
                    canvas.translate((f / 2.0f) + clamp, (f2 / 2.0f) + f4);
                    if (z2) {
                        l(canvas, aj4Var2, f, f2, clamp012 * this.y);
                    }
                    canvas.scale(f5, f5);
                    if (z) {
                        float f10 = (1.0f - this.y) * clamp012;
                        aj4 aj4Var3 = this.n;
                        if (aj4Var3 != null) {
                            l(canvas, aj4Var3, f, f2, (1.0f - this.x) * this.w * f10);
                        }
                        if (this.k != null) {
                            float f11 = this.s;
                            aj4 aj4Var4 = this.l;
                            if (aj4Var4 != null && f11 < 1.0f) {
                                l(canvas, aj4Var4, f, f2, (1.0f - f11) * f10);
                            }
                            l(canvas, this.k, f, f2, f10 * f11);
                        }
                    }
                    canvas.restore();
                }
            }
        }
    }

    public final void l(Canvas canvas, aj4 aj4Var, float f, float f2, float f3) {
        float f4 = aj4Var.b;
        float f5 = f / f4;
        if (f5 > f2) {
            f = f2 * f4;
        } else {
            f2 = f5;
        }
        float f6 = (aj4Var.c + 0.5f) * f * 1.5f;
        float f7 = (aj4Var.d + 0.5f) * f2 * 1.5f;
        RectF rectF = this.f;
        rectF.set(-f6, -f7, f6, f7);
        this.b.a(canvas, aj4Var.a, rectF, f3);
    }

    public final Bitmap m(Bitmap bitmap, int i, int i2) {
        Throwable th = null;
        int i3;
        int i4;
        Bitmap bitmap2;
        RectF rectF = this.e;
        Rect rect = this.d;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        boolean z = i == 90 || i == 270;
        if (z) {
            i4 = width;
            i3 = height;
        } else {
            i3 = width;
            i4 = height;
        }
        int i5 = i(i3, i4);
        int h = h(i3, i4);
        w72 w72Var = this.g;
        Bitmap S = w72Var.S(i5, h);
        if (S == null) {
            return null;
        }
        try {
            S.eraseColor(0);
            Canvas canvas = new Canvas(S);
            float f = i5;
            bitmap2 = null;
            float f2 = h;
            try {
                canvas.translate(f / 2.0f, f2 / 2.0f);
                if (i2 == 1) {
                    canvas.scale(-1.0f, 1.0f);
                } else if (i2 == 2) {
                    canvas.scale(1.0f, -1.0f);
                }
                canvas.rotate(i);
                if (!z) {
                    f = f2;
                    f2 = f;
                }
                rect.set(0, 0, width, height);
                rectF.set((-f2) / 2.0f, (-f) / 2.0f, f2 / 2.0f, f / 2.0f);
                canvas.drawBitmap(bitmap, rect, rectF, this.c);
                return S;
            } catch (Throwable th$1) {
                th = th$1;
                FileLog.e(th);
                w72Var.Z(S);
                return bitmap2;
            }
        } catch (Throwable th2) {
            th = th2;
            bitmap2 = null;
        }

        return null;
        }

    public final boolean n() {
        dj4 dj4Var = this.a;
        if (dj4Var.isMusic()) {
            return true;
        }
        if (!dj4Var.isAvailable()) {
            return false;
        }
        if (this.M) {
            fj4.b();
            return fj4.i;
        }
        fj4.b();
        return fj4.h;
    }

    public final void o() {
        View invalidateTarget = this.a.getInvalidateTarget();
        if (invalidateTarget != null) {
            invalidateTarget.invalidate();
        }
        ArrayList arrayList = this.j;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((View) this.j.get(i)).invalidate();
            }
        }
    }

    public final Bitmap p(Bitmap bitmap) {
        int b = this.a.isMusic() ? 0 : b(bitmap) + 2;
        if (b == 0) {
            return bitmap;
        }
        int i = b << 1;
        return this.h.S(bitmap.getWidth() + i, bitmap.getHeight() + i);
    }

    public final void q() {
        if (this.L) {
            return;
        }
        C();
        this.C++;
        this.J++;
        this.D = 0;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.N = null;
        dj4 dj4Var = this.a;
        this.M = dj4Var.isVideo();
        AndroidUtilities.cancelRunOnUIThread(this.P);
        AndroidUtilities.cancelRunOnUIThread(this.Q);
        AndroidUtilities.cancelRunOnUIThread(this.R);
        AndroidUtilities.cancelRunOnUIThread(this.S);
        Bitmap photoBitmap = dj4Var.getPhotoBitmap();
        int identityHashCode = (photoBitmap == null || photoBitmap.isRecycled()) ? 0 : System.identityHashCode(photoBitmap);
        aj4 aj4Var = this.k;
        this.k = null;
        w(this.l);
        w(this.m);
        this.l = null;
        this.m = null;
        this.q = 0L;
        this.r = (short) 0;
        this.u = 0.0f;
        this.s = 1.0f;
        w(this.n);
        this.n = null;
        this.x = 1.0f;
        float f = this.y;
        float f2 = 1.0f - f;
        aj4 aj4Var2 = this.p;
        this.p = null;
        if (aj4Var == null || identityHashCode == 0 || aj4Var.e != identityHashCode) {
            aj4 aj4Var3 = this.o;
            boolean z = (aj4Var3 == null || identityHashCode == 0 || aj4Var3.e != identityHashCode) ? false : true;
            if (z || (aj4Var3 != null && aj4Var2 == aj4Var3 && f > 0.0f)) {
                this.k = aj4Var3;
                this.o = null;
                if (z) {
                    this.N = B(dj4Var.getPhotoKey(), photoBitmap);
                    this.E = true;
                }
                if (f2 > 0.01f) {
                    this.t = false;
                    this.r = (short) 360;
                    float f3 = this.y;
                    this.u = f3;
                    this.s = f3;
                } else if (aj4Var == null || aj4Var.e == 0) {
                    w(aj4Var);
                } else {
                    this.o = aj4Var;
                }
            } else {
                w(aj4Var3);
                this.o = null;
            }
            if (aj4Var == null || f2 <= 0.01f) {
                w(aj4Var);
            } else {
                this.n = aj4Var;
                this.w = f2;
                this.v = SystemClock.uptimeMillis();
                this.x = 0.0f;
            }
        } else {
            this.k = aj4Var;
            this.N = B(dj4Var.getPhotoKey(), photoBitmap);
            this.E = true;
        }
        o();
        if (!n()) {
            g();
        } else if (this.M) {
            y(0L);
        } else {
            if (c(this.C)) {
                return;
            }
            x();
        }
    }

    public final void r() {
        if (this.L) {
            return;
        }
        C();
        this.M = this.a.isVideo();
        if (n()) {
            if (this.M) {
                y(0L);
            } else {
                if (c(this.C)) {
                    return;
                }
                x();
            }
        }
    }

    public final void t(long j) {
        if (this.z || this.L) {
            return;
        }
        this.z = true;
        Choreographer.FrameCallback frameCallback = this.O;
        if (j > 0) {
            Choreographer.getInstance().postFrameCallbackDelayed(frameCallback, j);
        } else {
            Choreographer.getInstance().postFrameCallback(frameCallback);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(int i, String str, int i2, Bitmap bitmap, Bitmap bitmap2, float f, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        int b = b(bitmap);
        int width = (bitmap2.getWidth() - bitmap.getWidth()) / 2;
        if (z) {
            z5 = false;
            if (z2) {
                try {
                    int width2 = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    for (int i3 = 1; i3 <= 3; i3++) {
                        for (int i4 = 1; i4 <= 3; i4++) {
                            if ((bitmap.getPixel((width2 * i3) / 4, (height * i4) / 4) >>> 24) == 0) {
                            }
                        }
                    }
                } catch (Throwable th) {
                    FileLog.e(th);
                }
                float f2 = width;
                int i5 = width << 1;
                aj4 aj4Var = new aj4(bitmap2, f, f2 / (bitmap2.getWidth() - i5), f2 / (bitmap2.getHeight() - i5), i2);
                if (z4) {
                    AndroidUtilities.runOnUIThread(new m11(this, i, str, bitmap, aj4Var, z5, (byte) 2));
                    return;
                } else {
                    AndroidUtilities.runOnUIThread(new rh1(this, i, bitmap, aj4Var, z5));
                    return;
                }
            }
            if (bitmap2 != bitmap) {
                Canvas canvas = V;
                if (canvas == null) {
                    canvas = new Canvas();
                    V = canvas;
                }
                bitmap2.eraseColor(0);
                canvas.setBitmap(bitmap2);
                float f3 = width;
                canvas.drawBitmap(bitmap, f3, f3, (Paint) null);
                canvas.setBitmap(null);
            }
            Utilities.stackBlurBitmap(bitmap2, b);
            if (z3) {
                this.i.a(bitmap2, i);
            }
        }
        z5 = z;
        float f22 = width;
        int i52 = width << 1;
        aj4 aj4Var2 = new aj4(bitmap2, f, f22 / (bitmap2.getWidth() - i52), f22 / (bitmap2.getHeight() - i52), i2);
        if (z4) {
        }
    }

    public final void v(Bitmap bitmap) {
        if (this.a.isMusic()) {
            this.g.Z(bitmap);
        } else {
            this.h.Z(bitmap);
        }
    }

    public final void w(aj4 aj4Var) {
        if (aj4Var != null) {
            v(aj4Var.a);
        }
    }

    public final void x() {
        if (this.L || this.M || this.E || this.D >= 4) {
            return;
        }
        zi4 zi4Var = this.Q;
        AndroidUtilities.cancelRunOnUIThread(zi4Var);
        int i = this.D;
        this.D = i + 1;
        AndroidUtilities.runOnUIThread(zi4Var, T[i]);
    }

    public final void y(long j) {
        zi4 zi4Var = this.P;
        AndroidUtilities.cancelRunOnUIThread(zi4Var);
        if (this.L || !this.M) {
            return;
        }
        AndroidUtilities.runOnUIThread(zi4Var, Math.max(16L, j));
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [int, short] */
    public final void z(aj4 aj4Var, long j) {
        w(this.l);
        aj4 aj4Var2 = this.k;
        this.l = aj4Var2;
        this.k = aj4Var;
        boolean z = aj4Var2 != null && this.M && this.F;
        this.t = z;
        this.u = 0.0f;
        this.r = (short) ((int) (z ? 250L : 360L));
        if (aj4Var2 == null) {
            j = 0;
        }
        this.q = j;
        this.s = 0.0f;
    }
}
