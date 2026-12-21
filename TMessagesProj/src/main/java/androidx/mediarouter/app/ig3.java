package androidx.mediarouter.app;

import org.telegram.ui.Opexgram.ev7;
import org.telegram.ui.Opexgram.pv8;

import org.telegram.ui.Opexgram.ch3;
import org.telegram.ui.Opexgram.qg3;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageButton;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import java.util.HashMap;

public abstract class ig3 extends RecyclerView.ViewHolder {
    public ch3 a;
    public final ImageButton b;
    public final MediaRouteVolumeSlider c;
    public final /* synthetic */ qg3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig3(qg3 qg3Var, View view, ImageButton imageButton, MediaRouteVolumeSlider mediaRouteVolumeSlider) {
        super(view);
        int color;
        int color2;
        this.d = qg3Var;
        this.b = imageButton;
        this.c = mediaRouteVolumeSlider;
        Context context = qg3Var.t;
        Drawable a = ev7.a(context, 2131232006);
        if (pv8.h(context)) {
            a.setTint(context.getColor(2131099765));
        }
        imageButton.setImageDrawable(a);
        if (pv8.h(context)) {
            color = context.getColor(2131099757);
            color2 = context.getColor(2131099755);
        } else {
            color = context.getColor(2131099756);
            color2 = context.getColor(2131099754);
        }
        mediaRouteVolumeSlider.setColor(color, color2);
    }

    public final void a(ch3 ch3Var) {
        this.a = ch3Var;
        int i = ch3Var.p;
        boolean z = i == 0;
        ImageButton imageButton = this.b;
        imageButton.setActivated(z);
        imageButton.setOnClickListener(new j4(this, (byte) 3));
        ch3 ch3Var2 = this.a;
        MediaRouteVolumeSlider mediaRouteVolumeSlider = this.c;
        mediaRouteVolumeSlider.setTag(ch3Var2);
        mediaRouteVolumeSlider.setMax(ch3Var.q);
        mediaRouteVolumeSlider.setProgress(i);
        mediaRouteVolumeSlider.setOnSeekBarChangeListener(this.d.F);
    }

    public final void b(boolean z) {
        ImageButton imageButton = this.b;
        if (imageButton.isActivated() == z) {
            return;
        }
        imageButton.setActivated(z);
        HashMap hashMap = this.d.I;
        if (z) {
            hashMap.put(this.a.c, Integer.valueOf(this.c.getProgress()));
        } else {
            hashMap.remove(this.a.c);
        }
    }
}
