package androidx.mediarouter.app;

import org.telegram.ui.Opexgram.pv8;
import org.telegram.ui.Opexgram.cw0;
import org.telegram.ui.Opexgram.eh3;
import org.telegram.ui.Opexgram.ch3;
import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;
import java.util.HashSet;

public final class tf3 extends ArrayAdapter {
    public final float a;
    public final /* synthetic */ uf3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf3(uf3 uf3Var, Context context, ArrayList arrayList) {
        super(context, 0, arrayList);
        this.b = uf3Var;
        this.a = pv8.c(context);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        uf3 uf3Var = this.b;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(2131492931, viewGroup, false);
        } else {
            uf3.m(uf3Var.Z, (LinearLayout) view.findViewById(2131296735));
            View findViewById = view.findViewById(2131296577);
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            int i2 = uf3Var.Y;
            layoutParams.width = i2;
            layoutParams.height = i2;
            findViewById.setLayoutParams(layoutParams);
        }
        ch3 ch3Var = (ch3) getItem(i);
        if (ch3Var != null) {
            boolean z = ch3Var.g;
            TextView textView = (TextView) view.findViewById(2131296566);
            textView.setEnabled(z);
            textView.setText(ch3Var.d);
            MediaRouteVolumeSlider mediaRouteVolumeSlider = (MediaRouteVolumeSlider) view.findViewById(2131296578);
            Context context = viewGroup.getContext();
            OverlayListView overlayListView = uf3Var.P;
            int b = pv8.b(context);
            if (Color.alpha(b) != 255) {
                b = cw0.k(b, ((Integer) overlayListView.getTag()).intValue());
            }
            mediaRouteVolumeSlider.setColor(b, b);
            mediaRouteVolumeSlider.setTag(ch3Var);
            uf3Var.c0.put(ch3Var, mediaRouteVolumeSlider);
            mediaRouteVolumeSlider.setHideThumb(!z);
            mediaRouteVolumeSlider.setEnabled(z);
            if (z) {
                if (uf3Var.J) {
                    if (((!ch3Var.e() || eh3.g()) ? ch3Var.o : 0) == 1) {
                        mediaRouteVolumeSlider.setMax(ch3Var.q);
                        mediaRouteVolumeSlider.setProgress(ch3Var.p);
                        mediaRouteVolumeSlider.setOnSeekBarChangeListener(uf3Var.W);
                    }
                }
                mediaRouteVolumeSlider.setMax(100);
                mediaRouteVolumeSlider.setProgress(100);
                mediaRouteVolumeSlider.setEnabled(false);
            }
            ((ImageView) view.findViewById(2131296577)).setAlpha(z ? 255 : (int) (this.a * 255.0f));
            ((LinearLayout) view.findViewById(2131296735)).setVisibility(uf3Var.U.contains(ch3Var) ? 4 : 0);
            HashSet hashSet = uf3Var.S;
            if (hashSet != null && hashSet.contains(ch3Var)) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                alphaAnimation.setDuration(0L);
                alphaAnimation.setFillEnabled(true);
                alphaAnimation.setFillAfter(true);
                view.clearAnimation();
                view.startAnimation(alphaAnimation);
            }
        }
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return false;
    }
}
