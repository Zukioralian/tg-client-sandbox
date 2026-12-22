package android.support.v4.media.session;
import org.telegram.ui.Opexgram.qr4;
import org.telegram.ui.Opexgram.rh2;
import org.telegram.ui.Opexgram.th2;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;

import java.lang.ref.WeakReference;

public class MediaControllerCompat {
    private final org.telegram.ui.Opexgram.pr1 impl;

    public MediaControllerCompat(org.telegram.ui.Opexgram.pr1 pr1Var) {
        this.impl = pr1Var;
    }

    public MediaControllerCompat(android.content.Context context, MediaSessionCompat.Token token) {
        this.impl = new org.telegram.ui.Opexgram.pr1(context, token);
    }

    public b getTransportControls() {
        return this.impl.I();
    }

    public static class MediaControllerImplApi21 {

        public static class ExtraBinderRequestResultReceiver extends ResultReceiver {
            public WeakReference a;

            public ExtraBinderRequestResultReceiver(Handler handler) {
                super(handler);
            }

            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int i, Bundle bundle) {
                th2 th2Var;
                a aVar = (a) this.a.get();
                if (aVar == null || bundle == null) {
                    return;
                }
                synchronized (aVar.b) {
                    MediaSessionCompat.Token mediaSessionCompat$Token = aVar.e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i2 = d.b;
                    if (binder == null) {
                        th2Var = null;
                    } else {
                        IInterface queryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (queryLocalInterface == null || !(queryLocalInterface instanceof th2)) {
                            rh2 rh2Var = new rh2();
                            rh2Var.a = binder;
                            th2Var = rh2Var;
                        } else {
                            th2Var = (th2) queryLocalInterface;
                        }
                    }
                    mediaSessionCompat$Token.b(th2Var);
                    aVar.e.c(qr4.b(bundle));
                    aVar.a();
                }
            }
        }
    }
}
