package org.telegram.ui.Opexgram;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer;
import java.util.ArrayList;

public class nd1 {
    private final fd1 codecAdapterFactory;
    private final Context context;
    private boolean enableAudioOutputPlaybackParameters;
    private boolean enableDecoderFallback;
    private boolean enableFloatOutput;
    private boolean enableMediaCodecBufferDecodeOnlyFlag;
    private boolean enableMediaCodecVideoRendererDurationToProgressUs;
    private boolean enableMediaCodecVideoRendererPrewarming;
    private int extensionRendererMode = 0;
    private long allowedVideoJoiningTimeMs = 5000;
    private w83 mediaCodecSelector = w83.u;
    private boolean parseAv1SampleDependencies = true;
    private long lateThresholdToDropDecoderInputUs = 15000;
    private long videoRendererEarlySchedulingThresholdUs = 50000;

    public nd1(Context context) {
        this.context = context;
        this.codecAdapterFactory = new fd1(context);
    }

    public final h93 a(Context context, w83 w83Var, boolean z, Handler handler, ov6 ov6Var, long j) {
        e93 e93Var = new e93(context);
        e93Var.d = getCodecAdapterFactory();
        e93Var.c = w83Var;
        e93Var.e = j;
        e93Var.f = z;
        e93Var.g = handler;
        e93Var.h = ov6Var;
        e93Var.i = (byte) 50;
        e93Var.j = this.parseAv1SampleDependencies;
        e93Var.k = this.lateThresholdToDropDecoderInputUs;
        e93Var.m = this.enableMediaCodecVideoRendererDurationToProgressUs;
        e93Var.n = this.videoRendererEarlySchedulingThresholdUs;
        if (Build.VERSION.SDK_INT >= 34) {
            e93Var.l = this.enableMediaCodecBufferDecodeOnlyFlag;
        }
        wy8.p(!e93Var.b);
        Handler handler2 = e93Var.g;
        ov6 ov6Var2 = e93Var.h;
        wy8.p(handler2 != null ? ov6Var2 != null : ov6Var2 == null);
        e93Var.b = true;
        return new h93(e93Var);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:75|76|12|13|14|(2:15|16)|17|18|19|20|21|(5:23|24|25|26|27)|28|29|30|31|32|34|35|37) */
    /* JADX WARN: Can't wrap try/catch for region: R(9:(2:15|16)|28|29|30|31|32|34|35|37) */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0152, code lost:

        r15 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x015c, code lost:

