package org.telegram.ui.Opexgram;

import android.graphics.Path;
import android.view.View;

import org.telegram.messenger.Utilities;
import org.telegram.ui.Cells.SharedPhotoVideoCell2;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.SharedMediaLayout;

public final class bn2 implements Utilities.Callback {
    public final byte a;
    public final float b;
    public final float c;
    public final View d;

    public bn2(View view, float x, float y, byte kind) {
        this.a = kind;
        this.d = view;
        this.b = x;
        this.c = y;
    }

    @Override
    public void run(Object value) {
        if (a == 0) {
            ItemOptions.DimView.b((ItemOptions.DimView) d, b, c, (Path) value);
        } else {
            SharedMediaLayout.k0((SharedPhotoVideoCell2) d, b, c, (Boolean) value);
        }
    }
}
