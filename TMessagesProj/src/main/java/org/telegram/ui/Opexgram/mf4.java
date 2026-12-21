package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.Components.Paint.ColorPickerBottomSheet;

public final class mf4 implements ColorPickerBottomSheet.PipetteDelegate {
    public final /* synthetic */ View a;
    public final /* synthetic */ n01 b;

    public mf4(View view, n01 n01Var) {
        this.a = view;
        this.b = n01Var;
    }

    public final ViewGroup getContainerView() {
        View view = this.a;
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    public final View getSnapshotDrawingView() {
        return this.a;
    }

    public final boolean isPipetteAvailable() {
        return this.a != null;
    }

    public final boolean isPipetteVisible() {
        return false;
    }

    public final void onColorSelected(int i) {
        this.b.accept(Integer.valueOf(i));
    }

    public final void onStartColorPipette() {
    }

    public final void onStopColorPipette() {
    }

    public final void onDrawImageOverCanvas(Bitmap bitmap, Canvas canvas) {
    }
}
