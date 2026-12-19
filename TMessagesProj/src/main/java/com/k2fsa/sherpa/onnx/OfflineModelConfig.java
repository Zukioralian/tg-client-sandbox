package com.k2fsa.sherpa.onnx;

public class OfflineModelConfig {
    private final String bpeVocab;
    private final OfflineCanaryModelConfig canary;
    private final OfflineCohereTranscribeModelConfig cohereTranscribe;
    private final boolean debug;
    private final OfflineDolphinModelConfig dolphin;
    private final OfflineFireRedAsrModelConfig fireRedAsr;
    private final OfflineFireRedAsrCtcModelConfig fireRedAsrCtc;
    private final OfflineFunAsrNanoModelConfig funasrNano;
    private final OfflineMedAsrCtcModelConfig medasr;
    private final String modelType;
    private final String modelingUnit;
    private final OfflineMoonshineModelConfig moonshine;
    private final OfflineNemoEncDecCtcModelConfig nemo;
    private final int numThreads;
    private final OfflineOmnilingualAsrCtcModelConfig omnilingual;
    private final OfflineParaformerModelConfig paraformer;
    private final String provider;
    private final OfflineQwen3AsrModelConfig qwen3Asr;
    private final OfflineSenseVoiceModelConfig senseVoice;
    private final String teleSpeech;
    private final String tokens;
    private final OfflineTransducerModelConfig transducer;
    private final OfflineWenetCtcModelConfig wenetCtc;
    private final OfflineWhisperModelConfig whisper;
    private final OfflineZipformerCtcModelConfig zipformerCtc;

    public static class Builder {
        private OfflineParaformerModelConfig paraformer = OfflineParaformerModelConfig.builder().build();
        private OfflineTransducerModelConfig transducer = OfflineTransducerModelConfig.builder().build();
        private OfflineWhisperModelConfig whisper = OfflineWhisperModelConfig.builder().build();
        private OfflineFireRedAsrModelConfig fireRedAsr = OfflineFireRedAsrModelConfig.builder().build();
        private OfflineMoonshineModelConfig moonshine = OfflineMoonshineModelConfig.builder().build();
        private OfflineNemoEncDecCtcModelConfig nemo = OfflineNemoEncDecCtcModelConfig.builder().build();
        private OfflineSenseVoiceModelConfig senseVoice = OfflineSenseVoiceModelConfig.builder().build();
        private OfflineDolphinModelConfig dolphin = OfflineDolphinModelConfig.builder().build();
        private OfflineZipformerCtcModelConfig zipformerCtc = OfflineZipformerCtcModelConfig.builder().build();
        private OfflineWenetCtcModelConfig wenetCtc = OfflineWenetCtcModelConfig.builder().build();
        private OfflineOmnilingualAsrCtcModelConfig omnilingual = OfflineOmnilingualAsrCtcModelConfig.builder().build();
        private OfflineMedAsrCtcModelConfig medasr = OfflineMedAsrCtcModelConfig.builder().build();
        private OfflineFireRedAsrCtcModelConfig fireRedAsrCtc = OfflineFireRedAsrCtcModelConfig.builder().build();
        private OfflineFunAsrNanoModelConfig funasrNano = OfflineFunAsrNanoModelConfig.builder().build();
        private OfflineQwen3AsrModelConfig qwen3Asr = OfflineQwen3AsrModelConfig.builder().build();
        private OfflineCanaryModelConfig canary = OfflineCanaryModelConfig.builder().build();
        private OfflineCohereTranscribeModelConfig cohereTranscribe = OfflineCohereTranscribeModelConfig.builder().build();
        private String teleSpeech = "";
        private String tokens = "";
        private int numThreads = 1;
        private boolean debug = true;
        private String provider = "cpu";
        private String modelType = "";
        private String modelingUnit = "cjkchar";
        private String bpeVocab = "";

        public OfflineModelConfig build() {
            return new OfflineModelConfig(this, 0);
        }

