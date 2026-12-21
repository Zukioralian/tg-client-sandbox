package org.telegram.ui.Opexgram;

import androidx.mediarouter.app.kf3;
import androidx.mediarouter.app.uf3;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;

public final class qg implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qg(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        byte b2 = 0;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                bh bhVar = (bh) obj;
                if (!bhVar.getInternalPopup().a()) {
                    bhVar.f.m(sg.b(bhVar), sg.a(bhVar));
                }
                ViewTreeObserver viewTreeObserver = bhVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    rg.a(viewTreeObserver, this);
                    break;
                }
                break;
            case 1:
                yg ygVar = (yg) obj;
                bh bhVar2 = ygVar.S;
                WeakHashMap weakHashMap = mw6.a;
                if (!bhVar2.isAttachedToWindow() || !bhVar2.getGlobalVisibleRect(ygVar.Q)) {
                    ygVar.dismiss();
                    break;
                } else {
                    ygVar.r();
                    ygVar.e();
                    break;
                }
                break;
            case 2:
                ma0 ma0Var = (ma0) obj;
                ArrayList arrayList = ma0Var.l;
                if (ma0Var.a() && arrayList.size() > 0 && !((la0) arrayList.get(0)).a.J) {
                    View view = ma0Var.w;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (b2 < size) {
                            ((la0) arrayList.get(b2)).a.e();
                            b2++;
                        }
                        break;
                    } else {
                        ma0Var.dismiss();
                        break;
                    }
                }
                break;
            case 3:
                uf3 uf3Var = (uf3) obj;
                uf3Var.P.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                HashSet hashSet = uf3Var.S;
                if (hashSet != null && hashSet.size() != 0) {
                    kf3 kf3Var = new kf3(uf3Var, b2);
                    int firstVisiblePosition = uf3Var.P.getFirstVisiblePosition();
                    boolean z = false;
                    while (i < uf3Var.P.getChildCount()) {
                        View childAt = uf3Var.P.getChildAt(i);
                        if (uf3Var.S.contains((ch3) uf3Var.Q.getItem(firstVisiblePosition + i))) {
                            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation.setDuration(uf3Var.t0);
                            alphaAnimation.setFillEnabled(true);
                            alphaAnimation.setFillAfter(true);
                            z = z;
                            if (!z) {
                                alphaAnimation.setAnimationListener(kf3Var);
                                z = true;
                            }
                            childAt.clearAnimation();
                            childAt.startAnimation(alphaAnimation);
                        }
                        i++;
                        z = z;
                    }
                    break;
                } else {
                    uf3Var.i(true);
                    break;
                }
            default:
                az5 az5Var = (az5) obj;
                rm3 rm3Var = az5Var.l;
                if (az5Var.a() && !rm3Var.J) {
                    View view2 = az5Var.t;
                    if (view2 != null && view2.isShown()) {
                        rm3Var.e();
                        break;
                    } else {
                        az5Var.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
