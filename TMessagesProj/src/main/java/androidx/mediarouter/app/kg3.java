package androidx.mediarouter.app;

import org.telegram.ui.Opexgram.qg3;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.mediarouter.app.MediaRouteVolumeSlider;

public final class kg3 extends ig3 {
    public final TextView e;
    public final int f;
    public final /* synthetic */ og3 g;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kg3(og3 og3Var, View view) {
        super(og3Var.p, view, (ImageButton) view.findViewById(2131296532), (MediaRouteVolumeSlider) view.findViewById(2131296538));
        this.g = og3Var;
        qg3 qg3Var = og3Var.p;
        this.e = (TextView) view.findViewById(2131296564);
        Resources resources = qg3Var.t.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        TypedValue typedValue = new TypedValue();
        resources.getValue(2131165339, typedValue, true);
        this.f = (int) typedValue.getDimension(displayMetrics);
    }
}
