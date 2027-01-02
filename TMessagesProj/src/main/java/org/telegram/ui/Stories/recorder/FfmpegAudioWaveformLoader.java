package org.telegram.ui.Stories.recorder;

import androidx.annotation.Keep;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Opexgram.a4;
import org.telegram.ui.Opexgram.mn1;

@Keep
public class FfmpegAudioWaveformLoader {

    @Keep
    private volatile boolean running = true;

    private native void init(String path, int count);

    public FfmpegAudioWaveformLoader(String path, int count, Utilities.Callback2<short[], Integer> onChunkReceived) {
        this.onChunkReceived = onChunkReceived;
        Utilities.phoneBookQueue.postRunnable(() -> b(this, path, count));
    }

    private Utilities.Callback2<short[], Integer> onChunkReceived;
    @Keep
    private void receiveChunk(short[] data, int len) {
        AndroidUtilities.runOnUIThread(() -> c(this, data, len));
    }

    public static void b(FfmpegAudioWaveformLoader owner, String path, int count) {
        owner.init(path, count);
    }

    public static void c(FfmpegAudioWaveformLoader owner, short[] data, int len) {
        owner.onChunkReceived.run(data, len);
    }


    public void destroy() {
        Utilities.phoneBookQueue.postRunnable(() -> {
            running = false;
        });
    }


public static void a(org.telegram.ui.Stories.recorder.FfmpegAudioWaveformLoader p0) {
        p0.opex_lambda$destroy$2();
    }


    public /* synthetic */ void opex_lambda$destroy$2() {
        this.running = false;
    }
}