        r9 = r15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void buildAudioRenderers(Context context, int i, w83 w83Var, boolean z, yo yoVar, Handler handler, qo qoVar, ArrayList<cc5> arrayList) {
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        arrayList.add(new p83(context, getCodecAdapterFactory(), w83Var, z, handler, qoVar, yoVar));
        if (i != 0) {
            int size = arrayList.size();
            if (i == 2) {
                size--;
            }
            try { if (false) OpexgramThrow.declare(ClassNotFoundException.class);
                try {
                    i2 = size + 1;
                    try {
                        arrayList.add(size, (cc5) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, qo.class, yo.class).newInstance(context, handler, qoVar, yoVar));
                        ak7.e("DefaultRenderersFactory", "Loaded MidiRenderer.");
                    } catch (ClassNotFoundException unused) {
                        size = i2;
                        i2 = size;
                        try { if (false) OpexgramThrow.declare(ClassNotFoundException.class);
                            i3 = i2 + 1;
                        } catch (ClassNotFoundException unused2) {
                        }
                        try {
                            try {
                                try {
                                    arrayList.add(i2, (cc5) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                                    ak7.e("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                                } catch (ClassNotFoundException unused3) {
                                    i2 = i3;
                                    i3 = i2;
                                    i4 = i3 + 1;
                                    arrayList.add(i3, (cc5) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                                    ak7.e("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                                    int i5 = i4 + 1;
                                    try { if (false) OpexgramThrow.declare(ClassNotFoundException.class);
                                        arrayList.add(i4, (cc5) OpexgramFfmpegAudioRenderer.class.getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                                        ak7.e("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                                    } catch (ClassNotFoundException unused4) {
                                        i4 = i5;
                                        i5 = i4;
                                        Class<?> cls = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                                        Object newInstance = cls.getConstructor(yo.class).newInstance(yoVar);
                                        cls.getMethod("setEventHandlerAndListener", Handler.class, qo.class).invoke(newInstance, handler, qoVar);
                                        cc5 cc5Var = (cc5) cls.getMethod("build", null).invoke(newInstance, null);
                                        cc5Var.getClass();
                                        int i6 = i5 + 1;
                                        arrayList.add(i5, cc5Var);
                                        ak7.e("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                                        arrayList.add(i6, (cc5) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                                        ak7.e("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                                    }
                                    Class<?> cls2 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                                    Object newInstance2 = cls2.getConstructor(yo.class).newInstance(yoVar);
                                    cls2.getMethod("setEventHandlerAndListener", Handler.class, qo.class).invoke(newInstance2, handler, qoVar);
                                    cc5 cc5Var2 = (cc5) cls2.getMethod("build", null).invoke(newInstance2, null);
                                    cc5Var2.getClass();
                                    int i62 = i5 + 1;
                                    arrayList.add(i5, cc5Var2);
                                    ak7.e("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                                    arrayList.add(i62, (cc5) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                                    ak7.e("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                                }
        int i5 = i4 + 1;
        Class<?> cls22 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
        Object newInstance22 = cls22.getConstructor(yo.class).newInstance(yoVar);
        cls22.getMethod("setEventHandlerAndListener", Handler.class, qo.class).invoke(newInstance22, handler, qoVar);
        cc5 cc5Var22 = (cc5) cls22.getMethod("build", null).invoke(newInstance22, null);
        cc5Var22.getClass();
        int i622 = i5 + 1;
        arrayList.add(i5, cc5Var22);
                                ak7.e("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                                arrayList.add(i622, (cc5) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                                ak7.e("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                            } catch (Exception e) {
                                cn1.g("Error instantiating IAMF extension", e);
                                return;
                            }
                            i4 = i3 + 1;
                            arrayList.add(i3, (cc5) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                            ak7.e("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                            try { if (false) OpexgramThrow.declare(ClassNotFoundException.class);
                                int i52 = i4 + 1;
                                arrayList.add(i4, (cc5) OpexgramFfmpegAudioRenderer.class.getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                                ak7.e("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                            } catch (ClassNotFoundException unused5) {
                            }
                        } catch (Exception e2) {
                            cn1.g("Error instantiating FLAC extension", e2);
                            return;
                        }
                    }
                } catch (Exception e3) {
                    cn1.g("Error instantiating MIDI extension", e3);
                    return;
                }
            } catch (ClassNotFoundException unused6) {
            }
            try {
                i3 = i2 + 1;
                arrayList.add(i2, (cc5) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                ak7.e("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                i4 = i3 + 1;
                try {
                    arrayList.add(i3, (cc5) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                    ak7.e("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                } catch (ClassNotFoundException unused7) {
                    i3 = i4;
                    i4 = i3;
                    int i522 = i4 + 1;
                    arrayList.add(i4, (cc5) OpexgramFfmpegAudioRenderer.class.getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                    ak7.e("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                    Class<?> cls222 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                    Object newInstance222 = cls222.getConstructor(yo.class).newInstance(yoVar);
                    cls222.getMethod("setEventHandlerAndListener", Handler.class, qo.class).invoke(newInstance222, handler, qoVar);
                    cc5 cc5Var222 = (cc5) cls222.getMethod("build", null).invoke(newInstance222, null);
                    cc5Var222.getClass();
                    int i6222 = i522 + 1;
                    arrayList.add(i522, cc5Var222);
                    ak7.e("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                    arrayList.add(i6222, (cc5) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                    ak7.e("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                }
                try {
                    int i5222 = i4 + 1;
                    arrayList.add(i4, (cc5) OpexgramFfmpegAudioRenderer.class.getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                    ak7.e("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                    Class<?> cls2222 = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                    Object newInstance2222 = cls2222.getConstructor(yo.class).newInstance(yoVar);
                    cls2222.getMethod("setEventHandlerAndListener", Handler.class, qo.class).invoke(newInstance2222, handler, qoVar);
                    cc5 cc5Var2222 = (cc5) cls2222.getMethod("build", null).invoke(newInstance2222, null);
                    cc5Var2222.getClass();
                    int i62222 = i5222 + 1;
                    arrayList.add(i5222, cc5Var2222);
                    ak7.e("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                    try {
                        arrayList.add(i62222, (cc5) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, qo.class, yo.class).newInstance(handler, qoVar, yoVar));
                        ak7.e("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                    } catch (ClassNotFoundException unused8) {
                    } catch (Exception e4) {
                        cn1.g("Error instantiating MPEG-H extension", e4);
                    }
                } catch (Exception e5) {
                    cn1.g("Error instantiating FFmpeg extension", e5);
                }
            } catch (Exception e6) {
                cn1.g("Error instantiating Opus extension", e6);
            }
        }
    }

    public yo buildAudioSink(Context context, boolean z, boolean z2) {
        bb1 bb1Var = new bb1(context);
        bb1Var.a = z;
        bb1Var.b = z2;
        return bb1Var.a();
    }

    public void buildCameraMotionRenderers(Context context, int i, ArrayList<cc5> arrayList) {
        arrayList.add(new l80());
    }

    @Deprecated
    public void buildImageRenderers(ArrayList<cc5> arrayList) {
        arrayList.add(new ej2(getImageDecoderFactory(this.context)));
    }

    public void buildMetadataRenderers(Context context, yu3 yu3Var, Looper looper, int i, ArrayList<cc5> arrayList) {
        for (int i2 = 0; i2 < 4; i2++) {
            arrayList.add(new zu3(yu3Var, looper));
        }
    }

    public cc5 buildSecondaryVideoRenderer(cc5 cc5Var, Context context, int i, w83 w83Var, boolean z, Handler handler, ov6 ov6Var, long j) {
        if (this.enableMediaCodecVideoRendererPrewarming && cc5Var.getClass() == h93.class) {
            return a(context, w83Var, z, handler, ov6Var, j);
        }
        return null;
    }

    public void buildTextRenderers(Context context, ke6 ke6Var, Looper looper, int i, ArrayList<cc5> arrayList) {
        arrayList.add(new me6(ke6Var, looper));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:3|(1:5)|6|7|8|9|(2:10|11)|13|14|15|16|17|(3:19|20|22)) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:10|11)|13|14|15|16|17|(3:19|20|22)) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a8, code lost:

        r14 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b1, code lost:

        r13 = r14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void buildVideoRenderers(Context context, int i, w83 w83Var, boolean z, Handler handler, ov6 ov6Var, long j, ArrayList<cc5> arrayList) {
        int i2 = 0;
        Class<?> cls = Integer.TYPE;
        Class<?> cls2 = Long.TYPE;
        arrayList.add(a(context, w83Var, z, handler, ov6Var, j));
        if (i != 0) {
            int size = arrayList.size();
            if (i == 2) {
                size--;
            }
            try { if (false) OpexgramThrow.declare(ClassNotFoundException.class);
                try {
                    i2 = size + 1;
                } catch (Exception e) {
                    cn1.g("Error instantiating VP9 extension", e);
                    return;
                }
            } catch (ClassNotFoundException unused) {
            }
            try {
                try {
                    arrayList.add(size, (cc5) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, ov6.class, cls).newInstance(Long.valueOf(j), handler, ov6Var, 50));
                    ak7.e("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                } catch (ClassNotFoundException unused2) {
                    size = i2;
                    i2 = size;
                    int i3 = i2 + 1;
                    arrayList.add(i2, (cc5) Class.forName("androidx.media3.decoder.av1.Libdav1dVideoRenderer").getConstructor(cls2, Handler.class, ov6.class, cls).newInstance(Long.valueOf(j), handler, ov6Var, 50));
                    ak7.e("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                    arrayList.add(i3, (cc5) (Object) ExperimentalFfmpegVideoRenderer.class.getConstructor(cls2, Handler.class, ov6.class, cls).newInstance(Long.valueOf(j), handler, ov6Var, 50));
                    ak7.e("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                }
                int i32 = i2 + 1;
                arrayList.add(i2, (cc5) Class.forName("androidx.media3.decoder.av1.Libdav1dVideoRenderer").getConstructor(cls2, Handler.class, ov6.class, cls).newInstance(Long.valueOf(j), handler, ov6Var, 50));
                ak7.e("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                try { if (false) OpexgramThrow.declare(ClassNotFoundException.class);
                    arrayList.add(i32, (cc5) (Object) ExperimentalFfmpegVideoRenderer.class.getConstructor(cls2, Handler.class, ov6.class, cls).newInstance(Long.valueOf(j), handler, ov6Var, 50));
                    ak7.e("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused3) {
                } catch (Exception e2) {
                    cn1.g("Error instantiating FFmpeg extension", e2);
                }
            } catch (Exception e3) {
                cn1.g("Error instantiating AV1 extension", e3);
            }
        }
    }

    public cc5[] createRenderers(Handler handler, ov6 ov6Var, qo qoVar, ke6 ke6Var, yu3 yu3Var) {
        Handler handler2;
        ArrayList<cc5> arrayList = new ArrayList<>();
        buildVideoRenderers(this.context, this.extensionRendererMode, this.mediaCodecSelector, this.enableDecoderFallback, handler, ov6Var, this.allowedVideoJoiningTimeMs, arrayList);
        yo buildAudioSink = buildAudioSink(this.context, this.enableFloatOutput, this.enableAudioOutputPlaybackParameters);
        if (buildAudioSink != null) {
            handler2 = handler;
            buildAudioRenderers(this.context, this.extensionRendererMode, this.mediaCodecSelector, this.enableDecoderFallback, buildAudioSink, handler2, qoVar, arrayList);
        } else {
            handler2 = handler;
        }
        buildTextRenderers(this.context, ke6Var, handler2.getLooper(), this.extensionRendererMode, arrayList);
        buildMetadataRenderers(this.context, yu3Var, handler2.getLooper(), this.extensionRendererMode, arrayList);
        buildCameraMotionRenderers(this.context, this.extensionRendererMode, arrayList);
        buildImageRenderers(this.context, arrayList);
        buildMiscellaneousRenderers(this.context, handler2, this.extensionRendererMode, arrayList);
        return (cc5[]) arrayList.toArray(new cc5[0]);
    }

    public cc5 createSecondaryRenderer(cc5 cc5Var, Handler handler, ov6 ov6Var, qo qoVar, ke6 ke6Var, yu3 yu3Var) {
        if (cc5Var.getTrackType() == 2) {
            return buildSecondaryVideoRenderer(cc5Var, this.context, this.extensionRendererMode, this.mediaCodecSelector, this.enableDecoderFallback, handler, ov6Var, this.allowedVideoJoiningTimeMs);
        }
        return null;
    }

    public n83 getCodecAdapterFactory() {
        return this.codecAdapterFactory;
    }

    public ri2 getImageDecoderFactory(Context context) {
        return new vx(context, (byte) 0);
    }

    public final nd1 setExtensionRendererMode(int i) {
        this.extensionRendererMode = i;
        return this;
    }

    public void buildImageRenderers(Context context, ArrayList<cc5> arrayList) {
        buildImageRenderers(arrayList);
    }

    public void buildMiscellaneousRenderers(Context context, Handler handler, int i, ArrayList<cc5> arrayList) {
    }
}
