package org.telegram.ui.Opexgram;
import android.os.SystemClock;
import java.util.List;

public final class ef2 extends ev {
    public int h;

    public ef2(int type, bm6 trackGroup, int[] tracks) {
        super(type, trackGroup, tracks);
    }

    @Override // is1
    public final void b(long j, long j2, long j3, List list, k83[] k83VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            le6.d();
        }
    }

    @Override // is1
    public final int d() {
        return this.h;
    }

    @Override // is1
    public final int n() {
        return 0;
    }

    @Override // is1
    public final Object q() {
        return null;
    }
}
