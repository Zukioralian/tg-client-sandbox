package org.telegram.ui.Opexgram;

public final class if9 implements hr7 {

    private static final if9[] h = {
        new if9("NO_ERROR", 0, 0),
        new if9("INCOMPATIBLE_INPUT", 1, 1),
        new if9("INCOMPATIBLE_OUTPUT", 2, 2),
        new if9("INCOMPATIBLE_TFLITE_VERSION", 3, 3),
        new if9("MISSING_OP", 4, 4),
        new if9("DATA_TYPE_ERROR", 5, 6),
        new if9("TFLITE_INTERNAL_ERROR", 6, 7),
        new if9("TFLITE_UNKNOWN_ERROR", 7, 8),
        new if9("MEDIAPIPE_ERROR", 8, 9),
        new if9("TIME_OUT_FETCHING_MODEL_METADATA", 9, 5),
        new if9("MODEL_NOT_DOWNLOADED", 10, 100),
        new if9("URI_EXPIRED", 11, 101),
        new if9("NO_NETWORK_CONNECTION", 12, 102),
        new if9("METERED_NETWORK", 13, 103),
        new if9("DOWNLOAD_FAILED", 14, 104),
        new if9("MODEL_INFO_DOWNLOAD_UNSUCCESSFUL_HTTP_STATUS", 15, 105),
        new if9("MODEL_INFO_DOWNLOAD_NO_HASH", 16, 106),
        new if9("MODEL_INFO_DOWNLOAD_CONNECTION_FAILED", 17, 107),
        new if9("NO_VALID_MODEL", 18, 108),
        new if9("LOCAL_MODEL_INVALID", 19, 109),
        new if9("REMOTE_MODEL_INVALID", 20, 110),
        new if9("REMOTE_MODEL_LOADER_ERROR", 21, 111),
        new if9("REMOTE_MODEL_LOADER_LOADS_NO_MODEL", 22, 112),
        new if9("SMART_REPLY_LANG_ID_DETECTAION_FAILURE", 23, 113),
        new if9("MODEL_NOT_REGISTERED", 24, 114),
        new if9("MODEL_TYPE_MISUSE", 25, 115),
        new if9("MODEL_HASH_MISMATCH", 26, 116),
        new if9("OPTIONAL_MODULE_NOT_AVAILABLE", 27, 201),
        new if9("OPTIONAL_MODULE_INIT_ERROR", 28, 202),
        new if9("OPTIONAL_MODULE_INFERENCE_ERROR", 29, 203),
        new if9("OPTIONAL_MODULE_RELEASE_ERROR", 30, 204),
        new if9("OPTIONAL_TFLITE_MODULE_INIT_ERROR", 31, 205),
        new if9("NATIVE_LIBRARY_LOAD_ERROR", 32, 206),
        new if9("OPTIONAL_MODULE_CREATE_ERROR", 33, 207),
        new if9("CAMERAX_SOURCE_ERROR", 34, 301),
        new if9("CAMERA1_SOURCE_CANT_START_ERROR", 35, 302),
        new if9("CAMERA1_SOURCE_NO_SUITABLE_SIZE_ERROR", 36, 303),
        new if9("CAMERA1_SOURCE_NO_SUITABLE_FPS_ERROR", 37, 304),
        new if9("CAMERA1_SOURCE_NO_BYTE_SOURCE_FOUND_ERROR", 38, 305),
        new if9("CODE_SCANNER_UNAVAILABLE", 39, 400),
        new if9("CODE_SCANNER_CANCELLED", 40, 401),
        new if9("CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED", 41, 402),
        new if9("CODE_SCANNER_APP_NAME_UNAVAILABLE", 42, 403),
        new if9("CODE_SCANNER_TASK_IN_PROGRESS", 43, 404),
        new if9("CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR", 44, 405),
        new if9("CODE_SCANNER_PIPELINE_INFERENCE_ERROR", 45, 406),
        new if9("CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD", 46, 407),
        new if9("LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE", 47, 500),
        new if9("LOW_LIGHT_IMAGE_CAPTURE_PROCESSING_FAILURE", 48, 501),
        new if9("PERMISSION_DENIED", 49, 600),
        new if9("CANCELLED", 50, 601),
        new if9("GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD", 51, 602),
        new if9("LOW_MEMORY", 52, 603),
        new if9("UNKNOWN_ERROR", 53, 9999)
    };

    public static final if9 b = h[0];
    public static final if9 NO_ERROR = b;
    public static final if9 c = h[27];
    public static final if9 d = h[28];
    public static final if9 e = h[29];
    public static final if9 f = h[33];

    public final short a;
    private final String name;
    private final int ordinal;

    private if9(String name, int ordinal, int value) {
        this.name = name;
        this.ordinal = ordinal;
        this.a = (short) value;
    }

    public static if9[] values() {
        return h.clone();
    }

    public String name() {
        return this.name;
    }

    public int ordinal() {
        return this.ordinal;
    }

    @Override // hr7
    public final int zza() {
        return this.a;
    }

    @Override
    public String toString() {
        return this.name;
    }
}
