package org.telegram.ui.Opexgram;

import android.text.TextUtils;

import java.util.ArrayList;

/** Request state shared by the AI helpers (fields kept from the original class). */
public final class ed1 {
    public boolean a;
    public boolean b;
    public String c;
    public final ArrayList<k84> d = new ArrayList<>();
    public byte[] e;
    public String f = "image/jpeg";

    public ed1() {
    }

    public void b(String userMessage) {
        if (!TextUtils.isEmpty(userMessage)) {
            d.add(new k84(userMessage, true));
        }
    }
}
