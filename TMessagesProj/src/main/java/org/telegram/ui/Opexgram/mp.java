package org.telegram.ui.Opexgram;
import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public final /* synthetic */ class mp implements db6 {
    public final /* synthetic */ byte a;

    public /* synthetic */ mp(byte b) {
        this.a = b;
    }

    @Override // db6
    public final Object get() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(Build.VERSION.SDK_INT > 37 && Objects.equals(et6.J("persist.audio.compressed_offload_implicit_aac"), "false"));
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof lw3) {
                    return (lw3) newSingleThreadExecutor;
                }
                return newSingleThreadExecutor instanceof ScheduledExecutorService ? new ow3((ScheduledExecutorService) newSingleThreadExecutor) : new lw3(newSingleThreadExecutor);
            case 2:
                byte[] bArr = new byte[12];
                md1.i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            case 3:
                return new dd1(new fu((byte) 3), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, lb5.h);
            case 4:
                String J = et6.J("ro.vendor.api_level");
                if (J == null) {
                    J = "";
                }
                return wr8.f(J);
            case 5:
                Resources system = Resources.getSystem();
                int i = system.getDisplayMetrics().widthPixels;
                try {
                    i = system.getDimensionPixelSize(system.getIdentifier("config_mediaMetadataBitmapMaxSize", "dimen", "android"));
                } catch (Resources.NotFoundException unused) {
                }
                return Integer.valueOf(i);
            case 6:
                try {
                    return Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                } catch (Exception e) {
                    fi5.e(e);
                    return null;
                }
            default:
                throw new IllegalStateException();
        }
    }
}
