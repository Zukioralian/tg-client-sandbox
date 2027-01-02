package org.telegram.ui.Opexgram;

import java.io.IOException;

public final class ju7 extends IOException {
    public ju7(String str) {
        super(str);
    }

    public ju7(String str, Throwable th) {
        super(str, th);
    }

    public static ju7 a() {
        return new ju7("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static ju7 b() {
        return new ju7("Failed to parse the message.");
    }
}
