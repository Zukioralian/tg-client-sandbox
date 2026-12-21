package org.telegram.ui.Opexgram;

import androidx.mediarouter.app.uf3;
import android.app.PendingIntent;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;

public final class pf3 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf3 b;

    public /* synthetic */ pf3(uf3 uf3Var, byte b) {
        this.a = b;
        this.b = uf3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        uf3 uf3Var = this.b;
        switch (b) {
            case 0:
                Context context = uf3Var.n;
                AccessibilityManager accessibilityManager = uf3Var.y0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != 2131296555) {
                        if (id == 2131296553) {
                            uf3Var.dismiss();
                            break;
                        }
                    } else {
                        pr1 pr1Var = uf3Var.d0;
                        if (pr1Var != null && (playbackStateCompat = uf3Var.f0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    pr1Var.I().a.pause();
                                    i = 2131689654;
                                } else if ((j & 1) != 0) {
                                    pr1Var.I().a.stop();
                                    i = 2131689656;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                pr1Var.I().a.play();
                                i = 2131689655;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(16384);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(pf3.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (uf3Var.l.g()) {
                        eh3 eh3Var = uf3Var.f;
                        int i2 = id == 16908313 ? 2 : 1;
                        eh3Var.getClass();
                        eh3.j(i2);
                    }
                    uf3Var.dismiss();
                    break;
                }
                break;
            case 1:
                uf3Var.dismiss();
                break;
            case 2:
                pr1 pr1Var2 = uf3Var.d0;
                if (pr1Var2 != null && (sessionActivity = ((a) pr1Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        uf3Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = uf3Var.p0;
                uf3Var.p0 = !z;
                if (!z) {
                    uf3Var.P.setVisibility(0);
                }
                uf3Var.v0 = uf3Var.p0 ? uf3Var.w0 : uf3Var.x0;
                uf3Var.r(true);
                break;
        }
    }
}