        public Builder setBpeVocab(String str) {
            this.bpeVocab = str;
            return this;
        }

        public Builder setCanary(OfflineCanaryModelConfig offlineCanaryModelConfig) {
            this.canary = offlineCanaryModelConfig;
            return this;
        }

        public Builder setCohereTranscribe(OfflineCohereTranscribeModelConfig offlineCohereTranscribeModelConfig) {
            this.cohereTranscribe = offlineCohereTranscribeModelConfig;
            return this;
        }

        public Builder setDebug(boolean z) {
            this.debug = z;
            return this;
        }

        public Builder setDolphin(OfflineDolphinModelConfig offlineDolphinModelConfig) {
            this.dolphin = offlineDolphinModelConfig;
            return this;
        }

        public Builder setFireRedAsr(OfflineFireRedAsrModelConfig offlineFireRedAsrModelConfig) {
            this.fireRedAsr = offlineFireRedAsrModelConfig;
            return this;
        }

        public Builder setFireRedAsrCtc(OfflineFireRedAsrCtcModelConfig offlineFireRedAsrCtcModelConfig) {
            this.fireRedAsrCtc = offlineFireRedAsrCtcModelConfig;
            return this;
        }

        public Builder setFunAsrNano(OfflineFunAsrNanoModelConfig offlineFunAsrNanoModelConfig) {
            this.funasrNano = offlineFunAsrNanoModelConfig;
            return this;
        }

        public Builder setMedAsr(OfflineMedAsrCtcModelConfig offlineMedAsrCtcModelConfig) {
            this.medasr = offlineMedAsrCtcModelConfig;
            return this;
        }

        public Builder setModelType(String str) {
            this.modelType = str;
            return this;
        }

        public Builder setModelingUnit(String str) {
            this.modelingUnit = str;
            return this;
        }

        public Builder setMoonshine(OfflineMoonshineModelConfig offlineMoonshineModelConfig) {
            this.moonshine = offlineMoonshineModelConfig;
            return this;
        }

        public Builder setNemo(OfflineNemoEncDecCtcModelConfig offlineNemoEncDecCtcModelConfig) {
            this.nemo = offlineNemoEncDecCtcModelConfig;
            return this;
        }

        public Builder setNumThreads(int i) {
            this.numThreads = i;
            return this;
        }

        public Builder setOmnilingual(OfflineOmnilingualAsrCtcModelConfig offlineOmnilingualAsrCtcModelConfig) {
            this.omnilingual = offlineOmnilingualAsrCtcModelConfig;
            return this;
        }

        public Builder setParaformer(OfflineParaformerModelConfig offlineParaformerModelConfig) {
            this.paraformer = offlineParaformerModelConfig;
            return this;
        }

        public Builder setProvider(String str) {
            this.provider = str;
            return this;
        }

        public Builder setQwen3Asr(OfflineQwen3AsrModelConfig offlineQwen3AsrModelConfig) {
            this.qwen3Asr = offlineQwen3AsrModelConfig;
            return this;
        }

        public Builder setSenseVoice(OfflineSenseVoiceModelConfig offlineSenseVoiceModelConfig) {
            this.senseVoice = offlineSenseVoiceModelConfig;
            return this;
        }

        public Builder setTeleSpeech(String str) {
            this.teleSpeech = str;
            return this;
        }

        public Builder setTokens(String str) {
            this.tokens = str;
            return this;
        }

        public Builder setTransducer(OfflineTransducerModelConfig offlineTransducerModelConfig) {
            this.transducer = offlineTransducerModelConfig;
            return this;
        }

        public Builder setWenetCtc(OfflineWenetCtcModelConfig offlineWenetCtcModelConfig) {
            this.wenetCtc = offlineWenetCtcModelConfig;
            return this;
        }

