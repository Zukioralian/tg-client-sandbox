package org.telegram.ui.Opexgram;

import android.icu.text.Transliterator;
import android.os.Build;

import com.k2fsa.sherpa.onnx.OfflineDolphinModelConfig;
import com.k2fsa.sherpa.onnx.OfflineModelConfig;
import com.k2fsa.sherpa.onnx.OfflineRecognizer;
import com.k2fsa.sherpa.onnx.OfflineRecognizerConfig;
import com.k2fsa.sherpa.onnx.OfflineSenseVoiceModelConfig;
import com.k2fsa.sherpa.onnx.OfflineStream;
import com.k2fsa.sherpa.onnx.OfflineTransducerModelConfig;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.regex.Pattern;

public final class qk {
    public static final Pattern e = Pattern.compile(" {2,}");

    public final kk a;
    public final String b;
    public final Transliterator c;
    public OfflineRecognizer d;

    public qk(mk mkVar) {
        this.a = mkVar.f;
        this.b = mkVar.b.startsWith("zh") ? "" : " ";
        Transliterator transliterator = null;
        if ("zh-TW".equals(mkVar.b)) {
            if (Build.VERSION.SDK_INT >= 29) {
                transliterator = Transliterator.getInstance("Hans-Hant");
            } else {
                le6.f("Hans-Hant needs API 29");
                throw null;
            }
        }
        this.c = transliterator;

        pk b = pk.b();
        synchronized (nk.class) {
            File d = rk.d(b);
            for (ok okVar : b.c) {
                String absolutePath = new File(d, okVar.b).getAbsolutePath();
                if (!nk.a.contains(absolutePath)) {
                    System.load(absolutePath);
                    nk.a.add(absolutePath);
                }
            }
        }

        File c = rk.c(this.a);
        OfflineModelConfig.Builder debug = OfflineModelConfig.builder()
                .setTokens(a(4, c))
                .setNumThreads(Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() / 2)))
                .setProvider("cpu")
                .setDebug(false);

        byte b2 = this.a.c;
        if (b2 == 1) {
            debug.setSenseVoice(
                    OfflineSenseVoiceModelConfig.builder()
                            .setModel(a(0, c))
                            .setLanguage(mkVar.b.startsWith("zh") ? "zh" : mkVar.b)
                            .setInverseTextNormalization(true)
                            .build()
            );
        } else if (b2 == 2) {
            debug.setDolphin(
                    OfflineDolphinModelConfig.builder()
                            .setModel(a(0, c))
                            .build()
            );
        } else {
            debug.setTransducer(
                    OfflineTransducerModelConfig.builder()
                            .setEncoder(a(1, c))
                            .setDecoder(a(2, c))
                            .setJoiner(a(3, c))
                            .build()
            ).setModelType("nemo_transducer");
        }

        this.d = new OfflineRecognizer(
                OfflineRecognizerConfig.builder()
                        .setOfflineModelConfig(debug.build())
                        .setDecodingMethod("greedy_search")
                        .build()
        );
    }

    public final String a(int i, File file) {
        for (lk lkVar : this.a.f) {
            if (lkVar.b == i) {
                return new File(file, lkVar.d).getAbsolutePath();
            }
        }
        throw new IllegalArgumentException(this.a.a + " has no part " + i);
    }

    public final String b(eh ehVar) throws IOException {
        StringBuilder sb = new StringBuilder();
        kk kkVar = this.a;
        int i = kkVar.d * 100;
        int i2 = kkVar.e * 100;
        int i3 = ehVar.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);

        int i4 = ehVar.b;
        if (i4 > i) {
            double[] dArr = new double[i4 + 1];
            float[] fArr = (float[]) ehVar.d;
            for (int i5 = 0; i5 < i4; i5++) {
                dArr[i5 + 1] = dArr[i5] + fArr[i5];
            }
            int i6 = 0;
            while (i4 - i6 > i) {
                int i7 = i6 + i;
                int i8 = i6 + i2;
                double d = Double.MAX_VALUE;
                int i9 = i7;
                for (int i10 = i8; i10 <= i7; i10++) {
                    int max = Math.max(0, i10 - 15);
                    int min = Math.min(i4, i10 + 15);
                    double d2 = (dArr[min] - dArr[max]) / Math.max(1, min - max);
                    if (d2 < d) {
                        i9 = i10;
                        d = d2;
                    }
                }
                arrayList.add(i9 * 160);
                i6 = i9;
            }
        }
        arrayList.add(i3);

        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr[i11] = Math.min(i3, ((Integer) arrayList.get(i11)).intValue());
        }

        try (RandomAccessFile randomAccessFile = new RandomAccessFile((File) ehVar.c, "r")) {
            for (int i12 = 0; i12 + 1 < size; i12++) {
                int i13 = iArr[i12];
                int i14 = iArr[i12 + 1];
                int i15 = i14 - i13;
                if (i15 >= 4000 && !ehVar.k(i13, i14)) {
                    byte[] bArr = new byte[i15 << 1];
                    randomAccessFile.seek(((long) i13) << 1);
                    randomAccessFile.readFully(bArr);
                    float[] fArr2 = new float[i15];
                    for (int i16 = 0; i16 < i15; i16++) {
                        int i17 = i16 << 1;
                        short s = (short) ((bArr[i17] & 0xff) | (bArr[i17 + 1] << 8));
                        fArr2[i16] = s / 32768.0f;
                    }
                    OfflineStream createStream = this.d.createStream();
                    try {
                        createStream.acceptWaveform(fArr2, 16000);
                        this.d.decode(createStream);
                        String text = this.d.getResult(createStream).getText();
                        if (text != null && !text.trim().isEmpty()) {
                            if (sb.length() > 0) {
                                sb.append(this.b);
                            }
                            sb.append(text.trim());
                        }
                    } finally {
                        createStream.release();
                    }
                }
            }
        }

        String replaceAll = e.matcher(sb).replaceAll(" ");
        if (this.c != null && Build.VERSION.SDK_INT >= 29) {
            return this.c.transliterate(replaceAll);
        }
        return replaceAll;
    }
}
