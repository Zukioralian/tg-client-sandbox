package org.telegram.ui.Opexgram;

import androidx.core.graphics.Insets;
import org.telegram.ui.Components.inset.WindowInsetsProvider;

public final class wv3 implements WindowInsetsProvider, jl1, g44, pu0 {
    public static wv3 v = new wv3((byte) 20);
    public final /* synthetic */ byte a;

    public /* synthetic */ wv3(byte b2) {
        this.a = b2;
    }

    @Override
    public Object J() {
        return new java.util.TreeMap();
    }
    @Override
    public void a() {
    }

    @Override
    public dl1 d(gl1 gl1Var, t02 t02Var) {
        if (t02Var.x == null) {
            return null;
        }
        return new zp1(new cl1(0x1771, new Exception()));
    }

    @Override
    public il1 e(gl1 gl1Var, t02 t02Var) {
        return il1.k;
    }

    @Override
    public void g(android.os.Looper looper, ey4 ey4Var) {
    }

    @Override
    public int h(t02 t02Var) {
        return t02Var.x != null ? 1 : 0;
    }

    @Override
    public long f() {
        return 0L;
    }
    @Override
    public void release() {
    }
    @Override
    public float getAnimatedMaxBottomInset() {
        return 0.0f;
    }

    @Override
    public float getAnimatedImeBottomInset() {
        return 0.0f;
    }

    @Override
    public float getAnimatedKeyboardVisibility() {
        return 0.0f;
    }

    @Override
    public int getCurrentMaxBottomInset() {
        return 0;
    }

    @Override
    public Insets getInsets(int type) {
        return Insets.NONE;
    }

    @Override
    public int getCurrentNavigationBarInset() {
        return 0;
    }

    @Override
    public boolean inAppViewIsVisible() {
        return false;
    }

    @Override
    public int getInAppKeyboardRecommendedViewHeight() {
        return 0;
    }
}
