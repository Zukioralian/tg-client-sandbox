package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Map;
import java.io.IOException;

public interface s81 extends j81 {
    void addTransferListener(um6 um6Var);

    void close() throws IOException;

    Map getResponseHeaders();

    Uri getUri();

    long open(y81 y81Var) throws IOException;
}
