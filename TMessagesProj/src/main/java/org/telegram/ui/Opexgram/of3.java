package org.telegram.ui.Opexgram;

import androidx.mediarouter.app.kf3;
import androidx.mediarouter.app.uf3;

import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public final class of3 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ HashMap b;
    public final /* synthetic */ uf3 c;

    public of3(uf3 uf3Var, HashMap hashMap, HashMap hashMap2) {
        this.c = uf3Var;
        this.a = hashMap;
        this.b = hashMap2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        HashMap hashMap;
        HashMap hashMap2;
        fq4 fq4Var;
        ch3 ch3Var;
        uf3 uf3Var = this.c;
        uf3Var.P.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        HashSet hashSet = uf3Var.S;
        if (hashSet == null || uf3Var.T == null) {
            return;
        }
        int size = hashSet.size() - uf3Var.T.size();
        boolean z = true;
        kf3 kf3Var = new kf3(uf3Var, (byte) 1);
        int firstVisiblePosition = uf3Var.P.getFirstVisiblePosition();
        int i = 0;
        boolean z2 = false;
        while (true) {
            int childCount = uf3Var.P.getChildCount();
            hashMap = this.a;
            hashMap2 = this.b;
            if (i >= childCount) {
                break;
            }
            View childAt = uf3Var.P.getChildAt(i);
            ch3 ch3Var2 = (ch3) uf3Var.Q.getItem(firstVisiblePosition + i);
            Rect rect = (Rect) hashMap.get(ch3Var2);
            int top = childAt.getTop();
            int i2 = rect != null ? rect.top : (uf3Var.Z * size) + top;
            AnimationSet animationSet = new AnimationSet(z);
            HashSet hashSet2 = uf3Var.S;
            if (hashSet2 == null || !hashSet2.contains(ch3Var2)) {
                ch3Var = ch3Var2;
            } else {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 0.0f);
                ch3Var = ch3Var2;
                alphaAnimation.setDuration(uf3Var.t0);
                animationSet.addAnimation(alphaAnimation);
                i2 = top;
            }
            TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, i2 - top, 0.0f);
            translateAnimation.setDuration(uf3Var.s0);
            animationSet.addAnimation(translateAnimation);
            z = true;
            animationSet.setFillAfter(true);
            animationSet.setFillEnabled(true);
            animationSet.setInterpolator(uf3Var.v0);
            if (!z2) {
                animationSet.setAnimationListener(kf3Var);
                z2 = true;
            }
            childAt.clearAnimation();
            childAt.startAnimation(animationSet);
            ch3 ch3Var3 = ch3Var;
            hashMap.remove(ch3Var3);
            hashMap2.remove(ch3Var3);
            i++;
        }
        for (Object o : hashMap2.entrySet()) {
            Map.Entry entry = (Map.Entry) o;
            ch3 ch3Var4 = (ch3) entry.getKey();
            BitmapDrawable bitmapDrawable = (BitmapDrawable) entry.getValue();
            Rect rect2 = (Rect) hashMap.get(ch3Var4);
            if (uf3Var.T.contains(ch3Var4)) {
                fq4Var = new fq4(bitmapDrawable, rect2);
                fq4Var.h = 0.0f;
                fq4Var.e = uf3Var.u0;
                fq4Var.d = uf3Var.v0;
            } else {
                int i3 = uf3Var.Z * size;
                fq4 fq4Var2 = new fq4(bitmapDrawable, rect2);
                fq4Var2.g = i3;
                fq4Var2.e = uf3Var.s0;
                fq4Var2.d = uf3Var.v0;
                fq4Var2.l = new pr1(uf3Var, ch3Var4, false, (byte) 16);
                uf3Var.U.add(ch3Var4);
                fq4Var = fq4Var2;
            }
            uf3Var.P.a.add(fq4Var);
        }
    }
}
