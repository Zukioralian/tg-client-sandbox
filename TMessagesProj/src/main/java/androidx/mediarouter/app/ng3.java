package androidx.mediarouter.app;

import org.telegram.ui.Opexgram.ev7;
import org.telegram.ui.Opexgram.pv8;

import org.telegram.ui.Opexgram.ch3;
import org.telegram.ui.Opexgram.j53;
import org.telegram.ui.Opexgram.qg3;
import org.telegram.ui.Opexgram.sg3;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.mediarouter.app.MediaRouteVolumeSlider;

public final class ng3 extends ig3 {
    public final View e;
    public final ImageView f;
    public final ProgressBar g;
    public final TextView h;
    public final RelativeLayout i;
    public final CheckBox j;
    public final float k;
    public final int l;
    public final j4 m;
    public final /* synthetic */ og3 n;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ng3(og3 og3Var, View view) {
        super(og3Var.p, view, (ImageButton) view.findViewById(2131296532), (MediaRouteVolumeSlider) view.findViewById(2131296538));
        this.n = og3Var;
        qg3 qg3Var = og3Var.p;
        this.m = new j4(this, (byte) 5);
        this.e = view;
        this.f = (ImageView) view.findViewById(2131296533);
        ProgressBar progressBar = (ProgressBar) view.findViewById(2131296535);
        this.g = progressBar;
        this.h = (TextView) view.findViewById(2131296534);
        this.i = (RelativeLayout) view.findViewById(2131296537);
        CheckBox checkBox = (CheckBox) view.findViewById(2131296519);
        this.j = checkBox;
        Context context = qg3Var.t;
        Drawable a = ev7.a(context, 2131232004);
        if (pv8.h(context)) {
            a.setTint(context.getColor(2131099765));
        }
        checkBox.setButtonDrawable(a);
        pv8.i(context, progressBar);
        this.k = pv8.c(context);
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        TypedValue typedValue = new TypedValue();
        resources.getValue(2131165338, typedValue, true);
        this.l = (int) typedValue.getDimension(displayMetrics);
    }

    public final boolean c(ch3 ch3Var) {
        if (!ch3Var.g()) {
            j53 b = this.n.p.l.b(ch3Var);
            if (b == null) {
                return false;
            }
            sg3 sg3Var = (sg3) b.b;
            if ((sg3Var != null ? sg3Var.b : 1) != 3) {
                return false;
            }
        }
        return true;
    }

    public final void d(boolean z, boolean z2) {
        CheckBox checkBox = this.j;
        checkBox.setEnabled(false);
        this.e.setEnabled(false);
        checkBox.setChecked(z);
        if (z) {
            this.f.setVisibility(4);
            this.g.setVisibility(0);
        }
        if (z2) {
            this.n.a(z ? this.l : 0, this.i);
        }
    }
}