        public Builder setWhisper(OfflineWhisperModelConfig offlineWhisperModelConfig) {
            this.whisper = offlineWhisperModelConfig;
            return this;
        }

        public Builder setZipformerCtc(OfflineZipformerCtcModelConfig offlineZipformerCtcModelConfig) {
            this.zipformerCtc = offlineZipformerCtcModelConfig;
            return this;
        }
    }

    private OfflineModelConfig(Builder builder) {
        this.transducer = builder.transducer;
        this.paraformer = builder.paraformer;
        this.whisper = builder.whisper;
        this.fireRedAsr = builder.fireRedAsr;
        this.moonshine = builder.moonshine;
        this.nemo = builder.nemo;
        this.zipformerCtc = builder.zipformerCtc;
        this.canary = builder.canary;
        this.wenetCtc = builder.wenetCtc;
        this.omnilingual = builder.omnilingual;
        this.medasr = builder.medasr;
        this.fireRedAsrCtc = builder.fireRedAsrCtc;
        this.funasrNano = builder.funasrNano;
        this.qwen3Asr = builder.qwen3Asr;
        this.senseVoice = builder.senseVoice;
        this.dolphin = builder.dolphin;
        this.cohereTranscribe = builder.cohereTranscribe;
        this.teleSpeech = builder.teleSpeech;
        this.tokens = builder.tokens;
        this.numThreads = builder.numThreads;
        this.debug = builder.debug;
        this.provider = builder.provider;
        this.modelType = builder.modelType;
        this.modelingUnit = builder.modelingUnit;
        this.bpeVocab = builder.bpeVocab;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getBpeVocab() {
        return this.bpeVocab;
    }

    public OfflineCanaryModelConfig getCanary() {
        return this.canary;
    }

    public OfflineCohereTranscribeModelConfig getCohereTranscribe() {
        return this.cohereTranscribe;
    }

    public boolean getDebug() {
        return this.debug;
    }

    public OfflineDolphinModelConfig getDolphin() {
        return this.dolphin;
    }

    public OfflineFireRedAsrModelConfig getFireRedAsr() {
        return this.fireRedAsr;
    }

    public OfflineFireRedAsrCtcModelConfig getFireRedAsrCtc() {
        return this.fireRedAsrCtc;
    }

    public OfflineFunAsrNanoModelConfig getFunAsrNano() {
        return this.funasrNano;
    }

    public OfflineMedAsrCtcModelConfig getMedAsr() {
        return this.medasr;
    }

    public String getModelType() {
        return this.modelType;
    }

    public String getModelingUnit() {
        return this.modelingUnit;
    }

    public OfflineMoonshineModelConfig getMoonshine() {
        return this.moonshine;
    }

    public OfflineNemoEncDecCtcModelConfig getNemo() {
        return this.nemo;
    }

    public int getNumThreads() {
        return this.numThreads;
    }

    public OfflineOmnilingualAsrCtcModelConfig getOmnilingual() {
        return this.omnilingual;
    }

    public OfflineParaformerModelConfig getParaformer() {
        return this.paraformer;
    }

    public String getProvider() {
        return this.provider;
    }

    public OfflineQwen3AsrModelConfig getQwen3Asr() {
        return this.qwen3Asr;
    }

    public OfflineSenseVoiceModelConfig getSenseVoice() {
        return this.senseVoice;
    }

    public String getTeleSpeech() {
        return this.teleSpeech;
    }

    public String getTokens() {
        return this.tokens;
    }

    public OfflineTransducerModelConfig getTransducer() {
        return this.transducer;
    }

    public OfflineWenetCtcModelConfig getWenetCtc() {
        return this.wenetCtc;
    }

    public OfflineWhisperModelConfig getWhisper() {
        return this.whisper;
    }

    public OfflineZipformerCtcModelConfig getZipformerCtc() {
        return this.zipformerCtc;
    }

    public /* synthetic */ OfflineModelConfig(Builder builder, int i) {
        this(builder);
    }
}
