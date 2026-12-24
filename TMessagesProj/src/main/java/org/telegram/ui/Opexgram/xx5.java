package org.telegram.ui.Opexgram;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class xx5 extends vx5 {
    public final long a;
    public final long b;
    public final List c;

    public xx5(long j, long j2, List list) {
        this.a = j;
        this.b = j2;
        this.c = Collections.unmodifiableList(list);
    }

    @Override // org.telegram.ui.Opexgram.vx5
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        sb.append(this.a);
        sb.append(", programSplicePlaybackPositionUs= ");
        return x93.i(this.b, " }", sb);
    }
}
