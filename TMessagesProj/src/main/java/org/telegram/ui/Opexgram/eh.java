package org.telegram.ui.Opexgram;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Build;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

public class eh {
    public int a;
    public int b;
    public Object c;
    public Object d;

    public static eh d(File file, File file2) throws IOException {
        MediaExtractor mediaExtractor = new MediaExtractor();
        MediaCodec mediaCodec = null;
        boolean started = false;
        dk dkVar = null;
        try {
            dkVar = new dk(file2);
            mediaExtractor.setDataSource(file.getAbsolutePath());
            MediaFormat mediaFormat = null;
            int track = -1;
            for (int i = 0; i < mediaExtractor.getTrackCount(); i++) {
                MediaFormat format = mediaExtractor.getTrackFormat(i);
                String mime = format.getString("mime");
                if (mime != null && mime.startsWith("audio/")) {
                    mediaFormat = format;
                    track = i;
                    break;
                }
            }
            if (mediaFormat == null) {
                throw new IOException("no audio track");
            }
            mediaExtractor.selectTrack(track);
            mediaCodec = MediaCodec.createDecoderByType(mediaFormat.getString("mime"));
            mediaCodec.configure(mediaFormat, null, null, 0);
            mediaCodec.start();
            started = true;
            int sampleRate = mediaFormat.containsKey("sample-rate") ? mediaFormat.getInteger("sample-rate") : 48000;
            int channels = mediaFormat.containsKey("channel-count") ? mediaFormat.getInteger("channel-count") : 1;
            float[] pcm = new float[4096];
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            boolean inputDone = false;
            int pcmEncoding = 2;
            int idleCount = 0;
            ck resampler = null;
            while (true) {
                long timeout = 10000L;
                if (!inputDone) {
                    int inIdx = mediaCodec.dequeueInputBuffer(timeout);
                    if (inIdx >= 0) {
                        ByteBuffer inputBuffer = mediaCodec.getInputBuffer(inIdx);
                        int size = inputBuffer == null ? -1 : mediaExtractor.readSampleData(inputBuffer, 0);
                        if (size < 0) {
                            mediaCodec.queueInputBuffer(inIdx, 0, 0, 0L, MediaCodec.BUFFER_FLAG_END_OF_STREAM);
                            inputDone = true;
                        } else {
                            mediaCodec.queueInputBuffer(inIdx, 0, size, Math.max(0L, mediaExtractor.getSampleTime()), 0);
                            mediaExtractor.advance();
                        }
                    }
                }
                int outIdx = mediaCodec.dequeueOutputBuffer(bufferInfo, timeout);
                if (outIdx == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {
                    MediaFormat outputFormat = mediaCodec.getOutputFormat();
                    sampleRate = outputFormat.containsKey("sample-rate") ? outputFormat.getInteger("sample-rate") : sampleRate;
                    if (outputFormat.containsKey("channel-count")) {
                        channels = outputFormat.getInteger("channel-count");
                    }
                    if (Build.VERSION.SDK_INT >= 24 && outputFormat.containsKey("pcm-encoding")) {
                        pcmEncoding = outputFormat.getInteger("pcm-encoding");
                    }
                    continue;
                }
                if (outIdx < 0) {
                    if (inputDone) {
                        idleCount++;
                        if (idleCount > 500) {
                            break;
                        }
                    }
                    continue;
                }
                ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(outIdx);
                if (outputBuffer != null && bufferInfo.size > 0 && channels > 0) {
                    outputBuffer.position(bufferInfo.offset);
                    outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    outputBuffer.order(ByteOrder.LITTLE_ENDIAN);
                    boolean isFloat = pcmEncoding == 4;
                    int bytesPerSample = (isFloat ? 4 : 2) * channels;
                    int frames = bufferInfo.size / bytesPerSample;
                    if (pcm.length < frames) {
                        pcm = new float[frames];
                    }
                    for (int i13 = 0; i13 < frames; i13++) {
                        float sum = 0.0f;
                        for (int i14 = 0; i14 < channels; i14++) {
                            if (isFloat) {
                                sum += outputBuffer.getFloat();
                            } else {
                                sum += outputBuffer.getShort() / 32768.0f;
                            }
                        }
                        pcm[i13] = sum / channels;
                    }
                    if (resampler != null && resampler.a != sampleRate) {
                        if (!resampler.c) {
                            int tail = resampler.e + ((int) Math.ceil(resampler.d)) + 1;
                            resampler.a(new float[tail], tail);
                        }
                        resampler = new ck(sampleRate, dkVar);
                    }
                    if (resampler == null) {
                        resampler = new ck(sampleRate, dkVar);
                    }
                    resampler.a(pcm, frames);
                }
                mediaCodec.releaseOutputBuffer(outIdx, false);
                if ((bufferInfo.flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0 || dkVar.l >= 28800000) {
                    break;
                }
            }
            if (resampler != null && !resampler.c) {
                int tail = resampler.e + ((int) Math.ceil(resampler.d)) + 1;
                resampler.a(new float[tail], tail);
            }
            BufferedOutputStream bufferedOutputStream = dkVar.a;
            int i16 = dkVar.c;
            if (i16 > 0) {
                bufferedOutputStream.write(dkVar.b, 0, i16);
                dkVar.c = 0;
            }
            bufferedOutputStream.flush();
            eh ehVar = new eh();
            ehVar.c = file2;
            ehVar.a = dkVar.l;
            ehVar.d = dkVar.f;
            ehVar.b = dkVar.h;
            try {
                dkVar.close();
                try {
                    mediaCodec.stop();
                } catch (Throwable unused) {
                }
                try {
                    mediaCodec.release();
                } catch (Throwable unused2) {
                }
                try {
                    mediaExtractor.release();
                } catch (Throwable unused3) {
                }
                return ehVar;
            } catch (Throwable th6) {
                if (mediaCodec != null) {
                    try {
                        mediaCodec.stop();
                    } catch (Throwable unused4) {
                    }
                    try {
                        mediaCodec.release();
                    } catch (Throwable unused5) {
                    }
                }
                try {
                    mediaExtractor.release();
                } catch (Throwable unused6) {
                }
                throw th6;
            }
        } catch (Throwable th) {
            try {
                if (dkVar != null) {
                    try {
                        dkVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            } finally {
                if (mediaCodec != null) {
                    if (started) {
                        try {
                            mediaCodec.stop();
                        } catch (Throwable unused7) {
                        }
                    }
                    try {
                        mediaCodec.release();
                    } catch (Throwable unused8) {
                    }
                }
                try {
                    mediaExtractor.release();
                } catch (Throwable unused9) {
                }
            }
            if (th instanceof IOException) {
                throw (IOException) th;
            }
            if (th instanceof RuntimeException) {
                throw (RuntimeException) th;
            }
            if (th instanceof Error) {
                throw (Error) th;
            }
            throw new IOException(th);
        }
    }

    public final boolean k(int i, int i2) {
        int min = Math.min(this.b, (i2 + 159) / 160);
        for (int max = Math.max(0, i / 160); max < min; max++) {
            if (((float[]) this.d)[max] >= 0.004f) {
                return false;
            }
        }
        return true;
    }

    public eh() {
        this.c = new long[10];
        this.d = new Object[10];
    }

    public eh(int[] lengths) {
        java.security.SecureRandom unused = nv3.a;
        int min = Integer.MAX_VALUE;
        for (int length : lengths) {
            if (length < min) {
                min = length;
            }
        }
        this.a = Math.max(min, 1);
        int max = Integer.MIN_VALUE;
        for (int length : lengths) {
            if (length > max) {
                max = length;
            }
        }
        this.b = max;
        int[] counts = new int[max + 1];
        for (int length : lengths) {
            counts[length]++;
        }
        int[] limits = new int[max + 1];
        for (int i = 0; i < limits.length; i++) {
            limits[i] = -1;
        }
        counts[0] = 0;
        int[] nextCodes = new int[max + 1];
        int code = 0;
        int lastCode = 0;
        for (int length = 1; length < max + 1; length++) {
            code = (code + counts[length - 1]) << 1;
            nextCodes[length] = code;
            lastCode = code + counts[length] - 1;
            limits[length] = lastCode;
        }
        this.c = limits;
        int[] symbols = new int[lastCode + 1];
        for (int symbol = 0; symbol < lengths.length; symbol++) {
            int length = lengths[symbol];
            if (length != 0) {
                int next = nextCodes[length]++;
                symbols[next] = symbol;
            }
        }
        this.d = symbols;
    }

    public final synchronized void a(long timestamp, Object value) {
        if (this.b > 0) {
            int lastIndex = (this.a + this.b - 1) % ((Object[]) this.d).length;
            if (timestamp <= ((long[]) this.c)[lastIndex]) {
                c();
            }
        }
        e();
        int index = (this.a + this.b) % ((Object[]) this.d).length;
        ((long[]) this.c)[index] = timestamp;
        ((Object[]) this.d)[index] = value;
        this.b++;
    }

    public final void b() {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new Runnable() {
            @Override
            public void run() {
            }
        });
    }

    public final synchronized void c() {
        this.a = 0;
        this.b = 0;
        java.util.Arrays.fill((Object[]) this.d, null);
    }

    public final void e() {
        Object[] values = (Object[]) this.d;
        int oldLength = values.length;
        if (this.b < oldLength) {
            return;
        }
        int newLength = oldLength << 1;
        long[] timestamps = new long[newLength];
        Object[] newValues = new Object[newLength];
        int head = this.a;
        int firstLength = oldLength - head;
        System.arraycopy((long[]) this.c, head, timestamps, 0, firstLength);
        System.arraycopy(values, head, newValues, 0, firstLength);
        if (head > 0) {
            System.arraycopy((long[]) this.c, 0, timestamps, firstLength, head);
            System.arraycopy(values, 0, newValues, firstLength, head);
        }
        this.c = timestamps;
        this.d = newValues;
        this.a = 0;
    }

    public final synchronized Object g() {
        return this.b == 0 ? null : i();
    }

    public final synchronized Object h(long timestamp) {
        Object value = null;
        while (this.b > 0 && timestamp - ((long[]) this.c)[this.a] >= 0) {
            value = i();
        }
        return value;
    }

    public final Object i() {
        wy8.p(this.b > 0);
        Object[] values = (Object[]) this.d;
        int head = this.a;
        Object value = values[head];
        values[head] = null;
        this.a = (head + 1) % values.length;
        this.b--;
        return value;
    }

    public final int j(i8 input, int[] bitIndex) throws wo {
        for (int length = this.a; length <= this.b; length++) {
            int limit = ((int[]) this.c)[length];
            if (limit < 0) {
                continue;
            }
            int start = bitIndex[0];
            int weight = 1;
            int code = 0;
            for (int bit = length - 1; bit >= 0; bit--) {
                if (input.j(start + bit)) {
                    code += weight;
                }
                weight <<= 1;
            }
            if (limit >= code) {
                int symbol = ((int[]) this.d)[code];
                bitIndex[0] += length;
                return symbol;
            }
        }
        throw new wo(String.format("[%s] Bad code at the bit index '%d'.", getClass().getSimpleName(), Integer.valueOf(bitIndex[0])));
    }

    public final synchronized int l() {
        return this.b;
    }


    public final void f(Typeface typeface) {
        int i;
        byte b = 1;
        if (Build.VERSION.SDK_INT >= 28 && (i = this.a) != -1) {
            typeface = jh.a(typeface, i, (this.b & 2) != 0);
        }
        kh khVar = (kh) this.d;
        WeakReference weakReference = (WeakReference) this.c;
        if (khVar.m) {
            khVar.l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                WeakHashMap weakHashMap = mw6.a;
                boolean isAttachedToWindow = textView.isAttachedToWindow();
                int i2 = khVar.j;
                if (isAttachedToWindow) {
                    textView.post(new fn2(textView, typeface, i2, b));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }
}
