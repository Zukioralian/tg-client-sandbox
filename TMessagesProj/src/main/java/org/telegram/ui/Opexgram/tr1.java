package org.telegram.ui.Opexgram;
import android.media.MediaFormat;

public final class tr1 implements su6, hy4 {
    public su6 a;
    public tr1 b;

    public final void a() {
        tr1 tr1Var = this.b;
        if (tr1Var != null) {
            tr1Var.a();
        }
    }

    public final void b() {
        tr1 tr1Var = this.b;
        if (tr1Var != null) {
            tr1Var.b();
        }
    }

    @Override // hy4
    public final void handleMessage(int i, Object obj) {
        if (i == 7) {
            this.a = (su6) obj;
            return;
        }
        if (i == 8) {
            this.b = (tr1) obj;
        } else {
            if (i != 10000 || obj == null) {
                return;
            }
            be4.c();
        }
    }

    @Override // su6
    public final void onVideoFrameAboutToBeRendered(long j, long j2, t02 t02Var, MediaFormat mediaFormat) {
        su6 su6Var = this.a;
        if (su6Var != null) {
            su6Var.onVideoFrameAboutToBeRendered(j, j2, t02Var, mediaFormat);
        }
    }
}
