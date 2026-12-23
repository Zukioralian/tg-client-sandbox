package org.telegram.ui.Opexgram;

import java.io.IOException;
import java.util.Locale;

public final class iv0 extends IOException {
    public iv0() {
        super();
    }

    public iv0(String message) {
        super(message);
    }

    public iv0(Throwable cause) {
        super(cause);
    }

    public iv0(int position, int limit) {
        super(new StringBuilder(108)
                .append("CodedOutputStream was writing to a flat byte array and ran out of space (pos ")
                .append(position).append(" limit ").append(limit).append(").").toString());
    }

    public iv0(IndexOutOfBoundsException cause) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", cause);
    }

    public iv0(long position, long limit, int length, IndexOutOfBoundsException cause) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: "
                .concat(a(position, limit, length)), cause);
    }

    private static String a(long position, long limit, int length) {
        Locale locale = Locale.US;
        return yz4.k(position, "Pos: ", ", limit: ")
                .append(limit).append(", len: ").append(length).toString();
    }

    public iv0(String message, IndexOutOfBoundsException cause) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(message), cause);
    }
}
