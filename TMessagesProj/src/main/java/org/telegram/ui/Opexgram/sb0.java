package org.telegram.ui.Opexgram;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ChannelAdminLogActivity;

public final class sb0 implements Runnable {
    public final ChannelAdminLogActivity a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final View e;
    public final float f;
    public final float h;

    public sb0(ChannelAdminLogActivity channelAdminLogActivity, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, View view, float f, float f2) {
        this.a = channelAdminLogActivity;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = arrayList3;
        this.e = view;
        this.f = f;
        this.h = f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChannelAdminLogActivity.q(this.a, this.b, this.c, this.d, this.e, this.f, this.h);
    }
}
