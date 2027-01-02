package org.telegram.ui.Opexgram;

public final class er8 implements mh7 {

    private static final er8[] e = {
        new er8("UNKNOWN_EVENT", 0, 0),
        new er8("ON_DEVICE_FACE_DETECT", 1, 1),
        new er8("ON_DEVICE_FACE_CREATE", 2, 2),
        new er8("ON_DEVICE_FACE_CLOSE", 3, 3),
        new er8("ON_DEVICE_FACE_LOAD", 4, 4),
        new er8("ON_DEVICE_TEXT_DETECT", 5, 11),
        new er8("ON_DEVICE_TEXT_CREATE", 6, 12),
        new er8("ON_DEVICE_TEXT_CLOSE", 7, 13),
        new er8("ON_DEVICE_TEXT_LOAD", 8, 14),
        new er8("ON_DEVICE_BARCODE_DETECT", 9, 21),
        new er8("ON_DEVICE_BARCODE_CREATE", 10, 22),
        new er8("ON_DEVICE_BARCODE_CLOSE", 11, 23),
        new er8("ON_DEVICE_BARCODE_LOAD", 12, 24),
        new er8("ON_DEVICE_IMAGE_LABEL_DETECT", 13, 141),
        new er8("ON_DEVICE_IMAGE_LABEL_CREATE", 14, 142),
        new er8("ON_DEVICE_IMAGE_LABEL_CLOSE", 15, 143),
        new er8("ON_DEVICE_IMAGE_LABEL_LOAD", 16, 144),
        new er8("ON_DEVICE_SMART_REPLY_DETECT", 17, 151),
        new er8("ON_DEVICE_SMART_REPLY_CREATE", 18, 152),
        new er8("ON_DEVICE_SMART_REPLY_CLOSE", 19, 153),
        new er8("ON_DEVICE_SMART_REPLY_BLACKLIST_UPDATE", 20, 154),
        new er8("ON_DEVICE_SMART_REPLY_LOAD", 21, 155),
        new er8("ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT", 22, 161),
        new er8("ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE", 23, 162),
        new er8("ON_DEVICE_LANGUAGE_IDENTIFICATION_LOAD", 24, 164),
        new er8("ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE", 25, 163),
        new er8("ON_DEVICE_TRANSLATOR_TRANSLATE", 26, 171),
        new er8("ON_DEVICE_TRANSLATOR_CREATE", 27, 172),
        new er8("ON_DEVICE_TRANSLATOR_LOAD", 28, 173),
        new er8("ON_DEVICE_TRANSLATOR_CLOSE", 29, 174),
        new er8("ON_DEVICE_TRANSLATOR_DOWNLOAD", 30, 175),
        new er8("ON_DEVICE_ENTITY_EXTRACTION_ANNOTATE", 31, 241),
        new er8("ON_DEVICE_ENTITY_EXTRACTION_CREATE", 32, 242),
        new er8("ON_DEVICE_ENTITY_EXTRACTION_LOAD", 33, 243),
        new er8("ON_DEVICE_ENTITY_EXTRACTION_CLOSE", 34, 244),
        new er8("ON_DEVICE_ENTITY_EXTRACTION_DOWNLOAD", 35, 245),
        new er8("ON_DEVICE_OBJECT_CREATE", 36, 191),
        new er8("ON_DEVICE_OBJECT_LOAD", 37, 192),
        new er8("ON_DEVICE_OBJECT_INFERENCE", 38, 193),
        new er8("ON_DEVICE_OBJECT_CLOSE", 39, 194),
        new er8("ON_DEVICE_DI_CREATE", 40, 311),
        new er8("ON_DEVICE_DI_LOAD", 41, 312),
        new er8("ON_DEVICE_DI_DOWNLOAD", 42, 313),
        new er8("ON_DEVICE_DI_RECOGNIZE", 43, 314),
        new er8("ON_DEVICE_DI_CLOSE", 44, 315),
        new er8("ON_DEVICE_POSE_CREATE", 45, 321),
        new er8("ON_DEVICE_POSE_LOAD", 46, 322),
        new er8("ON_DEVICE_POSE_INFERENCE", 47, 323),
        new er8("ON_DEVICE_POSE_CLOSE", 48, 324),
        new er8("ON_DEVICE_POSE_PRELOAD", 49, 325),
        new er8("ON_DEVICE_SEGMENTATION_CREATE", 50, 331),
        new er8("ON_DEVICE_SEGMENTATION_LOAD", 51, 332),
        new er8("ON_DEVICE_SEGMENTATION_INFERENCE", 52, 333),
        new er8("ON_DEVICE_SEGMENTATION_CLOSE", 53, 334),
        new er8("CUSTOM_OBJECT_CREATE", 54, 341),
        new er8("CUSTOM_OBJECT_LOAD", 55, 342),
        new er8("CUSTOM_OBJECT_INFERENCE", 56, 343),
        new er8("CUSTOM_OBJECT_CLOSE", 57, 344),
        new er8("CUSTOM_IMAGE_LABEL_CREATE", 58, 351),
        new er8("CUSTOM_IMAGE_LABEL_LOAD", 59, 352),
        new er8("CUSTOM_IMAGE_LABEL_DETECT", 60, 353),
        new er8("CUSTOM_IMAGE_LABEL_CLOSE", 61, 354),
        new er8("CLOUD_FACE_DETECT", 62, 31),
        new er8("CLOUD_FACE_CREATE", 63, 32),
        new er8("CLOUD_FACE_CLOSE", 64, 33),
        new er8("CLOUD_CROP_HINTS_CREATE", 65, 41),
        new er8("CLOUD_CROP_HINTS_DETECT", 66, 42),
        new er8("CLOUD_CROP_HINTS_CLOSE", 67, 43),
        new er8("CLOUD_DOCUMENT_TEXT_CREATE", 68, 51),
        new er8("CLOUD_DOCUMENT_TEXT_DETECT", 69, 52),
        new er8("CLOUD_DOCUMENT_TEXT_CLOSE", 70, 53),
        new er8("CLOUD_IMAGE_PROPERTIES_CREATE", 71, 61),
        new er8("CLOUD_IMAGE_PROPERTIES_DETECT", 72, 62),
        new er8("CLOUD_IMAGE_PROPERTIES_CLOSE", 73, 63),
        new er8("CLOUD_IMAGE_LABEL_CREATE", 74, 71),
        new er8("CLOUD_IMAGE_LABEL_DETECT", 75, 72),
        new er8("CLOUD_IMAGE_LABEL_CLOSE", 76, 73),
        new er8("CLOUD_LANDMARK_CREATE", 77, 81),
        new er8("CLOUD_LANDMARK_DETECT", 78, 82),
        new er8("CLOUD_LANDMARK_CLOSE", 79, 83),
        new er8("CLOUD_LOGO_CREATE", 80, 91),
        new er8("CLOUD_LOGO_DETECT", 81, 92),
        new er8("CLOUD_LOGO_CLOSE", 82, 93),
        new er8("CLOUD_SAFE_SEARCH_CREATE", 83, 111),
        new er8("CLOUD_SAFE_SEARCH_DETECT", 84, 112),
        new er8("CLOUD_SAFE_SEARCH_CLOSE", 85, 113),
        new er8("CLOUD_TEXT_CREATE", 86, 121),
        new er8("CLOUD_TEXT_DETECT", 87, 122),
        new er8("CLOUD_TEXT_CLOSE", 88, 123),
        new er8("CLOUD_WEB_SEARCH_CREATE", 89, 131),
        new er8("CLOUD_WEB_SEARCH_DETECT", 90, 132),
        new er8("CLOUD_WEB_SEARCH_CLOSE", 91, 133),
        new er8("CUSTOM_MODEL_RUN", 92, 102),
        new er8("CUSTOM_MODEL_CREATE", 93, 103),
        new er8("CUSTOM_MODEL_CLOSE", 94, 104),
        new er8("CUSTOM_MODEL_LOAD", 95, 105),
        new er8("AUTOML_IMAGE_LABELING_RUN", 96, 181),
        new er8("AUTOML_IMAGE_LABELING_CREATE", 97, 182),
        new er8("AUTOML_IMAGE_LABELING_CLOSE", 98, 183),
        new er8("AUTOML_IMAGE_LABELING_LOAD", 99, 184),
        new er8("MODEL_DOWNLOAD", 100, 100),
        new er8("MODEL_UPDATE", 101, 101),
        new er8("REMOTE_MODEL_IS_DOWNLOADED", 102, 251),
        new er8("REMOTE_MODEL_DELETE_ON_DEVICE", 103, 252),
        new er8("ACCELERATION_ANALYTICS", 104, 260),
        new er8("PIPELINE_ACCELERATION_ANALYTICS", 105, 261),
        new er8("AGGREGATED_AUTO_ML_IMAGE_LABELING_INFERENCE", 106, 200),
        new er8("AGGREGATED_CUSTOM_MODEL_INFERENCE", 107, 201),
        new er8("AGGREGATED_ON_DEVICE_BARCODE_DETECTION", 108, 202),
        new er8("AGGREGATED_ON_DEVICE_FACE_DETECTION", 109, 203),
        new er8("AGGREGATED_ON_DEVICE_IMAGE_LABEL_DETECTION", 110, 204),
        new er8("AGGREGATED_ON_DEVICE_OBJECT_INFERENCE", 111, 205),
        new er8("AGGREGATED_ON_DEVICE_TEXT_DETECTION", 112, 206),
        new er8("AGGREGATED_ON_DEVICE_POSE_DETECTION", 113, 207),
        new er8("AGGREGATED_ON_DEVICE_SEGMENTATION", 114, 208),
        new er8("AGGREGATED_CUSTOM_OBJECT_INFERENCE", 115, 209),
        new er8("AGGREGATED_CUSTOM_IMAGE_LABEL_DETECTION", 116, 210),
        new er8("AGGREGATED_ON_DEVICE_EXPLICIT_CONTENT_DETECTION", 117, 211),
        new er8("AGGREGATED_ON_DEVICE_SELFIE_FACE_DETECTION", 118, 212),
        new er8("REMOTE_CONFIG_FETCH", 119, 271),
        new er8("REMOTE_CONFIG_ACTIVATE", 120, 272),
        new er8("REMOTE_CONFIG_LOAD", 121, 273),
        new er8("REMOTE_CONFIG_FRC_FETCH", 122, 281),
        new er8("INSTALLATION_ID_INIT", 123, 291),
        new er8("INSTALLATION_ID_REGISTER_NEW_ID", 124, 292),
        new er8("INSTALLATION_ID_REFRESH_TEMPORARY_TOKEN", 125, 293),
        new er8("INSTALLATION_ID_FIS_CREATE_INSTALLATION", 126, 301),
        new er8("INSTALLATION_ID_FIS_GENERATE_AUTH_TOKEN", 127, 302),
        new er8("INPUT_IMAGE_CONSTRUCTION", 128, 361),
        new er8("HANDLE_LEAKED", 129, 371),
        new er8("CAMERA_SOURCE", 130, 381),
        new er8("OPTIONAL_MODULE_IMAGE_LABELING", 131, 391),
        new er8("OPTIONAL_MODULE_LANGUAGE_ID", 132, 401),
        new er8("OPTIONAL_MODULE_LANGUAGE_ID_CREATE", 133, 402),
        new er8("OPTIONAL_MODULE_LANGUAGE_ID_INIT", 134, 403),
        new er8("OPTIONAL_MODULE_LANGUAGE_ID_INFERENCE", 135, 404),
        new er8("OPTIONAL_MODULE_LANGUAGE_ID_RELEASE", 136, 405),
        new er8("OPTIONAL_MODULE_NLCLASSIFIER", 137, 411),
        new er8("OPTIONAL_MODULE_NLCLASSIFIER_CREATE", 138, 412),
        new er8("OPTIONAL_MODULE_NLCLASSIFIER_INIT", 139, 413),
        new er8("OPTIONAL_MODULE_NLCLASSIFIER_INFERENCE", 140, 414),
        new er8("OPTIONAL_MODULE_NLCLASSIFIER_RELEASE", 141, 415),
        new er8("NLCLASSIFIER_CLIENT_LIBRARY", 142, 421),
        new er8("NLCLASSIFIER_CLIENT_LIBRARY_CREATE", 143, 422),
        new er8("NLCLASSIFIER_CLIENT_LIBRARY_CLASSIFY", 144, 423),
        new er8("NLCLASSIFIER_CLIENT_LIBRARY_CLOSE", 145, 424),
        new er8("OPTIONAL_MODULE_FACE_DETECTION", 146, 441),
        new er8("OPTIONAL_MODULE_FACE_DETECTION_CREATE", 147, 461),
        new er8("OPTIONAL_MODULE_FACE_DETECTION_INIT", 148, 462),
        new er8("OPTIONAL_MODULE_FACE_DETECTION_INFERENCE", 149, 463),
        new er8("OPTIONAL_MODULE_FACE_DETECTION_RELEASE", 150, 464),
        new er8("ACCELERATION_ALLOWLIST_GET", 151, 431),
        new er8("ACCELERATION_ALLOWLIST_FETCH", 152, 432),
        new er8("ODML_IMAGE", 153, 442),
        new er8("OPTIONAL_MODULE_BARCODE_DETECTION", 154, 443),
        new er8("OPTIONAL_MODULE_BARCODE_DETECTION_CREATE", 155, 471),
        new er8("OPTIONAL_MODULE_BARCODE_DETECTION_INIT", 156, 472),
        new er8("OPTIONAL_MODULE_BARCODE_DETECTION_INFERENCE", 157, 473),
        new er8("OPTIONAL_MODULE_BARCODE_DETECTION_RELEASE", 158, 474),
        new er8("OPTIONAL_MODULE_BARCODE_DETECTION_INFERENCE_AFTER_RELEASE", 159, 475),
        new er8("TOXICITY_DETECTION_CREATE_EVENT", 160, 451),
        new er8("TOXICITY_DETECTION_LOAD_EVENT", 161, 452),
        new er8("TOXICITY_DETECTION_INFERENCE_EVENT", 162, 453),
        new er8("TOXICITY_DETECTION_DOWNLOAD_EVENT", 163, 454),
        new er8("OPTIONAL_MODULE_CUSTOM_IMAGE_LABELING_CREATE", 164, 481),
        new er8("OPTIONAL_MODULE_CUSTOM_IMAGE_LABELING_INIT", 165, 482),
        new er8("OPTIONAL_MODULE_CUSTOM_IMAGE_LABELING_INFERENCE", 166, 483),
        new er8("OPTIONAL_MODULE_CUSTOM_IMAGE_LABELING_RELEASE", 167, 484),
        new er8("CODE_SCANNER_SCAN_API", 168, 491),
        new er8("CODE_SCANNER_OPTIONAL_MODULE", 169, 492),
        new er8("ON_DEVICE_EXPLICIT_CONTENT_CREATE", 170, 501),
        new er8("ON_DEVICE_EXPLICIT_CONTENT_LOAD", 171, 502),
        new er8("ON_DEVICE_EXPLICIT_CONTENT_DETECT", 172, 503),
        new er8("ON_DEVICE_EXPLICIT_CONTENT_CLOSE", 173, 504),
        new er8("ON_DEVICE_SELFIE_FACE_CREATE", 174, 511),
        new er8("ON_DEVICE_SELFIE_FACE_LOAD", 175, 512),
        new er8("ON_DEVICE_SELFIE_FACE_DETECT", 176, 513),
        new er8("ON_DEVICE_SELFIE_FACE_CLOSE", 177, 514),
        new er8("OPTIONAL_MODULE_SMART_REPLY_CREATE", 178, 521),
        new er8("OPTIONAL_MODULE_SMART_REPLY_INIT", 179, 522),
        new er8("OPTIONAL_MODULE_SMART_REPLY_INFERENCE", 180, 523),
        new er8("OPTIONAL_MODULE_SMART_REPLY_RELEASE", 181, 524)
    };

    public static final er8 b = e[22];
    public static final er8 c = e[23];
    public static final er8 d = e[25];
    public static final er8 ON_DEVICE_LANGUAGE_IDENTIFICATION_DETECT = b;
    public static final er8 ON_DEVICE_LANGUAGE_IDENTIFICATION_CREATE = c;
    public static final er8 ON_DEVICE_LANGUAGE_IDENTIFICATION_CLOSE = d;

    public final short a;
    private final String name;
    private final int ordinal;

    private er8(String name, int ordinal, int value) {
        this.name = name;
        this.ordinal = ordinal;
        this.a = (short) value;
    }

    public static er8[] values() {
        return e.clone();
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
