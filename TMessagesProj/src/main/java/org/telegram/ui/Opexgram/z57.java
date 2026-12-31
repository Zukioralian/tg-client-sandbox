package org.telegram.ui.Opexgram;

import org.telegram.ui.WidgetConformanceActivity;

/* loaded from: classes4.dex */
public final /* synthetic */ class z57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WidgetConformanceActivity b;

    public /* synthetic */ z57(WidgetConformanceActivity widgetConformanceActivity, byte b) {
        this.a = b;
        this.b = widgetConformanceActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        WidgetConformanceActivity widgetConformanceActivity = this.b;
        switch (b) {
            case 0:
                WidgetConformanceActivity.e(widgetConformanceActivity);
                break;
            default:
                WidgetConformanceActivity.d(widgetConformanceActivity);
                break;
        }
    }
}
