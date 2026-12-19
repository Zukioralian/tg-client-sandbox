package org.telegram.ui.Opexgram;

import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.Utilities;

public final class ni4 implements Utilities.Callback {
    public final byte a;
    public final oi4 b;

    public ni4(oi4 oi4Var, byte b) {
        this.a = b;
        this.b = oi4Var;
    }

    @Override
    public final void run(Object obj) {
        int intValue = ((Integer) obj).intValue();
        switch (this.a) {
            case 0:
                if (intValue != g73.g()) {
                    SharedConfig.setMd3NavigationStyle(intValue);
                    this.b.f();
                    break;
                }
                break;
            case 1:
                int b = uf4.b(intValue, 0, 28);
                uf4.z(b, "main_tabs_radius");
                if (this.b.a != null) {
                    this.b.a.a();
                }
                NotificationCenter.getGlobalInstance().postNotificationName(NotificationCenter.mainTabsAppearanceChanged, new Object[0]);
                break;
            default:
                uf4.t(obj, "main_tabs_fab_shape");
                uf4.e();
                this.b.f();
                break;
        }
    }
}
