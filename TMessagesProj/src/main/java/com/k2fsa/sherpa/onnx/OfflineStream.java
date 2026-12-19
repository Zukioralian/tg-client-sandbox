package com.k2fsa.sherpa.onnx;

public class OfflineStream {
    private long ptr;

    public OfflineStream() {
        this.ptr = 0L;
        LibraryLoader.maybeLoad();
        this.ptr = 0L;
    }

    private native void acceptWaveform(long j, float[] fArr, int i);

    private native void delete(long j);

    private native String getOption(long j, String str);

    private native boolean hasOption(long j, String str);

    private native void setOption(long j, String str, String str2);

    public void acceptWaveform(float[] fArr, int i) {
        acceptWaveform(this.ptr, fArr, i);
    }

    public void finalize() throws Throwable {
        release();
        super.finalize();
    }

    public String getOption(String str) {
        return getOption(this.ptr, str);
    }

    public long getPtr() {
        return this.ptr;
    }

    public boolean hasOption(String str) {
        return hasOption(this.ptr, str);
    }

    public void release() {
        long j = this.ptr;
        if (j == 0) {
            return;
        }
        delete(j);
        this.ptr = 0L;
    }

    public void setOption(String str, String str2) {
        setOption(this.ptr, str, str2);
    }

    public void setPtr(long j) {
        this.ptr = j;
    }

    public OfflineStream(long j) {
        this.ptr = j;
    }
}
