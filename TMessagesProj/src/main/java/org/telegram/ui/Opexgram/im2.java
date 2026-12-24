package org.telegram.ui.Opexgram;
import java.io.IOException;

public class im2 extends IOException {
    public boolean a;

    public im2(String str) {
        super(str);
    }

    public static im2 a() {
        return new im2("Protocol message had invalid UTF-8.");
    }

    public static hm2 b() {
        return new hm2("Protocol message tag had invalid wire type.");
    }

    public static im2 c() {
        return new im2("CodedInputStream encountered a malformed varint.");
    }

    public static im2 d() {
        return new im2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static im2 e() {
        return new im2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public im2(String str, Throwable th) {
        super(str, th);
    }
}
