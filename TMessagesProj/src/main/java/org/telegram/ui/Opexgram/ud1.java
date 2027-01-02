package org.telegram.ui.Opexgram;
import android.content.IntentFilter;





import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

public final class ud1 extends vd1 {
    public boolean c;
    public ud1(nx5 nx5Var, e90 e90Var) {
        super(nx5Var, e90Var);
    }

    public boolean d;
    public pr1 e;

    public final pr1 k(Context context) {
        Animation loadAnimation = null;
        pr1 pr1Var;
        if (this.d) {
            return this.e;
        }
        nx5 nx5Var = (nx5) this.a;
        m12 m12Var = nx5Var.c;
        boolean z = false;
        boolean z2 = nx5Var.a == 2;
        boolean z3 = this.c;
        int nextTransition = m12Var.getNextTransition();
        int popEnterAnim = z3 ? z2 ? m12Var.getPopEnterAnim() : m12Var.getPopExitAnim() : z2 ? m12Var.getEnterAnim() : m12Var.getExitAnim();
        m12Var.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = m12Var.mContainer;
        pr1 pr1Var2 = null;
        if (viewGroup != null && viewGroup.getTag(2131296734) != null) {
            m12Var.mContainer.setTag(2131296734, null);
        }
        ViewGroup viewGroup2 = m12Var.mContainer;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animation onCreateAnimation = m12Var.onCreateAnimation(nextTransition, z2, popEnterAnim);
            byte b = 8;
            if (onCreateAnimation != null) {
                pr1Var2 = new pr1(b, onCreateAnimation, z);
            } else {
                Animator onCreateAnimator = m12Var.onCreateAnimator(nextTransition, z2, popEnterAnim);
                if (onCreateAnimator != null) {
                    pr1Var2 = new pr1(onCreateAnimator, b);
                } else {
                    if (popEnterAnim == 0 && nextTransition != 0) {
                        popEnterAnim = nextTransition != 4097 ? nextTransition != 8194 ? nextTransition != 8197 ? nextTransition != 4099 ? nextTransition != 4100 ? -1 : z2 ? ko8.a(context, R.attr.activityOpenEnterAnimation) : ko8.a(context, R.attr.activityOpenExitAnimation) : z2 ? 2130837506 : 2130837507 : z2 ? ko8.a(context, R.attr.activityCloseEnterAnimation) : ko8.a(context, R.attr.activityCloseExitAnimation) : z2 ? 2130837504 : 2130837505 : z2 ? 2130837508 : 2130837509;
                    }
                    if (popEnterAnim != 0) {
                        boolean equals = "anim".equals(context.getResources().getResourceTypeName(popEnterAnim));
                        try {
                            if (equals) {
                                try {
                                    loadAnimation = AnimationUtils.loadAnimation(context, popEnterAnim);
                                } catch (Resources.NotFoundException e) {
                                    throw e;
                                } catch (RuntimeException unused) {
                                }
                                if (loadAnimation != null) {
                                    pr1Var = new pr1(b, loadAnimation, z);
                                    pr1Var2 = pr1Var;
                                }
                            }
                            Animator loadAnimator = AnimatorInflater.loadAnimator(context, popEnterAnim);
                            if (loadAnimator != null) {
                                pr1Var = new pr1(loadAnimator, b);
                                pr1Var2 = pr1Var;
                            }
                        } catch (RuntimeException e2) {
                            if (equals) {
                                throw e2;
                            }
                            Animation loadAnimation2 = AnimationUtils.loadAnimation(context, popEnterAnim);
                            if (loadAnimation2 != null) {
                                pr1Var2 = new pr1(b, loadAnimation2, z);
                            }
                        }
                    }
                }
            }
        }
        this.e = pr1Var2;
        this.d = true;
        return pr1Var2;
    }

    @Override // vd1
    public final android.content.IntentFilter e() {
        throw new AbstractMethodError();
    }

    @Override // vd1
    public final int f() {
        throw new AbstractMethodError();
    }

    @Override // vd1
    public final void i() {
        throw new AbstractMethodError();
    }
}
