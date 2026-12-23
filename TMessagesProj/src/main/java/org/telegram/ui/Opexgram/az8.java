package org.telegram.ui.Opexgram;
import java.io.IOException;

public class az8 extends IOException {
    public az8(String str) {
        super(str);
    }

    public static az8 a() {
        return new az8("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static az8 b() {
        return new az8("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static az8 c() {
        return new az8("Protocol message had invalid UTF-8.");
    }
}
