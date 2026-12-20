package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Build;
import java.util.Collections;
import java.util.List;

public class ProfileInstallerInitializer implements rk2 {
    @Override // rk2
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // rk2
    public final Object b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new cp9((byte) 20);
        }
        k35.a(new xb0(this, context.getApplicationContext()));
        return new cp9((byte) 20);
    }
}
