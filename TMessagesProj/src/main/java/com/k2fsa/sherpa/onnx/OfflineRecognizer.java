package com.k2fsa.sherpa.onnx;


public class OfflineRecognizer {
    private final OfflineRecognizerConfig config;
    private long ptr;

    public OfflineRecognizer(OfflineRecognizerConfig offlineRecognizerConfig) {
        this.ptr = 0L;
        LibraryLoader.maybeLoad();
        long newFromFile = newFromFile(offlineRecognizerConfig);
        this.ptr = newFromFile;
        if (newFromFile != 0) {
            this.config = offlineRecognizerConfig;
        } else {
            throw new IllegalArgumentException("Invalid OfflineRecognizerConfig: failed to create native OfflineRecognizer");
        }
    }

    private native long createStream(long j);

    private native long createStreamWithHotwords(long j, String str);

    private native void decode(long j, long j2);

    private native void decodeStreams(long j, long[] jArr);

    private native void delete(long j);

    private native OfflineRecognizerResult getResult(long j);

    private native long newFromFile(OfflineRecognizerConfig offlineRecognizerConfig);

    private native void setConfig(long j, OfflineRecognizerConfig offlineRecognizerConfig);

    public OfflineStream createStream() {
        return new OfflineStream(createStream(this.ptr));
    }

    public void decode(OfflineStream[] offlineStreamArr) {
        long[] jArr = new long[offlineStreamArr.length];
        for (int i = 0; i < offlineStreamArr.length; i++) {
            jArr[i] = offlineStreamArr[i].getPtr();
        }
        decodeStreams(this.ptr, jArr);
    }

    public void finalize() throws Throwable {
        release();
    }

    public OfflineRecognizerConfig getConfig() {
        return this.config;
    }

    public OfflineRecognizerResult getResult(OfflineStream offlineStream) {
        return getResult(offlineStream.getPtr());
    }

    public void release() {
        long j = this.ptr;
        if (j == 0) {
            return;
        }
        delete(j);
        this.ptr = 0L;
    }

    public void setConfig(OfflineRecognizerConfig offlineRecognizerConfig) {
        setConfig(this.ptr, offlineRecognizerConfig);
    }

    public OfflineStream createStream(String str) {
        return new OfflineStream(createStreamWithHotwords(this.ptr, str));
    }

    public void decode(OfflineStream offlineStream) {
        decode(this.ptr, offlineStream.getPtr());
    }
}
