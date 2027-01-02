package org.telegram.ui.Opexgram;
import java.util.Iterator;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import java.util.Objects;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.ConnectionsManager;

public abstract class v83 extends dv {
    private static final byte[] ADAPTATION_WORKAROUND_BUFFER = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};
    private bv0 activeCodecParameters;
    private final float assumedMinimumCodecOperatingRate;
    private ArrayDeque<s83> availableCodecInfos;
    private final la1 buffer;
    private final iv bypassBatchBuffer;
    private boolean bypassDrainAndReinitialize;
    private boolean bypassEnabled;
    private final la1 bypassSampleBuffer;
    private boolean bypassSampleBufferPending;
    private o83 codec;
    private int codecAdaptationWorkaroundMode;
    private final n83 codecAdapterFactory;
    private int codecDrainAction;
    private int codecDrainState;
    private dl1 codecDrmSession;
    private boolean codecHasOutputMediaFormat;
    private long codecHotswapDeadlineMs;
    private s83 codecInfo;
    private t02 codecInputFormat;
    private boolean codecNeedsAdaptationWorkaroundBuffer;
    private boolean codecNeedsEosFlushWorkaround;
    private boolean codecNeedsEosPropagation;
    private boolean codecNeedsSosFlushWorkaround;
    private float codecOperatingRate;
    private MediaFormat codecOutputMediaFormat;
    private boolean codecOutputMediaFormatChanged;
    private boolean codecReceivedBuffers;
    private boolean codecReceivedEos;
    private int codecReconfigurationState;
    private boolean codecReconfigured;
    private boolean codecRegisteredOnBufferAvailableListener;
    private final Context context;
    private float currentPlaybackSpeed;
    protected ia1 decoderCounters;
    private final boolean enableDecoderFallback;
    private boolean experimentalEnableProcessedStreamChangedAtStart;
    private boolean hasSkippedFlushAndWaitingForQueueInputBuffer;
    private t02 inputFormat;
    private int inputIndex;
    private boolean inputStreamEnded;
    private boolean isDecodeOnlyOutputBuffer;
    private boolean isOutputBufferStale;
    private long largestQueuedPresentationTimeUs;
    private long largestQueuedPresentationTimeWithinDurationUs;
    private long largestStaleModifiedPresentationTimeUs;
    private bv0 lastDispatchedCodecParameters;
    private long lastOutputBufferProcessedRealtimeMs;
    private long lastProcessedOutputBufferTimeUs;
    private final w83 mediaCodecSelector;
    private MediaCrypto mediaCrypto;
    private boolean needToNotifyOutputFormatChangeAfterStreamChange;
    private final la1 noDataBuffer;
    private final w44 oggOpusAudioPacketizer;
    private ByteBuffer outputBuffer;
    private final MediaCodec.BufferInfo outputBufferInfo;
    private t02 outputFormat;
    private int outputIndex;
    private boolean outputStreamEnded;
    private u83 outputStreamInfo;
    private boolean pendingOutputEndOfStream;
    private final ArrayDeque<u83> pendingOutputStreamChanges;
    private gr1 pendingPlaybackException;
    private t83 preferredDecoderInitializationException;
    private final AtomicInteger readDataResultHolder;
    private long renderTimeLimitMs;
    private boolean shouldSkipAdaptationWorkaroundOutputBuffer;
    private long skippedFlushOffsetUs;
    private dl1 sourceDrmSession;
    private ek2 subscribedCodecParameterKeys;
    private float targetPlaybackSpeed;
    private boolean waitingForFirstSampleInFormat;
    private bc5 wakeupListener;

    public v83(Context context, int i, n83 n83Var, w83 w83Var, boolean z) {
        super(i);
        this.context = context.getApplicationContext();
        this.codecAdapterFactory = n83Var;
        w83Var.getClass();
        this.mediaCodecSelector = w83Var;
        this.enableDecoderFallback = z;
        this.assumedMinimumCodecOperatingRate = 0.0f;
        this.readDataResultHolder = new AtomicInteger();
        this.noDataBuffer = new la1(0, 0);
        this.buffer = new la1(0, 0);
        this.bypassSampleBuffer = new la1(2, 0);
        iv ivVar = new iv(2, 0);
        ivVar.r = (byte) 32;
        this.bypassBatchBuffer = ivVar;
        this.outputBufferInfo = new MediaCodec.BufferInfo();
        this.currentPlaybackSpeed = 1.0f;
        this.targetPlaybackSpeed = 1.0f;
        this.renderTimeLimitMs = -9223372036854775807L;
        this.pendingOutputStreamChanges = new ArrayDeque<>();
        this.outputStreamInfo = u83.i;
        ivVar.b(0);
        ivVar.c.order(ByteOrder.nativeOrder());
        w44 w44Var = new w44();
        w44Var.a = fo.a;
        w44Var.c = 0;
        w44Var.b = 2;
        this.oggOpusAudioPacketizer = w44Var;
        this.codecOperatingRate = -1.0f;
        this.codecAdaptationWorkaroundMode = 0;
        this.codecReconfigurationState = 0;
        this.inputIndex = -1;
        this.outputIndex = -1;
        this.codecHotswapDeadlineMs = -9223372036854775807L;
        this.largestQueuedPresentationTimeUs = -9223372036854775807L;
        this.largestQueuedPresentationTimeWithinDurationUs = -9223372036854775807L;
        this.lastProcessedOutputBufferTimeUs = -9223372036854775807L;
        this.lastOutputBufferProcessedRealtimeMs = -9223372036854775807L;
        this.codecDrainState = 0;
        this.codecDrainAction = 0;
        this.decoderCounters = new ia1();
        this.hasSkippedFlushAndWaitingForQueueInputBuffer = false;
        this.skippedFlushOffsetUs = 0L;
        this.largestStaleModifiedPresentationTimeUs = -9223372036854775807L;
        int i2 = ek2.c;
        this.subscribedCodecParameterKeys = nb5.p;
        bv0 bv0Var = bv0.b;
        this.activeCodecParameters = bv0Var;
        this.lastDispatchedCodecParameters = bv0Var;
    }

    public static boolean supportsFormatDrm(t02 t02Var) {
        int i = t02Var.X;
        return i == 0 || i == 2;
    }

    public final void applyCodecParametersToMediaFormat(MediaFormat mediaFormat) {
        if (Build.VERSION.SDK_INT >= 29) {
            for (Object object : this.activeCodecParameters.a.entrySet()) {
                Map.Entry entry = (Map.Entry) object;
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    mediaFormat.setString(str, null);
                } else if (value instanceof Integer) {
                    mediaFormat.setInteger(str, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    mediaFormat.setLong(str, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    mediaFormat.setFloat(str, ((Float) value).floatValue());
                } else if (value instanceof String) {
                    mediaFormat.setString(str, (String) value);
                } else if (value instanceof ByteBuffer) {
                    mediaFormat.setByteBuffer(str, (ByteBuffer) value);
                }
            }
        }
    }

    public abstract pa1 canReuseCodec(s83 s83Var, t02 t02Var, t02 t02Var2, boolean z);

    public r83 createDecoderException(Throwable th, s83 s83Var) {
        return new r83(th, s83Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x031e, code lost:

        r23.bypassSampleBufferPending = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(long j, long j2) throws gr1 {
        int i;
        int i2;
        boolean z = true;
        wy8.p(!this.outputStreamEnded);
        if (this.bypassBatchBuffer.f()) {
            iv ivVar = this.bypassBatchBuffer;
            ByteBuffer byteBuffer = ivVar.c;
            int i3 = this.outputIndex;
            int i4 = ivVar.p;
            long j3 = ivVar.e;
            boolean m = m(getLastResetPositionUs(), this.bypassBatchBuffer.n);
            boolean isEndOfStream = this.bypassBatchBuffer.isEndOfStream();
            t02 t02Var = this.outputFormat;
            t02Var.getClass();
            if (!processOutputBuffer(j, j2, null, byteBuffer, i3, 0, i4, j3, m, isEndOfStream, t02Var)) {
                return false;
            }
            onProcessedOutputBuffer(this.bypassBatchBuffer.n);
            this.bypassBatchBuffer.clear();
        }
        if (this.inputStreamEnded) {
            this.outputStreamEnded = true;
            return false;
        }
        if (this.bypassSampleBufferPending) {
            wy8.p(this.bypassBatchBuffer.d(this.bypassSampleBuffer));
            this.bypassSampleBufferPending = false;
        }
        if (this.bypassDrainAndReinitialize) {
            if (this.bypassBatchBuffer.f()) {
                return true;
            }
            this.bypassEnabled = false;
            r();
            this.bypassDrainAndReinitialize = false;
            maybeInitCodecOrBypass();
            if (!this.bypassEnabled) {
                return false;
            }
        }
        wy8.p(!this.inputStreamEnded);
        v02 formatHolder = getFormatHolder();
        this.bypassSampleBuffer.clear();
        while (true) {
            this.bypassSampleBuffer.clear();
            int readSource = readSource(formatHolder, this.bypassSampleBuffer, 0);
            if (readSource == -5) {
                onInputFormatChanged(formatHolder);
                break;
            }
            if (readSource != -4) {
                if (readSource != -3) {
                    le6.d();
                    return false;
                }
                if (hasReadStreamToEnd()) {
                    k().h = this.largestQueuedPresentationTimeUs;
                }
            } else {
                if (this.bypassSampleBuffer.isEndOfStream()) {
                    this.inputStreamEnded = z;
                    k().h = this.largestQueuedPresentationTimeUs;
                    break;
                }
                this.largestQueuedPresentationTimeUs = Math.max(this.largestQueuedPresentationTimeUs, this.bypassSampleBuffer.e);
                if (hasReadStreamToEnd() || this.buffer.isLastSample()) {
                    k().h = this.largestQueuedPresentationTimeUs;
                }
                byte[] bArr = null;
                if (this.waitingForFirstSampleInFormat) {
                    t02 t02Var2 = this.inputFormat;
                    t02Var2.getClass();
                    this.outputFormat = t02Var2;
                    if (Objects.equals(t02Var2.t, "audio/opus") && !this.outputFormat.w.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.outputFormat.w.get(0);
                        int i5 = ((bArr2[11] & 255) << 8) | (bArr2[10] & 255);
                        s02 a = this.outputFormat.a();
                        a.Q = i5;
                        this.outputFormat = new t02(a);
                    }
                    onOutputFormatChanged(this.outputFormat, null);
                    this.waitingForFirstSampleInFormat = false;
                }
                this.bypassSampleBuffer.c();
                t02 t02Var3 = this.outputFormat;
                if (t02Var3 != null && Objects.equals(t02Var3.t, "audio/opus")) {
                    if (this.bypassSampleBuffer.hasSupplementalData()) {
                        la1 la1Var = this.bypassSampleBuffer;
                        la1Var.a = this.outputFormat;
                        handleInputBufferSupplementalData(la1Var);
                    }
                    long lastResetPositionUs = getLastResetPositionUs();
                    la1 la1Var2 = this.bypassSampleBuffer;
                    if (lastResetPositionUs - la1Var2.e <= 80000) {
                        w44 w44Var = this.oggOpusAudioPacketizer;
                        List list = this.outputFormat.w;
                        w44Var.getClass();
                        la1Var2.c.getClass();
                        if (la1Var2.c.limit() - la1Var2.c.position() != 0) {
                            if (w44Var.b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(0);
                            }
                            ByteBuffer byteBuffer2 = la1Var2.c;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i6 = limit - position;
                            int i7 = (i6 + 255) / 255;
                            int i8 = i7 + 27 + i6;
                            if (w44Var.b == 2) {
                                i = bArr != null ? bArr.length + 28 : 47;
                                i8 = i + 44 + i8;
                            } else {
                                i = 0;
                            }
                            if (w44Var.a.capacity() < i8) {
                                w44Var.a = ByteBuffer.allocate(i8).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                w44Var.a.clear();
                            }
                            ByteBuffer byteBuffer3 = w44Var.a;
                            if (w44Var.b == 2) {
                                if (bArr != null) {
                                    w44.a(byteBuffer3, 0L, 0, 1, true);
                                    i2 = limit;
                                    byteBuffer3.put(h39.a(bArr.length));
                                    byteBuffer3.put(bArr);
                                    byteBuffer3.putInt(22, et6.p(byteBuffer3.arrayOffset(), bArr.length + 28, 0, byteBuffer3.array()));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i2 = limit;
                                    byteBuffer3.put(w44.d);
                                }
                                byteBuffer3.put(w44.e);
                            } else {
                                i2 = limit;
                            }
                            int b = w44Var.c + ((int) ((jy8.b(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            w44Var.c = b;
                            w44.a(byteBuffer3, b, w44Var.b, i7, false);
                            for (int i9 = 0; i9 < i7; i9++) {
                                if (i6 >= 255) {
                                    byteBuffer3.put((byte) -1);
                                    i6 -= 255;
                                } else {
                                    byteBuffer3.put((byte) i6);
                                    i6 = 0;
                                }
                            }
                            int i10 = i2;
                            while (position < i10) {
                                byteBuffer3.put(byteBuffer2.get(position));
                                position++;
                            }
                            byteBuffer2.position(byteBuffer2.limit());
                            byteBuffer3.flip();
                            if (w44Var.b == 2) {
                                byteBuffer3.putInt(i + 66, et6.p(byteBuffer3.arrayOffset() + i + 44, byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            } else {
                                byteBuffer3.putInt(22, et6.p(byteBuffer3.arrayOffset(), byteBuffer3.limit() - byteBuffer3.position(), 0, byteBuffer3.array()));
                            }
                            w44Var.b++;
                            w44Var.a = byteBuffer3;
                            la1Var2.clear();
                            la1Var2.b(w44Var.a.remaining());
                            la1Var2.c.put(w44Var.a);
                            la1Var2.c();
                        }
                    }
                }
                if (this.bypassBatchBuffer.f()) {
                    long lastResetPositionUs2 = getLastResetPositionUs();
                    if (m(lastResetPositionUs2, this.bypassBatchBuffer.n) != m(lastResetPositionUs2, this.bypassSampleBuffer.e)) {
                        break;
                    }
                }
                if (!this.bypassBatchBuffer.d(this.bypassSampleBuffer)) {
                    break;
                }
                z = true;
            }
        }
        if (this.bypassBatchBuffer.f()) {
            this.bypassBatchBuffer.c();
        }
        return this.bypassBatchBuffer.f() || this.inputStreamEnded || this.bypassDrainAndReinitialize;
    }

    public final boolean e() {
        if (this.codecReceivedBuffers) {
            this.codecDrainState = 1;
            if (shouldReleaseCodecInsteadOfFlushing()) {
                this.codecDrainAction = 3;
                return false;
            }
            this.codecDrainAction = 2;
        } else {
            w();
        }
        return true;
    }

    public void experimentalEnableProcessedStreamChangedAtStart() {
        this.experimentalEnableProcessedStreamChangedAtStart = true;
    }

    public final boolean f(long j, long j2) throws gr1 {
        o83 o83Var = this.codec;
        o83Var.getClass();
        if (this.outputIndex < 0) {
            int g = o83Var.g(this.outputBufferInfo);
            if (g < 0) {
                if (g != -2) {
                    if (this.codecNeedsEosPropagation && (this.inputStreamEnded || this.codecDrainState == 2)) {
                        p();
                    }
                    long j3 = this.lastOutputBufferProcessedRealtimeMs;
                    if (j3 != -9223372036854775807L) {
                        long j4 = j3 + 100;
                        ((ac6) getClock()).getClass();
                        if (j4 < System.currentTimeMillis()) {
                            p();
                            return false;
                        }
                    }
                    return false;
                }
                this.codecHasOutputMediaFormat = true;
                o83 o83Var2 = this.codec;
                o83Var2.getClass();
                MediaFormat outputFormat = o83Var2.getOutputFormat();
                if (this.codecAdaptationWorkaroundMode != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
                    this.shouldSkipAdaptationWorkaroundOutputBuffer = true;
                    return true;
                }
                if (Build.VERSION.SDK_INT >= 29 && !this.subscribedCodecParameterKeys.isEmpty()) {
                    bv0 bv0Var = new bv0(bv0.a(outputFormat, this.subscribedCodecParameterKeys).a);
                    if (!bv0Var.equals(this.lastDispatchedCodecParameters)) {
                        this.lastDispatchedCodecParameters = bv0Var;
                        onCodecParametersChanged(bv0Var);
                    }
                }
                this.codecOutputMediaFormat = outputFormat;
                this.codecOutputMediaFormatChanged = true;
                return true;
            }
            long j5 = this.largestStaleModifiedPresentationTimeUs;
            this.isOutputBufferStale = j5 != -9223372036854775807L && this.outputBufferInfo.presentationTimeUs <= j5;
            MediaCodec.BufferInfo bufferInfo = this.outputBufferInfo;
            bufferInfo.presentationTimeUs -= this.skippedFlushOffsetUs;
            if (this.shouldSkipAdaptationWorkaroundOutputBuffer) {
                this.shouldSkipAdaptationWorkaroundOutputBuffer = false;
                o83Var.c(g);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                p();
                return false;
            }
            this.outputIndex = g;
            ByteBuffer outputBuffer = o83Var.getOutputBuffer(g);
            this.outputBuffer = outputBuffer;
            if (outputBuffer != null) {
                outputBuffer.position(this.outputBufferInfo.offset);
                ByteBuffer byteBuffer = this.outputBuffer;
                MediaCodec.BufferInfo bufferInfo2 = this.outputBufferInfo;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            updateOutputFormatForTime(this.outputBufferInfo.presentationTimeUs);
        }
        u83 u83Var = this.outputStreamInfo;
        u83 u83Var2 = u83.i;
        boolean z = ((u83Var.f & 1) == 0 || u83Var.e == -9223372036854775807L || this.outputBufferInfo.presentationTimeUs - getOutputStreamOffsetUs() < this.outputStreamInfo.e) ? false : true;
        boolean z2 = this.isOutputBufferStale || this.hasSkippedFlushAndWaitingForQueueInputBuffer || this.outputBufferInfo.presentationTimeUs < getLastResetPositionUs() || z;
        this.isDecodeOnlyOutputBuffer = z2;
        long j6 = this.outputStreamInfo.h;
        boolean z3 = (j6 == -9223372036854775807L || j6 > this.outputBufferInfo.presentationTimeUs || z) ? false : true;
        ByteBuffer byteBuffer2 = this.outputBuffer;
        int i = this.outputIndex;
        MediaCodec.BufferInfo bufferInfo3 = this.outputBufferInfo;
        int i2 = bufferInfo3.flags;
        long j7 = bufferInfo3.presentationTimeUs;
        t02 t02Var = this.outputFormat;
        t02Var.getClass();
        if (!processOutputBuffer(j, j2, o83Var, byteBuffer2, i, i2, 1, j7, z2, z3, t02Var)) {
            return false;
        }
        onProcessedOutputBuffer(this.outputBufferInfo.presentationTimeUs);
        boolean z4 = (this.outputBufferInfo.flags & 4) != 0;
        if (!z4 && this.codecReceivedEos && z3) {
            ((ac6) getClock()).getClass();
            this.lastOutputBufferProcessedRealtimeMs = System.currentTimeMillis();
        }
        this.outputIndex = -1;
        this.outputBuffer = null;
        if (!z4) {
            return true;
        }
        p();
        return false;
    }

    public final boolean flushOrReinitializeCodec() {
        boolean i = i();
        if (i) {
            maybeInitCodecOrBypass();
        }
        return i;
    }

    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    public final boolean g() throws gr1 {
        int i;
        int r15;
        o83 o83Var;
        u83 k = k();
        ij5 stream = getStream();
        stream.getClass();
        k.f = stream.a();
        if (this.codec != null && (i = this.codecDrainState) != 2 && !this.inputStreamEnded) {
            if (i == 0 && shouldReinitCodec()) {
                if (this.codecReceivedBuffers) {
                    this.codecDrainState = 1;
                    this.codecDrainAction = 3;
                } else {
                    releaseCodec();
                    maybeInitCodecOrBypass();
                }
            }
            o83 o83Var2 = this.codec;
            o83Var2.getClass();
            if (this.inputIndex < 0) {
                int f = o83Var2.f();
                this.inputIndex = f;
                if (f >= 0) {
                    this.buffer.c = o83Var2.getInputBuffer(f);
                    this.buffer.clear();
                }
            }
            if (this.codecDrainState == 1) {
                if (!this.codecNeedsEosPropagation) {
                    this.codecReceivedEos = true;
                    o83Var2.b(this.inputIndex, 0, 4, 0L);
                    this.inputIndex = -1;
                    this.buffer.c = null;
                }
                this.codecDrainState = 2;
                return false;
            }
            if (this.codecNeedsAdaptationWorkaroundBuffer) {
                this.codecNeedsAdaptationWorkaroundBuffer = false;
                ByteBuffer byteBuffer = this.buffer.c;
                byteBuffer.getClass();
                byte[] bArr = ADAPTATION_WORKAROUND_BUFFER;
                byteBuffer.put(bArr);
                o83Var2.b(this.inputIndex, bArr.length, 0, 0L);
                this.inputIndex = -1;
                this.buffer.c = null;
                this.codecReceivedBuffers = true;
                return true;
            }
            if (this.codecReconfigurationState == 1) {
                int i2 = 0;
                while (true) {
                    t02 t02Var = this.codecInputFormat;
                    t02Var.getClass();
                    if (i2 >= t02Var.w.size()) {
                        break;
                    }
                    byte[] bArr2 = (byte[]) this.codecInputFormat.w.get(i2);
                    ByteBuffer byteBuffer2 = this.buffer.c;
                    byteBuffer2.getClass();
                    byteBuffer2.put(bArr2);
                    i2++;
                }
                this.codecReconfigurationState = 2;
            }
            ByteBuffer byteBuffer3 = this.buffer.c;
            byteBuffer3.getClass();
            int position = byteBuffer3.position();
            v02 formatHolder = getFormatHolder();
            try {
                o83Var2.h(new os2(this, formatHolder, (byte) 17));
                int i3 = this.readDataResultHolder.get();
                if (i3 == -3) {
                    if (hasReadStreamToEnd()) {
                        u83 k2 = k();
                        u83 k3 = k();
                        u83 u83Var = u83.i;
                        k2.h = (k3.f & 1) != 0 ? this.largestQueuedPresentationTimeWithinDurationUs : this.largestQueuedPresentationTimeUs;
                        return false;
                    }
                } else {
                    if (i3 == -5) {
                        if (this.codecReconfigurationState == 2) {
                            this.buffer.clear();
                            this.codecReconfigurationState = 1;
                        }
                        onInputFormatChanged(formatHolder);
                        return true;
                    }
                    if (!this.buffer.isEndOfStream()) {
                        if (this.codecReceivedBuffers || this.buffer.isKeyFrame()) {
                            la1 la1Var = this.buffer;
                            long j = la1Var.e;
                            if (!shouldDiscardDecoderInputBuffer(la1Var)) {
                                boolean flag = this.buffer.getFlag(1073741824);
                                if (flag) {
                                    h61 h61Var = this.buffer.b;
                                    if (position == 0) {
                                        h61Var.getClass();
                                    } else {
                                        int[] iArr = h61Var.d;
                                        if (iArr == null) {
                                            iArr = new int[1];
                                            h61Var.d = iArr;
                                            h61Var.i.numBytesOfClearData = iArr;
                                        }
                                        iArr[0] = iArr[0] + position;
                                    }
                                }
                                if (this.waitingForFirstSampleInFormat) {
                                    u83 k4 = k();
                                    eh ehVar = k4.d;
                                    t02 t02Var2 = this.inputFormat;
                                    t02Var2.getClass();
                                    queueAdd(ehVar, j, t02Var2);
                                    k4.g = true;
                                    this.waitingForFirstSampleInFormat = false;
                                }
                                if (this.hasSkippedFlushAndWaitingForQueueInputBuffer) {
                                    long j2 = this.largestQueuedPresentationTimeUs;
                                    long j3 = this.skippedFlushOffsetUs;
                                    r15 = 1;
                                    o83Var = o83Var2;
                                    this.largestStaleModifiedPresentationTimeUs = j2 + j3;
                                    if (j <= j2) {
                                        this.skippedFlushOffsetUs = (j2 - j) + 1 + j3;
                                    }
                                    this.largestQueuedPresentationTimeUs = j;
                                    this.largestQueuedPresentationTimeWithinDurationUs = j;
                                    this.hasSkippedFlushAndWaitingForQueueInputBuffer = false;
                                } else {
                                    r15 = 1;
                                    o83Var = o83Var2;
                                }
                                this.largestQueuedPresentationTimeUs = Math.max(this.largestQueuedPresentationTimeUs, j);
                                long streamEndPositionUs = getStreamEndPositionUs();
                                if (streamEndPositionUs == -9223372036854775807L || j - k().c < streamEndPositionUs) {
                                    this.largestQueuedPresentationTimeWithinDurationUs = Math.max(this.largestQueuedPresentationTimeWithinDurationUs, j);
                                }
                                if (hasReadStreamToEnd() || this.buffer.isLastSample()) {
                                    u83 k5 = k();
                                    u83 k6 = k();
                                    u83 u83Var2 = u83.i;
                                    k5.h = (k6.f & r15) != 0 ? this.largestQueuedPresentationTimeWithinDurationUs : this.largestQueuedPresentationTimeUs;
                                }
                                this.buffer.c();
                                if (this.buffer.hasSupplementalData()) {
                                    handleInputBufferSupplementalData(this.buffer);
                                }
                                onQueueInputBuffer(this.buffer);
                                int codecBufferFlags = getCodecBufferFlags(this.buffer);
                                long j4 = j + this.skippedFlushOffsetUs;
                                int i4 = this.inputIndex;
                                la1 la1Var2 = this.buffer;
                                if (flag) {
                                    o83Var.a(i4, la1Var2.b, j4, codecBufferFlags);
                                } else {
                                    o83 o83Var3 = o83Var;
                                    ByteBuffer byteBuffer4 = la1Var2.c;
                                    byteBuffer4.getClass();
                                    o83Var3.b(i4, byteBuffer4.limit(), codecBufferFlags, j4);
                                }
                                this.inputIndex = -1;
                                this.buffer.c = null;
                                this.codecReceivedBuffers = true;
                                this.codecReconfigurationState = 0;
                                this.decoderCounters.c++;
                                return true;
                            }
                        } else {
                            this.buffer.clear();
                            this.decoderCounters.d++;
                            if (this.codecReconfigurationState == 2) {
                                this.codecReconfigurationState = 1;
                                return true;
                            }
                        }
                        return true;
                    }
                    u83 k7 = k();
                    u83 k8 = k();
                    u83 u83Var3 = u83.i;
                    k7.h = (k8.f & 1) != 0 ? this.largestQueuedPresentationTimeWithinDurationUs : this.largestQueuedPresentationTimeUs;
                    if (this.codecReconfigurationState == 2) {
                        this.buffer.clear();
                        this.codecReconfigurationState = 1;
                    }
                    this.inputStreamEnded = true;
                    if (!this.codecReceivedBuffers) {
                        p();
                        return false;
                    }
                    if (!this.codecNeedsEosPropagation) {
                        this.codecReceivedEos = true;
                        o83Var2.b(this.inputIndex, 0, 4, 0L);
                        this.inputIndex = -1;
                        this.buffer.c = null;
                        return false;
                    }
                }
            } catch (ka1 e) {
                onCodecError(e);
                q(0);
                h();
                return true;
            }
        }
        return false;
    }

    public final o83 getCodec() {
        return this.codec;
    }

    public int getCodecBufferFlags(la1 la1Var) {
        return 0;
    }

    public final s83 getCodecInfo() {
        return this.codecInfo;
    }

    public final t02 getCodecInputFormat() {
        return this.codecInputFormat;
    }

    public abstract float getCodecOperatingRateV23(float f, t02 t02Var, t02[] t02VarArr);

    public final MediaFormat getCodecOutputMediaFormat() {
        return this.codecOutputMediaFormat;
    }

    public abstract List getDecoderInfos(w83 w83Var, t02 t02Var, boolean z) throws y83;

    @Override // dv, cc5
    public final long getDurationToProgressUs(long j, long j2) {
        return getDurationToProgressUs(j, j2, this.codecRegisteredOnBufferAvailableListener);
    }

    public long getLargestQueuedPresentationTimeUs() {
        return this.largestQueuedPresentationTimeUs;
    }

    public long getLastBufferInStreamPresentationTimeUs() {
        return this.outputStreamInfo.h;
    }

    public final long getLastProcessedOutputBufferTimeUs() {
        return this.lastProcessedOutputBufferTimeUs;
    }

    public abstract m83 getMediaCodecConfiguration(s83 s83Var, t02 t02Var, MediaCrypto mediaCrypto, float f);

    public final long getOutputStreamOffsetUs() {
        return this.outputStreamInfo.c;
    }

    public final long getOutputStreamStartPositionUs() {
        return this.outputStreamInfo.b;
    }

    public float getPlaybackSpeed() {
        return this.currentPlaybackSpeed;
    }

    public long getSkippedFlushOffsetUs() {
        return this.skippedFlushOffsetUs;
    }

    public final bc5 getWakeupListener() {
        return this.wakeupListener;
    }

    public final void h() {
        try {
            o83 o83Var = this.codec;
            o83Var.getClass();
            o83Var.flush();
        } finally {
            resetCodecStateForFlush();
        }
    }

    public abstract void handleInputBufferSupplementalData(la1 la1Var);

    @Override // dv, hy4
    public void handleMessage(int i, Object obj) {
        int i2;
        if (i == 11) {
            bc5 bc5Var = (bc5) obj;
            bc5Var.getClass();
            this.wakeupListener = bc5Var;
            return;
        }
        if (i != 21) {
            if (i != 22 || (i2 = Build.VERSION.SDK_INT) < 29) {
                return;
            }
            obj.getClass();
            ek2 ek2Var = (ek2) obj;
            if (this.subscribedCodecParameterKeys.equals(ek2Var)) {
                return;
            }
            if (i2 >= 31) {
                HashSet hashSet = new HashSet(ek2Var);
                HashSet hashSet2 = new HashSet();
                Iterator it = this.subscribedCodecParameterKeys.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (!hashSet.remove(str)) {
                        hashSet2.add(str);
                    }
                }
                o83 codec = getCodec();
                if (codec != null) {
                    if (!hashSet2.isEmpty()) {
                        codec.n(new ArrayList(hashSet2));
                    }
                    if (!hashSet.isEmpty()) {
                        codec.k(new ArrayList(hashSet));
                    }
                }
            }
            this.subscribedCodecParameterKeys = ek2Var;
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            obj.getClass();
            this.activeCodecParameters = (bv0) obj;
            o83 codec2 = getCodec();
            if (codec2 != null) {
                bv0 bv0Var = this.activeCodecParameters;
                bv0Var.getClass();
                Bundle bundle = new Bundle();
                for (Object object : bv0Var.a.entrySet()) {
                    Map.Entry entry = (Map.Entry) object;
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        if (value instanceof Integer) {
                            bundle.putInt(str2, ((Integer) value).intValue());
                        } else if (value instanceof Long) {
                            bundle.putLong(str2, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            bundle.putFloat(str2, ((Float) value).floatValue());
                        } else if (value instanceof String) {
                            bundle.putString(str2, (String) value);
                        } else if (value instanceof ByteBuffer) {
                            ByteBuffer byteBuffer = (ByteBuffer) value;
                            byte[] bArr = new byte[byteBuffer.remaining()];
                            byteBuffer.duplicate().get(bArr);
                            bundle.putByteArray(str2, bArr);
                        }
                    }
                }
                codec2.setParameters(bundle);
            }
        }
    }

    public final boolean i() {
        if (this.codec == null) {
            return false;
        }
        if (shouldReleaseCodecInsteadOfFlushing()) {
            releaseCodec();
            return true;
        }
        if (shouldFlushCodec()) {
            h();
        } else if (this.codecReceivedBuffers) {
            this.hasSkippedFlushAndWaitingForQueueInputBuffer = true;
        }
        return false;
    }

    public final boolean isBypassEnabled() {
        return this.bypassEnabled;
    }

    public final boolean isBypassPossible(t02 t02Var) {
        return this.sourceDrmSession == null && shouldUseBypass(t02Var);
    }

    @Override // dv, cc5
    public boolean isEnded() {
        return this.outputStreamEnded;
    }

    public final boolean isReadyForDecoding() {
        if (this.inputFormat == null) {
            return false;
        }
        if (isSourceReady() || this.outputIndex >= 0) {
            return true;
        }
        if (this.codecHotswapDeadlineMs == -9223372036854775807L) {
            return false;
        }
        ((ac6) getClock()).getClass();
        return SystemClock.elapsedRealtime() < this.codecHotswapDeadlineMs;
    }

    public final List j(boolean z) throws y83 {
        t02 t02Var = this.inputFormat;
        t02Var.getClass();
        List decoderInfos = getDecoderInfos(this.mediaCodecSelector, t02Var, z);
        if (!decoderInfos.isEmpty() || !z) {
            return decoderInfos;
        }
        List decoderInfos2 = getDecoderInfos(this.mediaCodecSelector, t02Var, false);
        if (!decoderInfos2.isEmpty()) {
            ak7.f("MediaCodecRenderer", "Drm session requires secure decoder for " + t02Var.t + ", but no secure decoder available. Trying to proceed with " + decoderInfos2 + ".");
        }
        return decoderInfos2;
    }

    public final u83 k() {
        return !this.pendingOutputStreamChanges.isEmpty() ? this.pendingOutputStreamChanges.getLast() : this.outputStreamInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(s83 s83Var, MediaCrypto mediaCrypto) {
        int i;
        this.codecInfo = s83Var;
        t02 t02Var = this.inputFormat;
        t02Var.getClass();
        String str = s83Var.a;
        float codecOperatingRateV23 = getCodecOperatingRateV23(this.targetPlaybackSpeed, t02Var, getStreamFormats());
        if (codecOperatingRateV23 <= this.assumedMinimumCodecOperatingRate) {
            codecOperatingRateV23 = -1.0f;
        }
        ((ac6) getClock()).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        m83 mediaCodecConfiguration = getMediaCodecConfiguration(s83Var, t02Var, mediaCrypto, codecOperatingRateV23);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            om.h(mediaCodecConfiguration, getPlayerId());
        }
        try {
            Trace.beginSection("createCodec:" + str);
            o83 a = this.codecAdapterFactory.a(mediaCodecConfiguration);
            this.codec = a;
            this.codecRegisteredOnBufferAvailableListener = a.m(new w72((Object) this, (byte) 19));
            Trace.endSection();
            ((ac6) getClock()).getClass();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!s83Var.e(this.context, t02Var)) {
                String c = t02.c(t02Var);
                Locale locale = Locale.US;
                ak7.f("MediaCodecRenderer", w80.l("Format exceeds selected codec's capabilities [", c, ", ", str, "]"));
            }
            this.codecOperatingRate = codecOperatingRateV23;
            this.codecInputFormat = t02Var;
            HashSet hashSet = ae3.a;
            boolean z = false;
            if (i2 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    i = 2;
                    this.codecAdaptationWorkaroundMode = i;
                    this.codecNeedsSosFlushWorkaround = i2 != 29 && "c2.android.aac.decoder".equals(str);
                    this.codecNeedsEosFlushWorkaround = i2 != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str3 = s83Var.a;
                    if ((i2 <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || ((i2 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && s83Var.f))) {
                        z = true;
                    }
                    this.codecNeedsEosPropagation = z;
                    this.codec.getClass();
                    if (getState() == 2) {
                        ((ac6) getClock()).getClass();
                        this.codecHotswapDeadlineMs = SystemClock.elapsedRealtime() + 1000;
                    }
                    this.decoderCounters.a++;
                    long j = elapsedRealtime2 - elapsedRealtime;
                    if (i2 >= 31 && !this.subscribedCodecParameterKeys.isEmpty()) {
                        o83 codec = getCodec();
                        codec.getClass();
                        codec.k(new ArrayList(this.subscribedCodecParameterKeys));
                    }
                    onCodecInitialized(str, mediaCodecConfiguration, elapsedRealtime2, j);
                }
            }
            if (i2 < 24 && ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str))) {
                String str4 = Build.DEVICE;
                if ("flounder".equals(str4) || "flounder_lte".equals(str4) || "grouper".equals(str4) || "tilapia".equals(str4)) {
                    i = 1;
                    this.codecAdaptationWorkaroundMode = i;
                    this.codecNeedsSosFlushWorkaround = i2 != 29 && "c2.android.aac.decoder".equals(str);
                    this.codecNeedsEosFlushWorkaround = i2 != 23 && "OMX.google.vorbis.decoder".equals(str);
                    String str32 = s83Var.a;
                    if (i2 <= 25) {
                        z = true;
                        this.codecNeedsEosPropagation = z;
                        this.codec.getClass();
                        if (getState() == 2) {
                        }
                        this.decoderCounters.a++;
                        long j2 = elapsedRealtime2 - elapsedRealtime;
                        if (i2 >= 31) {
                            o83 codec2 = getCodec();
                            codec2.getClass();
                            codec2.k(new ArrayList(this.subscribedCodecParameterKeys));
                        }
                        onCodecInitialized(str, mediaCodecConfiguration, elapsedRealtime2, j2);
                    }
                    z = true;
                    this.codecNeedsEosPropagation = z;
                    this.codec.getClass();
                    if (getState() == 2) {
                    }
                    this.decoderCounters.a++;
                    long j22 = elapsedRealtime2 - elapsedRealtime;
                    if (i2 >= 31) {
                    }
                    onCodecInitialized(str, mediaCodecConfiguration, elapsedRealtime2, j22);
                }
            }
            i = 0;
            this.codecAdaptationWorkaroundMode = i;
            this.codecNeedsSosFlushWorkaround = i2 != 29 && "c2.android.aac.decoder".equals(str);
            this.codecNeedsEosFlushWorkaround = i2 != 23 && "OMX.google.vorbis.decoder".equals(str);
            String str322 = s83Var.a;
            if (i2 <= 25) {
            }
            z = true;
            this.codecNeedsEosPropagation = z;
            this.codec.getClass();
            if (getState() == 2) {
            }
            this.decoderCounters.a++;
            long j222 = elapsedRealtime2 - elapsedRealtime;
            if (i2 >= 31) {
            }
            onCodecInitialized(str, mediaCodecConfiguration, elapsedRealtime2, j222);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean m(long j, long j2) {
        if (j2 >= j) {
            return false;
        }
        t02 t02Var = this.outputFormat;
        return t02Var == null || !Objects.equals(t02Var.t, "audio/opus") || j - j2 > 80000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x006f, code lost:

        if (r7 != 4) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0088, code lost:

        if (r2.f() != null) goto L64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void maybeInitCodecOrBypass() {
        try {
        t02 t02Var;
        if (this.codec != null || this.bypassEnabled || (t02Var = this.inputFormat) == null) {
            return;
        }
        String str = t02Var.t;
        boolean z = false;
        if (isBypassPossible(t02Var)) {
            this.bypassEnabled = false;
            r();
            if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                iv ivVar = this.bypassBatchBuffer;
                ivVar.getClass();
                ivVar.r = (byte) 32;
            } else {
                iv ivVar2 = this.bypassBatchBuffer;
                ivVar2.getClass();
                ivVar2.r = (byte) 1;
            }
            this.bypassEnabled = true;
            return;
        }
        s(this.sourceDrmSession);
        if (this.codecDrmSession != null) {
            wy8.p(this.mediaCrypto == null);
            dl1 dl1Var = this.codecDrmSession;
            p32 g = dl1Var.g();
            HashSet hashSet = ae3.a;
            if (p32.c && g != null) {
                int state = dl1Var.getState();
                if (state == 1) {
                    cl1 f = dl1Var.f();
                    f.getClass();
                    throw createRendererException(f, this.inputFormat, f.a);
                }
            }
            if (g != null) {
                try {
                    this.mediaCrypto = new MediaCrypto(g.a, g.b);
                } catch (MediaCryptoException e) {
                    throw createRendererException(e, this.inputFormat, 6006);
                }
            }
        }
        try { if (false) OpexgramThrow.declare(t83.class);
            dl1 dl1Var2 = this.codecDrmSession;
            if (dl1Var2 != null && (dl1Var2.getState() == 3 || this.codecDrmSession.getState() == 4)) {
                dl1 dl1Var3 = this.codecDrmSession;
                str.getClass();
                if (dl1Var3.e(str)) {
                    z = true;
                }
            }
            o(this.mediaCrypto, z);
            MediaCrypto mediaCrypto = this.mediaCrypto;
            if (mediaCrypto == null || this.codec != null) {
                return;
            }
            mediaCrypto.release();
            this.mediaCrypto = null;
        } catch (t83 e2) {
            throw createRendererException(e2, t02Var, 4001);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public boolean maybeInitializeProcessingPipeline(t02 t02Var) {
        return true;
    }

    public final /* synthetic */ void n(v02 v02Var) {
        this.readDataResultHolder.set(readSource(v02Var, this.buffer, 0));
    }

    public final void o(MediaCrypto mediaCrypto, boolean z) {
        try {
        t02 t02Var = this.inputFormat;
        t02Var.getClass();
        if (this.availableCodecInfos == null) {
            try {
                List j = j(z);
                ArrayDeque<s83> arrayDeque = new ArrayDeque<>();
                this.availableCodecInfos = arrayDeque;
                if (this.enableDecoderFallback) {
                    arrayDeque.addAll(j);
                } else if (!j.isEmpty()) {
                    this.availableCodecInfos.add((s83) j.get(0));
                }
                this.preferredDecoderInitializationException = null;
            } catch (y83 e) {
                throw new t83(t02Var, e, z, -49998);
            }
        }
        if (this.availableCodecInfos.isEmpty()) {
            throw new t83(t02Var, null, z, -49999);
        }
        ArrayDeque<s83> arrayDeque2 = this.availableCodecInfos;
        arrayDeque2.getClass();
        while (this.codec == null) {
            s83 peekFirst = arrayDeque2.peekFirst();
            peekFirst.getClass();
            if (!maybeInitializeProcessingPipeline(t02Var) || !shouldInitCodec(peekFirst)) {
                return;
            }
            try {
                l(peekFirst, mediaCrypto);
            } catch (Exception e2) {
                ak7.g("MediaCodecRenderer", "Failed to initialize decoder: " + peekFirst, e2);
                arrayDeque2.removeFirst();
                t83 t83Var = new t83("Decoder init failed: " + peekFirst.a + ", " + t02Var, e2, t02Var.t, z, peekFirst, e2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e2).getDiagnosticInfo() : null);
                onCodecError(t83Var);
                t83 t83Var2 = this.preferredDecoderInitializationException;
                if (t83Var2 == null) {
                    this.preferredDecoderInitializationException = t83Var;
                } else {
                    this.preferredDecoderInitializationException = new t83(t83Var2.getMessage(), t83Var2.getCause(), t83Var2.a, t83Var2.b, t83Var2.c, t83Var2.d);
                }
                if (arrayDeque2.isEmpty()) {
                    throw this.preferredDecoderInitializationException;
                }
            }
        }
        this.availableCodecInfos = null;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public abstract void onCodecError(Exception exc);

    public abstract void onCodecInitialized(String str, m83 m83Var, long j, long j2);

    public abstract void onCodecParametersChanged(bv0 bv0Var);

    public abstract void onCodecReleased(String str);

    @Override // dv
    public void onDisabled() {
        this.inputFormat = null;
        t(u83.i);
        this.pendingOutputStreamChanges.clear();
        if (!this.bypassEnabled) {
            i();
        } else {
            this.bypassEnabled = false;
            r();
        }
    }

    @Override // dv
    public void onEnabled(boolean z, boolean z2) {
        this.decoderCounters = new ia1();
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0154, code lost:

        if (e() == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0162, code lost:

        if (e() == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:

        if (java.util.Objects.equals(r2, "video/av01") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00fe, code lost:

        if (r3.e(r2) == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0129, code lost:

        if (e() == false) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public pa1 onInputFormatChanged(v02 v02Var) {
        try {
        t02 t02Var;
        int i = 0;
        String str;
        Pair b;
        boolean z = true;
        this.waitingForFirstSampleInFormat = true;
        t02 t02Var2 = v02Var.b;
        t02Var2.getClass();
        String str2 = t02Var2.t;
        if (str2 == null) {
            throw createRendererException(new IllegalArgumentException("Sample MIME type is null."), t02Var2, 4005);
        }
        if (!str2.equals("video/av01") && !str2.equals("video/x-vnd.on2.vp9")) {
            if (str2.equals("video/dolby-vision")) {
                byte[] bArr = dv0.a;
                if (str2.equals("video/dolby-vision") && (b = dv0.b(t02Var2)) != null) {
                    int intValue = ((Integer) b.first).intValue();
                    if (intValue == 16 || intValue == 32 || intValue == 256) {
                        str = "video/hevc";
                    } else if (intValue == 512) {
                        str = "video/avc";
                    } else if (intValue == 1024) {
                        str = "video/av01";
                    }
                }
                str = null;
            }
            t02Var = t02Var2;
            dl1 dl1Var = v02Var.a;
            xu0.C(this.sourceDrmSession, dl1Var);
            this.sourceDrmSession = dl1Var;
            this.inputFormat = t02Var;
            if (this.bypassEnabled) {
                this.bypassDrainAndReinitialize = true;
                return null;
            }
            o83 o83Var = this.codec;
            if (o83Var == null) {
                this.availableCodecInfos = null;
                maybeInitCodecOrBypass();
                return null;
            }
            s83 s83Var = this.codecInfo;
            s83Var.getClass();
            t02 t02Var3 = this.codecInputFormat;
            t02Var3.getClass();
            dl1 dl1Var2 = this.codecDrmSession;
            dl1 dl1Var3 = this.sourceDrmSession;
            if (dl1Var2 != dl1Var3) {
                if (dl1Var3 != null && dl1Var2 != null && dl1Var3.g() != null && dl1Var2.g() != null && p32.class.equals(p32.class) && dl1Var3.a().equals(dl1Var2.a())) {
                    UUID uuid = u60.f;
                    if (!uuid.equals(dl1Var2.a()) && !uuid.equals(dl1Var3.a())) {
                        if (!s83Var.f) {
                            if (dl1Var3.getState() != 2) {
                                if (dl1Var3.getState() == 3 || dl1Var3.getState() == 4) {
                                    String str3 = t02Var.t;
                                    str3.getClass();
                                }
                            }
                        }
                    }
                }
                if (this.codecReceivedBuffers) {
                    this.codecDrainState = 1;
                    this.codecDrainAction = 3;
                } else {
                    releaseCodec();
                    maybeInitCodecOrBypass();
                }
                return new pa1(s83Var.a, t02Var3, t02Var, 0, ConnectionsManager.RequestFlagNeedQuickAck);
            }
            boolean z2 = this.sourceDrmSession != this.codecDrmSession;
            pa1 canReuseCodec = canReuseCodec(s83Var, t02Var3, t02Var, k().g);
            byte b2 = canReuseCodec.d;
            if (b2 != 0) {
                if (b2 == 1) {
                    v(t02Var);
                    this.codecInputFormat = t02Var;
                    if (!z2) {
                        if (this.codecReceivedBuffers) {
                            this.codecDrainState = 1;
                            if (shouldReleaseCodecInsteadOfFlushing()) {
                                this.codecDrainAction = 3;
                                i = 2;
                            } else {
                                this.codecDrainAction = 1;
                            }
                        }
                    }
                } else if (b2 == 2) {
                    v(t02Var);
                    this.codecReconfigured = true;
                    this.codecReconfigurationState = 1;
                    int i2 = this.codecAdaptationWorkaroundMode;
                    if (i2 != 2 && (i2 != 1 || t02Var.A != t02Var3.A || t02Var.B != t02Var3.B)) {
                        z = false;
                    }
                    this.codecNeedsAdaptationWorkaroundBuffer = z;
                    this.codecInputFormat = t02Var;
                    if (z2) {
                    }
                } else {
                    if (b2 != 3) {
                        le6.d();
                        return null;
                    }
                    v(t02Var);
                    this.codecInputFormat = t02Var;
                    if (z2) {
                    }
                }
                return (canReuseCodec.d != 0 || (this.codec == o83Var && this.codecDrainAction != 3)) ? canReuseCodec : new pa1(s83Var.a, t02Var3, t02Var, 0, i);
            }
            if (this.codecReceivedBuffers) {
                this.codecDrainState = 1;
                this.codecDrainAction = 3;
            } else {
                releaseCodec();
                maybeInitCodecOrBypass();
            }
            i = 0;
            if (canReuseCodec.d != 0) {
            }
        }
        if (!t02Var2.w.isEmpty()) {
            s02 a = t02Var2.a();
            a.v = null;
            t02Var = new t02(a);
            dl1 dl1Var4 = v02Var.a;
            xu0.C(this.sourceDrmSession, dl1Var4);
            this.sourceDrmSession = dl1Var4;
            this.inputFormat = t02Var;
            if (this.bypassEnabled) {
            }
        }
        t02Var = t02Var2;
        dl1 dl1Var42 = v02Var.a;
        xu0.C(this.sourceDrmSession, dl1Var42);
        this.sourceDrmSession = dl1Var42;
        this.inputFormat = t02Var;
        if (this.bypassEnabled) {
        }


        return null;
        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public abstract void onOutputFormatChanged(t02 t02Var, MediaFormat mediaFormat) throws gr1;

    @Override // dv
    public void onPositionReset(long j, boolean z, boolean z2) {
        if (!this.pendingOutputStreamChanges.isEmpty()) {
            this.outputStreamInfo = this.pendingOutputStreamChanges.getLast();
        }
        this.pendingOutputStreamChanges.clear();
        if (z2) {
            this.inputStreamEnded = false;
            this.outputStreamEnded = false;
            this.pendingOutputEndOfStream = false;
            if (this.bypassEnabled) {
                r();
            } else {
                flushOrReinitializeCodec();
            }
            if (queueCount(this.outputStreamInfo.d) > 0) {
                this.waitingForFirstSampleInFormat = true;
            }
            queueClear(this.outputStreamInfo.d);
            this.outputStreamInfo.g = false;
        }
    }

    public void onProcessedOutputBuffer(long j) {
        this.lastProcessedOutputBufferTimeUs = Math.max(j, this.lastProcessedOutputBufferTimeUs);
        while (!this.pendingOutputStreamChanges.isEmpty() && j >= this.pendingOutputStreamChanges.peek().a) {
            u83 poll = this.pendingOutputStreamChanges.poll();
            poll.getClass();
            t(poll);
            onProcessedStreamChange();
        }
    }

    public abstract void onProcessedStreamChange();

    @Override // dv
    public void onReset() {
        try {
            this.bypassEnabled = false;
            r();
            releaseCodec();
        } finally {
            xu0.C(this.sourceDrmSession, (dl1) null);
            this.sourceDrmSession = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:

        if (r4 >= r2) goto L16;
     */
    @Override // dv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStreamChanged(t02[] t02VarArr, long j, long j2, uk3 uk3Var) {
        long streamEndPositionUs = getStreamEndPositionUs();
        ij5 stream = getStream();
        stream.getClass();
        int a = stream.a();
        if (this.outputStreamInfo.c == -9223372036854775807L) {
            t(new u83(a, -9223372036854775807L, j, j2, streamEndPositionUs));
            if (this.experimentalEnableProcessedStreamChangedAtStart) {
                onProcessedStreamChange();
                return;
            }
            return;
        }
        if (this.pendingOutputStreamChanges.isEmpty()) {
            long j3 = this.largestQueuedPresentationTimeUs;
            if (j3 != -9223372036854775807L) {
                long j4 = this.lastProcessedOutputBufferTimeUs;
                if (j4 != -9223372036854775807L) {
                }
            }
            t(new u83(a, -9223372036854775807L, j, j2, streamEndPositionUs));
            if (this.outputStreamInfo.c != -9223372036854775807L) {
                onProcessedStreamChange();
                return;
            }
            return;
        }
        this.pendingOutputStreamChanges.add(new u83(a, this.largestQueuedPresentationTimeUs, j, j2, streamEndPositionUs));
    }

    @Override // dv
    public void onTimelineChanged(kg6 kg6Var) {
        k().e = getStreamEndPositionUs();
    }

    public final void p() throws gr1 {
        int i = this.codecDrainAction;
        if (i == 1) {
            h();
            return;
        }
        if (i == 2) {
            h();
            w();
        } else if (i != 3) {
            this.outputStreamEnded = true;
            renderToEndOfStream();
        } else {
            releaseCodec();
            maybeInitCodecOrBypass();
        }
    }

    public abstract boolean processOutputBuffer(long j, long j2, o83 o83Var, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, t02 t02Var) throws gr1;

    public final boolean q(int i) throws gr1 {
        v02 formatHolder = getFormatHolder();
        this.noDataBuffer.clear();
        int readSource = readSource(formatHolder, this.noDataBuffer, i | 4);
        if (readSource == -5) {
            onInputFormatChanged(formatHolder);
            return true;
        }
        if (readSource != -4 || !this.noDataBuffer.isEndOfStream()) {
            return false;
        }
        this.inputStreamEnded = true;
        p();
        return false;
    }

    public final void r() {
        this.largestQueuedPresentationTimeUs = -9223372036854775807L;
        this.largestQueuedPresentationTimeWithinDurationUs = -9223372036854775807L;
        k().h = -9223372036854775807L;
        this.lastProcessedOutputBufferTimeUs = -9223372036854775807L;
        this.bypassDrainAndReinitialize = false;
        this.bypassBatchBuffer.clear();
        this.bypassSampleBuffer.clear();
        this.bypassSampleBufferPending = false;
        w44 w44Var = this.oggOpusAudioPacketizer;
        w44Var.getClass();
        w44Var.a = fo.a;
        w44Var.c = 0;
        w44Var.b = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003f, code lost:

        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:

        r3.mediaCrypto = null;
        s(null);
        resetCodecStateForRelease();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:

        throw r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void releaseCodec() {
        try {
            o83 o83Var = this.codec;
            if (o83Var != null) {
                o83Var.release();
                this.decoderCounters.b++;
                s83 s83Var = this.codecInfo;
                s83Var.getClass();
                onCodecReleased(s83Var.a);
            }
        } finally {
            this.codec = null;
            MediaCrypto mediaCrypto = this.mediaCrypto;
            if (mediaCrypto != null) {
                mediaCrypto.release();
            }
        }
    }

    @Override // cc5
    public void render(long j, long j2) throws gr1 {
        boolean z = false;
        if (this.pendingOutputEndOfStream) {
            this.pendingOutputEndOfStream = false;
            p();
        }
        gr1 gr1Var = this.pendingPlaybackException;
        if (gr1Var != null) {
            this.pendingPlaybackException = null;
            throw gr1Var;
        }
        try {
            if (this.outputStreamEnded) {
                renderToEndOfStream();
                return;
            }
            if (this.inputFormat != null || q(2)) {
                maybeInitCodecOrBypass();
                if (this.bypassEnabled) {
                    Trace.beginSection("bypassRender");
                    while (d(j, j2)) {
                    }
                    Trace.endSection();
                } else if (this.codec != null) {
                    ((ac6) getClock()).getClass();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (f(j, j2) && u(elapsedRealtime)) {
                    }
                    while (g() && u(elapsedRealtime)) {
                    }
                    Trace.endSection();
                } else {
                    this.decoderCounters.d += skipSource(j);
                    q(1);
                }
                synchronized (this.decoderCounters) {
                }
            }
        } catch (MediaCodec.CryptoException e) {
            throw createRendererException(e, this.inputFormat, et6.A(e.getErrorCode()));
        } catch (IllegalStateException e2) {
            boolean z2 = e2 instanceof MediaCodec.CodecException;
            if (!z2) {
                StackTraceElement[] stackTrace = e2.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e2;
                }
            }
            onCodecError(e2);
            if (z2 && ((MediaCodec.CodecException) e2).isRecoverable()) {
                z = true;
            }
            if (z) {
                releaseCodec();
            }
            r83 createDecoderException = createDecoderException(e2, getCodecInfo());
            throw createRendererException(createDecoderException, this.inputFormat, z, createDecoderException.a == 1101 ? 4006 : 4003);
        }
    }

    public abstract void renderToEndOfStream() throws gr1;

    public void resetCodecStateForFlush() {
        this.inputIndex = -1;
        this.buffer.c = null;
        this.outputIndex = -1;
        this.outputBuffer = null;
        this.largestQueuedPresentationTimeUs = -9223372036854775807L;
        this.largestQueuedPresentationTimeWithinDurationUs = -9223372036854775807L;
        k().h = -9223372036854775807L;
        this.lastProcessedOutputBufferTimeUs = -9223372036854775807L;
        this.codecHotswapDeadlineMs = -9223372036854775807L;
        this.codecReceivedEos = false;
        this.lastOutputBufferProcessedRealtimeMs = -9223372036854775807L;
        this.codecReceivedBuffers = false;
        this.codecNeedsAdaptationWorkaroundBuffer = false;
        this.shouldSkipAdaptationWorkaroundOutputBuffer = false;
        this.isOutputBufferStale = false;
        this.isDecodeOnlyOutputBuffer = false;
        this.codecDrainState = 0;
        this.codecDrainAction = 0;
        this.codecReconfigurationState = this.codecReconfigured ? 1 : 0;
        this.hasSkippedFlushAndWaitingForQueueInputBuffer = false;
        this.skippedFlushOffsetUs = 0L;
        this.largestStaleModifiedPresentationTimeUs = -9223372036854775807L;
    }

    public void resetCodecStateForRelease() {
        resetCodecStateForFlush();
        this.pendingPlaybackException = null;
        this.availableCodecInfos = null;
        this.codecInfo = null;
        this.codecInputFormat = null;
        this.codecOutputMediaFormat = null;
        this.codecOutputMediaFormatChanged = false;
        this.codecHasOutputMediaFormat = false;
        this.codecOperatingRate = -1.0f;
        this.codecAdaptationWorkaroundMode = 0;
        this.codecNeedsSosFlushWorkaround = false;
        this.codecNeedsEosFlushWorkaround = false;
        this.codecNeedsEosPropagation = false;
        this.codecRegisteredOnBufferAvailableListener = false;
        this.codecReconfigured = false;
        this.codecReconfigurationState = 0;
    }

    public final void s(dl1 dl1Var) {
        xu0.C(this.codecDrmSession, dl1Var);
        this.codecDrmSession = dl1Var;
    }

    public final void setPendingOutputEndOfStream() {
        this.pendingOutputEndOfStream = true;
    }

    public final void setPendingPlaybackException(gr1 gr1Var) {
        this.pendingPlaybackException = gr1Var;
    }

    @Override // dv, cc5
    public void setPlaybackSpeed(float f, float f2) {
        this.currentPlaybackSpeed = f;
        this.targetPlaybackSpeed = f2;
        v(this.codecInputFormat);
    }

    public boolean shouldDiscardDecoderInputBuffer(la1 la1Var) {
        if (!shouldSkipDecoderInputBuffer(la1Var)) {
            return false;
        }
        la1Var.clear();
        this.decoderCounters.d++;
        return true;
    }

    public boolean shouldFlushCodec() {
        return this.codecReceivedBuffers;
    }

    public boolean shouldInitCodec(s83 s83Var) {
        return true;
    }

    public boolean shouldReinitCodec() {
        return false;
    }

    public boolean shouldReleaseCodecInsteadOfFlushing() {
        int i = this.codecDrainAction;
        if (i == 3 || ((this.codecNeedsSosFlushWorkaround && !this.codecHasOutputMediaFormat) || (this.codecNeedsEosFlushWorkaround && (this.codecReceivedEos || this.codecDrainState == 1)))) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        try { if (false) OpexgramThrow.declare(gr1.class);
            w();
            return false;
        } catch (gr1 e) {
            ak7.g("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e);
            return true;
        }
    }

    public boolean shouldSkipDecoderInputBuffer(la1 la1Var) {
        return false;
    }

    public boolean shouldUseBypass(t02 t02Var) {
        return false;
    }

    @Override // ec5
    public final int supportsFormat(t02 t02Var) {
        try {
        try {
            return supportsFormat(this.mediaCodecSelector, t02Var);
        } catch (y83 e) {
            throw this.createRendererException(e, t02Var, 4002);
        }

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public abstract int supportsFormat(w83 w83Var, t02 t02Var) throws y83;

    @Override // dv, ec5
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    private static void queueGrow(eh queue) {
        Object[] oldObjects = (Object[]) queue.d;
        int oldLength = oldObjects.length;
        long[] oldTimes = (long[]) queue.c;
        Object[] newObjects = new Object[oldLength * 2];
        long[] newTimes = new long[oldLength * 2];
        int head = queue.a;
        int tailLength = oldLength - head;
        System.arraycopy(oldTimes, head, newTimes, 0, tailLength);
        System.arraycopy(oldObjects, head, newObjects, 0, tailLength);
        if (head > 0) {
            System.arraycopy(oldTimes, 0, newTimes, tailLength, head);
            System.arraycopy(oldObjects, 0, newObjects, tailLength, head);
        }
        queue.c = newTimes;
        queue.d = newObjects;
        queue.a = 0;
    }

    private static void queueClear(eh queue) {
        queue.a = 0;
        queue.b = 0;
        Object[] objects = (Object[]) queue.d;
        for (int i = 0; i < objects.length; i++) {
            objects[i] = null;
        }
    }

    private static int queueCount(eh queue) {
        return queue.b;
    }

    private static Object queueLast(eh queue) {
        if (queue.b == 0) {
            return null;
        }
        Object[] objects = (Object[]) queue.d;
        int index = (queue.a + queue.b - 1) % objects.length;
        return objects[index];
    }

    private static Object queueAtOrBefore(eh queue, long timeUs) {
        Object result = null;
        while (queue.b > 0) {
            long[] times = (long[]) queue.c;
            if (timeUs - times[queue.a] < 0) {
                break;
            }
            Object[] objects = (Object[]) queue.d;
            result = objects[queue.a];
            objects[queue.a] = null;
            queue.a = (queue.a + 1) % objects.length;
            queue.b--;
        }
        return result;
    }

    private static void queueAdd(eh queue, long timeUs, Object value) {
        if (queue.b > 0) {
            long[] times = (long[]) queue.c;
            Object[] objects = (Object[]) queue.d;
            int last = (queue.a + queue.b - 1) % objects.length;
            if (timeUs <= times[last]) {
                queueClear(queue);
            }
        }
        if (queue.b == ((Object[]) queue.d).length) {
            queueGrow(queue);
        }
        Object[] objects = (Object[]) queue.d;
        int index = (queue.a + queue.b) % objects.length;
        ((long[]) queue.c)[index] = timeUs;
        objects[index] = value;
        queue.b++;
    }

    public final void t(u83 u83Var) {
        this.outputStreamInfo = u83Var;
        long j = u83Var.c;
        if (j != -9223372036854775807L) {
            this.needToNotifyOutputFormatChangeAfterStreamChange = true;
            onOutputStreamOffsetUsChanged(j);
        }
    }

    public final boolean u(long j) {
        if (this.renderTimeLimitMs == -9223372036854775807L) {
            return true;
        }
        ((ac6) getClock()).getClass();
        return SystemClock.elapsedRealtime() - j < this.renderTimeLimitMs;
    }

    public final void updateCodecOperatingRate() {
        v(this.codecInputFormat);
    }

    public final void updateOutputFormatForTime(long j) throws gr1 {
        t02 t02Var = (t02) queueAtOrBefore(this.outputStreamInfo.d, j);
        if (t02Var == null && this.needToNotifyOutputFormatChangeAfterStreamChange && this.codecOutputMediaFormat != null) {
            t02Var = (t02) queueLast(this.outputStreamInfo.d);
        }
        if (t02Var != null) {
            this.outputFormat = t02Var;
        } else if (!this.codecOutputMediaFormatChanged || (t02Var = this.outputFormat) == null) {
            return;
        }
        onOutputFormatChanged(t02Var, this.codecOutputMediaFormat);
        this.codecOutputMediaFormatChanged = false;
        this.needToNotifyOutputFormatChangeAfterStreamChange = false;
    }

    public final void v(t02 t02Var) {
        if (this.codec == null || this.codecDrainAction == 3 || getState() == 0) {
            return;
        }
        float f = this.targetPlaybackSpeed;
        t02Var.getClass();
        float codecOperatingRateV23 = getCodecOperatingRateV23(f, t02Var, getStreamFormats());
        float f2 = this.codecOperatingRate;
        if (f2 == codecOperatingRateV23 || codecOperatingRateV23 == -1.0f) {
            return;
        }
        if (f2 != -1.0f || codecOperatingRateV23 > this.assumedMinimumCodecOperatingRate) {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", codecOperatingRateV23);
            o83 o83Var = this.codec;
            o83Var.getClass();
            o83Var.setParameters(bundle);
            this.codecOperatingRate = codecOperatingRateV23;
        }
    }

    public final void w() {
        try {
        dl1 dl1Var = this.sourceDrmSession;
        dl1Var.getClass();
        p32 g = dl1Var.g();
        if (g != null) {
            try {
                MediaCrypto mediaCrypto = this.mediaCrypto;
                mediaCrypto.getClass();
                mediaCrypto.setMediaDrmSession(g.b);
            } catch (MediaCryptoException e) {
                throw createRendererException(e, this.inputFormat, 6006);
            }
        }
        s(this.sourceDrmSession);
        this.codecDrainState = 0;
        this.codecDrainAction = 0;

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
    }

    public long getDurationToProgressUs(long j, long j2, boolean z) {
        return super.getDurationToProgressUs(j, j2);
    }

    public void onOutputStreamOffsetUsChanged(long j) {
    }

    public void onQueueInputBuffer(la1 la1Var) {
    }
}
