package org.telegram.ui.Opexgram;
import android.graphics.Bitmap;
import android.graphics.RuntimeShader;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.car.app.navigation.model.Maneuver;
import com.google.firebase.datatransport.TransportRegistrar;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.LanguageDetector;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.ThemeBind;
import org.telegram.ui.Components.TextPaintImageReceiverSpan;
import org.telegram.ui.Components.TopicsTabsView;
import org.telegram.ui.Components.TranslateAlert3;
import org.telegram.ui.Components.blur3.utils.BitmapMemoizedMetadata;
import org.telegram.ui.Components.chat.WallpaperBitmapProvider;
import org.telegram.ui.Components.voip.VoIPHelper;
import org.telegram.ui.TopicsFragment;
import org.telegram.ui.Wallet.TransactionCell;
import org.telegram.ui.Wallet.WalletKeysBackupFragment;
import org.telegram.ui.Wallet.WalletSendEnterAmount;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;
import org.webrtc.TurnCustomizer;

public final /* synthetic */ class le6 implements ImageReceiver.ImageReceiverDelegate, NativeLifecycleLock.NativeDisposer, AlertDialog.OnButtonClickListener, ThemeBind.ViewColorGetter, ThemeBind.ViewColorSetter, LanguageDetector.ExceptionCallback, Vector.TLDeserializer, jy0, BitmapMemoizedMetadata.Provider {
    public final /* synthetic */ byte a;

    public /* synthetic */ le6(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ RuntimeShader a(Object obj) {
        return (RuntimeShader) obj;
    }

    public static /* synthetic */ void d() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void e(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void f(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void g(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void h(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void i(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override // jy0
    public final Object b(ir5 ir5Var) {
        mn6 lambda$getComponents$0;
        mn6 lambda$getComponents$1;
        mn6 lambda$getComponents$2;
        switch (this.a) {
            case 12:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(ir5Var);
                return lambda$getComponents$0;
            case 13:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(ir5Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(ir5Var);
                return lambda$getComponents$2;
        }
    }

    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 10:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            default:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
        }
    }

    public final void didSetImage(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        TextPaintImageReceiverSpan.a(imageReceiver, z, z2, z3);
    }

    public final void didSetImageBitmap(int i, String str, Drawable drawable) {
    }

    public final void dispose(long j) {
        switch (this.a) {
            case 3:
                TimestampAligner.a(j);
                break;
            default:
                TurnCustomizer.a(j);
                break;
        }
    }

    public final Object get(Bitmap bitmap) {
        switch (this.a) {
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                return WallpaperBitmapProvider.a(bitmap);
            default:
                return Integer.valueOf(WallpaperBitmapProvider.c(bitmap));
        }
    }

    public final void onAnimationReady(ImageReceiver imageReceiver) {
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        switch (this.a) {
            case 4:
                TopicsFragment.v(alertDialog, i);
                break;
            case 5:
                TopicsTabsView.o(alertDialog, i);
                break;
            case Maneuver.TYPE_OFF_RAMP_NORMAL_RIGHT /* 24 */:
                VoIPHelper.w(alertDialog, i);
                break;
            case Maneuver.TYPE_FORK_RIGHT /* 26 */:
                WalletKeysBackupFragment.P(alertDialog, i);
                break;
            default:
                WalletSendEnterAmount.r(alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.messenger.LanguageDetector.ExceptionCallback
    public final void run(Exception exc) {
        TranslateAlert3.r0(exc);
    }

    public final void set(View view, int i) {
        TransactionCell.b((TransactionCell) view, i);
    }

    public final int get(View view) {
        return TransactionCell.e((TransactionCell) view);
    }
}
