package org.telegram.ui.Opexgram;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/** Legacy FFmpeg decoder used by the Opexgram renderer. */
public final class FfmpegAudioDecoder extends qv5 {
    public static final byte[] z = {102, 76, 97, 67};
    public final String r;
    public final byte[] s;
    public final byte t;
    public int u;
    public long v;
    public boolean w;
    public volatile int x;
    public volatile int y;

    public FfmpegAudioDecoder(int inputBufferSize, t02 format, boolean outputFloat) {
        super(new la1[16], new SimpleDecoderOutputBuffer[16]);
        try {
        String mimeType = format.t;
        mimeType.getClass();
        String codec = FfmpegLibraryCompat.codecName(mimeType);
        codec.getClass();
        this.r = codec;
        List list = format.w;
        byte[] extra = null;
        switch (mimeType) {
            case "audio/vorbis": {
                byte[] header0 = (byte[]) list.get(0);
                byte[] header1 = (byte[]) list.get(1);
                byte[] joined = new byte[header0.length + header1.length + 6];
                joined[0] = (byte) (header0.length >> 8);
                joined[1] = (byte) header0.length;
                System.arraycopy(header0, 0, joined, 2, header0.length);
                joined[header0.length + 2] = 0;
                joined[header0.length + 3] = 0;
                joined[header0.length + 4] = (byte) (header1.length >> 8);
                joined[header0.length + 5] = (byte) header1.length;
                System.arraycopy(header1, 0, joined, header0.length + 6, header1.length);
                extra = joined;
                break;
            }
            case "audio/mp4a-latm":
            case "audio/opus":
                extra = (byte[]) list.get(0);
                break;
            case "audio/alac": {
                byte[] cookie = (byte[]) list.get(0);
                int length = cookie.length + 12;
                ByteBuffer atom = ByteBuffer.allocate(length);
                atom.putInt(length).putInt(1634492771).putInt(0).put(cookie, 0, cookie.length);
                extra = atom.array();
                break;
            }
            case "audio/flac":
                for (int n = 0; n < list.size(); n++) {
                    byte[] data = (byte[]) list.get(n);
                    int offset = 0;
                    if (data.length >= 4 && data[0] == z[0] && data[1] == z[1] && data[2] == z[2] && data[3] == z[3]) offset = 4;
                    if (data.length - offset == 34) {
                        extra = new byte[34];
                        System.arraycopy(data, offset, extra, 0, 34);
                        break;
                    }
                    if (data.length >= offset + 38) {
                        int type = data[offset] & Byte.MAX_VALUE;
                        int length = ((data[offset + 1] & 255) << 16) | ((data[offset + 2] & 255) << 8) | (data[offset + 3] & 255);
                        if (type == 0 && length == 34) {
                            extra = new byte[34];
                            System.arraycopy(data, offset + 4, extra, 0, 34);
                            break;
                        }
                    }
                }
                break;
            default:
                break;
        }
        this.s = extra;
        this.t = outputFloat ? (byte) 4 : (byte) 2;
        this.u = outputFloat ? 131070 : 65535;
        this.v = ffmpegInitialize(this.r, extra, outputFloat, format.P, format.N);
        if (this.v == 0) throw new FfmpegDecoderException("Initialization failed.");
        q(inputBufferSize);

        } catch (Throwable _opexEx) { throw OpexgramThrow.sneaky(_opexEx); }
}

    private native int ffmpegDecode(long context, ByteBuffer input, int size, SimpleDecoderOutputBuffer output, ByteBuffer data, int outputSize);
    private native int ffmpegGetChannelCount(long context);
    private native int ffmpegGetSampleRate(long context);
    private native long ffmpegInitialize(String codec, byte[] extra, boolean outputFloat, int sampleRate, int channels);
    private native void ffmpegRelease(long context);
    private native long ffmpegReset(long context, byte[] extra);

    private ByteBuffer growOutputBuffer(SimpleDecoderOutputBuffer output, int required) {
        this.u = required;
        ByteBuffer old = output.b;
        old.getClass();
        wy8.g(required >= old.limit());
        ByteBuffer grown = ByteBuffer.allocateDirect(required).order(ByteOrder.nativeOrder());
        int position = old.position();
        old.position(0);
        grown.put(old);
        grown.position(position);
        grown.limit(required);
        output.b = grown;
        return grown;
    }

    @Override public final la1 f() { return new la1(2, FfmpegLibraryCompat.inputBufferPaddingSize()); }
    @Override public final String getName() { return "ffmpeg" + FfmpegLibraryCompat.version() + "-" + this.r; }
    @Override public final ja1 h(Throwable error) { return new FfmpegDecoderException("Unexpected decode error", error); }
    @Override public final ja1 i(la1 input, na1 outputBuffer, boolean reset) {
        SimpleDecoderOutputBuffer output = (SimpleDecoderOutputBuffer) outputBuffer;
        if (reset) {
            this.v = ffmpegReset(this.v, this.s);
            if (this.v == 0) return new FfmpegDecoderException("Error resetting (see logcat).");
        }
        int inputSize = input.c.limit();
        output.timeUs = input.e;
        if (output.b == null || output.b.capacity() < this.u) output.b = ByteBuffer.allocateDirect(this.u).order(ByteOrder.nativeOrder());
        output.b.position(0);
        output.b.limit(this.u);
        int result = ffmpegDecode(this.v, input.c, inputSize, output, output.b, this.u);
        if (result == -2) return new FfmpegDecoderException("Error decoding (see logcat).");
        if (result <= 0) { output.shouldBeSkipped = true; return null; }
        if (!this.w) {
            this.x = ffmpegGetChannelCount(this.v);
            this.y = ffmpegGetSampleRate(this.v);
            if (this.y == 0 && "alac".equals(this.r)) {
                this.s.getClass();
                sr4 parsed = new sr4(this.s);
                parsed.N(this.s.length - 4);
                this.y = parsed.E();
            }
            this.w = true;
        }
        output.b.position(0);
        output.b.limit(result);
        return null;
    }
    @Override public final void release() { super.release(); ffmpegRelease(this.v); this.v = 0L; }
}
