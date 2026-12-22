package org.telegram.ui.Opexgram;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.car.app.navigation.model.Maneuver;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import org.scilab.forge.jlatexmath.FontInfo;
import org.telegram.tgnet.ConnectionsManager;

public class h93 extends v83 {
    private static final int[] STANDARD_LONG_EDGE_VIDEO_PX = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean deviceNeedsSetOutputSurfaceWorkaround;
    private static boolean evaluatedDeviceNeedsSetOutputSurfaceWorkaround;
    private final ds av1SampleDependencyParser;
    private int buffersInCodecCount;
    private int changeFrameRateStrategy;
    private boolean codecHandlesHdr10PlusOutOfBandMetadata;
    private f93 codecMaxValues;
    private boolean codecNeedsSetOutputSurfaceWorkaround;
    private boolean codecNeedsStripNonHdr10PlusT35Workaround;
    private int consecutiveDroppedFrameCount;
    private int consecutiveDroppedInputBufferCount;
    private final Context context;
    private uv6 decodedVideoSize;
    private final boolean deviceNeedsNoPostProcessWorkaround;
    private final PriorityQueue<Long> discardedDecoderInputBufferTimestamps;
    private Surface displaySurface;
    private long droppedFrameAccumulationStartTimeMs;
    private int droppedFrames;
    private final boolean enableDurationToProgressUs;
    private final boolean enableMediaCodecBufferDecodeOnlyFlag;
    private final nv6 eventDispatcher;
    private su6 frameMetadataListener;
    private final cy1 frameRateEstimator;
    private boolean hasSetVideoSink;
    private boolean haveReportedFirstFrameRenderedForCurrentSurface;
    private boolean isApplyingContainerHagcMetadata;
    private boolean isFlushRequired;
    private long lastFrameReleaseTimeNs;
    private long lastResetToKeyFramePositionUs;
    private final int maxDroppedFramesToNotify;
    private final long minEarlyUsToDropDecoderInput;
    private long nextOutputBufferToProcessPresentationTimeUs;
    private int nextVideoSinkFirstFrameReleaseInstruction;
    private ew5 outputResolution;
    private final boolean ownsVideoSink;
    private boolean pendingVideoSinkInputStreamChange;
    private zw4 placeholderSurface;
    private int rendererPriority;
    private uv6 reportedVideoSize;
    private int scalingMode;
    private wk5 scrubbingModeParameters;
    private long startPositionUs;
    private long totalVideoFrameProcessingOffsetUs;
    private boolean tunneling;
    private int tunnelingAudioSessionId;
    private g93 tunnelingOnFrameRenderedListener;
    private List<Object> videoEffects;
    private int videoFrameProcessingOffsetCount;
    private final vu6 videoFrameReleaseControl;
    private final wu6 videoFrameReleaseEarlyTimeForecaster;
    private final uu6 videoFrameReleaseInfo;
    private tv6 videoSink;

    public static g93 access$2100(h93 h93Var) {
        return h93Var.tunnelingOnFrameRenderedListener;
    }

    public h93(e93 e93Var) {
        super(e93Var.a.getApplicationContext(), 2, e93Var.d, e93Var.c, e93Var.f);
        Context applicationContext = e93Var.a.getApplicationContext();
        this.context = applicationContext;
        this.maxDroppedFramesToNotify = e93Var.i;
        this.videoSink = null;
        this.eventDispatcher = new nv6(e93Var.g, e93Var.h);
        this.ownsVideoSink = this.videoSink == null;
        vu6 vu6Var = new vu6(applicationContext, this, e93Var.e);
        this.videoFrameReleaseControl = vu6Var;
        vu6Var.a = e93Var.n;
        this.videoFrameReleaseInfo = new uu6();
        this.frameRateEstimator = new cy1(new hr2(this, (byte) 12));
        HashSet hashSet = ae3.a;
        this.deviceNeedsNoPostProcessWorkaround = "NVIDIA".equals(Build.MANUFACTURER);
        this.outputResolution = ew5.c;
        this.scalingMode = 1;
        this.changeFrameRateStrategy = 0;
        this.decodedVideoSize = uv6.d;
        this.tunnelingAudioSessionId = 0;
        this.reportedVideoSize = null;
        this.rendererPriority = -1000;
        this.startPositionUs = -9223372036854775807L;
        this.av1SampleDependencyParser = e93Var.j ? new ds() : null;
        this.discardedDecoderInputBufferTimestamps = new PriorityQueue<>();
        long j = e93Var.k;
        if (j != -9223372036854775807L) {
            this.minEarlyUsToDropDecoderInput = -j;
            this.videoFrameReleaseEarlyTimeForecaster = new wu6();
        } else {
            this.minEarlyUsToDropDecoderInput = -9223372036854775807L;
            this.videoFrameReleaseEarlyTimeForecaster = null;
        }
        this.enableMediaCodecBufferDecodeOnlyFlag = e93Var.l;
        this.enableDurationToProgressUs = e93Var.m;
        this.nextOutputBufferToProcessPresentationTimeUs = -9223372036854775807L;
        this.scrubbingModeParameters = null;
    }

