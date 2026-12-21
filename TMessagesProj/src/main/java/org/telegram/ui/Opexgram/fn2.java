package org.telegram.ui.Opexgram;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import com.google.android.gms.vision.clearcut.VisionClearcutLogger;

public final class fn2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public fn2(mn2 mn2Var, kn2 kn2Var, int i) {
        this.a = (byte) 0;
        this.d = mn2Var;
        this.c = kn2Var;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e6 e6Var;
        VisionClearcutLogger visionClearcutLogger;
        switch (this.a) {
            case 0:
                kn2 kn2Var = (kn2) this.c;
                mn2 mn2Var = (mn2) this.d;
                RecyclerView recyclerView = mn2Var.mRecyclerView;
                if (recyclerView == null || !recyclerView.isAttachedToWindow()) {
                    return;
                }
                boolean z = kn2Var.r;
                RecyclerView.ViewHolder qVar = kn2Var.e;
                if (z || qVar.getAdapterPosition() == -1) {
                    return;
                }
                RecyclerView.ItemAnimator itemAnimator = mn2Var.mRecyclerView.getItemAnimator();
                if ((itemAnimator == null || !itemAnimator.isRunning(null)) && !mn2Var.hasRunningRecoverAnim()) {
                    mn2Var.mCallback.onSwiped(qVar, this.b);
                    return;
                } else {
                    mn2Var.mRecyclerView.post(this);
                    return;
                }
            case 1:
                ((TextView) this.c).setTypeface((Typeface) this.d, this.b);
                return;
            case 2:
                ay0 ay0Var = (ay0) this.d;
                int i = this.b;
                Object obj = ((zd7) this.c).a;
                String str = (String) ay0Var.b.get(Integer.valueOf(i));
                if (str != null) {
                    k6 k6Var = (k6) ay0Var.f.get(str);
                    if (k6Var == null || (e6Var = k6Var.a) == null) {
                        ay0Var.h.remove(str);
                        ay0Var.g.put(str, obj);
                        return;
                    } else {
                        if (ay0Var.e.remove(str)) {
                            e6Var.e(obj);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 3:
                ((ay0) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 4:
                visionClearcutLogger = ((DynamiteClearcutLogger) this.d).zzc;
                visionClearcutLogger.zza(this.b, (rb8) this.c);
                return;
            default:
                bm7 bm7Var = (bm7) this.c;
                wg3 wg3Var = (wg3) this.d;
                int i2 = this.b;
                synchronized (bm7Var.d) {
                    bm7Var.s(wg3Var, i2);
                }
                return;
        }
    }

    public /* synthetic */ fn2(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public /* synthetic */ fn2(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
