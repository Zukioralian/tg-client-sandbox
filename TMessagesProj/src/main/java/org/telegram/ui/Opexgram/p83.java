package org.telegram.ui.Opexgram;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import java.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;

public class p83 extends v83 implements l83 {
    private boolean allowPositionDiscontinuity;
    private final yo audioSink;
    private boolean audioSinkNeedsReset;
    private int codecMaxInputSize;
    private boolean codecNeedsDiscardChannelsWorkaround;
    private boolean codecNeedsVorbisToAndroidChannelMappingWorkaround;
    private final Context context;
    private long currentPositionUs;
    private t02 decryptOnlyCodecFormat;
    private final po eventDispatcher;
    private long firstNotReadyTimeMs;
    private boolean hasBeenReady;
    private boolean hasPendingReportedSkippedSilence;
    private boolean hasReportedAudioPositionAdvancing;
    private t02 inputFormat;
    private boolean isStarted;
    private final s33 loudnessCodecController;
    private long nextBufferToWritePresentationTimeUs;
    private final AtomicBoolean processOutputBufferResultHolder;
    private int rendererPriority;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p83(Context context, n83 n83Var, w83 w83Var, boolean z, Handler handler, qo qoVar, yo yoVar) {
        super(context.getApplicationContext(), 1, n83Var, w83Var, z);
        s33 s33Var = Build.VERSION.SDK_INT >= 35 ? new s33() : null;
        this.context = context.getApplicationContext();
        this.audioSink = yoVar;
        this.loudnessCodecController = s33Var;
        this.rendererPriority = -1000;
        this.eventDispatcher = new po(handler, qoVar);
        this.processOutputBufferResultHolder = new AtomicBoolean();
        this.nextBufferToWritePresentationTimeUs = -9223372036854775807L;
        this.firstNotReadyTimeMs = -9223372036854775807L;
        this.hasBeenReady = false;
    }

    public static boolean access$102(p83 renderer, boolean value) {
        return renderer.hasPendingReportedSkippedSilence = value;
    }

    public static boolean access$202(p83 renderer, boolean value) {
        return renderer.hasReportedAudioPositionAdvancing = value;
    }

    public static po access$300(p83 renderer) {
        return renderer.eventDispatcher;
    }

    public static s33 access$700(p83 renderer) {
        return renderer.loudnessCodecController;
    }

    public static gb5 z(w83 w83Var, t02 t02Var, boolean z, yo yoVar) {
        if (t02Var.t == null) {
            qj2 qj2Var = sj2.b;
            return gb5.e;
        }
        if (((eb1) yoVar).j(t02Var) != 0) {
            List e = b93.e("audio/raw", false, false);
            s83 s83Var = e.isEmpty() ? null : (s83) e.get(0);
            if (s83Var != null) {
                return sj2.u(s83Var);
            }
        }
        return b93.g(w83Var, t02Var, z, false);
    }

    public final /* synthetic */ void A(long j, int i, ByteBuffer byteBuffer) {
        this.processOutputBufferResultHolder.set(((eb1) this.audioSink).m(j, i, byteBuffer));
    }

    public final void B() {
        yo yoVar = this.audioSink;
        isEnded();
        long h = ((eb1) yoVar).h();
        if (h != Long.MIN_VALUE) {
            if (!this.allowPositionDiscontinuity) {
                h = Math.max(this.currentPositionUs, h);
            }
            this.currentPositionUs = h;
            this.allowPositionDiscontinuity = false;
        }
    }

    @Override // v83
    public pa1 canReuseCodec(s83 s83Var, t02 t02Var, t02 t02Var2, boolean z) {
        pa1 b = s83Var.b(t02Var, t02Var2);
        int i = b.e;
        if (isBypassPossible(t02Var2)) {
            i |= 32768;
        }
        if (y(s83Var, t02Var2) > this.codecMaxInputSize) {
            i |= 64;
        }
        int i2 = i;
        return new pa1(s83Var.a, t02Var, t02Var2, i2 != 0 ? (byte) 0 : b.d, i2);
    }

