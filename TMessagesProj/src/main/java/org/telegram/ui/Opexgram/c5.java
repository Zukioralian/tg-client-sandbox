package org.telegram.ui.Opexgram;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionBarOverlayLayout;

public final class c5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.b;
                actionBarOverlayLayout.I = null;
                actionBarOverlayLayout.r = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.I = null;
                actionBarOverlayLayout.r = false;
                break;
            case 1:
                qn3 qn3Var = (qn3) obj;
                qn3Var.q = null;
                qn3Var.l = 0.0f;
                qn3Var.m = 0.0f;
                qn3Var.n = 0.0f;
                qn3Var.o = 0.0f;
                qn3Var.p = 0.0f;
                qn3Var.c = null;
                ViewGroup viewGroup = qn3Var.d;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 2:
                mi4 mi4Var = (mi4) obj;
                mi4Var.r = null;
                mi4Var.s = 0.0f;
                mi4Var.c();
                Bitmap bitmap = mi4Var.p;
                if (bitmap != null) {
                    bitmap.recycle();
                    mi4Var.p = null;
                    break;
                }
                break;
            case 3:
                ti4 ti4Var = (ti4) obj;
                if (ti4Var.d == animator) {
                    ti4Var.d = null;
                    ti4Var.c();
                    break;
                }
                break;
            case 4:
                dl4 dl4Var = (dl4) obj;
                dl4Var.f = null;
                if (!dl4Var.p) {
                    dl4Var.setIndeterminate(false);
                    break;
                }
                break;
            case 5:
                ol4 ol4Var = (ol4) obj;
                ol4Var.d = false;
                ll4 ll4Var = ol4Var.b;
                if (ll4Var != null && !ol4Var.c) {
                    ll4Var.setVisibility(4);
                    break;
                }
                break;
            case 6:
                vm4 vm4Var = (vm4) obj;
                if (vm4Var.p == animator) {
                    vm4Var.p = null;
                    vm4Var.h();
                    break;
                }
                break;
            default:
                wo4 wo4Var = (wo4) obj;
                if (wo4Var.b == animator) {
                    wo4Var.b = null;
                    wo4Var.d = 0.0f;
                    wo4Var.a.setPeek(0.0f);
                    break;
                }
                break;
        }
    }
}
