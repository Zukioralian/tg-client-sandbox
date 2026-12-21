package org.telegram.ui.Opexgram;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;

public final class qz1 {
    public final RenderNode a;
    public final RenderNode b;
    public boolean c;
    public float d;

    public qz1() {
        oe0.r();
        this.a = oe0.d("opexgramFocusContent");
        oe0.r();
        this.b = oe0.d("opexgramFocusBlur");
        this.d = -1.0f;
    }

    public final Canvas a(int i, int i2) {
        this.a.setPosition(0, 0, i, i2);
        this.c = true;
        return this.a.beginRecording(i, i2);
    }

    public final void b(Canvas canvas, float f, float f2, int i, int i2) {
        this.a.endRecording();
        this.c = false;
        if (f < 1.0f) {
            canvas.drawRenderNode(this.a);
        }
        if (f <= 0.0f) {
            return;
        }
        float f3 = f2 / 4.0f;
        if (this.d != f3) {
            this.d = f3;
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.8f);
            this.b.setRenderEffect(RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix), RenderEffect.createBlurEffect(f3, f3, Shader.TileMode.CLAMP)));
        }
        int i3 = (i + 3) / 4;
        int i4 = (i2 + 3) / 4;
        this.b.setPosition(0, 0, i3, i4);
        RecordingCanvas beginRecording = this.b.beginRecording(i3, i4);
        beginRecording.scale(0.25f, 0.25f);
        beginRecording.drawRenderNode(this.a);
        this.b.endRecording();
        this.b.setAlpha(f);
        canvas.save();
        canvas.scale(4.0f, 4.0f);
        canvas.drawRenderNode(this.b);
        canvas.restore();
    }

    public final void c() {
        if (this.c) {
            this.a.endRecording();
            this.c = false;
        }
        this.a.discardDisplayList();
        this.b.discardDisplayList();
    }
}
