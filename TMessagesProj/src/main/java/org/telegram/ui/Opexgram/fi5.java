package org.telegram.ui.Opexgram;
import android.content.pm.ShortcutManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.GenericProvider;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.SenderSelectView;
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
        RtpParameters opex_lambda$getParameters$5;
        List opex_lambda$getStreams$3;
        RtpTransceiver.RtpTransceiverDirection opex_lambda$getCurrentDirection$4;
        String opex_lambda$getMid$1;
        Boolean opex_lambda$isStopped$2;
        RtpTransceiver.RtpTransceiverDirection opex_lambda$getDirection$3;
        MediaStreamTrack.MediaType opex_lambda$getMediaType$0;
        switch (this.a) {
            case 0:
                opex_lambda$getParameters$5 = RtpSender.opexGetParameters(j);
                return opex_lambda$getParameters$5;
            case 1:
                opex_lambda$getStreams$3 = RtpSender.opexGetStreams(j);
                return opex_lambda$getStreams$3;
            case 2:
                opex_lambda$getCurrentDirection$4 = RtpTransceiver.opexGetCurrentDirection(j);
                return opex_lambda$getCurrentDirection$4;
            case 3:
            case 6:
            default:
                opex_lambda$getMediaType$0 = RtpTransceiver.opexGetMediaType(j);
                return opex_lambda$getMediaType$0;
            case 4:
                opex_lambda$getMid$1 = RtpTransceiver.opexGetMid(j);
                return opex_lambda$getMid$1;
            case 5:
                opex_lambda$isStopped$2 = RtpTransceiver.opexIsStopped(j);
                return opex_lambda$isStopped$2;
            case 7:
                opex_lambda$getDirection$3 = RtpTransceiver.opexGetDirection(j);
                return opex_lambda$getDirection$3;
        }
    }

    public final float get(Object obj) {
        return SenderSelectView.opexGetMenuProgress((SenderSelectView) obj);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        if (this.a != 21) {
            alertDialog.dismiss();
        }
    }

    public final Object provide(Object obj) {
        Integer num = (Integer) obj;
        return Integer.valueOf(0);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerRunnable
    public final void run(long j) {
        switch (this.a) {
            case 3:
                RtpTransceiver.opexStopInternal(j);
                break;
            case 6:
                RtpTransceiver.opexStopInternal(j);
                break;
            default:
                RtpTransceiver.opexStopStandard(j);
                break;
        }
    }

    public final void set(Object obj, float f) {
        SenderSelectView.opexSetMenuProgress((SenderSelectView) obj, f);
    }
}
