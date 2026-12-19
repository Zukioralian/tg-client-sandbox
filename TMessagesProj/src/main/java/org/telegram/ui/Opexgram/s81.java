package org.telegram.ui.Opexgram;
import android.net.Uri;
import java.util.Map;

public interface s81 extends j81 {
    void addTransferListener(um6 um6Var);

    void close();

    Map getResponseHeaders();

    Uri getUri();

    long open(y81 y81Var);
}
