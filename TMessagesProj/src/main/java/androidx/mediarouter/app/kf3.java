package androidx.mediarouter.app;

import org.telegram.ui.Opexgram.fq4;
import org.telegram.ui.Opexgram.qg3;
import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

public final class kf3 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kf3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((uf3) obj).i(true);
                break;
            case 1:
                break;
            default:
                qg3 qg3Var = ((og3) obj).p;
                qg3Var.J = false;
                qg3Var.m();
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        byte b = this.a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                break;
            case 1:
                uf3 uf3Var = (uf3) obj;
                OverlayListView overlayListView = uf3Var.P;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    fq4 fq4Var = (fq4) obj2;
                    if (!fq4Var.j) {
                        fq4Var.i = overlayListView.getDrawingTime();
                        fq4Var.j = true;
                    }
                }
                uf3Var.P.postDelayed(uf3Var.z0, uf3Var.s0);
                break;
            default:
                ((og3) obj).p.J = true;
                break;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }

    private final void e(Animation animation) {
    }
}
