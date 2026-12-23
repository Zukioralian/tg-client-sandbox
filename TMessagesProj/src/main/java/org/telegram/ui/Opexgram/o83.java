package org.telegram.ui.Opexgram;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

public interface o83 {
    void a(int i, h61 h61Var, long j, int i2);

    void b(int i, int i2, int i3, long j);

    void c(int i);

    void d();

    void e(int i, long j);

    int f();

    void flush();

    int g(MediaCodec.BufferInfo bufferInfo);

    ByteBuffer getInputBuffer(int i);

    ByteBuffer getOutputBuffer(int i);

    MediaFormat getOutputFormat();

    <E extends Exception> void h(xf6<E> xf6Var) throws E;

    void i(int i);

    void j(Surface surface);

    void k(ArrayList arrayList);

    void l(g93 g93Var, Handler handler);

    boolean m(w72 w72Var);

    void n(ArrayList arrayList);

    void release();

    void setParameters(Bundle bundle);
}