    public int getCodecMaxInputSize(s83 s83Var, t02 t02Var, t02[] t02VarArr) {
        int y = y(s83Var, t02Var);
        if (t02VarArr.length == 1) {
            return y;
        }
        for (t02 t02Var2 : t02VarArr) {
            if (s83Var.b(t02Var, t02Var2).d != 0) {
                y = Math.max(y, y(s83Var, t02Var2));
            }
        }
        return y;
    }

    @Override // v83
    public float getCodecOperatingRateV23(float f, t02 t02Var, t02[] t02VarArr) {
        MediaFormat codecOutputMediaFormat;
        int i = -1;
        for (t02 t02Var2 : t02VarArr) {
            int i2 = t02Var2.P;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1 && (codecOutputMediaFormat = getCodecOutputMediaFormat()) != null && codecOutputMediaFormat.containsKey("sample-rate")) {
            i = codecOutputMediaFormat.getInteger("sample-rate");
        }
        if (i == -1) {
            return -1.0f;
        }
        return i * f;
    }

    @Override // v83
    public List<s83> getDecoderInfos(w83 w83Var, t02 t02Var, boolean z) {
        Context context = this.context;
        gb5 z2 = z(w83Var, t02Var, z, this.audioSink);
        HashMap hashMap = b93.a;
        ArrayList arrayList = new ArrayList(z2);
        Collections.sort(arrayList, new e40(new os2(context, t02Var, (byte) 18), (byte) 5));
        return arrayList;
    }

    @Override // v83
    public long getDurationToProgressUs(long j, long j2, boolean z) {
        boolean z2 = ((eb1) this.audioSink).n() && this.nextBufferToWritePresentationTimeUs != -9223372036854775807L;
        if (!this.isStarted) {
            return (z2 || super.isEnded()) ? 1000000L : 10000L;
        }
        long g = ((eb1) this.audioSink).g();
        if (this.hasReportedAudioPositionAdvancing && z2 && g != -9223372036854775807L) {
            return Math.max(10000L, (long) ((Math.min(g, this.nextBufferToWritePresentationTimeUs - j) / (getPlaybackParameters() != null ? getPlaybackParameters().a : 1.0f)) / 2.0f));
        }
        return 10000L;
    }

    @Override // v83
    public m83 getMediaCodecConfiguration(s83 s83Var, t02 t02Var, MediaCrypto mediaCrypto, float f) {
        boolean z;
        this.codecMaxInputSize = getCodecMaxInputSize(s83Var, t02Var, getStreamFormats());
        String str = s83Var.a;
        HashSet hashSet = ae3.a;
        if (Build.VERSION.SDK_INT < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(Build.MANUFACTURER)) {
            String str2 = Build.DEVICE;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                z = true;
                this.codecNeedsDiscardChannelsWorkaround = z;
                String str3 = s83Var.a;
                this.codecNeedsVorbisToAndroidChannelMappingWorkaround = !str3.equals("OMX.google.opus.decoder") || str3.equals("c2.android.opus.decoder") || str3.equals("OMX.google.vorbis.decoder") || str3.equals("c2.android.vorbis.decoder");
                MediaFormat mediaFormat = getMediaFormat(t02Var, s83Var.c, this.codecMaxInputSize, f);
                this.decryptOnlyCodecFormat = ("audio/raw".equals(s83Var.b) || "audio/raw".equals(t02Var.t)) ? null : t02Var;
                return new m83(s83Var, mediaFormat, t02Var, null, mediaCrypto, this.loudnessCodecController);
            }
        }
        z = false;
        this.codecNeedsDiscardChannelsWorkaround = z;
        String str32 = s83Var.a;
        this.codecNeedsVorbisToAndroidChannelMappingWorkaround = !str32.equals("OMX.google.opus.decoder") || str32.equals("c2.android.opus.decoder") || str32.equals("OMX.google.vorbis.decoder") || str32.equals("c2.android.vorbis.decoder");
        MediaFormat mediaFormat2 = getMediaFormat(t02Var, s83Var.c, this.codecMaxInputSize, f);
        this.decryptOnlyCodecFormat = ("audio/raw".equals(s83Var.b) || "audio/raw".equals(t02Var.t)) ? null : t02Var;
        return new m83(s83Var, mediaFormat2, t02Var, null, mediaCrypto, this.loudnessCodecController);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0048, code lost:

