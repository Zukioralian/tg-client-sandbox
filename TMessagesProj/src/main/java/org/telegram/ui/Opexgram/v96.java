package org.telegram.ui.Opexgram;
import java.io.IOException;

public abstract class v96 extends Exception {
    public final String a;

    public v96(String str, String str2) {
        super(str, null);
        this.a = str2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        String str = this.a;
        return w80.m(new StringBuilder(), super.toString(), str != null ? yz4.j("; request-id: ", str) : "");
    }

    public v96(String str, String str2, IOException iOException) {
        super(str, iOException);
        this.a = str2;
    }
}
