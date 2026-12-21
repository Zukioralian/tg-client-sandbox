package org.telegram.ui.Opexgram;
import android.content.pm.ShortcutManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.GenericProvider;
import org.telegram.messenger.SharedConfig;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.SearchTagsList;
import org.telegram.ui.Components.SearchViewPager;
import org.telegram.ui.Components.SenderSelectView;
import org.telegram.ui.Components.ShareAlert;
import org.telegram.ui.Components.SharedMediaLayout;
import org.telegram.ui.Components.SimpleFloatPropertyCompat;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

public final /* synthetic */ class fi5 implements NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativePointerRunnable, li5, m01, AlertDialog.OnButtonClickListener, SimpleFloatPropertyCompat.Getter, SimpleFloatPropertyCompat.Setter, GenericProvider {
    public final /* synthetic */ byte a;

    public /* synthetic */ fi5(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ ShortcutManager a(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class b() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void d(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    public static /* synthetic */ void e(Throwable th) {
        throw new IllegalStateException(th);
    }

    public final void accept(Object obj) {
        ((ej5) obj).b.release();
    }

    public final Object apply(Object obj) {
        Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
        try {
            ArrayList arrayList = new ArrayList();
            while (rawQuery.moveToNext()) {
                di a = zr.a();
                a.V(rawQuery.getString(1));
                a.d = p05.b(rawQuery.getInt(2));
                String string = rawQuery.getString(3);
                a.c = string == null ? null : Base64.decode(string, 0);
                arrayList.add(a.p());
            }
            return arrayList;
        } finally {
            rawQuery.close();
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        RtpParameters lambda$getParameters$5;
        List lambda$getStreams$3;
        RtpTransceiver.RtpTransceiverDirection lambda$getCurrentDirection$4;
        String lambda$getMid$1;
        Boolean lambda$isStopped$2;
        RtpTransceiver.RtpTransceiverDirection lambda$getDirection$3;
        MediaStreamTrack.MediaType lambda$getMediaType$0;
        switch (this.a) {
            case 0:
                lambda$getParameters$5 = RtpSender.lambda$getParameters$5(j);
                return lambda$getParameters$5;
            case 1:
                lambda$getStreams$3 = RtpSender.lambda$getStreams$3(j);
                return lambda$getStreams$3;
            case 2:
                lambda$getCurrentDirection$4 = RtpTransceiver.lambda$getCurrentDirection$4(j);
                return lambda$getCurrentDirection$4;
            case 3:
            case 6:
            default:
                lambda$getMediaType$0 = RtpTransceiver.lambda$getMediaType$0(j);
                return lambda$getMediaType$0;
            case 4:
                lambda$getMid$1 = RtpTransceiver.lambda$getMid$1(j);
                return lambda$getMid$1;
            case 5:
                lambda$isStopped$2 = RtpTransceiver.lambda$isStopped$2(j);
                return lambda$isStopped$2;
            case 7:
                lambda$getDirection$3 = RtpTransceiver.lambda$getDirection$3(j);
                return lambda$getDirection$3;
        }
    }

    public final float get(Object obj) {
        return SenderSelectView.b((SenderSelectView) obj);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        switch (this.a) {
            case 13:
                SearchTagsList.d(alertDialog, i);
                break;
            case 14:
                SearchViewPager.v(alertDialog, i);
                break;
            case 21:
                SharedConfig.e(alertDialog, i);
                break;
            case 22:
                SharedMediaLayout.A(alertDialog, i);
                break;
            case 23:
                SharedMediaLayout.j(alertDialog, i);
                break;
            default:
                SharedMediaLayout.n(alertDialog, i);
                break;
        }
    }

    public final Object provide(Object obj) {
        Integer num = (Integer) obj;
        switch (this.a) {
            case 17:
                return ShareAlert.z0(num);
            case 18:
                return ShareAlert.O0(num);
            default:
                return ShareAlert.P0(num);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        switch (this.a) {
            case 3:
                RtpTransceiver.lambda$stop$6(j);
                break;
            case 6:
                RtpTransceiver.lambda$stopInternal$8(j);
                break;
            default:
                RtpTransceiver.lambda$stopStandard$9(j);
                break;
        }
    }

    public final void set(Object obj, float f) {
        SenderSelectView.a((SenderSelectView) obj, f);
    }
}
