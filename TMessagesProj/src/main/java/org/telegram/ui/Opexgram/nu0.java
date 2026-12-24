package org.telegram.ui.Opexgram;
import java.io.IOException;

public final class nu0 extends IOException {
    public nu0(int i) {
        this(i, -9223372036854775807L, -9223372036854775807L);
    }

    public nu0(int i, long j, long j2) {
        super("Illegal clipping: ".concat(buildMessage(i, j, j2)));
    }

    private static String buildMessage(int i, long j, long j2) {
        if (i != 0) {
            if (i == 1) {
                return "not seekable to start";
            }
            if (i != 2) {
                return "unknown";
            }
            wy8.p((j == -9223372036854775807L || j2 == -9223372036854775807L) ? false : true);
            return "start exceeds end. Start time: " + j + ", End time: " + j2;
        }
        return "invalid period count";
    }
}
