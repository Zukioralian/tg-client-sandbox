package org.telegram.ui.Opexgram;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.view.KeyEvent;
import java.util.Objects;
import java.util.concurrent.Executor;

public final class ad extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ad(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bd bdVar = (bd) obj;
                bdVar.c.execute(new zc(bdVar, (byte) 2));
                break;
            case 1:
                ((vd1) obj).i();
                break;
            case 2:
                lm lmVar = (lm) obj;
                if (!isInitialStickyBroadcast()) {
                    lmVar.b(im.b(context, intent, lmVar.j, lmVar.i, lmVar.a()));
                    break;
                }
                break;
            case 3:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((if3) obj).dismiss();
                    break;
                }
                break;
            case 4:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = j98.a(intent)) != null) {
                    ((ca3) ((zd7) ((pj3) obj).o.c).a).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 5:
                ((Executor) ((z11) obj).b).execute(new xt3(this, context, (byte) 8));
                break;
            case 6:
                ((vf1) obj).c();
                break;
            default:
                try {
                    ((IntentSender) obj).sendIntent(context, 0, null, null, null);
                    break;
                } catch (IntentSender.SendIntentException unused) {
                    return;
                }
        }
    }
}