        if ("AXON 7 mini".equals(r11) == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MediaFormat getMediaFormat(t02 t02Var, String str, int i, float f) {
        int i2;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        int i3 = t02Var.N;
        String str2 = t02Var.t;
        mediaFormat.setInteger("channel-count", i3);
        int i4 = t02Var.P;
        mediaFormat.setInteger("sample-rate", i4);
        jv8.b(mediaFormat, t02Var.w);
        jv8.a(mediaFormat, "max-input-size", i);
        int i5 = 0;
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            HashSet hashSet = ae3.a;
            if (Build.VERSION.SDK_INT == 23) {
                String str3 = Build.MODEL;
                if (!"ZTE B2017G".equals(str3)) {
                }
            }
            mediaFormat.setFloat("operating-rate", f);
        }
        if ("audio/ac4".equals(str2)) {
            Pair b = dv0.b(t02Var);
            if (b != null) {
                jv8.a(mediaFormat, "profile", ((Integer) b.first).intValue());
                jv8.a(mediaFormat, "level", ((Integer) b.second).intValue());
            }
            if (Build.VERSION.SDK_INT <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 24) {
            if (((eb1) this.audioSink).j(et6.G(4, t02Var.N, i4)) == 2) {
                mediaFormat.setInteger("pcm-encoding", 4);
            }
        }
        if (i6 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i6 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.rendererPriority));
        }
        if (Objects.equals(str2, "audio/iamf")) {
            fn fnVar = ((eb1) this.audioSink).t;
            im imVar = fnVar instanceof np ? ((np) fnVar).g : null;
            int i7 = 12;
            if (imVar == null) {
                ak7.f("MediaCodecAudioRenderer", "AudioCapabilities from the AudioSink are null, using default stereo output layout.");
                mediaFormat.setInteger("channel-mask", 12);
                mediaFormat.setInteger("max-output-channel-count", 2);
            } else {
                ek2 ek2Var = ei2.a;
                sj2 sj2Var = imVar.d;
                int size = sj2Var.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size) {
                        i2 = 0;
                        break;
                    }
                    Object obj = sj2Var.get(i8);
                    i8++;
                    Integer num = (Integer) obj;
                    i2 = num.intValue();
                    if (ei2.a.contains(num)) {
                        break;
                    }
                }
                if (i2 != 0) {
                    i7 = i2;
                } else {
                    sj2 sj2Var2 = imVar.c;
                    int size2 = sj2Var2.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size2) {
                            break;
                        }
                        Object obj2 = sj2Var2.get(i9);
                        i9++;
                        Integer num2 = (Integer) obj2;
                        int intValue = num2.intValue();
                        if (ei2.a.contains(num2)) {
                            i5 = intValue;
                            break;
                        }
                    }
                    if (i5 != 0) {
                        i7 = i5;
                    }
                }
                int bitCount = Integer.bitCount(i7);
                mediaFormat.setInteger("channel-mask", i7);
                mediaFormat.setInteger("max-output-channel-count", bitCount);
            }
        }
        applyCodecParametersToMediaFormat(mediaFormat);
        return mediaFormat;
    }

    @Override // cc5, ec5
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // l83
    public jx4 getPlaybackParameters() {
        return ((eb1) this.audioSink).z;
    }

    @Override // l83
    public long getPositionUs() {
        if (getState() == 2) {
            B();
        }
        return this.currentPositionUs;
    }

    @Override // v83
    public void handleInputBufferSupplementalData(la1 la1Var) {
        t02 t02Var;
        cb1 cb1Var;
        if (Build.VERSION.SDK_INT < 29 || (t02Var = la1Var.a) == null || !Objects.equals(t02Var.t, "audio/opus") || !isBypassEnabled()) {
            return;
        }
        ByteBuffer byteBuffer = la1Var.f;
        byteBuffer.getClass();
        t02 t02Var2 = la1Var.a;
        t02Var2.getClass();
        int i = t02Var2.R;
        if (byteBuffer.remaining() == 8) {
            int i2 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            eb1 eb1Var = (eb1) this.audioSink;
            lp lpVar = eb1Var.v;
            if (lpVar == null || !lpVar.c() || (cb1Var = eb1Var.r) == null || !cb1Var.e.k) {
                return;
            }
            eb1Var.v.d(i, i2);
        }
    }

    @Override // v83, dv, hy4
    public void handleMessage(int i, Object obj) {
        s33 s33Var;
        if (i == 2) {
            yo yoVar = this.audioSink;
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            eb1 eb1Var = (eb1) yoVar;
            if (eb1Var.M != floatValue) {
                eb1Var.M = floatValue;
                if (eb1Var.p()) {
                    eb1Var.v.a.setVolume(eb1Var.M);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 3) {
            fm fmVar = (fm) obj;
            yo yoVar2 = this.audioSink;
            fmVar.getClass();
            eb1 eb1Var2 = (eb1) yoVar2;
            if (eb1Var2.w.equals(fmVar)) {
                return;
            }
            eb1Var2.w = fmVar;
            if (eb1Var2.a0) {
                return;
            }
            eb1Var2.v();
            return;
        }
        if (i == 6) {
            bs bsVar = (bs) obj;
            yo yoVar3 = this.audioSink;
            bsVar.getClass();
            ((eb1) yoVar3).A(bsVar);
            return;
        }
        if (i == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            eb1 eb1Var3 = (eb1) this.audioSink;
            eb1Var3.Y = audioDeviceInfo;
            lp lpVar = eb1Var3.v;
            if (lpVar != null) {
                lpVar.a.setPreferredDevice(audioDeviceInfo);
                return;
            }
            return;
        }
        if (i == 16) {
            obj.getClass();
            this.rendererPriority = ((Integer) obj).intValue();
            o83 codec = getCodec();
            if (codec == null || Build.VERSION.SDK_INT < 35) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.rendererPriority));
            codec.setParameters(bundle);
            return;
        }
        if (i == 9) {
            yo yoVar4 = this.audioSink;
            obj.getClass();
            eb1 eb1Var4 = (eb1) yoVar4;
            eb1Var4.A = ((Boolean) obj).booleanValue();
            db1 db1Var = new db1(eb1Var4.F() ? jx4.d : eb1Var4.z, -9223372036854775807L, -9223372036854775807L);
            if (eb1Var4.p()) {
                eb1Var4.x = db1Var;
                return;
            } else {
                eb1Var4.y = db1Var;
                return;
            }
        }
        if (i == 10) {
            obj.getClass();
            int intValue = ((Integer) obj).intValue();
            ((eb1) this.audioSink).z(intValue);
            if (Build.VERSION.SDK_INT < 35 || (s33Var = this.loudnessCodecController) == null) {
                return;
            }
            s33Var.d(intValue);
            return;
        }
        if (i != 19) {
            if (i != 20) {
                super.handleMessage(i, obj);
                return;
            }
            yo yoVar5 = this.audioSink;
            obj.getClass();
            ((eb1) yoVar5).y((fn) obj);
            return;
        }
        yo yoVar6 = this.audioSink;
        obj.getClass();
        int intValue2 = ((Integer) obj).intValue();
        eb1 eb1Var5 = (eb1) yoVar6;
        eb1Var5.getClass();
        if (intValue2 == 0 || intValue2 == -1) {
            intValue2 = -1;
        }
        if (eb1Var5.Z != intValue2) {
            eb1Var5.Z = intValue2;
            eb1Var5.v();
        }
    }

    @Override // l83
    public boolean hasSkippedSilenceSinceLastCall() {
        boolean z = this.hasPendingReportedSkippedSilence;
        this.hasPendingReportedSkippedSilence = false;
        return z;
    }

    @Override // v83, dv, cc5
    public boolean isEnded() {
        if (!super.isEnded()) {
            return false;
        }
        eb1 eb1Var = (eb1) this.audioSink;
        if (eb1Var.p()) {
            return eb1Var.Q && !eb1Var.n();
        }
        return true;
    }

    @Override // cc5
    public boolean isReady() {
        if (((eb1) this.audioSink).n()) {
            this.firstNotReadyTimeMs = -9223372036854775807L;
            this.hasBeenReady = true;
            return true;
        }
        if (!this.hasBeenReady || !this.isStarted || !isSourceReady() || hasReadStreamToEnd()) {
            return false;
        }
        ((ac6) getClock()).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.firstNotReadyTimeMs;
        if (j != -9223372036854775807L) {
            return elapsedRealtime - j < 100;
        }
        this.firstNotReadyTimeMs = elapsedRealtime;
        return true;
    }

    @Override // v83
    public void onCodecError(Exception exc) {
        ak7.d("MediaCodecAudioRenderer", "Audio codec error", exc);
        po poVar = this.eventDispatcher;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new ko(poVar, exc, (byte) 0));
        }
    }

    @Override // v83
    public void onCodecInitialized(String str, m83 m83Var, long j, long j2) {
        po poVar = this.eventDispatcher;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new oo((Object) poVar, (Object) str, j, j2, (byte) 0));
        }
    }

    @Override // v83
    public void onCodecParametersChanged(bv0 bv0Var) {
        po poVar = this.eventDispatcher;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new m(poVar, bv0Var, (byte) 16));
        }
    }

    @Override // v83
    public void onCodecReleased(String str) {
        po poVar = this.eventDispatcher;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new m(poVar, str, (byte) 15));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:

        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:

        r2.eventDispatcher.a(r2.decoderCounters);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:

        throw r0;
     */
    @Override // v83, dv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDisabled() {
        this.audioSinkNeedsReset = true;
        this.inputFormat = null;
        this.nextBufferToWritePresentationTimeUs = -9223372036854775807L;
        this.hasReportedAudioPositionAdvancing = false;
        try {
            ((eb1) this.audioSink).f();
        } finally {
            super.onDisabled();
        }
    }

    @Override // v83, dv
    public void onEnabled(boolean z, boolean z2) {
        super.onEnabled(z, z2);
        po poVar = this.eventDispatcher;
        ia1 ia1Var = this.decoderCounters;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new lo(poVar, ia1Var, (byte) 1));
        }
        boolean z3 = getConfiguration().b;
        yo yoVar = this.audioSink;
        if (z3) {
            eb1 eb1Var = (eb1) yoVar;
            wy8.p(eb1Var.U);
            if (!eb1Var.a0) {
                eb1Var.a0 = true;
                eb1Var.v();
            }
        } else {
            eb1 eb1Var2 = (eb1) yoVar;
            if (eb1Var2.a0) {
                eb1Var2.a0 = false;
                eb1Var2.v();
            }
        }
        ((eb1) this.audioSink).o = getPlayerId();
        ((np) ((eb1) this.audioSink).t).f = getClock();
        ((eb1) this.audioSink).p = new vg5((Object) this, (byte) 25);
    }

    @Override // v83
    public pa1 onInputFormatChanged(v02 v02Var) {
        t02 t02Var = v02Var.b;
        t02Var.getClass();
        this.inputFormat = t02Var;
        pa1 onInputFormatChanged = super.onInputFormatChanged(v02Var);
        po poVar = this.eventDispatcher;
        Handler handler = poVar.a;
        if (handler != null) {
            handler.post(new o(poVar, t02Var, onInputFormatChanged, (byte) 5));
        }
        return onInputFormatChanged;
    }

    @Override // v83
    public void onOutputFormatChanged(t02 t02Var, MediaFormat mediaFormat) {
        int integer;
        t02 t02Var2 = this.decryptOnlyCodecFormat;
        oj2 oj2Var = null;
        if (t02Var2 != null) {
            t02Var = t02Var2;
        } else if (getCodec() != null) {
            mediaFormat.getClass();
            String str = t02Var.t;
            int i = t02Var.N;
            int F = "audio/raw".equals(str) ? t02Var.Q : (Build.VERSION.SDK_INT < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? et6.F(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2 : mediaFormat.getInteger("pcm-encoding");
            int integer2 = mediaFormat.getInteger("channel-count");
            int i2 = t02Var.O;
            if (i2 == -1 || i != integer2) {
                i2 = -1;
            }
            if (mediaFormat.containsKey("channel-mask") && (integer = mediaFormat.getInteger("channel-mask")) != 0 && Integer.bitCount(integer) == integer2) {
                i2 = integer;
            }
            s02 s02Var = new s02();
            s02Var.s = ev3.n("audio/raw");
            s02Var.P = F;
            s02Var.Q = t02Var.R;
            s02Var.R = t02Var.S;
            s02Var.l = t02Var.m;
            s02Var.a = t02Var.a;
            s02Var.b = t02Var.b;
            s02Var.c = sj2.q(t02Var.c);
            s02Var.d = t02Var.d;
            s02Var.e = t02Var.e;
            s02Var.f = t02Var.f;
            s02Var.M = integer2;
            s02Var.N = i2;
            s02Var.O = mediaFormat.getInteger("sample-rate");
            t02Var = new t02(s02Var);
            boolean z = this.codecNeedsDiscardChannelsWorkaround;
            int i3 = t02Var.N;
            if (z && i3 == 6 && i < 6) {
                wy8.b(i, "Invalid initialCapacity: %s", i >= 0);
                int[] iArr = new int[i];
                int i4 = 0;
                int i5 = 0;
                while (i4 < i) {
                    int i6 = i5 + 1;
                    if (i6 > iArr.length) {
                        int length = iArr.length;
                        if (i6 < 0) {
                            gk3.d("cannot store more than MAX_VALUE elements");
                            return;
                        }
                        int i7 = length + (length >> 1) + 1;
                        if (i7 < i6) {
                            i7 = Integer.highestOneBit(i5) << 1;
                        }
                        if (i7 < 0) {
                            i7 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        }
                        iArr = Arrays.copyOf(iArr, i7);
                    }
                    int[] iArr2 = iArr;
                    iArr[i5] = i4;
                    i4++;
                    i5 = i6;
                    iArr = iArr2;
                }
                oj2Var = i5 == 0 ? oj2.c : new oj2(i5, iArr);
            } else if (this.codecNeedsVorbisToAndroidChannelMappingWorkaround) {
                if (i3 == 3) {
                    oj2Var = d07.a;
                } else if (i3 == 5) {
                    oj2Var = d07.b;
                } else if (i3 == 6) {
                    oj2Var = d07.c;
                } else if (i3 == 7) {
                    oj2Var = d07.d;
                } else if (i3 != 8) {
                    oj2 oj2Var2 = d07.a;
                } else {
                    oj2Var = d07.e;
                }
            }
        }
        try {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 29) {
                if (!isBypassEnabled() || getConfiguration().a == 0) {
                    eb1 eb1Var = (eb1) this.audioSink;
                    eb1Var.getClass();
                    wy8.p(i8 >= 29);
                    eb1Var.k = (byte) 0;
                } else {
                    yo yoVar = this.audioSink;
                    byte b = getConfiguration().a;
                    eb1 eb1Var2 = (eb1) yoVar;
                    eb1Var2.getClass();
                    wy8.p(i8 >= 29);
                    eb1Var2.k = b;
                }
            }
            yo yoVar2 = this.audioSink;
            ir5 ir5Var = new ir5(t02Var);
            ir5Var.c = oj2Var;
            ir5Var.d = getTimeline();
            ir5Var.e = getMediaPeriodId();
            ((eb1) yoVar2).c(ir5Var.i());
            updateCodecOperatingRate();
        } catch (to e) {
            throw createRendererException(e, e.a, 5001);
        }
    }

    @Override // v83
    public void onOutputStreamOffsetUsChanged(long j) {
        ((eb1) this.audioSink).L = j;
    }

    public void onPositionDiscontinuity() {
        this.allowPositionDiscontinuity = true;
    }

    @Override // v83, dv
    public void onPositionReset(long j, boolean z, boolean z2) {
        super.onPositionReset(j, z, z2);
        ((eb1) this.audioSink).f();
        this.currentPositionUs = j;
        this.nextBufferToWritePresentationTimeUs = -9223372036854775807L;
        this.firstNotReadyTimeMs = -9223372036854775807L;
        this.hasBeenReady = false;
        this.hasPendingReportedSkippedSilence = false;
        this.hasReportedAudioPositionAdvancing = false;
        this.allowPositionDiscontinuity = true;
    }

    @Override // v83
    public void onProcessedStreamChange() {
        ((eb1) this.audioSink).I = true;
    }

    @Override // dv
    public void onRelease() {
        s33 s33Var;
        ((np) ((eb1) this.audioSink).t).d();
        if (Build.VERSION.SDK_INT < 35 || (s33Var = this.loudnessCodecController) == null) {
            return;
        }
        s33Var.b();
    }

    @Override // v83, dv
    public void onReset() {
        this.hasPendingReportedSkippedSilence = false;
        this.hasReportedAudioPositionAdvancing = false;
        this.nextBufferToWritePresentationTimeUs = -9223372036854775807L;
        try {
            super.onReset();
        } finally {
            if (this.audioSinkNeedsReset) {
                this.audioSinkNeedsReset = false;
                ((eb1) this.audioSink).w();
            }
        }
    }

    @Override // dv
    public void onStarted() {
        ((eb1) this.audioSink).r();
        this.isStarted = true;
    }

    @Override // dv
    public void onStopped() {
        B();
        this.isStarted = false;
        ((eb1) this.audioSink).q();
        this.hasReportedAudioPositionAdvancing = false;
        this.firstNotReadyTimeMs = -9223372036854775807L;
        this.hasBeenReady = false;
    }

    @Override // v83
    public boolean processOutputBuffer(long j, long j2, o83 o83Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, t02 t02Var) {
        p83 p83Var;
        byteBuffer.getClass();
        this.nextBufferToWritePresentationTimeUs = -9223372036854775807L;
        if (this.decryptOnlyCodecFormat != null && (i2 & 2) != 0) {
            o83Var.getClass();
            o83Var.c(i);
            return true;
        }
        if (z) {
            if (o83Var != null) {
                o83Var.c(i);
            }
            this.decoderCounters.f += i3;
            ((eb1) this.audioSink).I = true;
            return true;
        }
        try {
            try {
                p83Var = this;
                try {
                    ca caVar = new ca(p83Var, byteBuffer, j3, i3);
                    if (o83Var != null) {
                        o83Var.h(caVar);
                    } else {
                        caVar.run();
                    }
                    if (!p83Var.processOutputBufferResultHolder.get()) {
                        p83Var.nextBufferToWritePresentationTimeUs = j3;
                        return false;
                    }
                    if (o83Var != null) {
                        o83Var.c(i);
                    }
                    p83Var.decoderCounters.e += i3;
                    return true;
                } catch (uo e) {
                    e = e;
                    uo uoVar = e;
                    throw p83Var.createRendererException(uoVar, p83Var.inputFormat, uoVar.a, (!p83Var.isBypassEnabled() || p83Var.getConfiguration().a == 0) ? 5001 : 5004);
                } catch (xo e2) {
                    e = e2;
                    xo xoVar = e;
                    throw p83Var.createRendererException(xoVar, t02Var, xoVar.b, (!p83Var.isBypassEnabled() || p83Var.getConfiguration().a == 0) ? 5002 : 5003);
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
                fi5.e(e4);
                return false;
            }
        } catch (uo e5) {
            e = e5;
            p83Var = this;
        } catch (xo e6) {
            e = e6;
            p83Var = this;
        }
    }

    @Override // v83
    public void renderToEndOfStream() {
        try {
            ((eb1) this.audioSink).t();
            if (getLastBufferInStreamPresentationTimeUs() != -9223372036854775807L) {
                this.nextBufferToWritePresentationTimeUs = getLastBufferInStreamPresentationTimeUs();
            }
        } catch (xo e) {
            throw createRendererException(e, e.c, e.b, isBypassEnabled() ? 5003 : 5002);
        }
    }

    @Override // l83
    public void setPlaybackParameters(jx4 jx4Var) {
        ((eb1) this.audioSink).C(jx4Var);
    }

    @Override // v83
    public boolean shouldUseBypass(t02 t02Var) {
        if (getConfiguration().a != 0) {
            int x = x(t02Var);
            if ((x & t90.AUDIO_CONTENT_BUFFER_SIZE) != 0 && (getConfiguration().a == 2 || (x & ConnectionsManager.RequestFlagDoNotWaitFloodWait) != 0 || (t02Var.R == 0 && t02Var.S == 0))) {
                return true;
            }
        }
        return ((eb1) this.audioSink).j(t02Var) != 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:

        if ((r3.isEmpty() ? null : (s83) r3.get(0)) != null) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
    @Override // v83
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int supportsFormat(w83 w83Var, t02 t02Var) {
        int i;
        boolean z;
        boolean z2 = true;
        int a = of4.a(1, 0, 0, 0);
        if (!ev3.i(t02Var.t)) {
            return of4.a(0, 0, 0, 0);
        }
        boolean z3 = t02Var.X != 0;
        boolean supportsFormatDrm = v83.supportsFormatDrm(t02Var);
        int i2 = 8;
        if (supportsFormatDrm) {
            if (z3) {
                List e = b93.e("audio/raw", false, false);
            }
            i = x(t02Var);
            if (((eb1) this.audioSink).j(t02Var) != 0) {
                return of4.a(4, 8, 32, i);
            }
            if ("audio/raw".equals(t02Var.t) || ((eb1) this.audioSink).j(t02Var) != 0) {
                if (((eb1) this.audioSink).j(et6.G(2, t02Var.N, t02Var.P)) != 0) {
                    gb5 z4 = z(w83Var, t02Var, false, this.audioSink);
                    if (!z4.isEmpty()) {
                        if (!supportsFormatDrm) {
                            return of4.a(2, 0, 0, 0);
                        }
                        s83 s83Var = (s83) z4.get(0);
                        boolean e2 = s83Var.e(this.context, t02Var);
                        if (!e2) {
                            for (int i3 = 1; i3 < z4.d; i3++) {
                                s83 s83Var2 = (s83) z4.get(i3);
                                if (s83Var2.e(this.context, t02Var)) {
                                    z = false;
                                    s83Var = s83Var2;
                                    break;
                                }
                            }
                        }
                        z = true;
                        z2 = e2;
                        int i4 = z2 ? 4 : 3;
                        if (z2 && s83Var.f(t02Var)) {
                            i2 = 16;
                        }
                        return i4 | i2 | 32 | (s83Var.g ? 64 : 0) | (z ? ConnectionsManager.RequestFlagNeedQuickAck : 0) | i;
                    }
                }
            }
            return a;
        }
        i = 0;
        if ("audio/raw".equals(t02Var.t)) {
        }
        if (((eb1) this.audioSink).j(et6.G(2, t02Var.N, t02Var.P)) != 0) {
        }
        return a;
    }

    public final int x(t02 t02Var) {
        xm a;
        eb1 eb1Var = (eb1) this.audioSink;
        if (eb1Var.c0) {
            a = xm.d;
        } else {
            bn b = ((np) eb1Var.t).b(eb1Var.i(t02Var));
            wm wmVar = new wm();
            wmVar.a = b.a;
            wmVar.b = b.b;
            wmVar.c = b.c;
            a = wmVar.a();
        }
        if (!a.a) {
            return 0;
        }
        int i = a.b ? 1536 : t90.AUDIO_CONTENT_BUFFER_SIZE;
        return a.c ? i | ConnectionsManager.RequestFlagListenAfterCancel : i;
    }

    public final int y(s83 s83Var, t02 t02Var) {
        if ("OMX.google.raw.decoder".equals(s83Var.a) && Build.VERSION.SDK_INT == 23 && !et6.Q(this.context)) {
            return -1;
        }
        return t02Var.u;
    }

    @Override // dv, cc5
    public l83 getMediaClock() {
        return this;
    }
}
