package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.ListView;
import org.telegram.ui.Opexgram.ch3;
import org.telegram.ui.Opexgram.fq4;
import org.telegram.ui.Opexgram.nv1;
import org.telegram.ui.Opexgram.of4;
import org.telegram.ui.Opexgram.pr1;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class OverlayListView extends ListView {
    public final ArrayList a;

    public OverlayListView(Context context) {
        super(context);
        this.a = new ArrayList();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        super.onDraw(canvas);
        ArrayList arrayList = this.a;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                fq4 fq4Var = (fq4) it.next();
                BitmapDrawable bitmapDrawable = fq4Var.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                BitmapDrawable bitmapDrawable2 = fq4Var.a;
                Rect rect = fq4Var.c;
                if (fq4Var.k) {
                    z = false;
                } else {
                    float z2 = fq4Var.j ? of4.z(drawingTime - fq4Var.i, fq4Var.e, 1.0f, 0.0f) : 0.0f;
                    Interpolator interpolator = fq4Var.d;
                    float interpolation = interpolator == null ? z2 : interpolator.getInterpolation(z2);
                    int i = (int) (fq4Var.g * interpolation);
                    Rect rect2 = fq4Var.f;
                    rect.top = rect2.top + i;
                    rect.bottom = rect2.bottom + i;
                    float y = nv1.y(fq4Var.h, 1.0f, interpolation, 1.0f);
                    fq4Var.b = y;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (y * 255.0f));
                        bitmapDrawable2.setBounds(rect);
                    }
                    if (fq4Var.j && z2 >= 1.0f) {
                        fq4Var.k = true;
                        pr1 pr1Var = fq4Var.l;
                        if (pr1Var != null) {
                            uf3 uf3Var = (uf3) pr1Var.c;
                            uf3Var.U.remove((ch3) pr1Var.b);
                            uf3Var.Q.notifyDataSetChanged();
                        }
                    }
                    z = !fq4Var.k;
                }
                if (!z) {
                    it.remove();
                }
            }
        }
    }

    public OverlayListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
    }
}
