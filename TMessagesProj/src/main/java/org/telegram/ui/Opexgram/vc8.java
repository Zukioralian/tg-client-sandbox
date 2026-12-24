package org.telegram.ui.Opexgram;
import androidx.car.app.navigation.model.Maneuver;

public final class vc8 {
    public static final vc8 b = new vc8((byte) 0);
    public static final vc8 c = new vc8((byte) 1);
    public static final vc8 d = new vc8((byte) 2);
    public static final vc8 e = new vc8((byte) 3);
    public static final vc8 f = new vc8((byte) 4);
    public static final vc8 g = new vc8((byte) 5);
    public static final vc8 h = new vc8((byte) 6);
    public static final vc8 i = new vc8((byte) 7);
    public final /* synthetic */ byte a;

    public /* synthetic */ vc8(byte b2) {
        this.a = b2;
    }

    public final boolean a(int i2) {
        Enum r4 = null;
        switch (this.a) {
            case 0:
                if (i2 == 0) {
                    r4 = xa8.REASON_UNKNOWN;
                } else if (i2 == 1) {
                    r4 = xa8.REASON_MISSING;
                } else if (i2 == 2) {
                    r4 = xa8.REASON_UPGRADE;
                } else if (i2 == 3) {
                    r4 = xa8.REASON_INVALID;
                }
                if (r4 != null) {
                    break;
                }
                break;
            case 1:
                if (i2 == 0) {
                    r4 = za8.RESULT_UNKNOWN;
                } else if (i2 == 1) {
                    r4 = za8.RESULT_SUCCESS;
                } else if (i2 == 2) {
                    r4 = za8.RESULT_FAIL;
                } else if (i2 == 3) {
                    r4 = za8.RESULT_SKIPPED;
                }
                if (r4 != null) {
                    break;
                }
                break;
            case 2:
                if (i2 == 0) {
                    r4 = cb8.CLASSIFICATION_UNKNOWN;
                } else if (i2 == 1) {
                    r4 = cb8.CLASSIFICATION_NONE;
                } else if (i2 == 2) {
                    r4 = cb8.CLASSIFICATION_ALL;
                }
                if (r4 != null) {
                    break;
                }
                break;
            case 3:
                if (i2 == 0) {
                    r4 = db8.LANDMARK_UNKNOWN;
                } else if (i2 == 1) {
                    r4 = db8.LANDMARK_NONE;
                } else if (i2 == 2) {
                    r4 = db8.LANDMARK_ALL;
                } else if (i2 == 3) {
                    r4 = db8.LANDMARK_CONTOUR;
                }
                if (r4 != null) {
                    break;
                }
                break;
            case 4:
                if (i2 == 0) {
                    r4 = eb8.MODE_UNKNOWN;
                } else if (i2 == 1) {
                    r4 = eb8.MODE_ACCURATE;
                } else if (i2 == 2) {
                    r4 = eb8.MODE_FAST;
                } else if (i2 == 3) {
                    r4 = eb8.MODE_SELFIE;
                }
                if (r4 != null) {
                    break;
                }
                break;
            case 5:
                if (i2 == 0) {
                    r4 = jb8.FORMAT_UNKNOWN;
                } else if (i2 == 1) {
                    r4 = jb8.FORMAT_LUMINANCE;
                } else if (i2 == 2) {
                    r4 = jb8.FORMAT_RGB8;
                } else if (i2 == 3) {
                    r4 = jb8.FORMAT_MONOCHROME;
                }
                if (r4 != null) {
                    break;
                }
                break;
            case 6:
                switch (i2) {
                    case 0:
                        r4 = tl8.UNRECOGNIZED;
                        break;
                    case 1:
                        r4 = tl8.CODE_128;
                        break;
                    case 2:
                        r4 = tl8.CODE_39;
                        break;
                    case 3:
                        r4 = tl8.CODE_93;
                        break;
                    case 4:
                        r4 = tl8.CODABAR;
                        break;
                    case 5:
                        r4 = tl8.DATA_MATRIX;
                        break;
                    case 6:
                        r4 = tl8.EAN_13;
                        break;
                    case 7:
                        r4 = tl8.EAN_8;
                        break;
                    case 8:
                        r4 = tl8.ITF;
                        break;
                    case 9:
                        r4 = tl8.QR_CODE;
                        break;
                    case 10:
                        r4 = tl8.UPC_A;
                        break;
                    case 11:
                        r4 = tl8.UPC_E;
                        break;
                    case 12:
                        r4 = tl8.PDF417;
                        break;
                    case 13:
                        r4 = tl8.AZTEC;
                        break;
                    case Maneuver.TYPE_ON_RAMP_SLIGHT_RIGHT /* 14 */:
                        r4 = tl8.DATABAR;
                        break;
                    case 16:
                        r4 = tl8.TEZ_CODE;
                        break;
                }
                if (r4 != null) {
                    break;
                }
                break;
            default:
                switch (i2) {
                    case 0:
                        r4 = km8.UNKNOWN_FORMAT;
                        break;
                    case 1:
                        r4 = km8.CONTACT_INFO;
                        break;
                    case 2:
                        r4 = km8.EMAIL;
                        break;
                    case 3:
                        r4 = km8.ISBN;
                        break;
                    case 4:
                        r4 = km8.PHONE;
                        break;
                    case 5:
                        r4 = km8.PRODUCT;
                        break;
                    case 6:
                        r4 = km8.SMS;
                        break;
                    case 7:
                        r4 = km8.TEXT;
                        break;
                    case 8:
                        r4 = km8.URL;
                        break;
                    case 9:
                        r4 = km8.WIFI;
                        break;
                    case 10:
                        r4 = km8.GEO;
                        break;
                    case 11:
                        r4 = km8.CALENDAR_EVENT;
                        break;
                    case 12:
                        r4 = km8.DRIVER_LICENSE;
                        break;
                    case 13:
                        r4 = km8.BOARDING_PASS;
                        break;
                }
                if (r4 != null) {
                    break;
                }
                break;
        }
        return true;
    }
}
