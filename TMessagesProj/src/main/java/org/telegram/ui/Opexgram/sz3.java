package org.telegram.ui.Opexgram;

import android.util.SparseArray;

public enum sz3 {
    UNKNOWN_MOBILE_SUBTYPE(0),
    GPRS(1),
    EDGE(2),
    UMTS(3),
    CDMA(4),
    EVDO_0(5),
    EVDO_A(6),
    RTT(7),
    HSDPA(8),
    HSUPA(9),
    HSPA(10),
    IDEN(11),
    EVDO_B(12),
    LTE(13),
    EHRPD(14),
    HSPAP(15),
    GSM(16),
    TD_SCDMA(17),
    IWLAN(18),
    LTE_CA(19),
    COMBINED(100);

    public static final SparseArray<sz3> a = new SparseArray<>();

    static {
        sz3[] types = values();
        for (int i = 0; i < 20; i++) {
            a.put(i, types[i]);
        }
    }

    sz3(int i) {
    }
}
