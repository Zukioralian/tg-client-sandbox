package org.telegram.ui.Opexgram;

import android.util.SparseArray;

public enum tz3 {
    MOBILE(0),
    WIFI(1),
    MOBILE_MMS(2),
    MOBILE_SUPL(3),
    MOBILE_DUN(4),
    MOBILE_HIPRI(5),
    WIMAX(6),
    BLUETOOTH(7),
    DUMMY(8),
    ETHERNET(9),
    MOBILE_FOTA(10),
    MOBILE_IMS(11),
    MOBILE_CBS(12),
    WIFI_P2P(13),
    MOBILE_IA(14),
    MOBILE_EMERGENCY(15),
    PROXY(16),
    VPN(17),
    NONE(-1);

    public static final SparseArray<tz3> a = new SparseArray<>();

    static {
        for (tz3 t : values()) {
            a.put(t.value, t);
        }
    }

    public final int value;

    tz3(int i) {
        this.value = i;
    }
}
