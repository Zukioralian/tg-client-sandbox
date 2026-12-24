package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;

public final class xt6 {
    public static final Matrix p = new Matrix();
    private final Path a;
    private final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public final ut6 g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public String m;
    public Boolean n;
    public final qi o;

    public xt6(xt6 xt6Var) {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 255;
        this.m = null;
        this.n = null;
        qi qiVar = new qi(0);
        this.o = qiVar;
        this.g = new ut6(xt6Var.g, qiVar);
        this.a = new Path(xt6Var.a);
        this.b = new Path(xt6Var.b);
        this.h = xt6Var.h;
        this.i = xt6Var.i;
        this.j = xt6Var.j;
        this.k = xt6Var.k;
        this.l = xt6Var.l;
        this.m = xt6Var.m;
        String str = xt6Var.m;
        if (str != null) {
            qiVar.put(str, this);
        }
        this.n = xt6Var.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(ut6 ut6Var, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        int i4;
        Matrix matrix2 = ut6Var.a;
        ArrayList arrayList = ut6Var.b;
        matrix2.set(matrix);
        Matrix matrix3 = ut6Var.a;
        matrix3.preConcat(ut6Var.j);
        canvas.save();
        char c = 0;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            vt6 vt6Var = (vt6) arrayList.get(i5);
            if (vt6Var instanceof ut6) {
                a((ut6) vt6Var, matrix3, canvas, i, i2);
            } else if (vt6Var instanceof wt6) {
                wt6 wt6Var = (wt6) vt6Var;
                float f = i / this.j;
                float f2 = i2 / this.k;
                float min = Math.min(f, f2);
                Matrix matrix4 = this.c;
                matrix4.set(matrix3);
                matrix4.postScale(f, f2);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix3.mapVectors(fArr);
                float hypot = (float) Math.hypot(fArr[c], fArr[1]);
                boolean z = c != 0;
                i3 = i5;
                float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f3 = (fArr[z ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                float max = Math.max(hypot, hypot2);
                float abs = max > 0.0f ? Math.abs(f3) / max : 0.0f;
                if (abs != 0.0f) {
                    Path path = this.a;
                    path.reset();
                    at4[] at4VarArr = wt6Var.a;
                    if (at4VarArr != null) {
                        my8.f(at4VarArr, path);
                    }
                    Path path2 = this.a;
                    this.b.reset();
                    if (wt6Var instanceof st6) {
                        this.b.setFillType(wt6Var.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        this.b.addPath(path2, matrix4);
                        canvas.clipPath(this.b);
                    } else {
                        tt6 tt6Var = (tt6) wt6Var;
                        float f4 = tt6Var.i;
                        if (f4 != 0.0f || tt6Var.j != 1.0f) {
                            float f5 = tt6Var.k;
                            float f6 = (f4 + f5) % 1.0f;
                            float f7 = (tt6Var.j + f5) % 1.0f;
                            PathMeasure pathMeasure = this.f;
                            PathMeasure pathMeasure2 = pathMeasure;
                            if (pathMeasure == null) {
                                PathMeasure pathMeasure3 = new PathMeasure();
                                this.f = pathMeasure3;
                                pathMeasure2 = pathMeasure3;
                            }
                            pathMeasure2.setPath(this.a, z);
                            float length = this.f.getLength();
                            float f8 = f6 * length;
                            float f9 = f7 * length;
                            path2.reset();
                            PathMeasure pathMeasure4 = this.f;
                            if (f8 > f9) {
                                pathMeasure4.getSegment(f8, length, path2, true);
                                this.f.getSegment(0.0f, f9, path2, true);
                            } else {
                                pathMeasure4.getSegment(f8, f9, path2, true);
                            }
                            path2.rLineTo(0.0f, 0.0f);
                        }
                        this.b.addPath(path2, matrix4);
                        gg ggVar = tt6Var.f;
                        if (((Shader) ggVar.c) == null && ggVar.b == 0) {
                            i4 = 16777215;
                        } else {
                            if (this.e == null) {
                                Paint paint = new Paint(1);
                                this.e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            }
                            Paint paint2 = this.e;
                            Shader shader = (Shader) ggVar.c;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                rq5.t(tt6Var.h, 255.0f, paint2);
                                i4 = 16777215;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(255);
                                int i6 = ggVar.b;
                                float f10 = tt6Var.h;
                                PorterDuff.Mode mode = au6.p;
                                i4 = 16777215;
                                paint2.setColor((i6 & 16777215) | (((int) (Color.alpha(i6) * f10)) << 24));
                            }
                            paint2.setColorFilter(null);
                            this.b.setFillType(tt6Var.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(this.b, paint2);
                        }
                        gg ggVar2 = tt6Var.d;
                        if (((Shader) ggVar2.c) != null || ggVar2.b != 0) {
                            if (this.d == null) {
                                Paint paint3 = new Paint(1);
                                this.d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.d;
                            Paint.Join join = tt6Var.m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = tt6Var.l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(tt6Var.n);
                            Shader shader2 = (Shader) ggVar2.c;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                rq5.t(tt6Var.g, 255.0f, paint4);
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(255);
                                int i7 = ggVar2.b;
                                float f11 = tt6Var.g;
                                PorterDuff.Mode mode2 = au6.p;
                                paint4.setColor((i7 & i4) | (((int) (Color.alpha(i7) * f11)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(tt6Var.e * min * abs);
                            canvas.drawPath(this.b, paint4);
                        }
                    }
                }
                i5 = i3 + 1;
                c = 0;
            }
            i3 = i5;
            i5 = i3 + 1;
            c = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.l;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.l = i;
    }

    public xt6() {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = 255;
        this.m = null;
        this.n = null;
        this.o = new qi(0);
        this.g = new ut6();
        this.a = new Path();
        this.b = new Path();
    }
}
