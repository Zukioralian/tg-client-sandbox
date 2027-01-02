package org.telegram.ui.Opexgram;

public final class wq8 implements mh7 {

    private static final wq8[] d = {
        new wq8("NO_ERROR", 0, 0),
        new wq8("INCOMPATIBLE_INPUT", 1, 1),
        new wq8("INCOMPATIBLE_OUTPUT", 2, 2),
        new wq8("INCOMPATIBLE_TFLITE_VERSION", 3, 3),
        new wq8("MISSING_OP", 4, 4),
        new wq8("DATA_TYPE_ERROR", 5, 6),
        new wq8("TFLITE_INTERNAL_ERROR", 6, 7),
        new wq8("TFLITE_UNKNOWN_ERROR", 7, 8),
        new wq8("MEDIAPIPE_ERROR", 8, 9),
        new wq8("TIME_OUT_FETCHING_MODEL_METADATA", 9, 5),
        new wq8("MODEL_NOT_DOWNLOADED", 10, 100),
        new wq8("URI_EXPIRED", 11, 101),
        new wq8("NO_NETWORK_CONNECTION", 12, 102),
        new wq8("METERED_NETWORK", 13, 103),
        new wq8("DOWNLOAD_FAILED", 14, 104),
        new wq8("MODEL_INFO_DOWNLOAD_UNSUCCESSFUL_HTTP_STATUS", 15, 105),
        new wq8("MODEL_INFO_DOWNLOAD_NO_HASH", 16, 106),
        new wq8("MODEL_INFO_DOWNLOAD_CONNECTION_FAILED", 17, 107),
        new wq8("NO_VALID_MODEL", 18, 108),
        new wq8("LOCAL_MODEL_INVALID", 19, 109),
        new wq8("REMOTE_MODEL_INVALID", 20, 110),
        new wq8("REMOTE_MODEL_LOADER_ERROR", 21, 111),
        new wq8("REMOTE_MODEL_LOADER_LOADS_NO_MODEL", 22, 112),
        new wq8("SMART_REPLY_LANG_ID_DETECTAION_FAILURE", 23, 113),
        new wq8("MODEL_NOT_REGISTERED", 24, 114),
        new wq8("MODEL_TYPE_MISUSE", 25, 115),
        new wq8("MODEL_HASH_MISMATCH", 26, 116),
        new wq8("OPTIONAL_MODULE_NOT_AVAILABLE", 27, 201),
        new wq8("OPTIONAL_MODULE_INIT_ERROR", 28, 202),
        new wq8("OPTIONAL_MODULE_INFERENCE_ERROR", 29, 203),
        new wq8("OPTIONAL_MODULE_RELEASE_ERROR", 30, 204),
        new wq8("OPTIONAL_TFLITE_MODULE_INIT_ERROR", 31, 205),
        new wq8("NATIVE_LIBRARY_LOAD_ERROR", 32, 206),
        new wq8("OPTIONAL_MODULE_CREATE_ERROR", 33, 207),
        new wq8("CAMERAX_SOURCE_ERROR", 34, 301),
        new wq8("CAMERA1_SOURCE_CANT_START_ERROR", 35, 302),
        new wq8("CAMERA1_SOURCE_NO_SUITABLE_SIZE_ERROR", 36, 303),
        new wq8("CAMERA1_SOURCE_NO_SUITABLE_FPS_ERROR", 37, 304),
        new wq8("CAMERA1_SOURCE_NO_BYTE_SOURCE_FOUND_ERROR", 38, 305),
        new wq8("CODE_SCANNER_UNAVAILABLE", 39, 400),
        new wq8("CODE_SCANNER_CANCELLED", 40, 401),
        new wq8("CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED", 41, 402),
        new wq8("CODE_SCANNER_APP_NAME_UNAVAILABLE", 42, 403),
        new wq8("CODE_SCANNER_TASK_IN_PROGRESS", 43, 404),
        new wq8("CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR", 44, 405),
        new wq8("CODE_SCANNER_PIPELINE_INFERENCE_ERROR", 45, 406),
        new wq8("CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD", 46, 407),
        new wq8("UNKNOWN_ERROR", 47, 9999)
    };

    public static final wq8 b = d[0];
    public static final wq8 c = d[47];
    public static final wq8 NO_ERROR = b;
    public static final wq8 UNKNOWN_ERROR = c;

    public final short a;
    private final String name;
    private final int ordinal;

    private wq8(String name, int ordinal, int value) {
        this.name = name;
        this.ordinal = ordinal;
        this.a = (short) value;
    }

    public static wq8[] values() {
        return d.clone();
    }

    public String name() {
        return this.name;
    }

    public int ordinal() {
        return this.ordinal;
    }

    @Override // mh7
    public final int zza() {
        return this.a;
    }

    @Override
    public String toString() {
        return this.name;
    }
}
