package org.telegram.ui.Opexgram;
import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeProvider;

public class q3 {
    public final AccessibilityNodeProvider a;

    public q3() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.a = new p3(this);
        } else {
            this.a = new o3(this);
        }
    }

    public n3 a(int i) {
        return null;
    }

    public n3 b(int i) {
        return null;
    }

    public boolean c(int i, int i2, Bundle bundle) {
        return false;
    }

    public q3(AccessibilityNodeProvider accessibilityNodeProvider) {
        this.a = accessibilityNodeProvider;
    }
}
