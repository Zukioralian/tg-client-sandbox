package org.telegram.ui.Opexgram;
import androidx.recyclerview.widget.RecyclerView;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UniversalRecyclerView;

public final class k73 {
    public static final float[] p = {6.0f, 14.0f, 26.0f};
    public static final float[] q = {0.4f, 0.2f, 0.0f};
    public static final float[] r = {1.0f, 0.75f, 0.5f};
    public final RenderNode[] a = new RenderNode[3];
    public final LinearGradient[] b = new LinearGradient[3];
    public final Paint[] c = new Paint[3];
    public final float[] d = new float[3];
    public final float[] e = new float[3];
    public final float[] f = new float[3];
    public final float[] g = new float[3];
    public final Matrix h = new Matrix();
    public final Paint i = new Paint();
    public final RectF j = new RectF();
    public int k = -1;
    public int l;
    public float m;
    public float n;
    public float o;

    public k73() {
        int[] iArr = new int[9];
        for (int i = 0; i < 9; i++) {
            float f = i / 8.0f;
            iArr[i] = Math.round((1.0f - ((3.0f - (f * 2.0f)) * (f * f))) * 255.0f) << 24;
        }
        for (int i2 = 0; i2 < 3; i2++) {
            float dpf2 = AndroidUtilities.dpf2(p[i2]);
            RenderNode[] renderNodeArr = this.a;
            oe0.r();
            renderNodeArr[i2] = new RenderNode("md3AppBar");
            this.a[i2].setRenderEffect(RenderEffect.createBlurEffect(dpf2, dpf2, Shader.TileMode.MIRROR));
            this.b[i2] = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
            this.c[i2] = new Paint();
            this.c[i2].setShader(this.b[i2]);
            this.c[i2].setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            this.f[i2] = Float.NaN;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Canvas canvas, ActionBar actionBar, RecyclerListView recyclerListView, int i) {
        float f;
        float[] fArr;
        float[] fArr2;
        float f2;
        int width = actionBar.getWidth();
        int height = actionBar.getHeight();
        if (width <= 0 || height <= 0 || !canvas.isHardwareAccelerated()) {
            return;
        }
        Object parent = actionBar.getParent();
        float f3 = 0.0f;
        View view = recyclerListView;
        float f4 = 0.0f;
        float f5 = 0.0f;
        while (true) {
            float translationX = view.getTranslationX() + view.getLeft() + f4;
            float translationY = view.getTranslationY() + view.getTop() + f5;
            Object parent2 = view.getParent();
            if (parent2 == parent) {
                this.m = (translationX - actionBar.getLeft()) - actionBar.getTranslationX();
                this.n = (translationY - actionBar.getTop()) - actionBar.getTranslationY();
                RecyclerView.LayoutManager layoutManager = recyclerListView.getLayoutManager();
                float dp = AndroidUtilities.dp(40.0f);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i3 >= recyclerListView.getChildCount()) {
                        f = dp;
                        break;
                    }
                    View childAt = recyclerListView.getChildAt(i3);
                    if (layoutManager != null && recyclerListView.getChildLayoutPosition(childAt) == 0) {
                        f = (recyclerListView.getPaddingTop() - layoutManager.getDecoratedTop(childAt)) - childAt.getTranslationY();
                        break;
                    }
                    i3++;
                }
                float max = Math.max(f3, Math.min(dp, f));
                this.o = max;
                float f6 = height;
                float f7 = max + f6;
                int i4 = 0;
                while (i4 < recyclerListView.getChildCount()) {
                    View childAt2 = recyclerListView.getChildAt(i4);
                    if (childAt2.getVisibility() == 0) {
                        float y = childAt2.getY() + this.n;
                        if (y < f7 && y + childAt2.getHeight() > f3) {
                            int dp2 = AndroidUtilities.dp(24.0f) + AndroidUtilities.dp(40.0f) + height;
                            float f8 = this.m;
                            float f9 = this.n;
                            float f10 = width;
                            float f11 = dp2 - f9;
                            RectF rectF = this.j;
                            rectF.set(-f8, -f9, f10 - f8, f11);
                            RenderNode[] renderNodeArr = this.a;
                            int length = renderNodeArr.length;
                            int i5 = i2;
                            while (i5 < length) {
                                RenderNode renderNode = renderNodeArr[i5];
                                renderNode.setPosition(i2, i2, width, dp2);
                                RecordingCanvas beginRecording = renderNode.beginRecording(width, dp2);
                                if (i != 0) {
                                    beginRecording.drawColor(i);
                                }
                                beginRecording.translate(this.m, this.n);
                                if ((recyclerListView instanceof UniversalRecyclerView) && !recyclerListView.hasSections()) {
                                    ((UniversalRecyclerView) recyclerListView).adapter.drawWhiteSections(beginRecording, recyclerListView);
                                }
                                recyclerListView.capture(beginRecording, rectF);
                                renderNode.endRecording();
                                i5++;
                                i2 = 0;
                            }
                            float dp3 = height - AndroidUtilities.dp(28.0f);
                            float f12 = (this.o + f6) - dp3;
                            int i6 = 0;
                            while (true) {
                                int length2 = this.a.length;
                                fArr = this.e;
                                fArr2 = this.d;
                                if (i6 >= length2) {
                                    break;
                                }
                                fArr2[i6] = (q[i6] * f12) + dp3;
                                fArr[i6] = (r[i6] * f12) + dp3;
                                i6++;
                            }
                            int i7 = 0;
                            while (true) {
                                RenderNode[] renderNodeArr2 = this.a;
                                if (i7 >= renderNodeArr2.length) {
                                    break;
                                }
                                int i8 = i7 + 1;
                                float floor = i8 < renderNodeArr2.length ? (float) Math.floor(fArr2[i8]) : 0.0f;
                                float ceil = (float) Math.ceil(fArr[i7]);
                                if (ceil <= floor) {
                                    f2 = f10;
                                } else {
                                    float[] fArr3 = this.f;
                                    float f13 = fArr3[i7];
                                    float f14 = fArr2[i7];
                                    float[] fArr4 = this.g;
                                    if (f13 != f14 || fArr4[i7] != fArr[i7]) {
                                        fArr3[i7] = f14;
                                        fArr4[i7] = fArr[i7];
                                        float max2 = Math.max(1.0f, fArr[i7] - fArr2[i7]);
                                        Matrix matrix = this.h;
                                        matrix.setScale(1.0f, max2);
                                        matrix.postTranslate(0.0f, fArr2[i7]);
                                        this.b[i7].setLocalMatrix(matrix);
                                    }
                                    f2 = f10;
                                    int saveLayer = canvas.saveLayer(0.0f, floor, f2, ceil, null);
                                    canvas.drawRenderNode(this.a[i7]);
                                    canvas.drawRect(0.0f, floor, f2, ceil, this.c[i7]);
                                    canvas.restoreToCount(saveLayer);
                                }
                                f10 = f2;
                                i7 = i8;
                            }
                            float f15 = f10;
                            if (i != 0) {
                                int i9 = this.k;
                                Paint paint = this.i;
                                if (i9 != height || this.l != i) {
                                    this.k = height;
                                    this.l = i;
                                    paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f6, new int[]{Theme.multAlpha(i, 0.78f), Theme.multAlpha(i, 0.5f), 16777215 & i}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP));
                                }
                                canvas.drawRect(0.0f, 0.0f, f15, f6, paint);
                                return;
                            }
                            return;
                        }
                    }
                    i4++;
                    f3 = f3;
                    i2 = 0;
                }
                return;
            }
            float f16 = f3;
            if (!(parent2 instanceof View)) {
                return;
            }
            view = (View) parent2;
            f4 = translationX - view.getScrollX();
            f5 = translationY - view.getScrollY();
            f3 = f16;
        }
    }
}
