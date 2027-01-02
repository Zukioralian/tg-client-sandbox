package org.telegram.ui.Opexgram;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.MediaSessionCompat.Token;
import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.RemoteException;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

public class a {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final MediaSessionCompat.Token e;

    public a(Context context, MediaSessionCompat.Token mediaSessionCompat$Token) {
        this.e = mediaSessionCompat$Token;
        MediaController mediaController = new MediaController(context, (MediaSession.Token) mediaSessionCompat$Token.b);
        this.a = mediaController;
        if (mediaSessionCompat$Token.a() == null) {
            MediaControllerCompat.MediaControllerImplApi21.ExtraBinderRequestResultReceiver extraBinderRequestResultReceiver = new MediaControllerCompat.MediaControllerImplApi21.ExtraBinderRequestResultReceiver(null);
            extraBinderRequestResultReceiver.a = new WeakReference(this);
            mediaController.sendCommand("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, extraBinderRequestResultReceiver);
        }
    }

    public final void a() {
        MediaSessionCompat.Token mediaSessionCompat$Token = this.e;
        if (mediaSessionCompat$Token.a() == null) {
            return;
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            rf3 rf3Var = (rf3) obj;
            ba3 ba3Var = new ba3(rf3Var);
            this.d.put(rf3Var, ba3Var);
            rf3Var.c = ba3Var;
            try { if (false) OpexgramThrow.declare(RemoteException.class);
                mediaSessionCompat$Token.a().l(ba3Var);
                rf3Var.e(13, null, null);
            } catch (RemoteException e) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
            }
        }
        arrayList.clear();
    }

    public final void b(rf3 rf3Var) {
        this.a.unregisterCallback(rf3Var.a);
        synchronized (this.b) {
            if (this.e.a() != null) {
                try { if (false) OpexgramThrow.declare(RemoteException.class);
                    ba3 ba3Var = (ba3) this.d.remove(rf3Var);
                    if (ba3Var != null) {
                        rf3Var.c = null;
                        this.e.a().k(ba3Var);
                    }
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in unregisterCallback.", e);
                }
            } else {
                this.c.remove(rf3Var);
            }
        }
    }
}
