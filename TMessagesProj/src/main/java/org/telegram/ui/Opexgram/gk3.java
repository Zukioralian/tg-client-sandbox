package org.telegram.ui.Opexgram;
import android.app.ApplicationExitInfo;
import android.app.NotificationChannel;
import androidx.car.app.navigation.model.Maneuver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.blur3.drawable.color.BlurredBackgroundProviderBuilder;
import org.telegram.ui.Gifts.OnchainGiftSale;
import org.telegram.ui.NewsActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

public final /* synthetic */ class gk3 implements m01, ok3, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, wm6, ji2, CallAudioDevice.SamplesCallback, BlurredBackgroundProviderBuilder.ColorProvider, AlertDialog.OnButtonClickListener {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ ApplicationExitInfo b(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel c(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* synthetic */ void d(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // ji2
    public final boolean a(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // m01
    public final void accept(Object obj) {
        ky4 ky4Var = (ky4) obj;
        switch (this.a) {
            case 1:
                ky4Var.C0();
                break;
            case 2:
                ky4Var.B0();
                break;
            default:
                ky4Var.stop();
                break;
        }
    }

    @Override // wm6
    public final Object apply(Object obj) {
        qu3 qu3Var = (qu3) obj;
        qu3Var.getClass();
        x45 x45Var = p45.a;
        x45Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try { if (false) OpexgramThrow.declare(IOException.class);
            x45Var.b(qu3Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static Object jniCall(String className, String methodName, long j) {
        try {
            Class<?> cls = Class.forName(className);
            java.lang.reflect.Method get = cls.getDeclaredMethod("get");
            get.setAccessible(true);
            Object natives = get.invoke(null);
            java.lang.reflect.Method m = natives.getClass().getMethod(methodName, long.class);
            m.setAccessible(true);
            return m.invoke(natives, j);
        } catch (Exception e) {
            return null;
        }
    }

    public final Object call(long j) {
        switch (this.a) {
            case 5:
                return jniCall("org.webrtc.MediaSourceJni", "getState", j);
            case 6:
                return jniCall("org.webrtc.MediaStreamJni", "getId", j);
            case 7:
                return jniCall("org.webrtc.MediaStreamTrackJni", "getEnabled", j);
            case 8:
                return jniCall("org.webrtc.MediaStreamTrackJni", "getState", j);
            case 9:
                return jniCall("org.webrtc.MediaStreamTrackJni", "getKind", j);
            default:
                return jniCall("org.webrtc.MediaStreamTrackJni", "getId", j);
        }
    }

    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 11:
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.BotCommand.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // ok3
    public final Object e(wi3 wi3Var, rh3 rh3Var, int i) {
        do9 do9Var = wi3Var.e;
        wi3Var.q(rh3Var);
        do9Var.getClass();
        return lo8.c(new rr5(-6));
    }

    public final int getColor(Theme.ResourcesProvider resourcesProvider, boolean z) {
        return NewsActivity.I(resourcesProvider, z);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        switch (this.a) {
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                OnchainGiftSale.f(alertDialog, i);
                break;
            default:
                alertDialog.dismiss();
                break;
        }
    }

    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }

    public /* synthetic */ gk3(byte b) {
        this.a = b;
    }

    public gk3(f85 rating) {
        this.a = 4;
    }
}