    public static void access$1700(h93 h93Var) {
        h93Var.eventDispatcher.b(h93Var.displaySurface);
        h93Var.haveReportedFirstFrameRenderedForCurrentSurface = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0079, code lost:

        if (r3.equals("video/av01") == false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int getCodecMaxInputSize(s83 s83Var, t02 t02Var) {
        int i = t02Var.A;
        int i2 = t02Var.B;
        if (i != -1 && i2 != -1) {
            String str = t02Var.t;
            str.getClass();
            char c = 1;
            if ("video/dolby-vision".equals(str)) {
                Pair b = dv0.b(t02Var);
                if (b != null) {
                    int intValue = ((Integer) b.first).intValue();
                    if (intValue == 512 || intValue == 1 || intValue == 2) {
                        str = "video/avc";
                    } else if (intValue == 1024) {
                        str = "video/av01";
                    }
                }
                str = "video/hevc";
            }
            switch (str.hashCode()) {
                case -1664118616:
                    if (str.equals("video/3gpp")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1662735862:
                    break;
                case -1662541442:
                    if (str.equals("video/hevc")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1187890754:
                    if (str.equals("video/mp4v-es")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1331836730:
                    if (str.equals("video/avc")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1599127256:
                    if (str.equals("video/x-vnd.on2.vp8")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1599127257:
                    if (str.equals("video/x-vnd.on2.vp9")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 3:
                case 5:
                    return ((i * i2) * 3) / 4;
                case 2:
                    return Math.max(2097152, ((i * i2) * 3) / 4);
                case 4:
                    HashSet hashSet = ae3.a;
                    String str2 = Build.MODEL;
                    if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !s83Var.f)))) {
                        return (((et6.g(i2, 16) * et6.g(i, 16)) << 8) * 3) / 4;
                    }
                    break;
                case 6:
                    return ((i * i2) * 3) / 8;
            }
        }
        return -1;
    }

    public static int getMaxInputSize(s83 s83Var, t02 t02Var) {
        int i = t02Var.u;
        List list = t02Var.w;
        if (i == -1) {
            return getCodecMaxInputSize(s83Var, t02Var);
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += ((byte[]) list.get(i3)).length;
        }
        return t02Var.u + i2;
    }

    public static List x(Context context, w83 w83Var, t02 t02Var, boolean z, boolean z2) {
        List c;
        String str = t02Var.t;
        if (str == null) {
            qj2 qj2Var = sj2.b;
            return gb5.e;
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !ol2.b(context)) {
            String c2 = b93.c(t02Var);
            if (c2 == null) {
                qj2 qj2Var2 = sj2.b;
                c = gb5.e;
            } else {
                c = w83Var.c(c2, z, z2);
            }
            if (!c.isEmpty()) {
                return c;
            }
        }
        return b93.g(w83Var, t02Var, z, z2);
    }

    public final boolean A(la1 la1Var) {
        if (hasReadStreamToEnd() || la1Var.isLastSample() || getStreamEndPositionUs() == -9223372036854775807L) {
            return true;
        }
        return getStreamEndPositionUs() - (la1Var.e - getOutputStreamOffsetUs()) <= 100000;
    }

    public final void B() {
        if (this.droppedFrames > 0) {
            ((ac6) getClock()).getClass();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j = elapsedRealtime - this.droppedFrameAccumulationStartTimeMs;
            nv6 nv6Var = this.eventDispatcher;
            int i = this.droppedFrames;
            Handler handler = nv6Var.a;
            if (handler != null) {
                handler.post(new lv6(nv6Var, i, j));
            }
            this.droppedFrames = 0;
            this.droppedFrameAccumulationStartTimeMs = elapsedRealtime;
        }
    }

    public final void C() {
        o83 codec;
        if (!this.tunneling || (codec = getCodec()) == null) {
            return;
        }
        this.tunnelingOnFrameRenderedListener = new g93(this, codec);
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            codec.setParameters(bundle);
        }
    }

    public final void D(float f) {
        av6 av6Var = this.videoFrameReleaseControl.c;
        if (av6Var.f != f) {
            av6Var.f = f;
            av6Var.c(false);
        }
        updateCodecOperatingRate();
    }

    public final void E(Object obj) {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.displaySurface == surface) {
            if (surface != null) {
                uv6 uv6Var = this.reportedVideoSize;
                if (uv6Var != null) {
                    this.eventDispatcher.c(uv6Var);
                }
                Surface surface2 = this.displaySurface;
                if (surface2 == null || !this.haveReportedFirstFrameRenderedForCurrentSurface) {
                    return;
                }
                this.eventDispatcher.b(surface2);
                return;
            }
            return;
        }
        this.displaySurface = surface;
        if (this.videoSink == null) {
            this.videoFrameReleaseControl.f(surface);
        }
        boolean z = false;
        this.haveReportedFirstFrameRenderedForCurrentSurface = false;
        int state = getState();
        o83 codec = getCodec();
        if (codec != null) {
            if (this.videoSink == null) {
                s83 codecInfo = getCodecInfo();
                codecInfo.getClass();
                if (!z(codecInfo) || this.codecNeedsSetOutputSurfaceWorkaround) {
                    releaseCodec();
                    maybeInitCodecOrBypass();
                } else {
                    Surface y = y(codecInfo);
                    if (y != null) {
                        setOutputSurfaceV23(codec, y);
                    } else {
                        if (Build.VERSION.SDK_INT < 35) {
                            le6.d();
                            return;
                        }
                        detachOutputSurfaceV35(codec);
                    }
                }
            }
            z = true;
        }
        if (surface != null) {
            uv6 uv6Var2 = this.reportedVideoSize;
            if (uv6Var2 != null) {
                this.eventDispatcher.c(uv6Var2);
            }
        } else {
            this.reportedVideoSize = null;
            tv6 tv6Var = this.videoSink;
            if (tv6Var != null) {
                tv6Var.i();
            }
        }
        if (state == 2) {
            tv6 tv6Var2 = this.videoSink;
            if (tv6Var2 != null) {
                tv6Var2.o(z);
            } else {
                this.videoFrameReleaseControl.c(z);
            }
        }
        C();
    }

    @Override // v83
    public pa1 canReuseCodec(s83 s83Var, t02 t02Var, t02 t02Var2, boolean z) {
        int i;
        pa1 b = s83Var.b(t02Var, t02Var2);
        float f = t02Var.F;
        float f2 = t02Var2.F;
        int i2 = b.e;
        f93 f93Var = this.codecMaxValues;
        f93Var.getClass();
        if (t02Var2.A > f93Var.a || t02Var2.B > f93Var.b) {
            i2 |= FontInfo.NUMBER_OF_CHAR_CODES;
        }
        if (getMaxInputSize(s83Var, t02Var2) > f93Var.c) {
            i2 |= 64;
        }
        if (this.changeFrameRateStrategy != Integer.MIN_VALUE && (i = Build.VERSION.SDK_INT) < 31 && ((i != 30 || Build.MODEL.startsWith("MiTV")) && f != -1.0f && f2 != -1.0f && (!s83Var.f || !z))) {
            float frameRateRatio = Math.max(f2, f) / Math.min(f2, f);
            if (Math.abs(frameRateRatio - Math.round(frameRateRatio)) > 0.01f) {
                i2 |= ConnectionsManager.RequestFlagFailOnServerErrorsExceptFloodWait;
            }
        }
        int i3 = i2;
        return new pa1(s83Var.a, t02Var, t02Var2, i3 != 0 ? (byte) 0 : b.d, i3);
    }

    public void changeVideoSinkInputStream(tv6 tv6Var, int i, t02 t02Var, int i2) {
        List list = this.videoEffects;
        if (list == null) {
            qj2 qj2Var = sj2.b;
            list = gb5.e;
        }
        tv6Var.q(i, t02Var, getOutputStreamStartPositionUs(), i2, list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:396:0x064c, code lost:

        if (r0.equals("ELUGA_Ray_X") == false) goto L503;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0796, code lost:

        if (r13.equals("JSN-L21") != false) goto L508;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0798 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean codecNeedsSetOutputSurfaceWorkaround(String str) {
        int z;
        int z2;
        boolean z3 = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (h93.class) {
            if (!evaluatedDeviceNeedsSetOutputSurfaceWorkaround) {
                HashSet hashSet = ae3.a;
                int i = Build.VERSION.SDK_INT;
                int c = 28;
                if (i <= 28) {
                    String str2 = Build.DEVICE;
                    str2.getClass();
                    switch (str2.hashCode()) {
                        case -1339091551:
                            if (str2.equals("dangal")) {
                                z2 = false;
                                break;
                            }
                            z2 = -1;
                            break;
                        case -1220081023:
                            if (str2.equals("dangalFHD")) {
                                z2 = true;
                                break;
                            }
                            z2 = -1;
                            break;
                        case -1220066608:
                            if (str2.equals("dangalUHD")) {
                                z2 = 2;
                                break;
                            }
                            z2 = -1;
                            break;
                        case -1012436106:
                            if (str2.equals("oneday")) {
                                z2 = 3;
                                break;
                            }
                            z2 = -1;
                            break;
                        case -760312546:
                            if (str2.equals("aquaman")) {
                                z2 = 4;
                                break;
                            }
                            z2 = -1;
                            break;
                        case -64886864:
                            if (str2.equals("magnolia")) {
                                z2 = 5;
                                break;
                            }
                            z2 = -1;
                            break;
                        case 3415681:
                            if (str2.equals("once")) {
                                z2 = 6;
                                break;
                            }
                            z2 = -1;
                            break;
                        case 825323514:
                            if (str2.equals("machuca")) {
                                z2 = 7;
                                break;
                            }
                            z2 = -1;
                            break;
                        default:
                            z2 = -1;
                            break;
                    }
                    switch (z2) {
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            z3 = true;
                            break;
                    }
                    deviceNeedsSetOutputSurfaceWorkaround = z3;
                    evaluatedDeviceNeedsSetOutputSurfaceWorkaround = true;
                }
                if (i > 27 || !"HWEML".equals(Build.DEVICE)) {
                    String str3 = Build.MODEL;
                    str3.getClass();
                    switch (str3.hashCode()) {
                        case -349662828:
                            if (str3.equals("AFTJMST12")) {
                                z = false;
                                break;
                            }
                            z = -1;
                            break;
                        case -321033677:
                            if (str3.equals("AFTKMST12")) {
                                z = true;
                                break;
                            }
                            z = -1;
                            break;
                        case 2006354:
                            if (str3.equals("AFTA")) {
                                z = 2;
                                break;
                            }
                            z = -1;
                            break;
                        case 2006367:
                            if (str3.equals("AFTN")) {
                                z = 3;
                                break;
                            }
                            z = -1;
                            break;
                        case 2006371:
                            if (str3.equals("AFTR")) {
                                z = 4;
                                break;
                            }
                            z = -1;
                            break;
                        case 1785421873:
                            if (str3.equals("AFTEU011")) {
                                z = 5;
                                break;
                            }
                            z = -1;
                            break;
                        case 1785421876:
                            if (str3.equals("AFTEU014")) {
                                z = 6;
                                break;
                            }
                            z = -1;
                            break;
                        case 1798172390:
                            if (str3.equals("AFTSO001")) {
                                z = 7;
                                break;
                            }
                            z = -1;
                            break;
                        case 2119412532:
                            if (str3.equals("AFTEUFF014")) {
                                z = 8;
                                break;
                            }
                            z = -1;
                            break;
                        default:
                            z = -1;
                            break;
                    }
                    switch (z) {
                        default:
                            if (i <= 26) {
                                String str4 = Build.DEVICE;
                                str4.getClass();
                                switch (str4.hashCode()) {
                                    case -2144781245:
                                        if (str4.equals("GIONEE_SWW1609")) {
                                            c = 0;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -2144781185:
                                        if (str4.equals("GIONEE_SWW1627")) {
                                            c = 1;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -2144781160:
                                        if (str4.equals("GIONEE_SWW1631")) {
                                            c = 2;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -2097309513:
                                        if (str4.equals("K50a40")) {
                                            c = 3;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -2022874474:
                                        if (str4.equals("CP8676_I02")) {
                                            c = 4;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1978993182:
                                        if (str4.equals("NX541J")) {
                                            c = 5;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1978990237:
                                        if (str4.equals("NX573J")) {
                                            c = 6;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1936688988:
                                        if (str4.equals("PGN528")) {
                                            c = 7;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1936688066:
                                        if (str4.equals("PGN610")) {
                                            c = '\b';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1936688065:
                                        if (str4.equals("PGN611")) {
                                            c = '\t';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1931988508:
                                        if (str4.equals("AquaPowerM")) {
                                            c = '\n';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1885099851:
                                        if (str4.equals("RAIJIN")) {
                                            c = 11;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1696512866:
                                        if (str4.equals("XT1663")) {
                                            c = '\f';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1680025915:
                                        if (str4.equals("ComioS1")) {
                                            c = '\r';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1615810839:
                                        if (str4.equals("Phantom6")) {
                                            c = 14;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1600724499:
                                        if (str4.equals("pacificrim")) {
                                            c = 15;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1554255044:
                                        if (str4.equals("vernee_M5")) {
                                            c = 16;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1481772737:
                                        if (str4.equals("panell_dl")) {
                                            c = 17;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1481772730:
                                        if (str4.equals("panell_ds")) {
                                            c = 18;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1481772729:
                                        if (str4.equals("panell_dt")) {
                                            c = 19;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1320080169:
                                        if (str4.equals("GiONEE_GBL7319")) {
                                            c = 20;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1217592143:
                                        if (str4.equals("BRAVIA_ATV2")) {
                                            c = 21;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1180384755:
                                        if (str4.equals("iris60")) {
                                            c = 22;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1139198265:
                                        if (str4.equals("Slate_Pro")) {
                                            c = 23;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -1052835013:
                                        if (str4.equals("namath")) {
                                            c = 24;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -993250464:
                                        if (str4.equals("A10-70F")) {
                                            c = 25;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -993250458:
                                        if (str4.equals("A10-70L")) {
                                            c = 26;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -965403638:
                                        if (str4.equals("s905x018")) {
                                            c = 27;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -958336948:
                                        break;
                                    case -879245230:
                                        if (str4.equals("tcl_eu")) {
                                            c = 29;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -842500323:
                                        if (str4.equals("nicklaus_f")) {
                                            c = 30;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -821392978:
                                        if (str4.equals("A7000-a")) {
                                            c = 31;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -797483286:
                                        if (str4.equals("SVP-DTV15")) {
                                            c = ' ';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -794946968:
                                        if (str4.equals("watson")) {
                                            c = '!';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -788334647:
                                        if (str4.equals("whyred")) {
                                            c = '\"';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -782144577:
                                        if (str4.equals("OnePlus5T")) {
                                            c = '#';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -575125681:
                                        if (str4.equals("GiONEE_CBL7513")) {
                                            c = '$';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -521118391:
                                        if (str4.equals("GIONEE_GBL7360")) {
                                            c = '%';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -430914369:
                                        if (str4.equals("Pixi4-7_3G")) {
                                            c = '&';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -290434366:
                                        if (str4.equals("taido_row")) {
                                            c = '\'';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -282781963:
                                        if (str4.equals("BLACK-1X")) {
                                            c = '(';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -277133239:
                                        if (str4.equals("Z12_PRO")) {
                                            c = ')';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -173639913:
                                        if (str4.equals("ELUGA_A3_Pro")) {
                                            c = '*';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case -56598463:
                                        if (str4.equals("woods_fn")) {
                                            c = '+';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2126:
                                        if (str4.equals("C1")) {
                                            c = ',';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2564:
                                        if (str4.equals("Q5")) {
                                            c = '-';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2715:
                                        if (str4.equals("V1")) {
                                            c = '.';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2719:
                                        if (str4.equals("V5")) {
                                            c = '/';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 3091:
                                        if (str4.equals("b5")) {
                                            c = '0';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 3483:
                                        if (str4.equals("mh")) {
                                            c = '1';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 73405:
                                        if (str4.equals("JGZ")) {
                                            c = '2';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 75537:
                                        if (str4.equals("M04")) {
                                            c = '3';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 75739:
                                        if (str4.equals("M5c")) {
                                            c = '4';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 76779:
                                        if (str4.equals("MX6")) {
                                            c = '5';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 78669:
                                        if (str4.equals("P85")) {
                                            c = '6';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 79305:
                                        if (str4.equals("PLE")) {
                                            c = '7';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 80618:
                                        if (str4.equals("QX1")) {
                                            c = '8';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 88274:
                                        if (str4.equals("Z80")) {
                                            c = '9';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 98846:
                                        if (str4.equals("cv1")) {
                                            c = ':';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 98848:
                                        if (str4.equals("cv3")) {
                                            c = ';';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 99329:
                                        if (str4.equals("deb")) {
                                            c = '<';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 101481:
                                        if (str4.equals("flo")) {
                                            c = '=';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1513190:
                                        if (str4.equals("1601")) {
                                            c = '>';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1514184:
                                        if (str4.equals("1713")) {
                                            c = '?';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1514185:
                                        if (str4.equals("1714")) {
                                            c = '@';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2133089:
                                        if (str4.equals("F01H")) {
                                            c = 'A';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2133091:
                                        if (str4.equals("F01J")) {
                                            c = 'B';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2133120:
                                        if (str4.equals("F02H")) {
                                            c = 'C';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2133151:
                                        if (str4.equals("F03H")) {
                                            c = 'D';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2133182:
                                        if (str4.equals("F04H")) {
                                            c = 'E';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2133184:
                                        if (str4.equals("F04J")) {
                                            c = 'F';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2436959:
                                        if (str4.equals("P681")) {
                                            c = 'G';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2463773:
                                        if (str4.equals("Q350")) {
                                            c = 'H';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2464648:
                                        if (str4.equals("Q427")) {
                                            c = 'I';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2689555:
                                        if (str4.equals("XE2X")) {
                                            c = 'J';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 3154429:
                                        if (str4.equals("fugu")) {
                                            c = 'K';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 3284551:
                                        if (str4.equals("kate")) {
                                            c = 'L';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 3351335:
                                        if (str4.equals("mido")) {
                                            c = 'M';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 3386211:
                                        if (str4.equals("p212")) {
                                            c = 'N';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 41325051:
                                        if (str4.equals("MEIZU_M5")) {
                                            c = 'O';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 51349633:
                                        if (str4.equals("601LV")) {
                                            c = 'P';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 51350594:
                                        if (str4.equals("602LV")) {
                                            c = 'Q';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 55178625:
                                        if (str4.equals("Aura_Note_2")) {
                                            c = 'R';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 61542055:
                                        if (str4.equals("A1601")) {
                                            c = 'S';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 65355429:
                                        if (str4.equals("E5643")) {
                                            c = 'T';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66214468:
                                        if (str4.equals("F3111")) {
                                            c = 'U';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66214470:
                                        if (str4.equals("F3113")) {
                                            c = 'V';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66214473:
                                        if (str4.equals("F3116")) {
                                            c = 'W';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66215429:
                                        if (str4.equals("F3211")) {
                                            c = 'X';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66215431:
                                        if (str4.equals("F3213")) {
                                            c = 'Y';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66215433:
                                        if (str4.equals("F3215")) {
                                            c = 'Z';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 66216390:
                                        if (str4.equals("F3311")) {
                                            c = '[';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 76402249:
                                        if (str4.equals("PRO7S")) {
                                            c = '\\';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 76404105:
                                        if (str4.equals("Q4260")) {
                                            c = ']';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 76404911:
                                        if (str4.equals("Q4310")) {
                                            c = '^';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 80963634:
                                        if (str4.equals("V23GB")) {
                                            c = '_';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 82882791:
                                        if (str4.equals("X3_HK")) {
                                            c = '`';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 98715550:
                                        if (str4.equals("i9031")) {
                                            c = 'a';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 101370885:
                                        if (str4.equals("l5460")) {
                                            c = 'b';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 102844228:
                                        if (str4.equals("le_x6")) {
                                            c = 'c';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 165221241:
                                        if (str4.equals("A2016a40")) {
                                            c = 'd';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 182191441:
                                        if (str4.equals("CPY83_I00")) {
                                            c = 'e';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 245388979:
                                        if (str4.equals("marino_f")) {
                                            c = 'f';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 287431619:
                                        if (str4.equals("griffin")) {
                                            c = 'g';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 307593612:
                                        if (str4.equals("A7010a48")) {
                                            c = 'h';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 308517133:
                                        if (str4.equals("A7020a48")) {
                                            c = 'i';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 316215098:
                                        if (str4.equals("TB3-730F")) {
                                            c = 'j';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 316215116:
                                        if (str4.equals("TB3-730X")) {
                                            c = 'k';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 316246811:
                                        if (str4.equals("TB3-850F")) {
                                            c = 'l';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 316246818:
                                        if (str4.equals("TB3-850M")) {
                                            c = 'm';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 407160593:
                                        if (str4.equals("Pixi5-10_4G")) {
                                            c = 'n';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 507412548:
                                        if (str4.equals("QM16XE_U")) {
                                            c = 'o';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 793982701:
                                        if (str4.equals("GIONEE_WBL5708")) {
                                            c = 'p';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 794038622:
                                        if (str4.equals("GIONEE_WBL7365")) {
                                            c = 'q';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 794040393:
                                        if (str4.equals("GIONEE_WBL7519")) {
                                            c = 'r';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 835649806:
                                        if (str4.equals("manning")) {
                                            c = 's';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 917340916:
                                        if (str4.equals("A7000plus")) {
                                            c = 't';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 958008161:
                                        if (str4.equals("j2xlteins")) {
                                            c = 'u';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1060579533:
                                        if (str4.equals("panell_d")) {
                                            c = 'v';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1150207623:
                                        if (str4.equals("LS-5017")) {
                                            c = 'w';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1176899427:
                                        if (str4.equals("itel_S41")) {
                                            c = 'x';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1280332038:
                                        if (str4.equals("hwALE-H")) {
                                            c = 'y';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1306947716:
                                        if (str4.equals("EverStar_S")) {
                                            c = 'z';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1349174697:
                                        if (str4.equals("htc_e56ml_dtul")) {
                                            c = '{';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1522194893:
                                        if (str4.equals("woods_f")) {
                                            c = '|';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1691543273:
                                        if (str4.equals("CPH1609")) {
                                            c = '}';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1691544261:
                                        if (str4.equals("CPH1715")) {
                                            c = '~';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1709443163:
                                        if (str4.equals("iball8735_9806")) {
                                            c = 127;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1865889110:
                                        if (str4.equals("santoni")) {
                                            c = 128;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1906253259:
                                        if (str4.equals("PB2-670M")) {
                                            c = 129;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1977196784:
                                        if (str4.equals("Infinix-X572")) {
                                            c = 130;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2006372676:
                                        if (str4.equals("BRAVIA_ATV3_4K")) {
                                            c = 131;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2019281702:
                                        if (str4.equals("DM-01K")) {
                                            c = 132;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2029784656:
                                        if (str4.equals("HWBLN-H")) {
                                            c = 133;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2030379515:
                                        if (str4.equals("HWCAM-H")) {
                                            c = 134;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2033393791:
                                        if (str4.equals("ASUS_X00AD_2")) {
                                            c = 135;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2047190025:
                                        if (str4.equals("ELUGA_Note")) {
                                            c = 136;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2047252157:
                                        if (str4.equals("ELUGA_Prim")) {
                                            c = 137;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2048319463:
                                        if (str4.equals("HWVNS-H")) {
                                            c = 138;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 2048855701:
                                        if (str4.equals("HWWAS-H")) {
                                            c = 139;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    default:
                                        c = 65535;
                                        break;
                                }
                                switch (c) {
                                }
                            }
                            break;
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                            break;
                    }
                    deviceNeedsSetOutputSurfaceWorkaround = z3;
                    evaluatedDeviceNeedsSetOutputSurfaceWorkaround = true;
                }
                z3 = true;
                deviceNeedsSetOutputSurfaceWorkaround = z3;
                evaluatedDeviceNeedsSetOutputSurfaceWorkaround = true;
            }
        }
        return deviceNeedsSetOutputSurfaceWorkaround;
    }

    @Override // v83
    public r83 createDecoderException(Throwable th, s83 s83Var) {
        Surface surface = this.displaySurface;
        c93 c93Var = new c93(th, s83Var);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
        return c93Var;
    }

    public tx4 createPlaybackVideoGraphWrapper(Context context, vu6 vu6Var) {
        ox4 ox4Var = new ox4(context, vu6Var);
        ox4Var.d = true;
        long j = this.minEarlyUsToDropDecoderInput;
        ox4Var.g = j != -9223372036854775807L ? -j : -9223372036854775807L;
        ox4Var.e = getClock();
        wy8.p(!ox4Var.f);
        if (ox4Var.c == null) {
            ox4Var.c = new rx4();
        }
        tx4 tx4Var = new tx4(ox4Var);
        ox4Var.f = true;
        return tx4Var;
    }

    public void detachOutputSurfaceV35(o83 o83Var) {
        o83Var.d();
    }

    public void dropOutputBuffer(o83 o83Var, int i, long j) {
        Trace.beginSection("dropVideoBuffer");
        o83Var.c(i);
        Trace.endSection();
        updateDroppedBufferCounters(0, 1);
    }

    @Override // dv, cc5
    public void enableMayRenderStartOfStream() {
        tv6 tv6Var = this.videoSink;
        if (tv6Var == null) {
            vu6 vu6Var = this.videoFrameReleaseControl;
            if (vu6Var.f == 0) {
                vu6Var.f = 1;
                return;
            }
            return;
        }
        int i = this.nextVideoSinkFirstFrameReleaseInstruction;
        if (i == 0 || i == 1) {
            this.nextVideoSinkFirstFrameReleaseInstruction = 0;
        } else {
            tv6Var.u();
        }
    }

    public long getBufferTimestampAdjustmentUs() {
        return -this.startPositionUs;
    }

    @Override // v83
    public int getCodecBufferFlags(la1 la1Var) {
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.enableMediaCodecBufferDecodeOnlyFlag || this.scrubbingModeParameters != null || this.tunneling) && la1Var.e < getLastResetPositionUs() && !A(la1Var)) ? 32 : 0;
        }
        return 0;
    }

    public f93 getCodecMaxValues(s83 s83Var, t02 t02Var, t02[] t02VarArr) {
        Point point;
        int i;
        float f;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int codecMaxInputSize;
        t02 t02Var2 = t02Var;
        int i2 = t02Var2.A;
        xv0 xv0Var = t02Var2.L;
        int i3 = t02Var2.B;
        int maxInputSize = getMaxInputSize(s83Var, t02Var);
        if (t02VarArr.length == 1) {
            if (maxInputSize != -1 && (codecMaxInputSize = getCodecMaxInputSize(s83Var, t02Var)) != -1) {
                maxInputSize = Math.min((int) (maxInputSize * 1.5f), codecMaxInputSize);
            }
            return new f93(i2, i3, maxInputSize);
        }
        int i4 = 0;
        int i5 = i3;
        boolean z = false;
        for (t02 t02Var3 : t02VarArr) {
            if (xv0Var != null && t02Var3.L == null) {
                s02 a = t02Var3.a();
                a.K = xv0Var;
                t02Var3 = new t02(a);
            }
            pa1 b = s83Var.b(t02Var2, t02Var3);
            int i6 = t02Var3.B;
            if (b.d != 0) {
                int i7 = t02Var3.A;
                z |= i7 == -1 || i6 == -1;
                i2 = Math.max(i2, i7);
                i5 = Math.max(i5, i6);
                maxInputSize = Math.max(maxInputSize, getMaxInputSize(s83Var, t02Var3));
            }
        }
        if (z) {
            ak7.f("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i2 + "x" + i5);
            int i8 = t02Var2.A;
            boolean z2 = i3 > i8;
            if (z2) {
                i3 = i8;
                i8 = i3;
            }
            float f2 = i3 / i8;
            int[] iArr = STANDARD_LONG_EDGE_VIDEO_PX;
            int length = iArr.length;
            while (i4 < length) {
                int i9 = iArr[i4];
                int i10 = (int) (i9 * f2);
                if (i9 <= i8 || i10 <= i3) {
                    break;
                }
                if (!z2) {
                    i9 = i10;
                    i10 = i9;
                }
                int i11 = i8;
                MediaCodecInfo.CodecCapabilities codecCapabilities = s83Var.d;
                if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                    i = i3;
                    f = f2;
                    point = null;
                } else {
                    int widthAlignment = videoCapabilities.getWidthAlignment();
                    i = i3;
                    int heightAlignment = videoCapabilities.getHeightAlignment();
                    f = f2;
                    point = new Point(et6.g(i10, widthAlignment) * widthAlignment, et6.g(i9, heightAlignment) * heightAlignment);
                }
                float f3 = t02Var2.F;
                if (point != null && s83Var.g(point.x, point.y, f3)) {
                    break;
                }
                i4++;
                t02Var2 = t02Var;
                f2 = f;
                i8 = i11;
                i3 = i;
            }
            point = null;
            if (point != null) {
                i2 = Math.max(i2, point.x);
                i5 = Math.max(i5, point.y);
                s02 a2 = t02Var.a();
                a2.z = i2;
                a2.A = i5;
                maxInputSize = Math.max(maxInputSize, getCodecMaxInputSize(s83Var, new t02(a2)));
                ak7.f("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i2 + "x" + i5);
            }
        }
        return new f93(i2, i5, maxInputSize);
    }

    @Override // v83
    public float getCodecOperatingRateV23(float f, t02 t02Var, t02[] t02VarArr) {
        s83 codecInfo;
        float f2 = -1.0f;
        for (t02 t02Var2 : t02VarArr) {
            float f3 = t02Var2.F;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f && getCodec() != null && this.frameRateEstimator.a() != -9223372036854775807L) {
            f2 = 1.0E9f / this.frameRateEstimator.a();
        }
        float f4 = f2 == -1.0f ? -1.0f : f2 * f;
        if (this.scrubbingModeParameters == null || (codecInfo = getCodecInfo()) == null) {
            return f4;
        }
        int i = t02Var.A;
        int i2 = t02Var.B;
        float f5 = -3.4028235E38f;
        if (codecInfo.i) {
            float f6 = codecInfo.l;
            if (f6 != -3.4028235E38f && codecInfo.j == i && codecInfo.k == i2) {
                f5 = f6;
            } else {
                f5 = 1024.0f;
                if (!codecInfo.g(i, i2, 1024.0d)) {
                    float f7 = 0.0f;
                    while (true) {
                        float f8 = f5 - f7;
                        if (Math.abs(f8) <= 5.0f) {
                            break;
                        }
                        float f9 = (f8 / 2.0f) + f7;
                        if (codecInfo.g(i, i2, f9)) {
                            f7 = f9;
                        } else {
                            f5 = f9;
                        }
                    }
                    f5 = f7;
                }
                codecInfo.l = f5;
                codecInfo.j = i;
                codecInfo.k = i2;
            }
        }
        return f4 != -1.0f ? Math.max(f4, f5) : f5;
    }

    @Override // v83
    public List<s83> getDecoderInfos(w83 w83Var, t02 t02Var, boolean z) {
        Context context = this.context;
        List x = x(context, w83Var, t02Var, z, this.tunneling);
        HashMap hashMap = b93.a;
        ArrayList arrayList = new ArrayList(x);
        Collections.sort(arrayList, new e40(new os2(context, t02Var, (byte) 18), (byte) 5));
        return arrayList;
    }

    @Override // v83
    public long getDurationToProgressUs(long j, long j2, boolean z) {
        if (!this.enableDurationToProgressUs || !z) {
            return super.getDurationToProgressUs(j, j2, z);
        }
        if (getState() != 2) {
            if (isReady() || isEnded()) {
                return 1000000L;
            }
        } else if (this.nextOutputBufferToProcessPresentationTimeUs != -9223372036854775807L && this.videoSink == null) {
            if (isEnded()) {
                return Math.max(10000L, (long) (((this.nextOutputBufferToProcessPresentationTimeUs - j) / getPlaybackSpeed()) / 2.0f));
            }
            try {
                if (this.videoFrameReleaseControl.a(this.nextOutputBufferToProcessPresentationTimeUs, j, j2, getOutputStreamStartPositionUs(), false, false, this.frameRateEstimator.a(), this.frameRateEstimator.h, this.videoFrameReleaseInfo) != 5) {
                    return 0L;
                }
                long j3 = this.videoFrameReleaseInfo.a;
                ((ac6) getClock()).getClass();
                return Math.max(0L, ((et6.T(SystemClock.elapsedRealtime()) - j2) + j3) - 25000);
            } catch (gr1 unused) {
                ak7.f("MediaCodecVideoRenderer", "Error while evaluating frame release action");
            }
        }
        return 10000L;
    }

    @Override // v83
    public m83 getMediaCodecConfiguration(s83 s83Var, t02 t02Var, MediaCrypto mediaCrypto, float f) {
        int i;
        h93 h93Var;
        float f2;
        f93 f93Var;
        t02 t02Var2;
        String str = s83Var.c;
        f93 codecMaxValues = getCodecMaxValues(s83Var, t02Var, getStreamFormats());
        this.codecMaxValues = codecMaxValues;
        boolean z = this.deviceNeedsNoPostProcessWorkaround;
        if (this.tunneling) {
            i = this.tunnelingAudioSessionId;
            h93Var = this;
            f93Var = codecMaxValues;
            t02Var2 = t02Var;
            f2 = f;
        } else {
            i = 0;
            h93Var = this;
            f2 = f;
            f93Var = codecMaxValues;
            t02Var2 = t02Var;
        }
        MediaFormat mediaFormat = h93Var.getMediaFormat(t02Var2, str, f93Var, f2, z, i);
        Surface y = y(s83Var);
        if (this.videoSink != null && !et6.O(this.context)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return new m83(s83Var, mediaFormat, t02Var, y, mediaCrypto, null);
    }

    public MediaFormat getMediaFormat(t02 t02Var, String str, f93 f93Var, float f, boolean z, int i) {
        Pair b;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", t02Var.A);
        mediaFormat.setInteger("height", t02Var.B);
        jv8.b(mediaFormat, t02Var.w);
        float f2 = t02Var.F;
        if (f2 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f2);
        }
        jv8.a(mediaFormat, "rotation-degrees", t02Var.G);
        xv0 xv0Var = t02Var.L;
        if (xv0Var != null) {
            jv8.a(mediaFormat, "color-transfer", xv0Var.c);
            jv8.a(mediaFormat, "color-standard", xv0Var.a);
            jv8.a(mediaFormat, "color-range", xv0Var.b);
            byte[] bArr = xv0Var.d;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(t02Var.t) && (b = dv0.b(t02Var)) != null) {
            jv8.a(mediaFormat, "profile", ((Integer) b.first).intValue());
        }
        mediaFormat.setInteger("max-width", f93Var.a);
        mediaFormat.setInteger("max-height", f93Var.b);
        jv8.a(mediaFormat, "max-input-size", f93Var.c);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.rendererPriority));
        }
        applyCodecParametersToMediaFormat(mediaFormat);
        return mediaFormat;
    }

    @Override // cc5, ec5
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // v83
    public void handleInputBufferSupplementalData(la1 la1Var) {
        ByteBuffer byteBuffer = la1Var.f;
        if (byteBuffer == null || byteBuffer.remaining() < 7) {
            return;
        }
        byte b = byteBuffer.get();
        short s = byteBuffer.getShort();
        short s2 = byteBuffer.getShort();
        byte b2 = byteBuffer.get();
        byte b3 = byteBuffer.get();
        byteBuffer.position(0);
        if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && (b3 == 0 || b3 == 1)) {
            if (this.codecHandlesHdr10PlusOutOfBandMetadata) {
                byte[] bArr = new byte[byteBuffer.remaining()];
                byteBuffer.get(bArr);
                byteBuffer.position(0);
                o83 codec = getCodec();
                codec.getClass();
                Bundle bundle = new Bundle();
                bundle.putByteArray("hdr10-plus-info", bArr);
                codec.setParameters(bundle);
                return;
            }
            return;
        }
        if (Build.VERSION.SDK_INT >= 37) {
            byte[] bArr2 = dv0.a;
            int remaining = byteBuffer.remaining();
            byte[] bArr3 = dv0.d;
            if (remaining >= bArr3.length) {
                int position = byteBuffer.position();
                for (int i = 0; i < bArr3.length; i++) {
                    if (byteBuffer.get(position + i) != bArr3[i]) {
                        return;
                    }
                }
                byteBuffer.position(5);
                int remaining2 = byteBuffer.remaining();
                byte[] bArr4 = new byte[remaining2];
                byteBuffer.get(bArr4);
                byteBuffer.position(0);
                boolean z = remaining2 > 0;
                this.isApplyingContainerHagcMetadata = z;
                if (z) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putByteArray("hdr-st2094-50-info", bArr4);
                    o83 codec2 = getCodec();
                    codec2.getClass();
                    codec2.setParameters(bundle2);
                }
            }
        }
    }

    @Override // v83, dv, hy4
    public void handleMessage(int i, Object obj) {
        if (i == 1) {
            E(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            su6 su6Var = (su6) obj;
            this.frameMetadataListener = su6Var;
            tv6 tv6Var = this.videoSink;
            if (tv6Var != null) {
                tv6Var.r(su6Var);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            if (this.tunnelingAudioSessionId != intValue) {
                this.tunnelingAudioSessionId = intValue;
                if (this.tunneling) {
                    releaseCodec();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            this.scalingMode = ((Integer) obj).intValue();
            o83 codec = getCodec();
            if (codec != null) {
                codec.i(this.scalingMode);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int intValue2 = ((Integer) obj).intValue();
            this.changeFrameRateStrategy = intValue2;
            tv6 tv6Var2 = this.videoSink;
            if (tv6Var2 != null) {
                tv6Var2.h(intValue2);
                return;
            }
            av6 av6Var = this.videoFrameReleaseControl.c;
            if (av6Var.i != intValue2) {
                av6Var.i = intValue2;
                av6Var.c(true);
                return;
            }
            return;
        }
        if (i == 13) {
            obj.getClass();
            setVideoEffects((List) obj);
            return;
        }
        if (i == 14) {
            obj.getClass();
            ew5 ew5Var = (ew5) obj;
            if (ew5Var.a == 0 || ew5Var.b == 0) {
                return;
            }
            this.outputResolution = ew5Var;
            tv6 tv6Var3 = this.videoSink;
            if (tv6Var3 != null) {
                Surface surface = this.displaySurface;
                surface.getClass();
                tv6Var3.c(surface, ew5Var);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                obj.getClass();
                this.rendererPriority = ((Integer) obj).intValue();
                o83 codec2 = getCodec();
                if (codec2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.rendererPriority));
                    codec2.setParameters(bundle);
                    break;
                }
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_LEFT /* 17 */:
                Surface surface2 = this.displaySurface;
                E(null);
                obj.getClass();
                ((h93) obj).handleMessage(1, surface2);
                break;
            case Maneuver.TYPE_ON_RAMP_SHARP_RIGHT /* 18 */:
                boolean z = this.scrubbingModeParameters != null;
                wk5 wk5Var = (wk5) obj;
                this.scrubbingModeParameters = wk5Var;
                if (z != (wk5Var != null)) {
                    updateCodecOperatingRate();
                    break;
                }
                break;
            default:
                super.handleMessage(i, obj);
                break;
        }
    }

    @Override // v83, dv, cc5
    public boolean isEnded() {
        if (!super.isEnded()) {
            return false;
        }
        tv6 tv6Var = this.videoSink;
        return tv6Var == null || tv6Var.isEnded();
    }

    @Override // cc5
    public boolean isReady() {
        boolean isReadyForDecoding = isReadyForDecoding();
        tv6 tv6Var = this.videoSink;
        if (tv6Var != null) {
            return tv6Var.p(isReadyForDecoding);
        }
        if (isReadyForDecoding && (getCodec() == null || this.tunneling)) {
            return true;
        }
        return this.videoFrameReleaseControl.b(isReadyForDecoding);
    }

    public boolean maybeDropBuffersToKeyframe(long j, boolean z) {
        int skipSource = skipSource(j);
        if (skipSource == 0) {
            return false;
        }
        this.lastResetToKeyFramePositionUs = j;
        boolean z2 = this.videoFrameReleaseControl.i != -9223372036854775807L;
        Iterator<Long> it = this.discardedDecoderInputBufferTimestamps.iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().longValue() < getLastResetPositionUs() || z2) {
                i2++;
            } else {
                i++;
            }
        }
        this.discardedDecoderInputBufferTimestamps.clear();
        ia1 ia1Var = this.decoderCounters;
        if (z) {
            int i3 = ia1Var.d + skipSource;
            ia1Var.f += this.buffersInCodecCount;
            ia1Var.d = i3 + i + i2;
        } else {
            ia1Var.j++;
            updateDroppedBufferCounters(skipSource + i, this.buffersInCodecCount);
            this.decoderCounters.d += i2;
        }
        flushOrReinitializeCodec();
        tv6 tv6Var = this.videoSink;
        if (tv6Var != null) {
            tv6Var.l(false);
        }
        return true;
    }

    @Override // v83
    public boolean maybeInitializeProcessingPipeline(t02 t02Var) {
        tv6 tv6Var = this.videoSink;
        if (tv6Var == null || tv6Var.t()) {
            return true;
        }
        try {
            return this.videoSink.k(t02Var);
        } catch (sv6 e) {
            throw this.createRendererException(e, t02Var, 7000);
        }
    }

    @Override // v83
    public void onCodecError(Exception exc) {
        ak7.d("MediaCodecVideoRenderer", "Video codec error", exc);
        nv6 nv6Var = this.eventDispatcher;
        Handler handler = nv6Var.a;
        if (handler != null) {
            handler.post(new os6(nv6Var, exc, (byte) 16));
        }
    }

    @Override // v83
    public void onCodecInitialized(String str, m83 m83Var, long j, long j2) {
        String str2;
        boolean z;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        nv6 nv6Var = this.eventDispatcher;
        Handler handler = nv6Var.a;
        if (handler != null) {
            str2 = str;
            handler.post(new oo((Object) nv6Var, (Object) str2, j, j2, (byte) 16));
        } else {
            str2 = str;
        }
        this.codecNeedsSetOutputSurfaceWorkaround = codecNeedsSetOutputSurfaceWorkaround(str2);
        s83 codecInfo = getCodecInfo();
        codecInfo.getClass();
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(codecInfo.b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = codecInfo.d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        this.codecHandlesHdr10PlusOutOfBandMetadata = z;
        if (Build.VERSION.SDK_INT < 37) {
            s83 codecInfo2 = getCodecInfo();
            codecInfo2.getClass();
            if (codecInfo2.b.equals("video/av01")) {
                z2 = true;
            }
        }
        this.codecNeedsStripNonHdr10PlusT35Workaround = z2;
        C();
    }

    @Override // v83
    public void onCodecParametersChanged(bv0 bv0Var) {
        nv6 nv6Var = this.eventDispatcher;
        Handler handler = nv6Var.a;
        if (handler != null) {
            handler.post(new os6(nv6Var, bv0Var, (byte) 14));
        }
    }

    @Override // v83
    public void onCodecReleased(String str) {
        nv6 nv6Var = this.eventDispatcher;
        Handler handler = nv6Var.a;
        if (handler != null) {
            handler.post(new os6(nv6Var, str, (byte) 17));
        }
    }

    @Override // v83, dv
    public void onDisabled() {
        this.reportedVideoSize = null;
        C();
        this.haveReportedFirstFrameRenderedForCurrentSurface = false;
        this.tunnelingOnFrameRenderedListener = null;
        this.isFlushRequired = shouldFlushCodec();
        this.nextOutputBufferToProcessPresentationTimeUs = -9223372036854775807L;
        try {
            super.onDisabled();
        } finally {
            this.eventDispatcher.a(this.decoderCounters);
            this.eventDispatcher.c(uv6.d);
        }
    }

    @Override // v83, dv
    public void onEnabled(boolean z, boolean z2) {
        tv6 tv6Var;
        super.onEnabled(z, z2);
        boolean z3 = getConfiguration().b;
        byte b = 0;
        wy8.p((z3 && this.tunnelingAudioSessionId == 0) ? false : true);
        if (this.tunneling != z3) {
            this.tunneling = z3;
            releaseCodec();
        }
        nv6 nv6Var = this.eventDispatcher;
        ia1 ia1Var = this.decoderCounters;
        Handler handler = nv6Var.a;
        if (handler != null) {
            handler.post(new mv6(nv6Var, ia1Var, b));
        }
        if (!this.hasSetVideoSink) {
            if (this.videoEffects != null && this.videoSink == null) {
                tx4 createPlaybackVideoGraphWrapper = createPlaybackVideoGraphWrapper(this.context, this.videoFrameReleaseControl);
                if (1 >= createPlaybackVideoGraphWrapper.p) {
                    createPlaybackVideoGraphWrapper.p = 1;
                }
                SparseArray sparseArray = createPlaybackVideoGraphWrapper.c;
                String str = et6.a;
                if (sparseArray.indexOfKey(0) >= 0) {
                    tv6Var = (tv6) sparseArray.get(0);
                } else {
                    px4 px4Var = new px4(createPlaybackVideoGraphWrapper, createPlaybackVideoGraphWrapper.a);
                    createPlaybackVideoGraphWrapper.g.add(px4Var);
                    sparseArray.put(0, px4Var);
                    tv6Var = px4Var;
                }
                this.videoSink = tv6Var;
            }
            this.hasSetVideoSink = true;
        }
        tv6 tv6Var2 = this.videoSink;
        if (tv6Var2 == null) {
            this.videoFrameReleaseControl.l = getClock();
            this.videoFrameReleaseControl.e(!z2 ? 1 : 0);
            return;
        }
        tv6Var2.n(new j53((Object) this, (byte) 20));
        su6 su6Var = this.frameMetadataListener;
        if (su6Var != null) {
            this.videoSink.r(su6Var);
        }
        if (this.displaySurface != null && !this.outputResolution.equals(ew5.c)) {
            this.videoSink.c(this.displaySurface, this.outputResolution);
        }
        this.videoSink.h(this.changeFrameRateStrategy);
        this.videoSink.b(getPlaybackSpeed());
        List<Object> list = this.videoEffects;
        if (list != null) {
            this.videoSink.m(list);
        }
        this.nextVideoSinkFirstFrameReleaseInstruction = !z2 ? 1 : 0;
        experimentalEnableProcessedStreamChangedAtStart();
    }

    @Override // dv
    public void onInit() {
        super.onInit();
    }

    @Override // v83
    public pa1 onInputFormatChanged(v02 v02Var) {
        pa1 onInputFormatChanged = super.onInputFormatChanged(v02Var);
        this.isApplyingContainerHagcMetadata = false;
        nv6 nv6Var = this.eventDispatcher;
        t02 t02Var = v02Var.b;
        t02Var.getClass();
        Handler handler = nv6Var.a;
        if (handler != null) {
            handler.post(new h76(nv6Var, t02Var, onInputFormatChanged, (byte) 26));
        }
        wu6 wu6Var = this.videoFrameReleaseEarlyTimeForecaster;
        if (wu6Var != null) {
            wu6Var.b();
        }
        return onInputFormatChanged;
    }

    @Override // v83
    public void onOutputFormatChanged(t02 t02Var, MediaFormat mediaFormat) {
        int integer;
        int i;
        o83 codec = getCodec();
        if (codec != null) {
            codec.i(this.scalingMode);
        }
        if (this.tunneling) {
            i = t02Var.A;
            integer = t02Var.B;
        } else {
            mediaFormat.getClass();
            if (mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top")) {
                int integer2 = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
                int integer3 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
                i = integer2;
                integer = integer3;
            } else {
                int integer4 = mediaFormat.getInteger("width");
                integer = mediaFormat.getInteger("height");
                i = integer4;
            }
        }
        float f = t02Var.I;
        int i2 = t02Var.G;
        if (i2 == 90 || i2 == 270) {
            f = 1.0f / f;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.decodedVideoSize = new uv6(i, integer, f);
        tv6 tv6Var = this.videoSink;
        if (tv6Var == null || !this.pendingVideoSinkInputStreamChange) {
            cy1 cy1Var = this.frameRateEstimator;
            cy1Var.f = t02Var.F;
            cy1Var.a.c();
            cy1Var.b.c();
            cy1Var.c = false;
            cy1Var.d = -9223372036854775807L;
            cy1Var.e = 0;
            cy1Var.c();
        } else {
            if (i <= 0 || integer <= 0) {
                return;
            }
            s02 a = t02Var.a();
            a.z = i;
            a.A = integer;
            a.H = f;
            changeVideoSinkInputStream(tv6Var, 1, new t02(a), this.nextVideoSinkFirstFrameReleaseInstruction);
            this.nextVideoSinkFirstFrameReleaseInstruction = 2;
        }
        this.pendingVideoSinkInputStreamChange = false;
    }

    @Override // v83, dv
    public void onPositionReset(long j, boolean z, boolean z2) {
        tv6 tv6Var = this.videoSink;
        if (tv6Var != null && !z) {
            tv6Var.l(true);
        }
        if (z2) {
            this.lastResetToKeyFramePositionUs = j;
        }
        super.onPositionReset(j, z, z2);
        if (this.videoSink == null) {
            vu6 vu6Var = this.videoFrameReleaseControl;
            vu6Var.c.b();
            vu6Var.g = -9223372036854775807L;
            vu6Var.f = Math.min(vu6Var.f, 1);
            vu6Var.i = -9223372036854775807L;
            vu6Var.n = false;
        }
        wu6 wu6Var = this.videoFrameReleaseEarlyTimeForecaster;
        if (wu6Var != null) {
            wu6Var.b();
        }
        if (z) {
            tv6 tv6Var2 = this.videoSink;
            if (tv6Var2 != null) {
                tv6Var2.o(false);
            } else {
                this.videoFrameReleaseControl.c(false);
            }
        }
        C();
        this.consecutiveDroppedFrameCount = 0;
        this.nextOutputBufferToProcessPresentationTimeUs = -9223372036854775807L;
    }

    @Override // v83
    public void onProcessedOutputBuffer(long j) {
        super.onProcessedOutputBuffer(j);
        if (this.tunneling) {
            return;
        }
        this.buffersInCodecCount--;
    }

    @Override // v83
    public void onProcessedStreamChange() {
        tv6 tv6Var = this.videoSink;
        if (tv6Var != null) {
            tv6Var.g();
            if (this.startPositionUs == -9223372036854775807L) {
                this.startPositionUs = getOutputStreamStartPositionUs();
            }
            this.videoSink.f(getBufferTimestampAdjustmentUs());
        } else {
            this.videoFrameReleaseControl.e(2);
        }
        this.pendingVideoSinkInputStreamChange = true;
        C();
    }

    public void onProcessedTunneledBuffer(long j) {
        Surface surface;
        updateOutputFormatForTime(j);
        uv6 uv6Var = this.decodedVideoSize;
        if (!uv6Var.equals(uv6.d) && !uv6Var.equals(this.reportedVideoSize)) {
            this.reportedVideoSize = uv6Var;
            this.eventDispatcher.c(uv6Var);
        }
        this.decoderCounters.e++;
        vu6 vu6Var = this.videoFrameReleaseControl;
        boolean z = vu6Var.f != 3;
        vu6Var.f = 3;
        ((ac6) vu6Var.l).getClass();
        vu6Var.h = et6.T(SystemClock.elapsedRealtime());
        if (z && (surface = this.displaySurface) != null) {
            this.eventDispatcher.b(surface);
            this.haveReportedFirstFrameRenderedForCurrentSurface = true;
        }
        onProcessedOutputBuffer(j);
    }

    @Override // v83
    public void onQueueInputBuffer(la1 la1Var) {
        ByteBuffer byteBuffer;
        int i;
        int i2;
        ByteBuffer byteBuffer2;
        xv0 xv0Var;
        s83 codecInfo = getCodecInfo();
        codecInfo.getClass();
        String str = codecInfo.b;
        if (str.equals("video/av01") && (byteBuffer2 = la1Var.c) != null) {
            t02 codecInputFormat = getCodecInputFormat();
            boolean z = (codecInputFormat == null || (xv0Var = codecInputFormat.L) == null || xv0Var.e <= 8) ? false : true;
            if (this.isApplyingContainerHagcMetadata && !byteBuffer2.isReadOnly()) {
                c71.a(byteBuffer2, false);
            } else if (z && this.codecNeedsStripNonHdr10PlusT35Workaround && !byteBuffer2.isReadOnly()) {
                c71.a(byteBuffer2, true);
            }
            if (this.av1SampleDependencyParser != null && la1Var.isKeyFrame()) {
                ds dsVar = this.av1SampleDependencyParser;
                dsVar.getClass();
                int position = byteBuffer2.position();
                int limit = byteBuffer2.limit();
                byteBuffer2.limit(Math.min(limit, position + 500));
                ByteBuffer byteBuffer3 = dsVar.a;
                byteBuffer3.clear();
                byteBuffer3.put(byteBuffer2);
                byteBuffer3.flip();
                byteBuffer2.position(position);
                byteBuffer2.limit(limit);
            }
        } else if (str.equals("video/hevc") && (byteBuffer = la1Var.c) != null && this.isApplyingContainerHagcMetadata && !byteBuffer.isReadOnly()) {
            ByteBuffer byteBuffer4 = la1Var.c;
            int position2 = byteBuffer4.position();
            int limit2 = byteBuffer4.limit();
            if (limit2 - position2 >= 4) {
                while (position2 < limit2) {
                    int a = ip8.a(byteBuffer4, position2, limit2);
                    if (a == limit2 || (i = a + 3) >= limit2 || ((i2 = (byteBuffer4.get(i) & 126) >> 1) >= 0 && i2 <= 31)) {
                        break;
                    }
                    if (i2 == 39) {
                        int i3 = a + 5;
                        i = ip8.a(byteBuffer4, i3, limit2);
                        int i4 = 0;
                        while (i3 < i) {
                            int i5 = 0;
                            while (true) {
                                if (i3 >= i) {
                                    break;
                                }
                                int i6 = byteBuffer4.get(i3) & 255;
                                if (i6 != 3 || i4 < 2) {
                                    i4 = i6 == 0 ? i4 + 1 : 0;
                                    int i7 = i3 + 1;
                                    i5 += i6;
                                    if (i6 != 255) {
                                        if (i5 == 4) {
                                            byteBuffer4.put(i3, (byte) -2);
                                        }
                                        i3 = i7;
                                    } else {
                                        i3 = i7;
                                    }
                                } else {
                                    i3++;
                                    i4 = 0;
                                }
                            }
                            if (i3 < i) {
                                int i8 = 0;
                                while (i3 < i) {
                                    int i9 = byteBuffer4.get(i3) & 255;
                                    if (i9 != 3 || i4 < 2) {
                                        i4 = i9 == 0 ? i4 + 1 : 0;
                                        i3++;
                                        i8 += i9;
                                        if (i9 != 255) {
                                            break;
                                        }
                                    } else {
                                        i3++;
                                        i4 = 0;
                                    }
                                }
                                int i10 = 0;
                                while (i10 < i8 && i3 < i) {
                                    int i11 = i3 + 1;
                                    int i12 = byteBuffer4.get(i3) & 255;
                                    if (i12 == 3 && i4 >= 2) {
                                        i10--;
                                    } else if (i12 == 0) {
                                        i4++;
                                        i10++;
                                        i3 = i11;
                                    }
                                    i4 = 0;
                                    i10++;
                                    i3 = i11;
                                }
                            }
                        }
                    }
                    position2 = i;
                }
            }
        }
        this.consecutiveDroppedInputBufferCount = 0;
        int codecBufferFlags = getCodecBufferFlags(la1Var);
        if ((Build.VERSION.SDK_INT < 34 || (codecBufferFlags & 32) == 0) && !this.tunneling) {
            this.buffersInCodecCount++;
        }
    }

    @Override // dv
    public void onRelease() {
        tv6 tv6Var = this.videoSink;
        if (tv6Var == null || !this.ownsVideoSink) {
            return;
        }
        tv6Var.release();
    }

    @Override // v83, dv
    public void onReset() {
        try {
            super.onReset();
        } finally {
            this.hasSetVideoSink = false;
            this.startPositionUs = -9223372036854775807L;
            this.nextOutputBufferToProcessPresentationTimeUs = -9223372036854775807L;
            this.isApplyingContainerHagcMetadata = false;
            zw4 zw4Var = this.placeholderSurface;
            if (zw4Var != null) {
                zw4Var.release();
                this.placeholderSurface = null;
            }
        }
    }

    @Override // dv
    public void onStarted() {
        this.droppedFrames = 0;
        ((ac6) getClock()).getClass();
        this.droppedFrameAccumulationStartTimeMs = SystemClock.elapsedRealtime();
        this.totalVideoFrameProcessingOffsetUs = 0L;
        this.videoFrameProcessingOffsetCount = 0;
        tv6 tv6Var = this.videoSink;
        if (tv6Var != null) {
            tv6Var.e();
        } else {
            this.videoFrameReleaseControl.d();
        }
    }

    @Override // dv
    public void onStopped() {
        B();
        int i = this.videoFrameProcessingOffsetCount;
        if (i != 0) {
            nv6 nv6Var = this.eventDispatcher;
            long j = this.totalVideoFrameProcessingOffsetUs;
            Handler handler = nv6Var.a;
            if (handler != null) {
                handler.post(new lv6(nv6Var, j, i));
            }
            this.totalVideoFrameProcessingOffsetUs = 0L;
            this.videoFrameProcessingOffsetCount = 0;
        }
        tv6 tv6Var = this.videoSink;
        if (tv6Var != null) {
            tv6Var.d();
        } else {
            vu6 vu6Var = this.videoFrameReleaseControl;
            vu6Var.e = false;
            vu6Var.i = -9223372036854775807L;
            av6 av6Var = vu6Var.c;
            av6Var.d = false;
            xu6 xu6Var = av6Var.c;
            if (xu6Var != null) {
                xu6Var.b();
            }
            av6Var.a();
        }
        wu6 wu6Var = this.videoFrameReleaseEarlyTimeForecaster;
        if (wu6Var != null) {
            wu6Var.b();
        }
    }

    @Override // v83, dv
    public void onStreamChanged(t02[] t02VarArr, long j, long j2, uk3 uk3Var) {
        super.onStreamChanged(t02VarArr, j, j2, uk3Var);
        wu6 wu6Var = this.videoFrameReleaseEarlyTimeForecaster;
        if (wu6Var != null) {
            wu6Var.b();
        }
    }

    @Override // v83
    public boolean processOutputBuffer(long j, long j2, o83 o83Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, t02 t02Var) {
        long j4;
        long j5;
        h93 h93Var;
        o83Var.getClass();
        long outputStreamOffsetUs = j3 - getOutputStreamOffsetUs();
        boolean z3 = this.videoFrameReleaseControl.i != -9223372036854775807L;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            Long peek = this.discardedDecoderInputBufferTimestamps.peek();
            if (peek == null || peek.longValue() >= j3) {
                break;
            }
            this.discardedDecoderInputBufferTimestamps.poll();
            this.frameRateEstimator.b(1000 * peek.longValue());
            if (peek.longValue() < getLastResetPositionUs() || z3) {
                i5++;
            } else {
                i4++;
            }
        }
        updateDroppedBufferCounters(i4, 0);
        this.decoderCounters.d += i5;
        this.frameRateEstimator.b(j3 * 1000);
        tv6 tv6Var = this.videoSink;
        if (tv6Var != null) {
            if (!z || z2) {
                return tv6Var.j(j3, new d93(this, o83Var, i, outputStreamOffsetUs));
            }
            skipOutputBuffer(o83Var, i, outputStreamOffsetUs);
            return true;
        }
        long j6 = j3;
        int a = this.videoFrameReleaseControl.a(j6, j, j2, getOutputStreamStartPositionUs(), z, z2, this.frameRateEstimator.a(), this.frameRateEstimator.h, this.videoFrameReleaseInfo);
        wu6 wu6Var = this.videoFrameReleaseEarlyTimeForecaster;
        if (wu6Var != null && a != 5 && a != 4) {
            wu6Var.a(j6, this.videoFrameReleaseInfo.a);
        }
        if (a != 5) {
            j6 = -9223372036854775807L;
        }
        this.nextOutputBufferToProcessPresentationTimeUs = j6;
        if (a == 0) {
            ((ac6) getClock()).getClass();
            long nanoTime = System.nanoTime();
            su6 su6Var = this.frameMetadataListener;
            if (su6Var != null) {
                su6Var.onVideoFrameAboutToBeRendered(outputStreamOffsetUs, nanoTime, t02Var, getCodecOutputMediaFormat());
                j4 = outputStreamOffsetUs;
            } else {
                j4 = outputStreamOffsetUs;
            }
            renderOutputBufferV21(o83Var, i, j4, nanoTime);
            updateVideoFrameProcessingOffsetCounters(this.videoFrameReleaseInfo.a);
            return true;
        }
        if (a != 1) {
            if (a == 2) {
                dropOutputBuffer(o83Var, i, outputStreamOffsetUs);
                updateVideoFrameProcessingOffsetCounters(this.videoFrameReleaseInfo.a);
                return true;
            }
            if (a == 3) {
                skipOutputBuffer(o83Var, i, outputStreamOffsetUs);
                updateVideoFrameProcessingOffsetCounters(this.videoFrameReleaseInfo.a);
                return true;
            }
            if (a != 4 && a != 5) {
                le6.f(String.valueOf(a));
            }
            return false;
        }
        uu6 uu6Var = this.videoFrameReleaseInfo;
        long j7 = uu6Var.b;
        long j8 = uu6Var.a;
        if (shouldSkipBuffersWithIdenticalReleaseTime() && j7 == this.lastFrameReleaseTimeNs) {
            skipOutputBuffer(o83Var, i, outputStreamOffsetUs);
            h93Var = this;
        } else {
            su6 su6Var2 = this.frameMetadataListener;
            if (su6Var2 != null) {
                su6Var2.onVideoFrameAboutToBeRendered(outputStreamOffsetUs, j7, t02Var, getCodecOutputMediaFormat());
                j5 = outputStreamOffsetUs;
            } else {
                j5 = outputStreamOffsetUs;
            }
            renderOutputBufferV21(o83Var, i, j5, j7);
            h93Var = this;
            j7 = j7;
        }
        h93Var.updateVideoFrameProcessingOffsetCounters(j8);
        h93Var.lastFrameReleaseTimeNs = j7;
        return true;
    }

    @Override // v83, cc5
    public void render(long j, long j2) {
        tv6 tv6Var = this.videoSink;
        if (tv6Var != null) {
            try {
                tv6Var.render(j, j2);
            } catch (sv6 e) {
                throw createRendererException(e, e.a, 7001);
            }
        }
        super.render(j, j2);
    }

    public void renderOutputBufferV21(o83 o83Var, int i, long j, long j2) {
        Surface surface;
        Trace.beginSection("releaseOutputBuffer");
        o83Var.e(i, j2);
        Trace.endSection();
        this.decoderCounters.e++;
        this.consecutiveDroppedFrameCount = 0;
        if (this.videoSink == null) {
            uv6 uv6Var = this.decodedVideoSize;
            if (!uv6Var.equals(uv6.d) && !uv6Var.equals(this.reportedVideoSize)) {
                this.reportedVideoSize = uv6Var;
                this.eventDispatcher.c(uv6Var);
            }
            vu6 vu6Var = this.videoFrameReleaseControl;
            boolean z = vu6Var.f != 3;
            vu6Var.f = 3;
            ((ac6) vu6Var.l).getClass();
            vu6Var.h = et6.T(SystemClock.elapsedRealtime());
            if (!z || (surface = this.displaySurface) == null) {
                return;
            }
            this.eventDispatcher.b(surface);
            this.haveReportedFirstFrameRenderedForCurrentSurface = true;
        }
    }

    @Override // v83
    public void renderToEndOfStream() {
        tv6 tv6Var = this.videoSink;
        if (tv6Var != null) {
            tv6Var.g();
        } else if (getLastBufferInStreamPresentationTimeUs() != -9223372036854775807L) {
            this.nextOutputBufferToProcessPresentationTimeUs = getLastBufferInStreamPresentationTimeUs();
        }
    }

    @Override // v83
    public void resetCodecStateForFlush() {
        super.resetCodecStateForFlush();
        this.discardedDecoderInputBufferTimestamps.clear();
        this.buffersInCodecCount = 0;
        this.consecutiveDroppedInputBufferCount = 0;
        this.isFlushRequired = false;
        this.nextOutputBufferToProcessPresentationTimeUs = -9223372036854775807L;
        ds dsVar = this.av1SampleDependencyParser;
        if (dsVar != null) {
            dsVar.b = null;
            ByteBuffer byteBuffer = dsVar.a;
            byteBuffer.position(byteBuffer.limit());
        }
    }

    public void setOutputSurfaceV23(o83 o83Var, Surface surface) {
        try {
            o83Var.j(surface);
        } catch (Throwable th) {
            th.printStackTrace();
            throw new ob6(th);
        }
    }

    @Override // v83, dv, cc5
    public void setPlaybackSpeed(float f, float f2) {
        super.setPlaybackSpeed(f, f2);
        tv6 tv6Var = this.videoSink;
        if (tv6Var != null) {
            tv6Var.b(f);
        } else {
            this.videoFrameReleaseControl.g(f);
        }
        wu6 wu6Var = this.videoFrameReleaseEarlyTimeForecaster;
        if (wu6Var != null) {
            wu6Var.c(f);
        }
    }

    public void setVideoEffects(List<Object> list) {
        if (list.equals(tu6.a)) {
            tv6 tv6Var = this.videoSink;
            if (tv6Var == null || !tv6Var.t()) {
                return;
            }
            this.videoSink.s();
            return;
        }
        this.videoEffects = list;
        tv6 tv6Var2 = this.videoSink;
        if (tv6Var2 != null) {
            tv6Var2.m(list);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f1, code lost:

        if ((r7 + 1) >= 8) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f3, code lost:

        if (r7 < 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f5, code lost:

        r4 = ((s44) r6.get(r7)).b.limit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0102, code lost:

        r4 = r3.position();
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    @Override // v83
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean shouldDiscardDecoderInputBuffer(la1 la1Var) {
        boolean z;
        ByteBuffer byteBuffer;
        t44 t44Var;
        jk2 jk2Var;
        boolean z2 = false;
        if (!A(la1Var)) {
            boolean z3 = la1Var.e < getLastResetPositionUs();
            wu6 wu6Var = this.videoFrameReleaseEarlyTimeForecaster;
            if (wu6Var != null) {
                long j = la1Var.e;
                long j2 = wu6Var.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j - wu6Var.a) * wu6Var.c) + wu6Var.b);
                if (j2 != -9223372036854775807L && j2 < this.minEarlyUsToDropDecoderInput) {
                    z = true;
                    if ((!z3 || z) && !la1Var.hasSupplementalData()) {
                        if (la1Var.notDependedOn()) {
                            if (this.av1SampleDependencyParser != null) {
                                s83 codecInfo = getCodecInfo();
                                codecInfo.getClass();
                                if (codecInfo.b.equals("video/av01") && (byteBuffer = la1Var.c) != null) {
                                    boolean z4 = z3 || this.consecutiveDroppedInputBufferCount <= 0;
                                    ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                                    asReadOnlyBuffer.flip();
                                    ds dsVar = this.av1SampleDependencyParser;
                                    ByteBuffer byteBuffer2 = dsVar.a;
                                    if (byteBuffer2.hasRemaining()) {
                                        dsVar.a(sx8.b(byteBuffer2));
                                        ByteBuffer byteBuffer3 = dsVar.a;
                                        byteBuffer3.position(byteBuffer3.limit());
                                    }
                                    ArrayList b = sx8.b(asReadOnlyBuffer);
                                    dsVar.a(b);
                                    int size = b.size() - 1;
                                    int i = 0;
                                    while (size >= 0) {
                                        s44 s44Var = (s44) b.get(size);
                                        byte b2 = s44Var.a;
                                        if (b2 != 2 && b2 != 15) {
                                            if ((b2 == 3 && !z4) || ((b2 != 6 && b2 != 3) || (t44Var = dsVar.b) == null)) {
                                                break;
                                            }
                                            try {
                                                jk2Var = new jk2(t44Var, s44Var);
                                            } catch (r44 unused) {
                                                jk2Var = null;
                                            }
                                            if (jk2Var != null) {
                                                if (jk2Var.b) {
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                        if (((s44) b.get(size)).a == 6 || ((s44) b.get(size)).a == 3) {
                                            i++;
                                        }
                                        size--;
                                    }
                                    int limit = asReadOnlyBuffer.limit();
                                    if (limit == 0) {
                                        la1Var.clear();
                                    } else if (limit != asReadOnlyBuffer.limit()) {
                                        f93 f93Var = this.codecMaxValues;
                                        f93Var.getClass();
                                        if (f93Var.c + limit < asReadOnlyBuffer.capacity() && !la1Var.getFlag(1073741824)) {
                                            ByteBuffer byteBuffer4 = la1Var.c;
                                            byteBuffer4.getClass();
                                            byteBuffer4.position(limit);
                                        }
                                    }
                                }
                            }
                            if (z2) {
                                if (!z3) {
                                    this.consecutiveDroppedInputBufferCount++;
                                }
                                this.discardedDecoderInputBufferTimestamps.add(Long.valueOf(la1Var.e));
                            }
                            return z2;
                        }
                        la1Var.clear();
                        z2 = true;
                        if (z2) {
                        }
                        return z2;
                    }
                }
            }
            z = false;
            if (!z3) {
            }
            if (la1Var.notDependedOn()) {
            }
            z2 = true;
            if (z2) {
            }
            return z2;
        }
        return false;
    }

    public boolean shouldDropBuffersToKeyframe(long j, long j2, boolean z) {
        return j < -500000 && !z;
    }

    public boolean shouldDropFrame(long j, long j2, boolean z) {
        return shouldDropOutputBuffer(j, j2, z);
    }

    public boolean shouldDropOutputBuffer(long j, long j2, boolean z) {
        return j < -30000 && !z;
    }

    @Override // v83
    public final boolean shouldFlushCodec() {
        boolean z;
        if (super.shouldFlushCodec()) {
            t02 codecInputFormat = getCodecInputFormat();
            long streamEndPositionUs = getStreamEndPositionUs();
            if (streamEndPositionUs != -9223372036854775807L) {
                if (getSkippedFlushOffsetUs() + 1 + streamEndPositionUs <= Long.MAX_VALUE - (getOutputStreamOffsetUs() + streamEndPositionUs)) {
                    z = false;
                    if (this.scrubbingModeParameters != null || this.isFlushRequired || this.tunneling || ((codecInputFormat != null && codecInputFormat.v > 0) || z || getLastBufferInStreamPresentationTimeUs() != -9223372036854775807L)) {
                        return true;
                    }
                }
            }
            z = true;
            if (this.scrubbingModeParameters != null) {
            }
            return true;
        }
        return false;
    }

    public boolean shouldForceReleaseFrame(long j, long j2) {
        return shouldForceRenderOutputBuffer(j, j2);
    }

    public boolean shouldForceRenderOutputBuffer(long j, long j2) {
        return j < -30000 && j2 > 100000;
    }

    public boolean shouldIgnoreFrame(long j, long j2, long j3, boolean z, boolean z2) {
        if (this.videoSink != null && this.ownsVideoSink) {
            j2 -= getBufferTimestampAdjustmentUs();
        }
        return shouldDropBuffersToKeyframe(j, j3, z) && maybeDropBuffersToKeyframe(j2, z2);
    }

    @Override // v83
    public boolean shouldInitCodec(s83 s83Var) {
        return z(s83Var);
    }

    @Override // v83
    public final boolean shouldReleaseCodecInsteadOfFlushing() {
        s83 codecInfo = getCodecInfo();
        if (this.videoSink != null && codecInfo != null) {
            String str = codecInfo.a;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder") || str.equals("c2.mtk.vp9.decoder")) {
                return true;
            }
        }
        return super.shouldReleaseCodecInsteadOfFlushing();
    }

    public boolean shouldSkipBuffersWithIdenticalReleaseTime() {
        return true;
    }

    public boolean shouldUseDetachedSurface(s83 s83Var) {
        return Build.VERSION.SDK_INT >= 35 && s83Var.h;
    }

    public boolean shouldUsePlaceholderSurface(s83 s83Var) {
        if (this.tunneling || codecNeedsSetOutputSurfaceWorkaround(s83Var.a)) {
            return false;
        }
        return !s83Var.f || zw4.b(this.context);
    }

    public void skipOutputBuffer(o83 o83Var, int i, long j) {
        Trace.beginSection("skipVideoBuffer");
        o83Var.c(i);
        Trace.endSection();
        this.decoderCounters.f++;
    }

    @Override // v83
    public int supportsFormat(w83 w83Var, t02 t02Var) {
        boolean z;
        Context context = this.context;
        int i = 0;
        if (!ev3.m(t02Var.t)) {
            return of4.a(0, 0, 0, 0);
        }
        boolean z2 = t02Var.x != null;
        List x = x(context, w83Var, t02Var, z2, false);
        if (z2 && x.isEmpty()) {
            x = x(context, w83Var, t02Var, false, false);
        }
        if (x.isEmpty()) {
            return of4.a(1, 0, 0, 0);
        }
        if (!v83.supportsFormatDrm(t02Var)) {
            return of4.a(2, 0, 0, 0);
        }
        s83 s83Var = (s83) x.get(0);
        boolean e = s83Var.e(context, t02Var);
        if (!e) {
            for (int i2 = 1; i2 < x.size(); i2++) {
                s83 s83Var2 = (s83) x.get(i2);
                if (s83Var2.e(context, t02Var)) {
                    z = false;
                    e = true;
                    s83Var = s83Var2;
                    break;
                }
            }
        }
        z = true;
        int i3 = e ? 4 : 3;
        int i4 = s83Var.f(t02Var) ? 16 : 8;
        int i5 = s83Var.g ? 64 : 0;
        int i6 = z ? ConnectionsManager.RequestFlagNeedQuickAck : 0;
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(t02Var.t) && !ol2.b(context)) {
            i6 = FontInfo.NUMBER_OF_CHAR_CODES;
        }
        if (e) {
            List x2 = x(context, w83Var, t02Var, z2, true);
            if (!x2.isEmpty()) {
                HashMap hashMap = b93.a;
                ArrayList arrayList = new ArrayList(x2);
                Collections.sort(arrayList, new e40(new os2(context, t02Var, (byte) 18), (byte) 5));
                s83 s83Var3 = (s83) arrayList.get(0);
                if (s83Var3.e(context, t02Var) && s83Var3.f(t02Var)) {
                    i = 32;
                }
            }
        }
        return i3 | i4 | i | i5 | i6;
    }

    @Override // dv, cc5
    public boolean supportsResetPositionWithoutKeyFrameReset(long j) {
        if (getLargestQueuedPresentationTimeUs() == -9223372036854775807L || j < this.lastResetToKeyFramePositionUs) {
            return false;
        }
        long lastProcessedOutputBufferTimeUs = getLastProcessedOutputBufferTimeUs();
        return lastProcessedOutputBufferTimeUs == -9223372036854775807L || j > lastProcessedOutputBufferTimeUs;
    }

    public void updateDroppedBufferCounters(int i, int i2) {
        ia1 ia1Var = this.decoderCounters;
        ia1Var.h += i;
        int i3 = i + i2;
        ia1Var.g += i3;
        this.droppedFrames += i3;
        int i4 = this.consecutiveDroppedFrameCount + i3;
        this.consecutiveDroppedFrameCount = i4;
        ia1Var.i = Math.max(i4, ia1Var.i);
        int i5 = this.maxDroppedFramesToNotify;
        if (i5 <= 0 || this.droppedFrames < i5) {
            return;
        }
        B();
    }

    public void updateVideoFrameProcessingOffsetCounters(long j) {
        ia1 ia1Var = this.decoderCounters;
        ia1Var.k += j;
        ia1Var.l++;
        this.totalVideoFrameProcessingOffsetUs += j;
        this.videoFrameProcessingOffsetCount++;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Surface y(s83 s83Var) {
        boolean z;
        yw4 yw4Var;
        tv6 tv6Var = this.videoSink;
        if (tv6Var != null) {
            return tv6Var.a();
        }
        Surface surface = this.displaySurface;
        if (surface != null) {
            return surface;
        }
        zw4 zw4Var = null;
        if (shouldUseDetachedSurface(s83Var)) {
            return null;
        }
        wy8.p(shouldUsePlaceholderSurface(s83Var));
        zw4 zw4Var2 = this.placeholderSurface;
        if (zw4Var2 != null && zw4Var2.a != s83Var.f) {
            if (zw4Var2 != null) {
                zw4Var2.release();
                this.placeholderSurface = null;
            } else {
                zw4Var = zw4Var2;
            }
            zw4Var2 = zw4Var;
        }
        if (zw4Var2 != null) {
            return zw4Var2;
        }
        Context context = this.context;
        boolean z2 = s83Var.f;
        boolean z3 = false;
        if (!z2) {
            int i = zw4.d;
        } else if (!zw4.b(context)) {
            z = false;
            wy8.p(z);
            yw4Var = new yw4("ExoPlayer:PlaceholderSurface");
            int i2 = !z2 ? zw4.d : 0;
            yw4Var.start();
            Handler handler = new Handler(yw4Var.getLooper(), yw4Var);
            yw4Var.b = handler;
            yw4Var.a = new qm1(handler);
            synchronized (yw4Var) {
                yw4Var.b.obtainMessage(1, i2, 0).sendToTarget();
                while (yw4Var.e == null && yw4Var.d == null && yw4Var.c == null) {
                    try {
                        yw4Var.wait();
                    } catch (InterruptedException unused) {
                        z3 = true;
                    }
                }
            }
            if (z3) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = yw4Var.d;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = yw4Var.c;
            if (error != null) {
                throw error;
            }
            zw4 zw4Var3 = yw4Var.e;
            zw4Var3.getClass();
            this.placeholderSurface = zw4Var3;
            return zw4Var3;
        }
        z = true;
        wy8.p(z);
        yw4Var = new yw4("ExoPlayer:PlaceholderSurface");
        if (!z2) {
        }
        yw4Var.start();
        Handler handler2 = new Handler(yw4Var.getLooper(), yw4Var);
        yw4Var.b = handler2;
        yw4Var.a = new qm1(handler2);
        synchronized (yw4Var) {
        }
    }

    public final boolean z(s83 s83Var) {
        if (this.videoSink != null) {
            return true;
        }
        Surface surface = this.displaySurface;
        return (surface != null && surface.isValid()) || shouldUseDetachedSurface(s83Var) || shouldUsePlaceholderSurface(s83Var);
    }
}
