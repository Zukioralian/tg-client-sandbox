package org.telegram.ui.Opexgram;

/** Maps the legacy FFmpeg decoder API onto the current Media3 library facade. */
final class FfmpegLibraryCompat {
    private FfmpegLibraryCompat() {
    }

    static String codecName(String mimeType) {
        switch (mimeType) {
            case "audio/eac3-joc":
            case "audio/eac3":
                return "eac3";
            case "audio/amr-wb":
                return "amrwb";
            case "audio/vnd.dts.hd;profile=lbr":
            case "audio/vnd.dts":
            case "audio/vnd.dts.hd":
                return "dca";
            case "audio/vorbis":
                return "vorbis";
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/mpeg":
                return "mp3";
            case "audio/mp4a-latm":
                return "aac";
            case "audio/ac3":
                return "ac3";
            case "audio/3gpp":
                return "amrnb";
            case "audio/alac":
                return "alac";
            case "audio/flac":
                return "flac";
            case "audio/opus":
                return "opus";
            case "audio/true-hd":
                return "truehd";
            case "audio/g711-alaw":
                return "pcm_alaw";
            case "audio/g711-mlaw":
                return "pcm_mulaw";
            default:
                return null;
        }
    }

    static int inputBufferPaddingSize() {
        return androidx.media3.decoder.ffmpeg.FfmpegLibrary.getInputBufferPaddingSize();
    }

    static String version() {
        return androidx.media3.decoder.ffmpeg.FfmpegLibrary.getVersion();
    }

    static boolean supportsFormat(String mimeType) {
        return androidx.media3.decoder.ffmpeg.FfmpegLibrary.supportsFormat(mimeType);
    }
}
