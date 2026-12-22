package org.telegram.ui.Opexgram;
import android.util.Log;
import org.telegram.utils.twidget.WidgetAttackRunner;
import org.telegram.utils.twidget.WidgetBootRunner;
import org.telegram.utils.twidget.WidgetConformanceRunner;
import org.telegram.utils.twidget.WidgetStressRunner;

public final class y57 implements Runnable {
    public final byte a;
    public final Object b;

    public y57(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WidgetBootRunner) obj).run();
                break;
            case 1:
                ((WidgetStressRunner) obj).run();
                break;
            case 2:
                ((WidgetAttackRunner) obj).run();
                break;
            case 3:
                ((WidgetConformanceRunner) obj).run();
                break;
            case 4:
                a87 a87Var = (a87) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + a87Var.a.getAction() + " finishing.");
                a87Var.b.trySetResult((Object) null);
                break;
            default:
                ir5 ir5Var = (ir5) obj;
                ((ni5) ir5Var.e).f(new z77(ir5Var));
                break;
        }
    }
}
