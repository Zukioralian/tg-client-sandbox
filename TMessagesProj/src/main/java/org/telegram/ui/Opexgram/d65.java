package org.telegram.ui.Opexgram;
import android.util.SparseArray;

public enum d65 {
    DEFAULT, UNMETERED_ONLY, UNMETERED_OR_DAILY, FAST_IF_RADIO_AWAKE, NEVER, UNRECOGNIZED;

    public static final d65 a = DEFAULT;
    public static final d65[] b = values();

    static {
        SparseArray<d65> sparseArray = new SparseArray<>();
        sparseArray.put(0, DEFAULT);
        sparseArray.put(1, UNMETERED_ONLY);
        sparseArray.put(2, UNMETERED_OR_DAILY);
        sparseArray.put(3, FAST_IF_RADIO_AWAKE);
        sparseArray.put(4, NEVER);
        sparseArray.put(-1, UNRECOGNIZED);
    }
}
