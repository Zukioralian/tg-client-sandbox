package org.telegram.ui.Opexgram;

public enum gp1 {
    a("ERROR_CORRECTION"),
    b("CHARACTER_SET"),
    DATA_MATRIX_SHAPE("DATA_MATRIX_SHAPE"),
    DATA_MATRIX_COMPACT("DATA_MATRIX_COMPACT"),
    MIN_SIZE("MIN_SIZE"),
    MAX_SIZE("MAX_SIZE"),
    c("MARGIN"),
    d("PDF417_COMPACT"),
    e("PDF417_COMPACTION"),
    f("PDF417_DIMENSIONS"),
    h("PDF417_AUTO_ECI"),
    l("AZTEC_LAYERS"),
    n("QR_VERSION"),
    p("QR_MASK_PATTERN"),
    r("QR_COMPACT"),
    s("GS1_FORMAT"),
    t("FORCE_CODE_SET"),
    FORCE_C40("FORCE_C40"),
    v("CODE128_COMPACT");

    public final String name;

    gp1(String str) {
        this.name = str;
    }
}
