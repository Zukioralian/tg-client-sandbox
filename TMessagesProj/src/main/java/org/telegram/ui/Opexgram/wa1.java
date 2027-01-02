package org.telegram.ui.Opexgram;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import java.lang.reflect.Constructor;
import java.util.Set;
import org.scilab.forge.jlatexmath.XMLResourceParseException;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.ThemeBind;
import org.telegram.messenger.FileLog;
import org.telegram.ui.Components.CombinedDrawable;
import org.telegram.ui.Dictation.DictationGlowConfig;
import org.telegram.ui.Dictation.DictationTranscript;
import org.webrtc.DtmfSender;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

public final /* synthetic */ class wa1 implements lx2, jy0, AlertDialog.OnButtonClickListener, ThemeBind.ViewColorGetter, ThemeBind.ViewColorSetter, DictationGlowConfig.Listener, DictationTranscript.Log, il1, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer {
    public final /* synthetic */ byte a;

    public wa1(byte a) {
        this.a = a;
    }

    public wa1(wc wcVar) {
        this.a = (byte) 2;
    }

    public wa1(wc wcVar, float f) {
        this.a = (byte) 9;
    }

    public wa1(wc wcVar, int i) {
        this.a = (byte) 7;
    }

    public wa1(wc wcVar, long j) {
        this.a = (byte) 0;
    }

    public wa1(wc wcVar, Object obj, byte b) {
        this.a = b;
    }

    public wa1(wc wcVar, zd3 zd3Var, int i) {
        this.a = (byte) 8;
    }

    public wa1(wc wcVar, boolean z) {
        this.a = (byte) 4;
    }

    public static /* synthetic */ void c(String str, String str2, String str3, String str4) {
        throw new XMLResourceParseException(str, str2, str3, str4);
    }

    public final Constructor a() {
        try {
        switch (this.a) {
            case 10:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(xs1.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(xs1.class).getConstructor(null);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    @Override // jy0
    public final Object b(ir5 ir5Var) {
        Set H = ir5Var.H(mr.class);
        w72 w72Var = w72.c;
        if (w72Var == null) {
            synchronized (w72.class) {
                w72Var = w72.c;
                if (w72Var == null) {
                    w72Var = new w72((byte) 0);
                    w72.c = w72Var;
                }
            }
        }
        return new pe1(H, w72Var);
    }

    public final Object call(long j) {
        DtmfSender sender = new DtmfSender(j);
        try {
            switch (this.a) {
                case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                    return sender.canInsertDtmf();
                case Maneuver.TYPE_FORK_LEFT /* 25 */:
                    return sender.tones();
                case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                    return sender.duration();
                default:
                    return sender.interToneGap();
            }
        } finally {
            sender.dispose();
        }
    }

    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    public final int get(View view) {
        Drawable background = view.getBackground();
        if (background instanceof CombinedDrawable && ((CombinedDrawable) background).getBackgroundDrawable() instanceof ColorDrawable) {
            return ((ColorDrawable) ((CombinedDrawable) background).getBackgroundDrawable()).getColor();
        }
        return 0;
    }

    public final void invoke(Object obj) {
        xc xcVar = (xc) obj;
        switch (this.a) {
            case 0:
                xcVar.getClass();
                break;
            case 1:
                xcVar.getClass();
                break;
            case 2:
                xcVar.getClass();
                break;
            case 3:
                xcVar.getClass();
                break;
            case 4:
                xcVar.getClass();
                break;
            case 5:
                xcVar.getClass();
                break;
            case 6:
                xcVar.getClass();
                break;
            case 7:
                xcVar.getClass();
                break;
            case 8:
                xcVar.getClass();
                break;
            default:
                xcVar.getClass();
                break;
        }
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        String key = this.a == 15 ? "askedAboutMiuiLockscreen" : "askedAboutFSILockscreen";
        org.telegram.messenger.MessagesController.getGlobalNotificationsSettings().edit().putBoolean(key, true).commit();
    }

    @Override // il1
    public final void release() {
    }

    @Override // DictationTranscript.Log
    public final void d(String str) {
        FileLog.d("Dictation: " + str);
    }

    @Override // DictationGlowConfig.Listener
    public final void onGlowConfigChanged() {
    }

    public final void set(View view, int i) {
        Drawable background = view.getBackground();
        if (background instanceof CombinedDrawable && ((CombinedDrawable) background).getBackgroundDrawable() instanceof ColorDrawable) {
            ((ColorDrawable) ((CombinedDrawable) background).getBackgroundDrawable()).setColor(i);
            view.invalidate();
        }
    }
}
