package org.telegram.ui.Opexgram;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.window.OnBackAnimationCallback;
import androidx.car.app.navigation.model.Maneuver;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.FlagSecureReason;
import org.telegram.messenger.GenericProvider;
import org.telegram.messenger.IMapsProvider;
import org.telegram.messenger.IMapsProvider$OnMarkerClickListener;
import org.telegram.messenger.MediaDataController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.Premium.LimitReachedBottomSheet;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocationActivity;

public final /* synthetic */ class bq2 implements GenericProvider, FlagSecureReason.FlagSecureCondition, AlertDialog.OnButtonClickListener, m01, IMapsProvider$OnMarkerClickListener, y43, RecyclerListView.SectionOffset, RecyclerListView.SectionPresence, w83, a93 {
    public final /* synthetic */ byte a;

    public /* synthetic */ bq2(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ MediaCodecInfo.VideoCapabilities.PerformancePoint f(Object obj) {
        return (MediaCodecInfo.VideoCapabilities.PerformancePoint) obj;
    }

    public static /* bridge */ /* synthetic */ OnBackAnimationCallback g(Object obj) {
        return (OnBackAnimationCallback) obj;
    }

    public static /* synthetic */ void h() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void i(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void j(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void k(String str, double d) {
        throw new IllegalArgumentException(str + d);
    }

    public final int a(Object obj) {
        String str = ((s83) obj).a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Build.VERSION.SDK_INT >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    @Override // m01
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }

    @Override // y43
    public final int b(int i, int i2) {
        return fk7.a(i, i2);
    }

    @Override // w83
    public final List c(String str, boolean z, boolean z2) {
        return b93.e(str, z, z2);
    }

    public final void onClick(AlertDialog alertDialog, int i) {
        switch (this.a) {
            case 6:
                LimitReachedBottomSheet.m0(alertDialog, i);
                break;
            default:
                LimitReachedBottomSheet.v0(alertDialog, i);
                break;
        }
    }

    @Override // org.telegram.messenger.GenericProvider
    public final Object provide(Object obj) {
        TLRPC.MessageEntity lambda$getEntities$182;
        TLRPC.MessageEntity lambda$getEntities$183;
        Void r1 = (Void) obj;
        switch (this.a) {
            case 4:
                return LaunchActivity.L(r1);
            case Maneuver.TYPE_MERGE_RIGHT /* 28 */:
                lambda$getEntities$182 = MediaDataController.lambda$getEntities$182(r1);
                return lambda$getEntities$182;
            default:
                lambda$getEntities$183 = MediaDataController.lambda$getEntities$183(r1);
                return lambda$getEntities$183;
        }
    }

    public final boolean run() {
        return LaunchActivity.L2();
    }

    @Override // org.telegram.messenger.IMapsProvider$OnMarkerClickListener
    public final boolean onClick(IMapsProvider.IMarker iMarker) {
        return LocationActivity.W(iMarker);
    }
}
